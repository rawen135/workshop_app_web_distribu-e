package org.example.apigateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration(proxyBeanMethods = false)
@Profile("gateway-static")
public class StaticGatewayRoutesConfiguration {

    @Bean
    public RouteLocator staticGatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("CANDIDAT-OPENAPI", route -> route
                        .order(-30)
                        .path("/candidat/v3/api-docs", "/candidat/v3/api-docs/**")
                        .uri("http://localhost:8081"))
                .route("JOB-OPENAPI", route -> route
                        .order(-30)
                        .path("/jobs/v3/api-docs", "/jobs/v3/api-docs/**")
                        .filters(filters -> filters.rewritePath("/jobs(?<remaining>/?.*)", "${remaining}"))
                        .uri("http://localhost:8082"))
                .route("CANDIDAT-API", route -> route
                        .order(-20)
                        .path("/candidat/api/candidates", "/candidat/api/candidates/**",
                                "/candidat/api/candidats", "/candidat/api/candidats/**")
                        .uri("http://localhost:8081"))
                .route("JOB-API", route -> route
                        .order(-20)
                        .path("/api/jobs", "/api/jobs/**")
                        .uri("http://localhost:8082"))
                .route("CANDIDAT", route -> route
                        .path("/candidat", "/candidat/**")
                        .filters(filters -> filters.rewritePath(
                                "/candidat(?<remaining>/?.*)",
                                "/candidat/api/candidats${remaining}"))
                        .uri("http://localhost:8081"))
                .route("JOB", route -> route
                        .path("/jobs", "/jobs/**")
                        .filters(filters -> filters.rewritePath(
                                "/jobs(?<remaining>/?.*)",
                                "/api/jobs${remaining}"))
                        .uri("http://localhost:8082"))
                .build();
    }
}
