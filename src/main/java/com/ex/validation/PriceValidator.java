package com.ex.validation;

import com.ex.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriceValidator implements ConstraintValidator<PriceValid, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        if (dto.getChildPrice() > dto.getAdultPrice()) {

            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                            "Giá trẻ em phải <= giá người lớn")
                    .addPropertyNode("childPrice")
                    .addConstraintViolation();

            return false;
        }

        return true;
    }
}
