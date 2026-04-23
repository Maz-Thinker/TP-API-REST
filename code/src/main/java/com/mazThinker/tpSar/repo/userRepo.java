package com.mazThinker.tpSar.repo;

import com.mazThinker.tpSar.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface userRepo extends JpaRepository<Utilisateur,Long> {
}
