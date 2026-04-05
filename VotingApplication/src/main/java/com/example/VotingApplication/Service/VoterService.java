package com.example.VotingApplication.Service;

import com.example.VotingApplication.Entity.Voter;
import com.example.VotingApplication.Repository.VoterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class VoterService {
    @Autowired
    private VoterRepository voterRepository;

    public Voter authenticate(String email,String password){
        Voter voter=voterRepository.findByEmail(email);
        if(voter!=null&&voter.getPassword().equals(password)){
            return voter;
        }
        return null;
    }
    public String register(Voter voter) {
        if(voterRepository.findByEmail(voter.getEmail())!=null){
            return"Email Already register";
        }
        voter.setHasVoted(false);
        voterRepository.save(voter);
        return "User Register Successfully";
    }
    public String Voted(int voterid, String candidate){
        Voter voter=voterRepository.findById(voterid).orElse(null);
        if(voter==null)return"Voter not found";
        if(voter.isHasVoted())return "Already Voted";
        voter.setVoteFor(candidate);
        voter.setHasVoted(true);
        voterRepository.save(voter);
        return "Vote successfully"+candidate;
    }
    public String saveVote(String email, String voteFor) {
        Voter voter = voterRepository.findByEmail(email);
        if (voter != null) {
            voter.setVoteFor(voteFor);
            voterRepository.save(voter);
            return "Success";
        }
        return "User Not Found";
    }
    public Map<String, Long> Results() {
        List<Voter> voters =voterRepository.findAll();
        return voters.stream()
                .filter(v -> v.getVoteFor() != null)
                .collect(Collectors.groupingBy(Voter::getVoteFor, Collectors.counting()));
    }
}



