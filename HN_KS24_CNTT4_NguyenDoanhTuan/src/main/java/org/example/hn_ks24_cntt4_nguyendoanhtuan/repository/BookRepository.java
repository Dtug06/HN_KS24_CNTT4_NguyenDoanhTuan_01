package org.example.hn_ks24_cntt4_nguyendoanhtuan.repository;

import org.example.hn_ks24_cntt4_nguyendoanhtuan.dto.BookDTO;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {
   private final List<Book> books= new ArrayList<>();

    public List<Book> returnAll(){
        return new ArrayList<>(books);
    }
   public Optional<Book> findById(Long id ){
        return books.stream().filter(b->b.getId().equals(id)).findFirst();
   }
   //save and update
   public void saveBook(Book book){

       Optional<Book> tempGaddet =findById(book.getId());

       if(tempGaddet.isPresent()){
           int index = books.indexOf(tempGaddet.get());
           books.set(index,book);
       }else {
           books.add(book);
       }
//       Book book =new Book();
//
//       book.setId(bookDTO.getId());
//       book.setTitle(bookDTO.getTitle());
//       book.setAuthor(bookDTO.getAuthor());
//       book.setQuantity(bookDTO.getQuantity());
//       book.setCoverImage(bookDTO.getCoverImage());
//
//       books.add(book);
   }
   public void deleteById(Long id){
        books.removeIf(book -> book.getId().equals(id));
   }

}
