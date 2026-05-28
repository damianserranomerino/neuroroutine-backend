package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.Mision;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MisionRepository extends JpaRepository<Mision, Long> {
    List<Mision> findByActivoTrue();
}
