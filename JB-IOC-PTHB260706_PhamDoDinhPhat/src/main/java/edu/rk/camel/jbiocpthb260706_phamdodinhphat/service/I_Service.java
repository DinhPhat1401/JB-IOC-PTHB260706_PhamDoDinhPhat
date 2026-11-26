package edu.rk.camel.jbiocpthb260706_phamdodinhphat.service;

import edu.rk.camel.jbiocpthb260706_phamdodinhphat.dto.request.BuildingRequest;
import edu.rk.camel.jbiocpthb260706_phamdodinhphat.entity.Building;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface I_Service {
    public Building getBuildingById(Long id);
    public Building saveBuilding(BuildingRequest buildingRequest);
    public Page<Building> getAllBuildings(int page);
    public Building updateBuilding(Long id, BuildingRequest buildingRequest, MultipartFile file);
    public Building updateStatus(Long id, Short status);
    public List<Building> searchByStatus(Short status);
    public List<Building> searchByName(String buildingName);
    public void mapData(Building building, BuildingRequest buildingRequest);
    public String uploadImage(MultipartFile file);
}
