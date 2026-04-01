package com.myFullstack;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.myFullstack.ecommerce_api.dto.request.RegisterRequest;
import com.myFullstack.ecommerce_api.dto.response.AuthResponse;
import com.myFullstack.ecommerce_api.entity.User;
import com.myFullstack.ecommerce_api.enums.Role;
import com.myFullstack.ecommerce_api.repository.UserRepository;
import com.myFullstack.ecommerce_api.security.JwtHelper;
import com.myFullstack.ecommerce_api.service.impl.AuthServiceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

@Mock 
private UserRepository userRepository;

@Mock 
private PasswordEncoder passwordEncoder;

@Mock
 private JwtHelper jwtHelper;
@Mock
 private AuthenticationManager authenticationManager;

@InjectMocks 
private AuthServiceImpl authService;

@Test
void register_ShouldReturnToken_WhenValidRequest() {
    RegisterRequest request = new RegisterRequest("John", "john@test.com", "password123");

    when(userRepository.existsByEmail(request.getEmail()))
    .thenReturn(false);

    when(passwordEncoder.encode(anyString()))
    .thenReturn("encodedPassword");

    when(userRepository.save(any(User.class)))
    .thenAnswer(inv -> {
        User u = inv.getArgument(0);
        u.setId(1L);
        return u;
    });

    when(jwtHelper.generateToken(any()))
    .thenReturn("mock-jwt-token");

    AuthResponse response = authService.register(request);

    assertNotNull(response);
    assertEquals("mock-jwt-token", response.getToken());
    assertEquals("john@test.com", response.getEmail());
    assertEquals(Role.USER.name(), response.getRole());

    verify(userRepository).save(any(User.class));
}

@Test
void register_ShouldThrow_WhenEmailAlreadyExists() {
    RegisterRequest request = new RegisterRequest("John", "john@test.com", "password123");

    when(userRepository.existsByEmail(request.getEmail()))
    .thenReturn(true);

    assertThrows(RuntimeException.class, () -> authService.register(request));

    verify(userRepository, never()).save(any());
}
}  