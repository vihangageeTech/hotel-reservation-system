package com.hotel.booking.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RegisterRequest {

    @NotBlank(message = "First Name is Required")
    @Size(min = 2, max = 50, message = "First Name must be between 2-50 characters")
    private String firstName;

    @NotBlank(message = "Last Name is Required")
    @Size(min = 2, max = 50, message = "Last Name must be between 2-50 characters")
    private String lastName;

    @Email(message = "Email must be a valid email format")
    private String email;

    @NotBlank(message = "Phone Number is Required")
//    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Phone number must be between 10-15 digits")
    private String phone;

    @NotBlank(message = "Password is Required")
    @Size(min = 8, max = 100, message = "Password must be at least 8-100 characters long")
    private String password;
}
