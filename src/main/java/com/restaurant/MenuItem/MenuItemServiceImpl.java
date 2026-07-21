package com.restaurant.MenuItem;

import com.restaurant.Category.Category;
import com.restaurant.Category.CategoryRepository;
import com.restaurant.Exception.ResourceNotFoundException;
import com.restaurant.MenuItem.DTO.MenuItemRequestDTO;
import com.restaurant.MenuItem.DTO.MenuItemResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemServiceImpl implements MenuItemService {


    private final MenuItemRepository menuItemRepository;

    private final CategoryRepository categoryRepository;



    @Override
    public List<MenuItemResponseDTO> getAllMenuItems() {

        return menuItemRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }


    @Override
    public MenuItemResponseDTO getMenuItemById(Long id) {

        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Menu item not found"));

        return mapToResponse(menuItem);

    }



    @Override
    public MenuItemResponseDTO createMenuItem(MenuItemRequestDTO request) {


        Category category = categoryRepository.findById(request.getCategoryID())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));


        MenuItem menuItem = new MenuItem();

        menuItem.setCategory(category);
        menuItem.setItemName(request.getItemName());
        menuItem.setDescription(request.getDescription());
        menuItem.setPrice(request.getPrice());
        menuItem.setImageURL(request.getImageURL());
        menuItem.setIsAvailable(request.getIsAvailable());


        return mapToResponse(
                menuItemRepository.save(menuItem)
        );

    }



    @Override
    public MenuItemResponseDTO updateMenuItem(Long id, MenuItemRequestDTO request) {


        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Menu item not found"));


        Category category = categoryRepository.findById(request.getCategoryID())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));


        menuItem.setCategory(category);
        menuItem.setItemName(request.getItemName());
        menuItem.setDescription(request.getDescription());
        menuItem.setPrice(request.getPrice());
        menuItem.setImageURL(request.getImageURL());
        menuItem.setIsAvailable(request.getIsAvailable());


        return mapToResponse(
                menuItemRepository.save(menuItem)
        );

    }



    @Override
    public void deleteMenuItem(Long id) {

        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Menu item not found"));


        menuItemRepository.delete(menuItem);

    }




    private MenuItemResponseDTO mapToResponse(MenuItem menuItem){


        MenuItemResponseDTO response = new MenuItemResponseDTO();


        response.setMenuItemID(menuItem.getMenuItemID());
        response.setItemName(menuItem.getItemName());
        response.setDescription(menuItem.getDescription());
        response.setPrice(menuItem.getPrice());
        response.setImageURL(menuItem.getImageURL());
        response.setIsAvailable(menuItem.getIsAvailable());


        if(menuItem.getCategory() != null){
            response.setCategoryName(
                    menuItem.getCategory().getCategoryName()
            );
        }


        return response;

    }

}