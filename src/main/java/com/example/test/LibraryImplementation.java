package com.example.test;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component   // 이 클래스를 스프링 Bean으로 등록
public class LibraryImplementation implements LibraryService {

    private final List<String> books = new ArrayList<>();

    public LibraryImplementation() {
        // 샘플 데이터
        books.add("멋사 백엔드");
        books.add("스프링 부트");
    }

    @Override
    public void addBook(String title) {
        books.add(title);
    }

    @Override
    public List<String> getBooks() {
        return Collections.unmodifiableList(books);
    }
}
