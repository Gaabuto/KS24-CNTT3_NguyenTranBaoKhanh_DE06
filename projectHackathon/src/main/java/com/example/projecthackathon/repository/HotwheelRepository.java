package com.example.projecthackathon.repository;

import com.example.projecthackathon.model.entity.Hotwheel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotwheelRepository extends JpaRepository<Hotwheel,Long> {
}
