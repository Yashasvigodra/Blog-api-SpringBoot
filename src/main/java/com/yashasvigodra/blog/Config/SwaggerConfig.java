package com.yashasvigodra.blog.Config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.context.SecurityContext;

import java.util.Arrays;
import java.util.List;

@Configuration
public class SwaggerConfig {
//    public static final String AUTHORIZATION_HEADER = "Authorization";
//
//    //method to privide api key
//    private ApiKey apiKey(){
//        return new ApiKey("JWT", AUTHORIZATION_HEADER, "header");//name,keyname,pass as header
//
//    }
//
//    private List<SecurityContext> securityContexts(){
//        return Arrays.asList(SecurityContext.builder().securityReferences(sf()).build());//security refernce will return  security context
//    //security context has just one time and that has been converted to a list
//
//    }
//
//
//    //method to build/return security references
//    private List<SecurityReference> sf(){
//
//        AtuhorizationScope scope = new AuthorizationScope("global", "accessEverything");
//        return Arrays.asList(new SecurityReference("JWT", new AuthorizationScope[]{scope}));//passing array of authorization scope
//
//    }




    @Bean
    public OpenAPI blogOpenAPI() {

            // Define the security scheme (JWT in Authorization header)
            SecurityScheme securityScheme = new SecurityScheme()
                    .name("Authorization")
                    .description("Enter JWT token (Bearer <token>)")
                    .scheme("bearer")
                    .type(SecurityScheme.Type.HTTP)
                    .bearerFormat("JWT");

            // Add the security requirement (apply it globally)
            SecurityRequirement securityRequirement = new SecurityRequirement().addList("Authorization");



        return new OpenAPI()
                .info(new Info()
                        .title("Blog Application API")
                        .description("Backend APIs for Blog Application")
                        .version("1.0.0")
                        .termsOfService("Terms of Service URL")
                        .contact( new Contact().name("Yashasvi Godra")
                                .email("Yashsvigodra28@gmail.com")))
                .addSecurityItem(securityRequirement)
                .schemaRequirement("Authorization", securityScheme);


                        //.securityContexts(securityContexts())//have to pass list here by creating a method for security context
                        //.securitySchemes(Arrays.asList(apiKey()))//api key pass here as a list from the function above


    }
}
