package com.techcode.restaurantlisting.ui.response;

import com.techcode.restaurantlisting.ui.ErrorDetails;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaseUIResponse {
    private String status = "SUCCESS";
    private boolean hasError;
    private ErrorDetails errorDetails = null;

//    public BaseUIResponse() {
//        this.status = "SUCCESS";
//        this.hasError = false;
//        this.errorDetails = null;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    public boolean isHasError() {
//        return hasError;
//    }
//
//    public void setHasError(boolean hasError) {
//        this.hasError = hasError;
//    }
//
//    public ErrorDetails getErrorDetails() {
//        return errorDetails;
//    }
//
//    public void setErrorDetails(ErrorDetails errorDetails) {
//        this.errorDetails = errorDetails;
//    }
}
