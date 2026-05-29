package com.example.projecthackathon.service.impl;

import com.example.projecthackathon.exception.ResourseFoundException;
import com.example.projecthackathon.model.dto.RequestHotwheelDTO;
import com.example.projecthackathon.model.dto.ResponseHotWheelDTO;
import com.example.projecthackathon.model.entity.Hotwheel;
import com.example.projecthackathon.repository.HotwheelRepository;
import com.example.projecthackathon.service.HotwheelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Slf4j
@Service
public class HotwhellServiceImpl implements HotwheelService {

    private final HotwheelRepository hotwheelRepository;

    public HotwhellServiceImpl(HotwheelRepository hotwheelRepository) {
        this.hotwheelRepository = hotwheelRepository;
    }


    private ResponseHotWheelDTO mapToResponse(Hotwheel hotwheel) {
        ResponseHotWheelDTO responseHotWheelDTO = new ResponseHotWheelDTO();
        responseHotWheelDTO.setModel(hotwheel.getModel());
        responseHotWheelDTO.setCondition(hotwheel.getCondition());
        responseHotWheelDTO.setYear(hotwheel.getYear());
        responseHotWheelDTO.setCondition(hotwheel.getCondition());
        return responseHotWheelDTO;
    }

    @Override
    @Transactional
    public ResponseHotWheelDTO create(RequestHotwheelDTO requestHotwheelDTO) {
        Hotwheel hotwheel = Hotwheel.builder()
                .model(requestHotwheelDTO.getModel())
                .collection(requestHotwheelDTO.getCollection())
                .year(requestHotwheelDTO.getYear())
                .condition(requestHotwheelDTO.getCondition())
                .is_deleted(false)
                .build();
        hotwheelRepository.save(hotwheel);
        return mapToResponse(hotwheel);
    }

    @Override
    @Transactional
    public ResponseHotWheelDTO updatePut(Long id, RequestHotwheelDTO requestHotwheelDTO) {
        Hotwheel hotwheel = hotwheelRepository.findById(id).orElseThrow(() -> new ResourseFoundException("Khong tim thay hotwheel voi id: "+id));
        hotwheel.setModel(requestHotwheelDTO.getModel());
        hotwheel.setCollection(requestHotwheelDTO.getCollection());
        hotwheel.setYear(requestHotwheelDTO.getYear());
        hotwheel.setCondition(requestHotwheelDTO.getCondition());
        return  mapToResponse(hotwheelRepository.save(hotwheel));
    }

    @Override
    @Transactional
    public ResponseHotWheelDTO updatePatch(Long id, RequestHotwheelDTO requestHotwheelDTO) {
        Hotwheel hotwheel = hotwheelRepository.findById(id).orElseThrow(() -> new ResourseFoundException("Khong thay hotwheel voi id: "+id));
        if(requestHotwheelDTO.getModel()!= null && !requestHotwheelDTO.getModel().isEmpty()){
            hotwheel.setModel(requestHotwheelDTO.getModel());
        }
        if(requestHotwheelDTO.getCollection()!= null && !requestHotwheelDTO.getCollection().isEmpty()){
            hotwheel.setCollection(requestHotwheelDTO.getCollection());
        }
        if(requestHotwheelDTO.getYear() != null){
            if(requestHotwheelDTO.getYear() <= 0) throw new RuntimeException("So nam khong duoc am");
            hotwheel.setYear(requestHotwheelDTO.getYear());
        }
        if( requestHotwheelDTO.getCondition() != null){
            hotwheel.setCondition(requestHotwheelDTO.getCondition());
        }
        return  mapToResponse(hotwheelRepository.save(hotwheel));
    }

    @Override
    public List<Hotwheel> findAll() {
        return hotwheelRepository.findAll();
    }


    @Override
    @Transactional
    public void deleteById(Long id) {
        Hotwheel hotwheel = hotwheelRepository.findById(id).orElseThrow(() -> new ResourseFoundException("Khong thay hotwheel voi id: "+id));
        hotwheelRepository.delete(hotwheel);
    }
}
