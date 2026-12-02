package org.iesch.ad.ExamenJpaApplication.repository;

import org.iesch.ad.ExamenJpaApplication.modelo.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {
}
