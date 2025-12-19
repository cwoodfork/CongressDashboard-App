package com.woodfork.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class MembersController{
    

    @GetMapping("/members")
    public List<MemberDTO> members(){
        return List.of(new MemberDTO(1,"Mary Poppins", "Democrat", "Texas", "Senate", 4));
    }
}