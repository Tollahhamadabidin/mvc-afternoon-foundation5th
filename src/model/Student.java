package model;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString@NoArgsConstructor
@AllArgsConstructor

public class Student {
    private Long id;
    private String name;
    private LocalDate dateOfBirth;
}
