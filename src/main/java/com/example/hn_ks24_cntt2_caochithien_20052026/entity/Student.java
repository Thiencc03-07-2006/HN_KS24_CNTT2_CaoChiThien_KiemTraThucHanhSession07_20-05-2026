package com.example.hn_ks24_cntt2_caochithien_20052026.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @NotBlank(message = "Không được để trống")
    String fullName;

    @NotBlank(message = "Không được để trống")
    String email;
    @Min(value = 1, message = "Phải lớn hơn 0")
    Double gpa;
}
