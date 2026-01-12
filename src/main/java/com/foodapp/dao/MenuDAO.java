package com.foodapp.dao;

import java.util.List;
import com.foodapp.model.Menu;

public interface MenuDAO {

    void addMenu(Menu menu);

    Menu getMenuById(int id);

    List<Menu> getMenuByRestaurantId(int restaurantId);

    void updateMenu(Menu menu);

    void deleteMenu(int id);
    List<Menu> getAllMenus();

}
