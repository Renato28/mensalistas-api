package io.github.renato28.mensalistas_pelada.repository;

import io.github.renato28.mensalistas_pelada.model.Mensalista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MensalistaRepository extends JpaRepository<Mensalista, Long> {
}
