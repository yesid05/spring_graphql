package co.spring.graphQL.error;

import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.stereotype.Component;

import graphql.GraphQLError;
import graphql.schema.DataFetchingEnvironment;

@Component
public class ErrorManager extends DataFetcherExceptionResolverAdapter{

    @Override
    protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {
        
        if(ex instanceof NotFoundError error){
            return GraphQLError.newError()
                .errorType(ErrorType.NOT_FOUND)
                .message(error.getErrorMessage(), null)
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
        } else if(ex instanceof CreatedError error){
            return GraphQLError.newError()
                .errorType(ErrorType.BAD_REQUEST)
                .message(error.getErrorMessage(), null)
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
        }else {
            return GraphQLError.newError()
                .errorType(ErrorType.INTERNAL_ERROR)
                .message("Internal server error", null)
                .path(env.getExecutionStepInfo().getPath())
                .build();
        }

    }

}
