package com.codereview.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Message<T> {
    private int status;
    private String message;
    private T data;

    public Message(int status, String message) {
        this.status = status;
        this.message = message;
        this.data = null;
    }
}

