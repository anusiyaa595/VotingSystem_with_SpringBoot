package com.example.VotingApplication.Repository;

import com.example.VotingApplication.Entity.Voter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VoterRepository extends JpaRepository<Voter,Integer> {

    Voter findByEmail(String email);

//    Voter findByUsername(String username);
}
