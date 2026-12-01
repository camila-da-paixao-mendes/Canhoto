package br.com.camila.canhoto.service;

import br.com.camila.canhoto.model.User;
import br.com.camila.canhoto.repository.UserRepository;

import java.util.List;

public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void register(String name) {
        List<User> users = listAll();
        name = name.trim();
        if (name.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ficar vazio");
        }

        for (User user : users) {
            if (user.getName().equalsIgnoreCase(name)) {
                throw new IllegalArgumentException("Já existe um usuário com esse nome.");
            }
        }

        User user = new User(name);
        repository.save(user);
    }

    public List<User> listAll() {
        return repository.findAll();
    }
}
