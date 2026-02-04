package nhom3.nguyenduytai.repositories;

import nhom3.nguyenduytai.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // JpaRepository đã hỗ trợ sẵn save, findAll, deleteById, findById
}