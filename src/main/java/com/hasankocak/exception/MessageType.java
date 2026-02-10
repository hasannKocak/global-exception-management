package com.hasankocak.exception;

import lombok.Getter;

@Getter
public enum MessageType {

    NO_RECORD_EXIST("1001","No record found"),
    GENERAL_EXCEPTION("9999","GENERAL EXCEPTION");

    private String code;

    private String message;

    MessageType(String code, String message) {
        this.code = code;
        this.message = message;
    }


}
