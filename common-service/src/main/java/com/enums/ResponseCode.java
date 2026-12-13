package com.enums;

import lombok.Getter;
@Getter
public enum ResponseCode {

    SUCCESS("200", "OK"),
    CREATED("201", "Created"),
    ACCEPTED("202", "Accepted"),
    NO_CONTENT("204", "No Content"),

    // 3xx Redirection
    MOVED_PERMANENTLY("301", "Moved Permanently"),
    FOUND("302", "Found"),
    NOT_MODIFIED("304", "Not Modified"),

    // 4xx Client Errors
    BAD_REQUEST("400", "Bad Request"),
    UNAUTHORIZED("401", "Unauthorized"),
    FORBIDDEN("403", "Forbidden"),
    NOT_FOUND("404", "Not Found"),
    METHOD_NOT_ALLOWED("405", "Method Not Allowed"),
    CONFLICT("409", "Conflict"),
    UNSUPPORTED_MEDIA_TYPE("415", "Unsupported Media Type"),
    UNPROCESSABLE_ENTITY("422", "Unprocessable Entity"),
    TOO_MANY_REQUESTS("429", "Too Many Requests"),

    // 5xx Server Errors
    INTERNAL_SERVER_ERROR("500", "Internal Server Error"),
    NOT_IMPLEMENTED("501", "Not Implemented"),
    BAD_GATEWAY("502", "Bad Gateway"),
    SERVICE_UNAVAILABLE("503", "Service Unavailable"),
    GATEWAY_TIMEOUT("504", "Gateway Timeout");

    private final String code;
    private final String name;

    ResponseCode(String code, String name) {
        this.code = code;
        this.name = name;
    }

}
