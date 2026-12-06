package ru.netology.hibernatetask;

import jakarta.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class MethodSecurityController {

    private final PersonRepository repository;

    public MethodSecurityController(PersonRepository repository) {
        this.repository = repository;
    }

    @Secured("ROLE_READ")
    @GetMapping("/read")
    public List<Person> read() {
        return repository.findAll();
    }

    @RolesAllowed("ROLE_WRITE")
    @GetMapping("/write")
    public List<Person> write() {
        return repository.findAll();
    }

    @PreAuthorize("hasAnyRole('WRITE', 'DELETE')")
    @GetMapping("/write-or-delete")
    public List<Person> writeOrDelete() {
        return repository.findAll();
    }

    @GetMapping("/by-username")
    public String byUsername(@RequestParam String username) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!authentication.getName().equals(username)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Доступно только для пользователя " + username);
        }
        return "Привет, " + username + "! Это ваши личные данные.";
    }
}
