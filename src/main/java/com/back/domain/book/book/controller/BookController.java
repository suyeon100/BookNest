package com.back.domain.book.book.controller;

import com.back.domain.book.book.dto.BookDto;
import com.back.domain.book.book.entity.Book;
import com.back.domain.book.book.service.BookService;
import com.back.global.rsData.RsData;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/api/book")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;



    //조회 - 다건조회
    @GetMapping
    @Transactional(readOnly = true)
    public List<BookDto> getItems() {
        List<Book> items = bookService.findAll();

        return items
                .stream()
                .map(BookDto::new) // BookDto로 변환
                .toList();
    }
    //조회 - 단건조회
    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public Book getItem(@PathVariable int id) {
        Book book = bookService.findById(id).get();

        return book;
    }

    //삭제
    @DeleteMapping("/{id}")
    @Transactional
    public void delete(@PathVariable int id) {
        Book book = bookService.findById(id).get();

        bookService.delete(book);

    }



    //추가
    record BookAddReqBody(
            @NotBlank
            @Size(min = 2, max = 100)
            String title,
            @NotBlank
            @Size(min = 2, max = 5000)
            String content
    ) {
    }
    @PostMapping
    @Transactional
    public RsData<BookDto> add(@Valid @RequestBody BookAddReqBody reqBody) {
        Book book = bookService.write(reqBody.title, reqBody.content);
        BookDto bookDto = new BookDto(book);
        
        return new RsData<>(
                "200-1",
                "%d번 도서가 추가되었습니다.".formatted(book.getId()),
                bookDto
        );
    }






    //수정
    record BookModifyReqBody(
            @NotBlank
            @Size(min = 2, max = 100)
            String title,
            @NotBlank
            @Size(min = 2, max = 5000)
            String content
    ) {
    }

    @PutMapping("/modify/{id}")
    @Transactional
    public RsData<Void> modify(
            @PathVariable int id,
            @Valid @RequestBody BookModifyReqBody reqBody
    ) {
        Book book = bookService.findById(id).get();

        bookService.modify(book, reqBody.title, reqBody.content);

        return new RsData<>(
                "200-2",
                "%d번 도서가 수정되었습니다.".formatted(book.getId())
        );

    }

}
