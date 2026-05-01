package com.example.tuwaiqlab7.Service;

import com.example.tuwaiqlab7.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserService {

    private ArrayList<User> users = new ArrayList<>();


    public ArrayList<User> getUsers() {
        return users;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public boolean updateUser(Integer id, User user) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                users.set(i, user);
                return true;
            }
        }
        return false;
    }

    public boolean deleteUser(Integer id) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                users.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<User> getUsersByRole(String role) {
        ArrayList<User> found = new ArrayList<>();
        for (User u : users) {
            if (u.getRole().equalsIgnoreCase(role)) {
                found.add(u);
            }
        }
        return found;
    }

    public ArrayList<User> searchByUsername(String keyword) {
        ArrayList<User> found = new ArrayList<>();
        for (User u : users) {
            if (u.getUsername().contains(keyword)) {
                found.add(u);
            }
        }
        return found;
    }

    public boolean changeRole(Integer id, String username) {
        for (User u : users) {
            if (u.getUsername().equals(id)) {
                u.setUsername(username);
                return true;
            }
        }
        return false;
    }

    public int countUsersByRole(String role) {
        int count = 0;
        for (User u : users) {
            if (u.getRole().equalsIgnoreCase(role)) {
                count++;
            }
        }
        return count;
    }
}
