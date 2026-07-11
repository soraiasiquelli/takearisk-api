package com.soraia.takearisk.repository;

import com.soraia.takearisk.models.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository <Cliente, Long > {
}
