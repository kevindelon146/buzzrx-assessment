package com.project.medicine.coupans.be.exceptions;

public class CouponValidityException extends RuntimeException {

    public CouponValidityException() {
        super();
    }

    public CouponValidityException(String message) {
        super(message);
    }

    public CouponValidityException(String message, Throwable cause) {
        super(message, cause);
    }
}
