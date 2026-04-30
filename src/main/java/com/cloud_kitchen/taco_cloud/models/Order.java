package com.cloud_kitchen.taco_cloud.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "orders")
public class Order implements Serializable {
    /**
     *  Needs to implement Serializable since Order objects
     *  are stored in HTTP sessions and passed around
     *  with network calls
     */

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @JoinColumn(name = "user_id")
    @ManyToOne
    private User user;

    @ManyToMany
    @JoinTable(
            name = "orders_tacos",
            joinColumns = @JoinColumn(name = "order_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "taco_id", referencedColumnName = "id")
    )
    private List<Taco> tacos = new ArrayList<>();
}
