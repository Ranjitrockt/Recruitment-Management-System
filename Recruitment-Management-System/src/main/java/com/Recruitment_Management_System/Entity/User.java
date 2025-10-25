package com.Recruitment_Management_System.Entity;

import jakarta.persistence.*;
import lombok.*;



@Entity
    @Table(name = "users")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder

    public class User {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;

        @Column(unique = true, nullable = false)
        private String email;

        private String passwordHash;

        private String address;
    private String password;
    @Enumerated(EnumType.STRING)
    private UserType userType;


    private String profileHeadline;

        // Relationships
        @OneToOne(mappedBy = "applicant", cascade = CascadeType.ALL)
        private Profile profile;
    @OneToMany(mappedBy = "postedBy", cascade = CascadeType.ALL)
    private java.util.List<Job> jobs;


}
