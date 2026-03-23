package com.impact.lessons.DTO;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CreateUserRequest {
    private String firstName;
    private String lastName;
    private String birthdate;
}
