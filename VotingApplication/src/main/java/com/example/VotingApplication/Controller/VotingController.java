package com.example.VotingApplication.Controller;
import com.example.VotingApplication.Entity.Voter;
import com.example.VotingApplication.Repository.VoterRepository;
import com.example.VotingApplication.Service.VoterService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class VotingController {
    @Autowired
    private VoterService voterService;
    @Autowired
    private VoterRepository voterRepository;
    @PostMapping("/register")
    public ResponseEntity<String>register(@RequestBody Voter voter){
        String mess=voterService.register(voter);
       if(mess.contains("Sucess")){
           return ResponseEntity.ok(mess);
       }
       return ResponseEntity.badRequest().body(mess);
    }
    @PostMapping("/login")
    public ResponseEntity<String>Login(@RequestParam String email, @RequestParam String password, HttpSession session) {
        Voter voter = voterService. authenticate(email,password);
        if (voter != null){
            session.setAttribute("user", voter);
            return ResponseEntity.ok("Sucess");
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalied");
    }

     @PostMapping("/vote")
             public ResponseEntity <String>vote(@RequestParam String candidate,HttpSession session){
          Voter sessionUser=(Voter)session.getAttribute("user");
          if(sessionUser==null)
         return ResponseEntity.ok("please Login");


          String result  =voterService.Voted(sessionUser.getId(),candidate);
          if(result.contains("Sucessfully")){
              return ResponseEntity.ok(result);
          }
          return ResponseEntity.badRequest().body(result);
    }

    @GetMapping("/results")
    public Map<String,Long> getResults(){
        return voterService.Results();
    }
}
