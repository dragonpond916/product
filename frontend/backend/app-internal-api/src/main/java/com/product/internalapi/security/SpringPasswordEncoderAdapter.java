package com.product.internalapi.security;

import com.product.member.Password;
import com.product.member.PasswordHash;
import com.product.port.PasswordEncoderPort;
import java.util.Objects;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class SpringPasswordEncoderAdapter implements PasswordEncoderPort {

    private final PasswordEncoder passwordEncoder;

    public SpringPasswordEncoderAdapter(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = Objects.requireNonNull(passwordEncoder, "passwordEncoder must not be null");
    }

    @Override
    public PasswordHash encode(Password password) {
        return new PasswordHash(passwordEncoder.encode(password.value()));
    }

    @Override
    public boolean matches(Password password, PasswordHash passwordHash) {
        return passwordEncoder.matches(password.value(), passwordHash.value());
    }
}
