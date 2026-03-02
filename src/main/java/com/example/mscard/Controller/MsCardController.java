package com.example.mscard.Controller;
import com.example.mscard.Dto.ClientCardRequestDto;
import com.example.mscard.Dto.ClientCardResponseDto;
import com.example.mscard.Service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/payment")
public class MsCardController {
    private final CardService cardService;

    @PutMapping
    public ClientCardResponseDto payment(@RequestBody ClientCardRequestDto clientCardRequestDto){
       return cardService.payment(clientCardRequestDto);
    }
  }
