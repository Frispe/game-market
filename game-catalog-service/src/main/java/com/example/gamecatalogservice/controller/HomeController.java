package com.example.gamecatalogservice.controller;

import com.example.gamecatalogservice.game_catalog.games.model.GamesModel;
import com.example.gamecatalogservice.game_catalog.games.service.GamesService;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    
    @Autowired
    private GamesService gamesService;
    
    
    @GetMapping("/")
    public String home(@RequestParam(defaultValue = "0") int page, Model model) {
        // Настройки пагинации
        int gamesPerPage = 18; // 6 карточек в ряду * 3 ряда
        int currentPage = page;
        
        // Получаем игры с пагинацией
        Pageable pageable = PageRequest.of(currentPage, gamesPerPage);
        Page<GamesModel> gamesPage = gamesService.getAllGames(pageable);
        
        model.addAttribute("games", gamesPage.getContent());
        model.addAttribute("currentPage", currentPage);
        model.addAttribute("totalPages", gamesPage.getTotalPages());
        model.addAttribute("gamesPerPage", gamesPerPage);
        
        return "index";
    }
    
    @GetMapping("/search")
    public String search(@RequestParam String query, Model model) {
        // Поиск игр по названию
        int gamesPerPage = 18;
        Pageable pageable = PageRequest.of(0, gamesPerPage);
        Page<GamesModel> gamesPage = gamesService.searchGames(query, pageable);
        
        model.addAttribute("games", gamesPage.getContent());
        model.addAttribute("searchQuery", query);
        model.addAttribute("currentPage", 0);
        model.addAttribute("totalPages", gamesPage.getTotalPages());
        model.addAttribute("gamesPerPage", gamesPerPage);
        
        return "index";
    }
    
    @GetMapping("/game/{id}")
    public String gameDetail(@PathVariable Long id, Model model) {
        Optional<GamesModel> game = gamesService.getGameById(id);
        if (game.isPresent()) {
            model.addAttribute("game", game.get());
            return "game-detail";
        } else {
            // Если игра не найдена, перенаправляем на главную страницу
            return "redirect:/";
        }
    }
    
}
