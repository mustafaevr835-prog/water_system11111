package ru.ithub.app;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/water-requests")
public class WaterRequestController {

    private final WaterRequestRepository repo;
    private final WebClient clientsClient;
    private final WebClient notifyClient;

    public WaterRequestController(
            WaterRequestRepository repo,
            @Value("${CLIENTS_URL:http://clients-service:8080}") String clientsUrl,
            @Value("${NOTIFY_URL:http://notify-service:8080}") String notifyUrl) {
        this.repo = repo;
        this.clientsClient = WebClient.create(clientsUrl);
        this.notifyClient = WebClient.create(notifyUrl);
    }

    @GetMapping
    public List<WaterRequest> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public WaterRequest one(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Заявка не найдена"));
    }

    @PostMapping
    public WaterRequest create(@RequestBody WaterRequest req) {
        // 1. проверяем, что клиент существует
        try {
            clientsClient.get()
                    .uri("/clients/{id}", req.getClientId())
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
        } catch (WebClientResponseException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Клиент не найден");
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "clients-service недоступен");
        }

        // 2. сохраняем заявку
        WaterRequest saved = repo.save(req);

        // 3. уведомляем notify-service (не критично, если упадёт)
        try {
            notifyClient.post()
                    .uri("/notifications")
                    .bodyValue(Map.of(
                            "message", "Новая заявка на воду #" + saved.getId(),
                            "client_id", saved.getClientId(),
                            "address", saved.getAddress()))
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
        } catch (Exception ignored) {
        }

        return saved;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
