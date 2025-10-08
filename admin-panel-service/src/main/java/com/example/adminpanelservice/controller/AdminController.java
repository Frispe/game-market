package com.example.adminpanelservice.controller;

import com.example.adminpanelservice.model.*;
import com.example.adminpanelservice.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private AdminUserService adminUserService;
    
    @Autowired
    private AdminGameService adminGameService;
    
    @Autowired
    private AdminOrderService adminOrderService;
    
    @Autowired
    private AdminCategoryService adminCategoryService;
    
    @Autowired
    private AdminDeveloperService adminDeveloperService;
    
    @Autowired
    private AdminCountryService adminCountryService;
    
    @Autowired
    private AdminRequirementService adminRequirementService;
    
    @Autowired
    private AdminCheckService adminCheckService;
    
    @Autowired
    private AdminPaymentMethodService adminPaymentMethodService;
    
    // ========== ГЛАВНАЯ СТРАНИЦА ==========
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("title", "Административная панель");
        model.addAttribute("message", "Добро пожаловать в административную панель!");
        return "admin/dashboard";
    }
    
    // ========== ПОЛЬЗОВАТЕЛИ ==========
    
    @GetMapping("/users")
    public String usersPage(Model model) {
        List<UserModel> users = adminUserService.getAllUsers();
        model.addAttribute("users", users);
        return "admin/users";
    }
    
    @PostMapping("/users/create")
    public String createUser(@ModelAttribute UserModel user, RedirectAttributes redirectAttributes) {
        try {
            adminUserService.createUser(user);
            redirectAttributes.addFlashAttribute("successMessage", "Пользователь создан успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при создании пользователя: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }
    
    @PostMapping("/users/{id}/update")
    public String updateUser(@PathVariable Long id, @ModelAttribute UserModel user, RedirectAttributes redirectAttributes) {
        try {
            adminUserService.updateUser(id, user);
            redirectAttributes.addFlashAttribute("successMessage", "Пользователь обновлен успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при обновлении пользователя: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }
    
    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            adminUserService.deleteUser(id);
            redirectAttributes.addFlashAttribute("successMessage", "Пользователь удален успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении пользователя: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }
    
    // ========== ИГРЫ ==========
    
    @GetMapping("/games")
    public String gamesPage(Model model) {
        List<GamesModel> games = adminGameService.getAllGames();
        List<CategoryModel> categories = adminCategoryService.getAllCategories();
        List<DeveloperModel> developers = adminDeveloperService.getAllDevelopers();
        List<CountryModel> countries = adminCountryService.getAllCountries();
        List<RequirementModel> requirements = adminRequirementService.getAllRequirements();
        
        model.addAttribute("games", games);
        model.addAttribute("categories", categories);
        model.addAttribute("developers", developers);
        model.addAttribute("countries", countries);
        model.addAttribute("requirements", requirements);
        return "admin/games";
    }
    
    @PostMapping("/games/create")
    public String createGame(@RequestParam String title,
                           @RequestParam String description,
                           @RequestParam java.math.BigDecimal price,
                           @RequestParam Long developerId,
                           @RequestParam Long countryId,
                           @RequestParam Long categoryId,
                           @RequestParam(required = false) Long systemRequirementsId,
                           @RequestParam(required = false) java.time.LocalDate releaseDate,
                           @RequestParam(required = false) String imageUrl,
                           RedirectAttributes redirectAttributes) {
        try {
            // Создаем объекты для связей
            DeveloperModel developer = new DeveloperModel();
            developer.setId(developerId);
            
            CountryModel country = new CountryModel();
            country.setId(countryId);
            
            CategoryModel category = new CategoryModel();
            category.setId(categoryId);
            
            RequirementModel systemRequirements = null;
            if (systemRequirementsId != null) {
                systemRequirements = new RequirementModel();
                systemRequirements.setId(systemRequirementsId);
            }
            
            // Создаем игру
            GamesModel game = new GamesModel(title, description, price, developer, country, releaseDate, category, imageUrl, systemRequirements);
            adminGameService.createGame(game);
            redirectAttributes.addFlashAttribute("successMessage", "Игра создана успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при создании игры: " + e.getMessage());
        }
        return "redirect:/admin/games";
    }
    
    @PostMapping("/games/{id}/update")
    public String updateGame(@PathVariable Long id,
                           @RequestParam String title,
                           @RequestParam String description,
                           @RequestParam java.math.BigDecimal price,
                           @RequestParam Long developerId,
                           @RequestParam Long countryId,
                           @RequestParam Long categoryId,
                           @RequestParam(required = false) Long systemRequirementsId,
                           @RequestParam(required = false) java.time.LocalDate releaseDate,
                           @RequestParam(required = false) String imageUrl,
                           RedirectAttributes redirectAttributes) {
        try {
            // Создаем объекты для связей
            DeveloperModel developer = new DeveloperModel();
            developer.setId(developerId);
            
            CountryModel country = new CountryModel();
            country.setId(countryId);
            
            CategoryModel category = new CategoryModel();
            category.setId(categoryId);
            
            RequirementModel systemRequirements = null;
            if (systemRequirementsId != null) {
                systemRequirements = new RequirementModel();
                systemRequirements.setId(systemRequirementsId);
            }
            
            // Создаем игру
            GamesModel game = new GamesModel(title, description, price, developer, country, releaseDate, category, imageUrl, systemRequirements);
            game.setId(id);
            adminGameService.updateGame(id, game);
            redirectAttributes.addFlashAttribute("successMessage", "Игра обновлена успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при обновлении игры: " + e.getMessage());
        }
        return "redirect:/admin/games";
    }
    
    @PostMapping("/games/{id}/delete")
    public String deleteGame(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            adminGameService.deleteGame(id);
            redirectAttributes.addFlashAttribute("successMessage", "Игра удалена успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении игры: " + e.getMessage());
        }
        return "redirect:/admin/games";
    }
    
    // ========== ЗАКАЗЫ ==========
    
    @GetMapping("/orders")
    public String ordersPage(Model model) {
        List<OrderModel> orders = adminOrderService.getAllOrders();
        model.addAttribute("orders", orders);
        return "admin/orders";
    }
    
    @PostMapping("/orders/create")
    public String createOrder(@ModelAttribute OrderModel order, RedirectAttributes redirectAttributes) {
        try {
            adminOrderService.createOrder(order);
            redirectAttributes.addFlashAttribute("successMessage", "Заказ создан успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при создании заказа: " + e.getMessage());
        }
        return "redirect:/admin/orders";
    }
    
    @PostMapping("/orders/{id}/update")
    public String updateOrder(@PathVariable Long id, @ModelAttribute OrderModel order, RedirectAttributes redirectAttributes) {
        try {
            adminOrderService.updateOrder(id, order);
            redirectAttributes.addFlashAttribute("successMessage", "Заказ обновлен успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при обновлении заказа: " + e.getMessage());
        }
        return "redirect:/admin/orders";
    }
    
    @PostMapping("/orders/{id}/delete")
    public String deleteOrder(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            adminOrderService.deleteOrder(id);
            redirectAttributes.addFlashAttribute("successMessage", "Заказ удален успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении заказа: " + e.getMessage());
        }
        return "redirect:/admin/orders";
    }
    
    // ========== КАТЕГОРИИ ==========
    
    @GetMapping("/categories")
    public String categoriesPage(Model model) {
        List<CategoryModel> categories = adminCategoryService.getAllCategories();
        model.addAttribute("categories", categories);
        return "admin/categories";
    }
    
    @PostMapping("/categories/create")
    public String createCategory(@ModelAttribute CategoryModel category, RedirectAttributes redirectAttributes) {
        try {
            adminCategoryService.createCategory(category);
            redirectAttributes.addFlashAttribute("successMessage", "Категория создана успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при создании категории: " + e.getMessage());
        }
        return "redirect:/admin/categories";
    }
    
    @PostMapping("/categories/{id}/update")
    public String updateCategory(@PathVariable Long id, @ModelAttribute CategoryModel category, RedirectAttributes redirectAttributes) {
        try {
            adminCategoryService.updateCategory(id, category);
            redirectAttributes.addFlashAttribute("successMessage", "Категория обновлена успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при обновлении категории: " + e.getMessage());
        }
        return "redirect:/admin/categories";
    }
    
    @PostMapping("/categories/{id}/delete")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            adminCategoryService.deleteCategory(id);
            redirectAttributes.addFlashAttribute("successMessage", "Категория удалена успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении категории: " + e.getMessage());
        }
        return "redirect:/admin/categories";
    }
    
    // ========== РАЗРАБОТЧИКИ ==========
    
    @GetMapping("/developers")
    public String developersPage(Model model) {
        List<DeveloperModel> developers = adminDeveloperService.getAllDevelopers();
        List<CountryModel> countries = adminCountryService.getAllCountries();
        model.addAttribute("developers", developers);
        model.addAttribute("countries", countries);
        return "admin/developers";
    }
    
    @PostMapping("/developers/create")
    public String createDeveloper(@ModelAttribute DeveloperModel developer, RedirectAttributes redirectAttributes) {
        try {
            adminDeveloperService.createDeveloper(developer);
            redirectAttributes.addFlashAttribute("successMessage", "Разработчик создан успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при создании разработчика: " + e.getMessage());
        }
        return "redirect:/admin/developers";
    }
    
    @PostMapping("/developers/{id}/update")
    public String updateDeveloper(@PathVariable Long id, @ModelAttribute DeveloperModel developer, RedirectAttributes redirectAttributes) {
        try {
            adminDeveloperService.updateDeveloper(id, developer);
            redirectAttributes.addFlashAttribute("successMessage", "Разработчик обновлен успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при обновлении разработчика: " + e.getMessage());
        }
        return "redirect:/admin/developers";
    }
    
    @PostMapping("/developers/{id}/delete")
    public String deleteDeveloper(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            adminDeveloperService.deleteDeveloper(id);
            redirectAttributes.addFlashAttribute("successMessage", "Разработчик удален успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении разработчика: " + e.getMessage());
        }
        return "redirect:/admin/developers";
    }
    
    // ========== СТРАНЫ ==========
    
    @GetMapping("/countries")
    public String countriesPage(Model model) {
        List<CountryModel> countries = adminCountryService.getAllCountries();
        model.addAttribute("countries", countries);
        return "admin/countries";
    }
    
    @PostMapping("/countries/create")
    public String createCountry(@ModelAttribute CountryModel country, RedirectAttributes redirectAttributes) {
        try {
            adminCountryService.createCountry(country);
            redirectAttributes.addFlashAttribute("successMessage", "Страна создана успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при создании страны: " + e.getMessage());
        }
        return "redirect:/admin/countries";
    }
    
    @PostMapping("/countries/{id}/update")
    public String updateCountry(@PathVariable Long id, @ModelAttribute CountryModel country, RedirectAttributes redirectAttributes) {
        try {
            adminCountryService.updateCountry(id, country);
            redirectAttributes.addFlashAttribute("successMessage", "Страна обновлена успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при обновлении страны: " + e.getMessage());
        }
        return "redirect:/admin/countries";
    }
    
    @PostMapping("/countries/{id}/delete")
    public String deleteCountry(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            adminCountryService.deleteCountry(id);
            redirectAttributes.addFlashAttribute("successMessage", "Страна удалена успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении страны: " + e.getMessage());
        }
        return "redirect:/admin/countries";
    }
    
    // ========== СИСТЕМНЫЕ ТРЕБОВАНИЯ ==========
    
    @GetMapping("/requirements")
    public String requirementsPage(Model model) {
        List<RequirementModel> requirements = adminRequirementService.getAllRequirements();
        model.addAttribute("requirements", requirements);
        return "admin/requirements";
    }
    
    @PostMapping("/requirements/create")
    public String createRequirement(@ModelAttribute RequirementModel requirement, RedirectAttributes redirectAttributes) {
        try {
            adminRequirementService.createRequirement(requirement);
            redirectAttributes.addFlashAttribute("successMessage", "Системные требования созданы успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при создании системных требований: " + e.getMessage());
        }
        return "redirect:/admin/requirements";
    }
    
    @PostMapping("/requirements/{id}/update")
    public String updateRequirement(@PathVariable Long id, @ModelAttribute RequirementModel requirement, RedirectAttributes redirectAttributes) {
        try {
            adminRequirementService.updateRequirement(id, requirement);
            redirectAttributes.addFlashAttribute("successMessage", "Системные требования обновлены успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при обновлении системных требований: " + e.getMessage());
        }
        return "redirect:/admin/requirements";
    }
    
    @PostMapping("/requirements/{id}/delete")
    public String deleteRequirement(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            adminRequirementService.deleteRequirement(id);
            redirectAttributes.addFlashAttribute("successMessage", "Системные требования удалены успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении системных требований: " + e.getMessage());
        }
        return "redirect:/admin/requirements";
    }
    
    // ========== ЧЕКИ ==========
    
    @GetMapping("/checks")
    public String checksPage(Model model) {
        List<CheckModel> checks = adminCheckService.getAllChecks();
        List<OrderModel> orders = adminOrderService.getAllOrders();
        List<PaymentMethodModel> paymentMethods = adminPaymentMethodService.getAllPaymentMethods();
        model.addAttribute("checks", checks);
        model.addAttribute("orders", orders);
        model.addAttribute("paymentMethods", paymentMethods);
        return "admin/checks";
    }
    
    @PostMapping("/checks/create")
    public String createCheck(@ModelAttribute CheckModel check, RedirectAttributes redirectAttributes) {
        try {
            adminCheckService.createCheck(check);
            redirectAttributes.addFlashAttribute("successMessage", "Чек создан успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при создании чека: " + e.getMessage());
        }
        return "redirect:/admin/checks";
    }
    
    @PostMapping("/checks/{id}/update")
    public String updateCheck(@PathVariable Long id, @ModelAttribute CheckModel check, RedirectAttributes redirectAttributes) {
        try {
            adminCheckService.updateCheck(id, check);
            redirectAttributes.addFlashAttribute("successMessage", "Чек обновлен успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при обновлении чека: " + e.getMessage());
        }
        return "redirect:/admin/checks";
    }
    
    @PostMapping("/checks/{id}/delete")
    public String deleteCheck(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            adminCheckService.deleteCheck(id);
            redirectAttributes.addFlashAttribute("successMessage", "Чек удален успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении чека: " + e.getMessage());
        }
        return "redirect:/admin/checks";
    }
    
    // ========== СПОСОБЫ ОПЛАТЫ ==========
    
    @GetMapping("/payment-methods")
    public String paymentMethodsPage(Model model) {
        List<PaymentMethodModel> paymentMethods = adminPaymentMethodService.getAllPaymentMethods();
        model.addAttribute("paymentMethods", paymentMethods);
        return "admin/payment-methods";
    }
    
    @PostMapping("/payment-methods/create")
    public String createPaymentMethod(@ModelAttribute PaymentMethodModel paymentMethod, RedirectAttributes redirectAttributes) {
        try {
            adminPaymentMethodService.createPaymentMethod(paymentMethod);
            redirectAttributes.addFlashAttribute("successMessage", "Способ оплаты создан успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при создании способа оплаты: " + e.getMessage());
        }
        return "redirect:/admin/payment-methods";
    }
    
    @PostMapping("/payment-methods/{id}/update")
    public String updatePaymentMethod(@PathVariable Long id, @ModelAttribute PaymentMethodModel paymentMethod, RedirectAttributes redirectAttributes) {
        try {
            adminPaymentMethodService.updatePaymentMethod(id, paymentMethod);
            redirectAttributes.addFlashAttribute("successMessage", "Способ оплаты обновлен успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при обновлении способа оплаты: " + e.getMessage());
        }
        return "redirect:/admin/payment-methods";
    }
    
    @PostMapping("/payment-methods/{id}/delete")
    public String deletePaymentMethod(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            adminPaymentMethodService.deletePaymentMethod(id);
            redirectAttributes.addFlashAttribute("successMessage", "Способ оплаты удален успешно");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении способа оплаты: " + e.getMessage());
        }
        return "redirect:/admin/payment-methods";
    }
}
