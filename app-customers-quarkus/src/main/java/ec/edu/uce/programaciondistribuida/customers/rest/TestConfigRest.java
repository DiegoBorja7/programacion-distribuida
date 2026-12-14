package ec.edu.uce.programaciondistribuida.customers.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.config.ConfigProvider;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;

@Path("/config")
public class TestConfigRest {
    private static final Logger LOG = Logger.getLogger(TestConfigRest.class);

    @ConfigProperty(name = "app.title")
    String appTitle;

    @ConfigProperty(name = "app.name")
    String appName;

    @ConfigProperty(name = "app.version")
    String appVersion;

    @ConfigProperty(name = "quarkus.http.port")
    String quarkusHttpPort;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String test() {
        LOG.debugf("Fuentes de configuración disponibles:");
        ConfigProvider.getConfig().getConfigSources().forEach(configSource ->
                LOG.debugf("Fuente de configuración: %s - [%d]",
                        configSource.getName(), configSource.getOrdinal()));

        return "Sí corre: " + appTitle
                + " (" + appName + ")"
                + " - Versión: " + appVersion
                + " - Puerto: " + quarkusHttpPort;
    }
}
