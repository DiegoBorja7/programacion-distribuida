package ec.edu.uce.programaciondistribuida.customers;

import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import io.vertx.core.Vertx;
import io.vertx.ext.consul.CheckOptions;
import io.vertx.ext.consul.ConsulClient;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.ServiceOptions;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.net.InetAddress;
import java.net.UnknownHostException;

@ApplicationScoped
public class CustomerLifecycle {
    @Inject
    @ConfigProperty(name = "consul.host", defaultValue = "localhost")
    String consulHost;

    @Inject
    @ConfigProperty(name = "consul.port", defaultValue = "8500")
    Integer consulPort;

    @Inject
    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8090")
    Integer appPort;

    @Inject
    @ConfigProperty(name = "app.name", defaultValue = "app-customers")
    String appName;

    private String serviceId;
    private String ipAddress;

    @PostConstruct
    public void construct() throws UnknownHostException {
        ipAddress = InetAddress.getLocalHost().getHostAddress();
        serviceId = appName + "-" + ipAddress + "-" + appPort;
    }

    public void init(@Observes StartupEvent event, Vertx vertx) {
        System.out.println("CustomerLifecycle inicializado");
        try {
            ConsulClientOptions options = new ConsulClientOptions()
                    .setHost(consulHost)
                    .setPort(consulPort);

            var checkOptions = new CheckOptions()
                    .setHttp("http://localhost:" + appPort + "/q/health")
                    .setInterval("10s")
                    .setDeregisterAfter("20s");

            ServiceOptions serviceOptions = new ServiceOptions()
                    .setName(appName)
                    .setId(serviceId)
                    .setAddress(ipAddress)
                    .setPort(appPort)
                    .setCheckOptions(checkOptions);

            ConsulClient client = ConsulClient.create(vertx, options);
            client.registerService(serviceOptions)
                    .onSuccess(v -> System.out.println("Servicio registrado en Consul con ID: " + serviceId))
                    .onFailure(err -> System.err.println("Error al registrar el servicio en Consul: " + err.getMessage()));
        } catch (Exception e) {
            System.err.println("Error al inicializar CustomerLifecycle: " + e.getMessage());
        }
    }

    public void destroy(@Observes ShutdownEvent event, Vertx vertx) {
        System.out.println("CustomerLifecycle destruido");
        try {
            ConsulClientOptions options = new ConsulClientOptions()
                    .setHost(consulHost)
                    .setPort(consulPort);

            ConsulClient client = ConsulClient.create(vertx, options);
            client.deregisterService(serviceId)
                    .toCompletionStage()
                    .toCompletableFuture()
                    .join();
            System.out.println("Servicio desregistrado en Consul con ID: " + serviceId);
        } catch (Exception e) {
            System.err.println("Error al desregistrar el servicio en Consul: " + e.getMessage());
        }
    }
}
