package com.example.mscard.Service;

import com.example.mscard.Dto.ClientCardRequestDto;
import com.example.mscard.Dto.ClientCardResponseDto;
import com.example.mscard.Entity.CardEntity;
import com.example.mscard.Enums.CardStatus;
import com.example.mscard.Exception.CardNotFoundException;
import com.example.mscard.Exception.CardStatusException;
import com.example.mscard.Exception.NotEnoughAmountException;
import com.example.mscard.Exception.WrongCardInfoException;
import com.example.mscard.Repository.CardRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CardService {
 private final CardRepository cardRepository;

  public CardEntity cardExistence (String pan) {
      return  cardRepository.findCardEntitiesByPan(pan).orElseThrow(()-> new CardNotFoundException());
  }

  @Transactional
  public ClientCardResponseDto payment (ClientCardRequestDto clientCardRequestDto) {
    var card = cardExistence(clientCardRequestDto.getPan());

    if (card.getCvv().equals(clientCardRequestDto.getCvv())
            && card.getPassword().equals(clientCardRequestDto.getPassword())) {
        if (card.getCardStatus().equals(CardStatus.OPEN)){
            if (clientCardRequestDto.getAmount()>card.getBalance()) {
                throw new NotEnoughAmountException();
            }
            else {
                card.setBalance(card.getBalance() - clientCardRequestDto.getAmount());
                return  new ClientCardResponseDto("Successfully payment");
            }
        }
        else {
            throw new CardStatusException();
        }
    }
    else {
        throw new WrongCardInfoException();
    }

  }
  }
