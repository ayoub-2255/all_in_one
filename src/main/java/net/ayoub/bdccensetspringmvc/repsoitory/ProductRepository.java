package net.ayoub.bdccensetspringmvc.repsoitory;

import net.ayoub.bdccensetspringmvc.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
