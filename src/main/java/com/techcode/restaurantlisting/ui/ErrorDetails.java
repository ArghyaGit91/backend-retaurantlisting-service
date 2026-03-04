package com.techcode.restaurantlisting.ui;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorDetails {
    private String code;
    private String message;
    private String extendedMessage;

//    public ErrorDetails(String code, String message, String extendedMessage) {
//        this.code = code;
//        this.message = message;
//        this.extendedMessage = extendedMessage;
//    }
//
//    public String getCode() {
//        return code;
//    }
//
//    public void setCode(String code) {
//        this.code = code;
//    }
//
//    public String getMessage() {
//        return message;
//    }
//
//    public void setMessage(String message) {
//        this.message = message;
//    }
//
//    public String getExtendedMessage() {
//        return extendedMessage;
//    }
//
//    public void setExtendedMessage(String extendedMessage) {
//        this.extendedMessage = extendedMessage;
//    }
}
