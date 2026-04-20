package org.example.hn_ks24_cntt4_nguyendoanhtuan.controller;

import jakarta.validation.Valid;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.dto.BookDTO;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.model.Book;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/books")
public class BookController {
private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    @GetMapping
    public String list(Model model){
        List<Book> lists=bookService.returnAll();
        model.addAttribute("books",lists);
        return "books/list";
    }
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("bookDTO", new BookDTO());
        return "books/form";
    }

        @PostMapping
        public String saveBook(@Valid @ModelAttribute("bookDTO") BookDTO bookDTO, BindingResult bindingResult,
                             Model model) {

        if(bindingResult.hasErrors()){
            model.addAttribute("title","Them moi ");
        }
       bookService.saveBook(bookDTO);
        return "redirect:/books";
    }
    @PostMapping("/delete/{id}")
    public String deleteById(@PathVariable("id") Long id) {
        bookService.deleteById(id);
        return "redirect:/books";
    }

}
