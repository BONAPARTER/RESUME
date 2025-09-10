package org.asgardtime.rezume.model;

import jakarta.persistence.*;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "education", schema = "public")
public class Education {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "startyear")
    private int startYear;
    @Column(name = "endyear")
    private int endYear;
    @Column(name = "nameschool")
    private String nameSchool;
    @Column(name = "namespecialty")
    private String nameSpecialty;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_employee")
    private Employee employee;

}
