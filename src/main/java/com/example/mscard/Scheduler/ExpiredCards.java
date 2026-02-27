package com.example.mscard.Scheduler;

import com.example.mscard.Entity.CardEntity;
import com.example.mscard.Enums.CardStatus;
import com.example.mscard.Repository.CardRepository;
import com.example.mscard.Service.CardService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@Component
public class ExpiredCards {

    private final CardService cardService;
    private final CardRepository cardRepository;
    @Scheduled(cron = "0 0 0 * * ?")
    @Transactional
    public void blockExpiredCards() {

        List<CardEntity> expiredCards =
                cardRepository.findCardEntitiesByExpiryDate(LocalDate.now());

        for (CardEntity card : expiredCards) {
            card.setCardStatus(CardStatus.BLOCKED);
        }
    }
}
