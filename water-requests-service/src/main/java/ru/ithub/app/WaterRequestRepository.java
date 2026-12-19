package ru.ithub.app;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WaterRequestRepository extends JpaRepository<WaterRequest, Long> {
}
