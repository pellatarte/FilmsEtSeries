package com.basespringboot.entity;

/*
Import the jakarta.persistence package 
=> useful for : 
*/
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter; 

@Entity 
@NoArgsConstructor
/*
Using pre-made getter and setter functions:
- @Getter
- @Setter 
=> Annotations
*/
@Getter 
@Setter 
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String role = "USER";

}
