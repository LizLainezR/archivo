package api.resource.dto.error;

public enum ApiErrorCode {
    VALIDATION_ERROR("VALIDATION_ERROR", 400),
    BUSINESS_RULE_VIOLATION("BUSINESS_RULE_VIOLATION", 422),
    DUPLICATE_RESOURCE("DUPLICATE_RESOURCE", 409),
    RESOURCE_NOT_FOUND("RESOURCE_NOT_FOUND", 404),
    UNAUTHORIZED("UNAUTHORIZED", 401),
    FORBIDDEN("FORBIDDEN", 403),
    INTERNAL_SERVER_ERROR("INTERNAL_SERVER_ERROR", 500);
    private final String code;
    private final int httpStatus;

    ApiErrorCode(String code, int httpStatus) {
        this.code = code;
        this.httpStatus = httpStatus;
    }

    public String getCode() { return code; }
    public int getHttpStatus() { return httpStatus; }

}
