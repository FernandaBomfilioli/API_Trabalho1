package org.serratec.atividade.repository;

import org.serratec.atividade.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaylistRepository extends JpaRepository<Playlist, Long>{

}
