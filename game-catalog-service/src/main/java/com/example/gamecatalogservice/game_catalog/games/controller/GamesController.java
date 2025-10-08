package com.example.gamecatalogservice.game_catalog.games.controller;

import com.example.gamecatalogservice.game_catalog.games.model.GamesModel;
import com.example.gamecatalogservice.game_catalog.games.service.GamesService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "*")
public class GamesController {
    
    @Autowired
    private GamesService gamesService;
    @PostMapping
    public ResponseEntity<?> createGame(@Valid @RequestBody GamesModel game) {
        try {
            GamesModel createdGame = gamesService.createGame(game);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdGame);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при создании игры: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getGameById(@PathVariable Long id) {
        Optional<GamesModel> game = gamesService.getGameById(id);
        if (game.isPresent()) {
            return ResponseEntity.ok(game.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping
    public ResponseEntity<List<GamesModel>> getAllGames() {
        List<GamesModel> games = gamesService.getAllGames();
        return ResponseEntity.ok(games);
    }

    @GetMapping("/search/title/{title}")
    public ResponseEntity<List<GamesModel>> searchGamesByTitle(@PathVariable String title) {
        List<GamesModel> games = gamesService.searchGamesByTitle(title);
        return ResponseEntity.ok(games);
    }

    @GetMapping("/developer/{developerId}")
    public ResponseEntity<List<GamesModel>> getGamesByDeveloper(@PathVariable Long developerId) {
        List<GamesModel> games = gamesService.getGamesByDeveloper(developerId);
        return ResponseEntity.ok(games);
    }
    

    @GetMapping("/country/{countryId}")
    public ResponseEntity<List<GamesModel>> getGamesByCountry(@PathVariable Long countryId) {
        List<GamesModel> games = gamesService.getGamesByCountry(countryId);
        return ResponseEntity.ok(games);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<GamesModel>> getGamesByCategory(@PathVariable Long categoryId) {
        List<GamesModel> games = gamesService.getGamesByCategory(categoryId);
        return ResponseEntity.ok(games);
    }

    @GetMapping("/price")
    public ResponseEntity<List<GamesModel>> getGamesByPriceRange(
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice) {
        List<GamesModel> games = gamesService.getGamesByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(games);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateGame(@PathVariable Long id, @Valid @RequestBody GamesModel gameDetails) {
        try {
            Optional<GamesModel> existingGame = gamesService.getGameById(id);
            if (!existingGame.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            GamesModel game = existingGame.get();
            game.setTitle(gameDetails.getTitle());
            game.setDescription(gameDetails.getDescription());
            game.setPrice(gameDetails.getPrice());
            game.setDeveloper(gameDetails.getDeveloper());
            game.setCountry(gameDetails.getCountry());
            game.setReleaseDate(gameDetails.getReleaseDate());
            game.setCategory(gameDetails.getCategory());
            game.setImageUrl(gameDetails.getImageUrl());
            game.setSystemRequirements(gameDetails.getSystemRequirements());
            
            GamesModel updatedGame = gamesService.updateGame(game);
            return ResponseEntity.ok(updatedGame);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при обновлении игры: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGame(@PathVariable Long id) {
        try {
            Optional<GamesModel> game = gamesService.getGameById(id);
            if (!game.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            gamesService.deleteGame(id);
            return ResponseEntity.ok("Игра успешно удалена");
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при удалении игры: " + e.getMessage());
        }
    }
}
