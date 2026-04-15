package com.ex.validation;

import com.ex.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DateValidator implements ConstraintValidator<DateValid, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        if (dto.getStartDate() == null || dto.getEndDate() == null) {
            return true;
        }

        if (dto.getEndDate().isBefore(dto.getStartDate())) {

            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                            "Ngày kết thúc phải sau ngày khởi hành")
                    .addPropertyNode("endDate")
                    .addConstraintViolation();

            return false;
        }

        return true;
    }
}
