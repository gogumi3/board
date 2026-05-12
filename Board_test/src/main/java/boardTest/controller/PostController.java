package boardTest.controller;

import boardTest.domain.Post;
import boardTest.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    // 게시글 목록

    @GetMapping("/posts")

    public String list(Model model) {

        model.addAttribute("posts", postService.findAll());

        return "posts/list";

    }

    // 글쓰기 페이지

    @GetMapping("/posts/write")

    public String writeForm() {

        return "posts/write";

    }

    // 글 저장

    @PostMapping("/posts")

    public String save(@RequestParam String title,

                       @RequestParam String content,

                       @RequestParam String writer) {

        postService.save(title, content, writer);

        return "redirect:/posts";

    }

    // 게시글 상세

    @GetMapping("/posts/{id}")

    public String detail(@PathVariable Long id, Model model) {

        Post post = postService.findOne(id);

        model.addAttribute("post", post);

        return "posts/detail";

    }

    // 수정 페이지

    @GetMapping("/posts/{id}/edit")

    public String editForm(@PathVariable Long id,

                           Model model) {

        model.addAttribute("post", postService.findOne(id));

        return "posts/edit";

    }

    // 수정 처리

    @PostMapping("/posts/{id}/edit")

    public String edit(@PathVariable Long id,

                       @RequestParam String title,

                       @RequestParam String content) {

        postService.update(id, title, content);

        return "redirect:/posts/" + id;

    }

    // 삭제

    @PostMapping("/posts/{id}/delete")

    public String delete(@PathVariable Long id) {

        postService.delete(id);

        return "redirect:/posts";

    }

}

