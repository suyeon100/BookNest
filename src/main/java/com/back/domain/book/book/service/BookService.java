package com.back.domain.book.book.service;

import com.back.domain.book.book.entity.Book;
import com.back.domain.book.book.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public long count() {return bookRepository.count();}

    //MARK: - 글쓰기
    public Book write(String title,String content) {
        Book book = new Book(title,content);
        return bookRepository.save(book);
    }

    //MARK: - 모두 찾기
    public List<Book> findAll() { return bookRepository.findAll();}
    //MARK: - 수정
    public void modify(Book book, String title, String content) {
        book.modify(title, content);
    }

    //MARK: - 아이디 찾기
    public Optional<Book> findById(int id) {return bookRepository.findById(id);}
    //MARK: - 삭제하기
    public void delete(Book book) {bookRepository.delete(book);
    }


}