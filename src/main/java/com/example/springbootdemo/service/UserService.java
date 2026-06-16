package com.example.springbootdemo.service;

import com.example.springbootdemo.dao.UserDao;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public List<Map<String, Object>> list() {
        return userDao.findAll();
    }

    public Map<String, Object> getById(Long id) {
        return userDao.findById(id);
    }

    public int add(Map<String, Object> user) {
        return userDao.insert(user);
    }

    public int update(Long id, Map<String, Object> user) {
        return userDao.update(id, user);
    }

    public int delete(Long id) {
        return userDao.delete(id);
    }
}
