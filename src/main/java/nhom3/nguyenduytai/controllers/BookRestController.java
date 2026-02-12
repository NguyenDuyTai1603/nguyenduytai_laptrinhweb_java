package nhom3.nguyenduytai.controllers;

import nhom3.nguyenduytai.entities.Book;
import nhom3.nguyenduytai.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Quan trọng: Trả về JSON, không phải HTML
@RequestMapping("/api/v1/books")
public class BookRestController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> getAllBooksApi() {
        return bookService.getAllBooks(); // Trả về danh sách sách dưới dạng JSON
    }
}