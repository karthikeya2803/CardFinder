package com.card.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.card.entity.Card;
import com.card.repository.CardRepository;

@Controller
public class CardController {
    @Autowired
	private CardRepository cardRepo;

    @GetMapping("/card/addForm")
    public String addCardForm() {
   	 return "addCardForm";
    }
    @PostMapping("/card/add")
    public String addCard(@ModelAttribute Card card) {
    	System.out.println("Adding card: " + card);
    	if(card!=null) {
			cardRepo.save(card);
			System.out.println("Card added successfully: " + card);
			return "main";
		} else {
			System.out.println("Failed to add card: Card is null");
			return "addCardForm";
		}
	 }
    @GetMapping("/card/showForm")
    public String showCardForm() {
    	return "showCard";
    }
    @PostMapping("/card/showCard")
    public String showCard(@RequestParam("cardnumber") long cardnumber,Model model) {
		
		Card foundCard = cardRepo.findById(cardnumber).orElse(null);
		if(foundCard != null) {
			System.out.println("Found card: " + foundCard);
		} else {
			System.out.println("Card not found with number: " + cardnumber);
		}
		model.addAttribute("card", foundCard);
		return "cardDetails";
	}
    
    
}