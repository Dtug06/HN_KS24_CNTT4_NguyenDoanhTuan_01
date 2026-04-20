package org.example.hn_ks24_cntt4_nguyendoanhtuan.impl;

import org.example.hn_ks24_cntt4_nguyendoanhtuan.dto.BookDTO;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.model.Book;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.repository.BookRepository;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.service.BookService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    public BookServiceImpl(BookRepository bookRepository){
        this.bookRepository=bookRepository;
    }
    @Override
    public List<Book> returnAll() {
        return bookRepository.returnAll();
    }
    @Override
    public Optional<Book> getByID(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public void saveBook(BookDTO bookDTO) {
//    Optional<Book> bookTemp=getByID(bookDTO.getId());
//
//       if(bookTemp.isPresent()){
//           int index = returnAll().indexOf(bookTemp.get());
//           bookRepository.saveBook();
//
//
       Book book =new Book();

       book.setId(bookDTO.getId());
       book.setTitle(bookDTO.getTitle());
       book.setAuthor(bookDTO.getAuthor());
       book.setQuantity(bookDTO.getQuantity());
       book.setCoverImage(bookDTO.getCoverImage());

       bookRepository.saveBook(book);
    }

    @Override
    public void deleteById(Long id) {
    bookRepository.deleteById(id);
    }
}
