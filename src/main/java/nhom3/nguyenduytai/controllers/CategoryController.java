package nhom3.nguyenduytai.controllers;

import nhom3.nguyenduytai.entities.Category;
import nhom3.nguyenduytai.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // 1. Danh sách danh mục
    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/categories/index";
    }

    // 2. Hiện trang thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("category", new Category());
        return "admin/categories/add";
    }

    // 3. Xử lý lưu thêm mới
    @PostMapping("/add")
    public String addCategory(@ModelAttribute("category") Category category) {
        categoryService.saveCategory(category);
        return "redirect:/admin/categories?success";
    }

    // 4. Hiện trang sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        model.addAttribute("category", category);
        return "admin/categories/edit";
    }

    // 5. Xử lý lưu cập nhật
    @PostMapping("/edit/{id}")
    public String updateCategory(@PathVariable("id") Long id, @ModelAttribute("category") Category category) {
        category.setId(id); // Quan trọng: Đảm bảo set ID để Hibernate thực hiện Update thay vì Insert mới
        categoryService.saveCategory(category);
        return "redirect:/admin/categories?updated";
    }

    // 6. Xóa danh mục
    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable("id") Long id) {
        try {
            categoryService.deleteCategory(id);
        } catch (Exception e) {
            return "redirect:/admin/categories?error=cannot_delete";
        }
        return "redirect:/admin/categories?deleted";
    }
}