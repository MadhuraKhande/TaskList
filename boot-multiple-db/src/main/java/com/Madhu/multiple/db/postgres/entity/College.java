package com.Madhu.multiple.db.postgres.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="multiple_college")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class College {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String collegeName;
    private String collageAddress;
    private String collagePhone;
    private String collageEmail;
}
