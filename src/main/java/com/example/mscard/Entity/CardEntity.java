package com.example.mscard.Entity;

import com.example.mscard.Enums.CardStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "mscard")
public class CardEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "card_holder", nullable = false)
    private String cardHolder;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "pan", nullable = false)
    private String pan;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "balance")
    private Double balance;

    @Column(name = "cvv")
    private String cvv;

    @Enumerated(EnumType.STRING)
    @Column(name = "card_status", nullable = false)
    private CardStatus cardStatus;

    @CreationTimestamp
    @Column(name = "issue_time", nullable = false)
    private LocalDateTime issueTime;

    @Column(name = "expiry_date", nullable = false)
    private LocalDate expiryDate;


}
