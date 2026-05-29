package com.example.projecthackathon.controller;


import com.example.projecthackathon.model.dto.RequestHotwheelDTO;
import com.example.projecthackathon.model.dto.ResponseHotWheelDTO;
import com.example.projecthackathon.model.entity.Hotwheel;
import com.example.projecthackathon.service.HotwheelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotwheel")
@RequiredArgsConstructor
public class HotWheelController {
    private final HotwheelService hotwheelService;
    @PostMapping
    public ResponseEntity<ResponseHotWheelDTO> addHotWheel(@Validated @RequestBody RequestHotwheelDTO requestHotwheelDTO) {
        return new ResponseEntity<>(hotwheelService.create(requestHotwheelDTO), HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<ResponseHotWheelDTO>> findAll() {
        return ResponseEntity.ok(hotwheelService.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseHotWheelDTO> updatePut(@Validated @RequestBody RequestHotwheelDTO requestHotwheelDTO, @PathVariable Long id) {
        return ResponseEntity.ok(hotwheelService.updatePut(id, requestHotwheelDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ResponseHotWheelDTO> updatePatch( @RequestBody RequestHotwheelDTO requestHotwheelDTO, @PathVariable Long id) {
        return ResponseEntity.ok(hotwheelService.updatePatch(id, requestHotwheelDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseHotWheelDTO> deleteById(@PathVariable Long id) {
        hotwheelService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

