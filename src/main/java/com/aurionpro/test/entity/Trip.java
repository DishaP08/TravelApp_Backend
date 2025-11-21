package com.aurionpro.test.entity;


import java.time.LocalDate;



import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "trips")
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

  //  private String destination;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_id") // <-- ADD THIS
    private Destination destination;
    private LocalDate startDate;
    private LocalDate endDate;
    @Lob
    private String caption;
    private int rating;
    private String imageUrl;
    @Lob
    private String highlights;

    @Enumerated(EnumType.STRING)
    private TripStatus status;

    private boolean featured = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}