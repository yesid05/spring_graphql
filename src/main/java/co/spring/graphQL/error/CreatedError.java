package co.spring.graphQL.error;

public class CreatedError extends Error{

    public CreatedError(String errorType,String errorMessage,Throwable throwable){
        super(errorType, errorMessage, throwable);
    }

}
