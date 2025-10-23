package com.dhruvi.Trading.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Holding {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String stockSymbol;
    private int quantity;
    private double avgBuyPrice;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
