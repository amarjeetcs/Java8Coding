package com.springboot.master.openApiconfig;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
    info = @Info(
        title = "Student API Documents",
        description = "Student API Documentations",
        contact = @Contact(
            name = "Amarjeet Kumar Singh",
            email = "amarjeetcs79@gmail.com"
        ),
        license = @License(
            name = "Apache 2.0",
            url = "http://www.apache.org/licenses/LICENSE-2.0.html"
        ),
        version = "1.0.0"
    ),
    servers = {
        @Server(url = "http://localhost:9090", description = "Development Server"),
        @Server(url = "http://localhost:8080", description = "QA Server"),
        @Server(url = "http://localhost:8081", description = "Pilot Server"),
        @Server(url = "http://localhost:8082", description = "UAT Server"),
        @Server(url = "http://localhost:8083", description = "Prod Server")
    }
)
public class SwaggerConfig {
}
