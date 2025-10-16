package co.spring.graphQL.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.execution.RuntimeWiringConfigurer;

import co.spring.graphQL.config.directive.Directive;
import graphql.schema.GraphQLScalarType;

@Configuration
public class GraphQLConfig {

    @Bean
    public RuntimeWiringConfigurer runtimeWiringConfigurer(GraphQLScalarType localDateTime, Directive directive){
        return (wiring) -> wiring
            .directive("uppercase", directive)
            .scalar(localDateTime);
    }

}
