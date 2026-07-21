package com.restaurant.MenuItem;

import com.restaurant.MenuItem.DTO.MenuItemRequestDTO;
import com.restaurant.MenuItem.DTO.MenuItemResponseDTO;

import java.util.List;

public interface MenuItemService {

    List<MenuItemResponseDTO> getAllMenuItems();

    MenuItemResponseDTO getMenuItemById(Long id);

    MenuItemResponseDTO createMenuItem(MenuItemRequestDTO request);

    MenuItemResponseDTO updateMenuItem(Long id, MenuItemRequestDTO request);

    void deleteMenuItem(Long id);

}