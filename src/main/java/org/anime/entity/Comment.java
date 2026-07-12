package org.anime.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
@Data
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "story_id")
    private Story story;

    // Liên kết với bảng User của ông (ở đây ví dụ tên class là User)
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}