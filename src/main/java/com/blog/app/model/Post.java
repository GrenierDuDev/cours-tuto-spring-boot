package com.blog.app.model;


import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@ToString
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postId;
    private String postTitle;
    @Column(length = 1000)
    private String postContent;

    @ManyToOne
    private User user;
}
