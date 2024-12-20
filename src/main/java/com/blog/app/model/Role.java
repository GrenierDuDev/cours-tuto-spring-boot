package com.blog.app.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roleId;
    private String roleName;


    @ManyToMany(mappedBy = "roles", fetch=FetchType.EAGER, cascade = { CascadeType.DETACH,  CascadeType.MERGE, CascadeType.REFRESH, CascadeType.PERSIST  })
    @JsonIgnore
    List<User> users = new ArrayList<>();

    public void addUser(User user){
        users.add(user);
    }

    public void removeUser(User user){
        users.remove(user);
    }
}
