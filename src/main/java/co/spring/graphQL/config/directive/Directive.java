package co.spring.graphQL.config.directive;

import org.springframework.stereotype.Component;

import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import graphql.schema.GraphQLFieldDefinition;
import graphql.schema.idl.SchemaDirectiveWiring;
import graphql.schema.idl.SchemaDirectiveWiringEnvironment;

@Component
public class Directive implements SchemaDirectiveWiring{

    @Override
    public GraphQLFieldDefinition onField(SchemaDirectiveWiringEnvironment<GraphQLFieldDefinition> environment) {
        
        DataFetcher<?> dataFetcher = environment.getFieldDataFetcher();
        DataFetcher<?> uppercasFetcher = new DataFetcher<Object>() {
            @Override
            public Object get(DataFetchingEnvironment environment) throws Exception {
                
                Object originalValue = dataFetcher.get(environment);

                if(originalValue instanceof String originalString)
                    return originalString.toUpperCase();

                return originalValue;

            }
        };

        environment.setFieldDataFetcher(uppercasFetcher);

        return environment.getElement();

    }

}
