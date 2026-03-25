package ru.itk.oauthspring.exception;


import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.http.HttpStatus;

@EqualsAndHashCode(callSuper = true)
@Data
public class UserException extends Exception {

    private final String code;
    private final String description;
    private final HttpStatus httpStatus;

    public UserException(UserErrorCodeEnum errorCodeEnum) {

        super(errorCodeEnum.getDescription());

        this.code = errorCodeEnum.getCode();
        this.description = errorCodeEnum.getDescription();
        this.httpStatus = errorCodeEnum.getHttpStatus();

    }

}
