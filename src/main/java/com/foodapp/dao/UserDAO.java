package com.foodapp.dao;

import com.foodapp.model.User;

public interface UserDAO {
    User login(String loginId, String password);
}
