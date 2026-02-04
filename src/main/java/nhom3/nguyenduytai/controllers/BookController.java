package nhom3.nguyenduytai.controllers;

import nhom3.nguyenduytai.entities.Book;
import nhom3.nguyenduytai.services.BookService;
import nhom3.nguyenduytai.services.CategoryService; 
import org.springframework.beans.factory.annotation.Autowired;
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

    // 1. Hiển thị danh sách sách
    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "admin/books/index";
    }

    // 2. Trang thêm sách mới (GET)
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/books/add";
    }

    // 3. Xử lý lưu sách mới (POST) - Khớp với th:action="@{/admin/books/add}"
    @PostMapping("/add")
    public String saveBook(@ModelAttribute("book") Book book) {
        bookService.saveBook(book);
        return "redirect:/admin/books?success";
    }

    // 4. Trang sửa sách (GET)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Book book = bookService.getBookById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sách với ID: " + id));
        model.addAttribute("book", book);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/books/edit";
    }

    // 5. Xử lý cập nhật sách (POST) - Khớp với th:action="@{/admin/books/edit/{id}}"
    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable("id") Long id, @ModelAttribute("book") Book book) {
        book.setId(id); // Đảm bảo ID được giữ nguyên để thực hiện Update
        bookService.saveBook(book);
        return "redirect:/admin/books?updated";
    }

    // 6. Xóa sách
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id") Long id) {
        bookService.deleteBook(id);
        return "redirect:/admin/books?deleted";
    }
}