package com.example.electronicBook.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Poem
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(nullable = false)
    String name;

    @Column(nullable = false)
    String content;

    @Column(nullable = false)
    LocalDateTime publishTime;

    @ManyToOne
    @JoinColumn(name = "peot_id", nullable = false)
    Poet poet;
}
