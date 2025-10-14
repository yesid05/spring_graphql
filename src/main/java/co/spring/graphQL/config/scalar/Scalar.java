package co.spring.graphQL.config.scalar;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import graphql.GraphQLContext;
import graphql.execution.CoercedVariables;
import graphql.language.StringValue;
import graphql.language.Value;
import graphql.schema.Coercing;
import graphql.schema.CoercingParseLiteralException;
import graphql.schema.CoercingParseValueException;
import graphql.schema.CoercingSerializeException;
import graphql.schema.GraphQLScalarType;

@Configuration
public class Scalar {

    @Bean
    public GraphQLScalarType localDateTime(){
        return GraphQLScalarType
                .newScalar()
                .name("LocalDateTime")
                .description("Convert to LocalDateTime")
                .coercing(new Coercing<LocalDateTime,String>() {
                    
                    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

                    //Date to String
                    @Override
                    public String serialize(Object dataFetcherResult, GraphQLContext graphQLContext, Locale locale){
                        
                        if(dataFetcherResult instanceof LocalDateTime localDateTime)
                            return localDateTime.format(dateTimeFormatter);
                        
                        throw new CoercingSerializeException("Error serialize");

                    }

                    //Variable
                    //Strign to date
                    @Override
                    public LocalDateTime parseValue(Object input, GraphQLContext graphQLContext, Locale locale){
                        
                        if(input instanceof String inputString)
                            return LocalDateTime.parse(inputString, dateTimeFormatter);
                        
                        throw new CoercingParseValueException("Error to parse value");

                    }

                    //Literal
                    //Strig to date
                    @Override
                    public LocalDateTime parseLiteral(Value input, CoercedVariables variables, GraphQLContext graphQLContext, Locale locale){
                        
                        if(input instanceof StringValue inputString)
                            return LocalDateTime.parse(inputString.getValue(),dateTimeFormatter);
                        
                        throw new CoercingParseLiteralException("Error to parse literal");

                    }

                })
                .build();
    }

}
