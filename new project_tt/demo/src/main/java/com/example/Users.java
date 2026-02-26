package com.example.demo;

import jakarta.persistence.*;
@Entity
public class users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String uname;
    private String email;
    private String psw;
        @Column
        private String username;
    }