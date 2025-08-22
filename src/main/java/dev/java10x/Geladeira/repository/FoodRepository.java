package dev.java10x.Geladeira.repository;
import dev.java10x.Geladeira.model.Food;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodRepository extends JpaRepository<Food, Long> {
}
