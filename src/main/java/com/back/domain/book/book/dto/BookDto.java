package com.back.domain.book.book.dto;

import com.back.domain.book.book.entity.Book;

import java.time.LocalDateTime;

public record BookDto (
    int id,
    LocalDateTime createDate,
    LocalDateTime modifyDate,
    String title,
    String content
){

    public BookDto(Book book) {
        this(
            book.getId(),
            book.getCreateDate(),
            book.getModifyDate(),
            book.getTitle(),
            book.getContent()
        );
    }





}
