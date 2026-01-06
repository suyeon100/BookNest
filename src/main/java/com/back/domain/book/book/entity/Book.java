package com.back.domain.book.book.entity;

import com.back.global.jpa.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity
@Getter
@NoArgsConstructor
public class Book extends BaseEntity {
    private String title;
    private String content;


    public Book(String title, String content) {
        this.title = title;
        this.content = content;
    }
    public  void modify(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
