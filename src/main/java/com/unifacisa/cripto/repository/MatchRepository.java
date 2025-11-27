package com.unifacisa.cripto.repository;

import com.unifacisa.cripto.entity.Match;
import com.unifacisa.cripto.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatchRepository extends JpaRepository<Match, Integer> {

    List<Match> findByUser(User user);
}
