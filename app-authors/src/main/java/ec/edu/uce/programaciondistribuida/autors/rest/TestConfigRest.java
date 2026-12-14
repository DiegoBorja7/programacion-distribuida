package ec.edu.uce.programaciondistribuida.autors.rest;

import io.vertx.core.Vertx;
import io.vertx.ext.consul.ConsulClient;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.Service;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.config.ConfigProvider;
import org.jboss.logging.Logger;

@Path("/config")
public class TestConfigRest {
    private static final Logger LOG = Logger.getLogger(TestConfigRest.class);

    @Inject
    Vertx vertx;

    @ConfigProperty(name = "app.title")
    String appName;

    @ConfigProperty(name = "app.version")
    String appVersion;

    @ConfigProperty(name = "quarkus.http.port")
    String quarkusHttpPort;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String test() {
        LOG.debugf("Fuentes de configuración disponibles:");
        ConfigProvider.getConfig().getConfigSources().forEach(configSource -> {
            LOG.debugf("Fuente de configuración: %s - [%d]",
                    configSource.getName(), configSource.getOrdinal());
        });

        LOG.debugf("Nombre de la aplicación: %s", appName);
        LOG.debugf("Versión de la aplicación: %s", appVersion);
        LOG.debugf("Puerto de la aplicación: %s", quarkusHttpPort);

        return "Sí corre: " + appName
                + " - Versión: " + appVersion
                + " - Puerto: " + quarkusHttpPort;
    }

    @GET
    @Path("/test2")
    public String test2() {
        ConsulClientOptions options = new ConsulClientOptions()
                .setHost("localhost")
                .setPort(8500);

        ConsulClient client = ConsulClient.create(vertx, options);
        var response = client.catalogServiceNodes("app-authors");
        response.onComplete(ar -> {
            if (ar.succeeded()) {
                System.out.println(ar.result().getList().size() + " nodos encontrados para el servicio 'app-authors'");
                for (Service service : ar.result().getList()) {
                    System.out.println("Nodo: " + service.getNode() + ", Dirección: " + service.getAddress() + ", Puerto: " + service.getPort());
                }
            } else {
                System.out.println("Error al obtener los nodos del servicio 'app-authors': " + ar.cause().getMessage());
            }
        });

        return "Consulta de nodos del servicio 'app-authors' iniciada. Revisa los logs para ver los resultados.";
    }
}
