package com.product.service;

import com.product.command.SignUpCommand;
import com.product.result.MemberResult;

public interface SignUpUseCase {

    MemberResult signUp(SignUpCommand request);
}
