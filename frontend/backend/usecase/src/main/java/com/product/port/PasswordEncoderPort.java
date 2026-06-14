package com.product.port;

import com.product.member.Password;
import com.product.member.PasswordHash;

public interface PasswordEncoderPort {

    PasswordHash encode(Password password);

    boolean matches(Password password, PasswordHash passwordHash);
}
