package com.product.member;

public record Password(String value) {

    public Password {
        PasswordPolicy.requireValid(value);
    }
}
