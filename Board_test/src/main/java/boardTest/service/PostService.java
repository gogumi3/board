package boardTest.service;

import boardTest.domain.Post;
import boardTest.repository.PostRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class PostService {

    private final PostRepository postRepository;

    public Long save(String title, String content, String writer) {
        Post post = new Post(title, content , writer);
        postRepository.save(post);
        return post.getId();
    }

    @Transactional(readOnly = true)
    public List<Post> findAll() {
        return postRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Post findOne(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("게시글이 없습니다"));
    }

    public void update(Long id, String title, String content) {
        Post post = findOne(id);
        post.update(title, content);
    }

    public void delete(Long id) {
        postRepository.deleteById(id);
    }
}
