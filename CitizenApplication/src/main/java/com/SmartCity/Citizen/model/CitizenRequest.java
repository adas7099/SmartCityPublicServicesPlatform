package com.SmartCity.Citizen.model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CitizenRequest {
    @NotBlank
    private String firstName;

    private String midName;
    @NotBlank
    private String lastName;
    @NotNull
    @Size(min=10,max=10)
    private String mobile;
    @NotNull
    @Size(min = 12,max=12)
    private String aadharNo;

    @NotBlank
    @Email
    private String emailId;

    @NotNull
    @Min(0)
    private Integer age;

    private AddressRequest addressRequest;
}
