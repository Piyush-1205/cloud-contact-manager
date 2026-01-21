package com.scm.validators;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class FileValidator implements ConstraintValidator<ValidFile, MultipartFile> {

    private static final int MAX__FILE_SIZE = 2 * 1024 * 1024; // 2MB
    @Override
    public boolean isValid(MultipartFile file, ConstraintValidatorContext context) {
        
        if (file == null || file.isEmpty()) {

            // context.disableDefaultConstraintViolation();
            // context.buildConstraintViolationWithTemplate("Please select a file")addConstraintViolation();
            return true;
        }
        
        if(file.getSize() > MAX__FILE_SIZE) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("File size should be less than 2MB").addConstraintViolation();
            return false;
        }
        return true;

    }

}
