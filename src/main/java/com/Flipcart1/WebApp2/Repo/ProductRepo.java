package com.Flipcart1.WebApp2.Repo;

import com.Flipcart1.WebApp2.Entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<ProductEntity, Integer> {


}
