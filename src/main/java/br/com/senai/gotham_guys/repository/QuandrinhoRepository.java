package com.gothamguys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gothamguys.model.Quadrinho;

public interface QuadrinhoRepository extends JpaRepository<Quadrinho, Long> {
}