package com.example.mscard.Service;

import com.example.mscard.Dto.CardRequestDto;
import com.example.mscard.Dto.CardResponseDto;
import com.example.mscard.Entity.CardEntity;
import com.example.mscard.Exception.CardNotFoundException;
import com.example.mscard.Exception.NotEnoughAmountException;
import com.example.mscard.Repository.CardRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CardService {
 private final CardRepository cardRepository;

  public CardEntity cardExistence (String pan) {
      var encryptedPan = new StringBuilder(pan).reverse().toString();
      return  cardRepository.findCardEntitiesByPan(encryptedPan).orElseThrow(()-> new CardNotFoundException());
  }

  @Transactional
  public CardResponseDto payment (CardRequestDto  cardRequestDto) {
    var card = cardExistence(cardRequestDto.getPan());
    if (cardRequestDto.getAmount()>card.getBalance()) {
        throw new NotEnoughAmountException();
    }
        card.setBalance(card.getBalance()-cardRequestDto.getAmount());
    return  new CardResponseDto("Successfully payment");
  }


}
