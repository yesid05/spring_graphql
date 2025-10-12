package co.spring.graphQL.error;

import org.springframework.stereotype.Component;

@Component
public class Error extends RuntimeException{

    private String errorType;

    private String errorMessage;

    private Throwable throwable;

    public Error(){}

    public Error(String errorType,String errorMessage,Throwable throwable){
        super(errorMessage, throwable);
        this.errorType = errorType;
        this.errorMessage = errorMessage;
    }

    public String getErrorType() {
        return errorType;
    }

    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public Throwable getThrowable() {
        return throwable;
    }

    public void setThrowable(Throwable throwable) {
        this.throwable = throwable;
    }

    

}
