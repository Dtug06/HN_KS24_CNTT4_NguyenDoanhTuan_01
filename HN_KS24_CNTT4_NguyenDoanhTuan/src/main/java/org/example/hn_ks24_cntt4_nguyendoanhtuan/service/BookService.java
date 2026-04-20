package org.example.hn_ks24_cntt4_nguyendoanhtuan.service;

import org.example.hn_ks24_cntt4_nguyendoanhtuan.dto.BookDTO;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<Book> returnAll();
    Optional<Book> getByID(Long id );
    void saveBook(BookDTO bookDTO);
    void deleteById(Long id);
}
