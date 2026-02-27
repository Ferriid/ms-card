package com.example.mscard.Controller;
import com.example.mscard.Dto.CardRequestDto;
import com.example.mscard.Dto.CardResponseDto;
import com.example.mscard.Service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/payment")
public class MsCardController {
    private final CardService cardService;

    @PutMapping
    public CardResponseDto payment(@RequestBody CardRequestDto cardRequestDto){
       return cardService.payment(cardRequestDto);
    }
  }
