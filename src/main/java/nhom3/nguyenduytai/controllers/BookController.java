package nhom3.nguyenduytai.controllers;

import nhom3.nguyenduytai.entities.Book;
import nhom3.nguyenduytai.services.BookService;
import nhom3.nguyenduytai.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private SimpMessagingTemplate messagingTemplate; // Thêm đối tượng này để gửi tin nhắn Socket

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "admin/books/index";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/books/add";
    }

    @PostMapping("/add")
    public String saveBook(@ModelAttribute("book") Book book) {
        bookService.saveBook(book);
        // Gửi thông báo: Thêm sách mới thành công
        messagingTemplate.convertAndSend("/topic/books", book);
        return "redirect:/admin/books?success";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Book book = bookService.getBookById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sách với ID: " + id));
        model.addAttribute("book", book);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/books/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable("id") Long id, @ModelAttribute("book") Book book) {
        book.setId(id);
        bookService.saveBook(book);
        // Gửi thông báo: Cập nhật sách thành công
        messagingTemplate.convertAndSend("/topic/books", book);
        return "redirect:/admin/books?updated";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id") Long id) {
        bookService.deleteBook(id);
        // Gửi thông báo: Xóa sách (truyền ID để Frontend xóa thẻ tương ứng)
        messagingTemplate.convertAndSend("/topic/books-delete", id);
        return "redirect:/admin/books?deleted";
    }
}