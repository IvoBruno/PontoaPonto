package org.application.pontoaponto.repositories;

import org.application.pontoaponto.entities.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

    @Query(value = "SELECT fn_get_nome_funcionario(:id)", nativeQuery = true)
    String findNomeByIdNative(@Param("id") Long id);
}
