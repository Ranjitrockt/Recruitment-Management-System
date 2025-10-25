package com.Recruitment_Management_System.Entity;



import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String companyName;

    private LocalDateTime postedOn;

    private int totalApplications;

    // Relationship with User (Admin who posted the job)
    @ManyToOne
    @JoinColumn(name = "posted_by")
    private User postedBy;
}

