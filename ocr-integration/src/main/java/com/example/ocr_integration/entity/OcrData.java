package com.example.ocr_integration.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ocr_data")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OcrData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String age;
    private String dob;
}
