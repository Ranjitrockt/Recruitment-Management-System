package com.Recruitment_Management_System.Entity;




import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String resumeFileAddress;

    @Column(columnDefinition = "TEXT")
    private String skills;

    @Column(columnDefinition = "TEXT")
    private String education;

    @Column(columnDefinition = "TEXT")
    private String experience;

    private String name;
    private String email;
    private String phone;

    // Relationship with User (Applicant)
    @OneToOne
    @JoinColumn(name = "applicant_id")
    private User applicant;

}
