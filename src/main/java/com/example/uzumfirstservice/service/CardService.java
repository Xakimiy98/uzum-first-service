package com.example.uzumfirstservice.service;

import com.example.uzumfirstservice.entity.Card;
import com.example.uzumfirstservice.entity.User;
import com.example.uzumfirstservice.enums.CardRole;
import com.example.uzumfirstservice.exceptions.InsufficientBalanceException;
import com.example.uzumfirstservice.model.CardResponseDTO;
import com.example.uzumfirstservice.model.Check;
import com.example.uzumfirstservice.projections.CardProjection;
import com.example.uzumfirstservice.repo.CardRepository;
import com.example.uzumfirstservice.repo.UserRepository;
import com.example.uzumfirstservice.security.MyUserDetails;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CardService {
    private final CardRepository cardRepository;
    private final UserRepository userRepository;
    private final JwtService jwtService;


    public String addCard(String email,
                          CardResponseDTO response) {

        User user = userRepository.findUserByEmail(email);
        if (cardRepository.findCardByCardNumber(response.getCardNumber()) != null) {
            return "Card oldin qo'shilgan.";
        }
        Card card = new Card(user, response);
        cardRepository.save(card);

        return "Card successfully created.";

    }

    @Transactional
    public Check fillBalance(Long cardId, Double amount) {
        if (amount == null) {
            return new Check();
        }
        Card card = cardRepository.findById(cardId).orElseThrow(() ->
                new InsufficientBalanceException("Card not found"));

        card.setBalance(card.getBalance() + amount);
        cardRepository.save(card);

       return new Check(LocalDateTime.now(),card.getCardNumber(), card.getBalance());
    }

    public CardProjection getCards(MyUserDetails userDetails){
        return cardRepository.getAllCardsByUserId(userDetails.getId());
    }

    public void setCardRole(MyUserDetails userDetails, Long cardId){
        User user = userDetails.getUser();
        Card card = user.getCards().stream().filter(
                        c -> c.getId().equals(cardId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Card not found"));
        card.setRole(CardRole.FROMPAY);
    }


}
