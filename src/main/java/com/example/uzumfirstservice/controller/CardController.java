package com.example.uzumfirstservice.controller;

import com.example.uzumfirstservice.model.CardResponseDTO;
import com.example.uzumfirstservice.model.Check;
import com.example.uzumfirstservice.projections.CardProjection;
import com.example.uzumfirstservice.security.MyUserDetails;
import com.example.uzumfirstservice.service.CardService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/card")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;


    @PostMapping("/add-card")
    public String creatCard(@AuthenticationPrincipal MyUserDetails myUserDetails,
                            @RequestBody CardResponseDTO response) {

        return cardService.addCard(myUserDetails.getUsername(), response);
    }

    @PostMapping("/fill-balanse")
    public Check fillBalance(@RequestParam Long cardId,
                             @RequestParam Double amount){
        return cardService.fillBalance(cardId, amount);
    }

    @GetMapping("/getCards")
    public CardProjection getCards(
            @AuthenticationPrincipal MyUserDetails userDetails){
        return cardService.getCards(userDetails);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ORGANIZATION')")
    @PostMapping("/set-role")
    public void setRole(@AuthenticationPrincipal MyUserDetails userDetails,
                             @RequestParam Long cardId){
        cardService.setCardRole(userDetails, cardId);
    }

}
