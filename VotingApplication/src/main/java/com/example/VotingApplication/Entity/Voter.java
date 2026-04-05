package com.example.VotingApplication.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table (name = "voter")
public class Voter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Name is Required")
    private String name;
    @Email(message = "Email is Required")
    @Column(unique = true)
    private String email;
    private String phone;
    @NotBlank(message = "Password is Required")
    private String password;
    private boolean hasVoted = false;
    private String voteFor;
}


