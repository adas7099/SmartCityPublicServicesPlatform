package com.SmartCity.Complaint.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ComplaintRequest {
    @Min(1)
    @NotNull
    //complainantId is who make the complain(must be citizen)
    private Integer complainantId;
    @Min(1)
    @NotNull
    private Integer deptId;
    @NotBlank
    private String title;
    @NotBlank
    private String description;
    @NotBlank
    private String status;
}
