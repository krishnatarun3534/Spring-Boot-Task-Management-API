package com.example.studentSB.data;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String name;

    private String email;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Task> taskList;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Comment> commentList;

}
