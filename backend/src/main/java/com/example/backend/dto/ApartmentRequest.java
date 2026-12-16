package com.example.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ApartmentRequest {

    @NotBlank(message = "Tên căn hộ không được để trống")
    private String name;

    @NotNull(message = "Diện tích không được để trống")
    @Positive(message = "Diện tích phải lớn hơn 0")
    private Double area;

    @NotBlank(message = "Trạng thái không được để trống")
    private String status;

    @NotNull(message = "Vui lòng chọn tầng")
    @Positive(message = "ID tầng không hợp lệ")
    private Long floorId;

    public String getName() { return name; }
    public Double getArea() { return area; }
    public String getStatus() { return status; }
    public Long getFloorId() { return floorId; }
}