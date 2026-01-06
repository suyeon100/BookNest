package com.back.global.initData;

import com.back.domain.book.book.entity.Book;
import com.back.domain.book.book.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@RequiredArgsConstructor
public class BaseInitData {

    @Autowired
    @Lazy
    private BaseInitData self;
    private final BookService bookService;
    @Bean
    ApplicationRunner baseInitDataApplicationRunner() {
        return args -> {
            self.work1();
        };
    }
    @Transactional
    public void work1() {
        if (bookService.count() > 0) return;
      bookService.write("책 제목 1", "책 내용 1");
       bookService.write("책 제목 2", "책 내용 2");
       bookService.write("책 제목 3", "책 내용 3");
    }







}
