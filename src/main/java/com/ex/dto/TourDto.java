package com.ex.dto;

import com.ex.validation.DateValid;
import com.ex.validation.PriceValid;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@PriceValid
@DateValid
public class TourDto {

    @NotBlank(message = "Không được để trống")
    @Pattern(regexp = "^(VN|INT)_\\d{5}$",
            message = "Mã phải dạng VN_12345 hoặc INT_12345")
    private String tourCode;

    @Positive(message = "Giá người lớn phải > 0")
    private double adultPrice;

    @Positive(message = "Giá trẻ em phải > 0")
    private double childPrice;

    @FutureOrPresent(message = "Ngày phải từ hôm nay trở đi")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public double getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(double adultPrice) {
        this.adultPrice = adultPrice;
    }

    public double getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(double childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    // getters setters
}
