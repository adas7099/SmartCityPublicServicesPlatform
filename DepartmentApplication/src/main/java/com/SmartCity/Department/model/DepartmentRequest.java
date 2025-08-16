package com.SmartCity.Department.model;

import com.SmartCity.Department.model.enums.DepartmentType;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static com.SmartCity.Department.utils.Constants.DEPTSIZE;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DepartmentRequest {
    @NotBlank
    @Schema(name = "deptName",defaultValue = "West Bengal Electricity Board",required = true)
    private String deptName;
    @NotBlank
    private String deptType;
    @Min(1)
    @NotNull
    private int headCitizenId;
    @Email
    @NotBlank
    @Schema(name = "contactEmail",defaultValue = "westbengalelecricityboard@gmail.com",required = true)
    private String contactEmail;
}
