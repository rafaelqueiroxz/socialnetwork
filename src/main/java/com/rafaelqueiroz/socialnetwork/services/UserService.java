package com.rafaelqueiroz.socialnetwork.services;

import com.rafaelqueiroz.socialnetwork.domain.User;
import com.rafaelqueiroz.socialnetwork.dto.UserDTO;
import com.rafaelqueiroz.socialnetwork.repositories.UserRepository;
import com.rafaelqueiroz.socialnetwork.services.exception.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public List<User> findAll() {
        return repository.findAll();
    }

    public User findById(String id) {
        Optional<User> user = repository.findById(id);
        return user.orElseThrow(() -> new ObjectNotFoundException("Objeto com id " + id +" não encontrado!"));
    }

    public User insert(User user) {
        return repository.insert(user);
    }

    public void delete(String id) {
        findById(id);
        repository.deleteById(id);
    }

    public User update(User user) {
        User newUser = repository.findById(user.getId()).get();
        updateData(newUser, user);
        return repository.save(user);
    }

    private void updateData(User newUser, User user) {
        newUser.setName(user.getName());
        newUser.setEmail(user.getEmail());
    }

    public User fromDTO(UserDTO dto) {
        return new User(dto.getId(), dto.getName(), dto.getEmail());
    }

}
