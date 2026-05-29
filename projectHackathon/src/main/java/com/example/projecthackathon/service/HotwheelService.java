package com.example.projecthackathon.service;

import com.example.projecthackathon.model.dto.RequestHotwheelDTO;
import com.example.projecthackathon.model.dto.ResponseHotWheelDTO;
import com.example.projecthackathon.model.entity.Hotwheel;

import java.util.List;

public interface HotwheelService {
    ResponseHotWheelDTO create(RequestHotwheelDTO requestHotwheelDTO);
    ResponseHotWheelDTO updatePut(Long id, RequestHotwheelDTO requestHotwheelDTO);
    ResponseHotWheelDTO updatePatch(Long id,RequestHotwheelDTO requestHotwheelDTO);
    List<Hotwheel> findAll();
    void deleteById(Long id);
}
