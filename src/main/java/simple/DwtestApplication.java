package simple;

import io.dropwizard.assets.AssetsBundle;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import io.swagger.v3.jaxrs2.integration.JaxrsOpenApiContextBuilder;
import io.swagger.v3.jaxrs2.integration.resources.OpenApiResource;


import io.swagger.v3.oas.integration.SwaggerConfiguration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import simple.resources.OperationModeResource;
import simple.resources.SimpleResource;

import java.util.Set;

public class DwtestApplication extends Application<DwtestConfiguration> {

    public static void main(final String[] args) throws Exception {
        new DwtestApplication().run(args);
    }

    @Override
    public String getName() {
        return "Dwtest";
    }

    @Override
    public void initialize(final Bootstrap<DwtestConfiguration> bootstrap) {
        bootstrap.addBundle(new AssetsBundle("/assets/swagger-ui", "/swagger-ui", "index.html", "swagger-ui"));
    }

    private OpenAPI getOpenApi() {
        OpenAPI oas = new OpenAPI();
        Info info = new Info()
                .title("Data Fabric Management Services API")
                .description("Description")
               // .termsOfService("http://swagger.io/terms/")
                .contact(new Contact()
                        .email("apiteam@swagger.io"));

        oas.info(info);
        return oas;
    }

    @Override
    public void run(final DwtestConfiguration configuration,
                    final Environment environment) throws Exception {

        SwaggerConfiguration swaggerConfiguration = new SwaggerConfiguration()
                .openAPI(getOpenApi())
                .resourcePackages(Set.of("simple.resources"));

        new JaxrsOpenApiContextBuilder()
                .openApiConfiguration(swaggerConfiguration).buildContext(true);
        environment.jersey().register(new OpenApiResource());

        environment.jersey().register(SimpleResource.class);
        environment.jersey().register(OperationModeResource.class);
    }

}
