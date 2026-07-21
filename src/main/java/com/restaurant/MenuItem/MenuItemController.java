package com.restaurant.MenuItem;

import com.restaurant.MenuItem.DTO.MenuItemRequestDTO;
import com.restaurant.MenuItem.DTO.MenuItemResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
@RequiredArgsConstructor
public class MenuItemController {

    private final MenuItemService menuItemService;

    @GetMapping
    public ResponseEntity<List<MenuItemResponseDTO>> getAllMenuItems(){

        return ResponseEntity.ok(
                menuItemService.getAllMenuItems()
        );

    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItemResponseDTO> getMenuItemById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                menuItemService.getMenuItemById(id)
        );

    }

    @PostMapping
    public ResponseEntity<MenuItemResponseDTO> createMenuItem(
            @Valid @RequestBody MenuItemRequestDTO request){


        return new ResponseEntity<>(
                menuItemService.createMenuItem(request),
                HttpStatus.CREATED
        );

    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItemResponseDTO> updateMenuItem(
            @PathVariable Long id,
            @Valid @RequestBody MenuItemRequestDTO request){


        return ResponseEntity.ok(
                menuItemService.updateMenuItem(id, request)
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMenuItem(
            @PathVariable Long id){


        menuItemService.deleteMenuItem(id);


        return ResponseEntity.ok(
                "Menu item deleted successfully"
        );

    }

}