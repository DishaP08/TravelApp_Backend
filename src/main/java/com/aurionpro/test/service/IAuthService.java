package com.aurionpro.test.service;

import com.aurionpro.test.dto.LoginDto;
import com.aurionpro.test.dto.RegisterDto;

public interface IAuthService {
	
    String login(LoginDto loginDto);

  
    String register(RegisterDto registerDto);
}
