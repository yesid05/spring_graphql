package co.spring.graphQL.error;

public class NotFoundError extends Error{

    public NotFoundError(String errorType,String errorMessage,Throwable throwable){
        super(errorType, errorMessage, throwable);
    }

}
