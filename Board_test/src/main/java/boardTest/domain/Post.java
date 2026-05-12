package boardTest.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Lob
    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private String writer;

    private LocalDateTime createAt;
    private LocalDateTime updateAt;

    public Post(String title, String content, String writer) {
        this.title = title;
        this.content = content;
        this.writer = writer;
        this.createAt = LocalDateTime.now();
        this.updateAt = LocalDateTime.now();
    }



    public void update(String title, String content){
        this.title = title;
        this.content = content;
        this.updateAt = LocalDateTime.now();
    }
}
