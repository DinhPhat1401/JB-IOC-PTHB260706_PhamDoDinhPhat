package edu.rk.camel.jbiocpthb260706_phamdodinhphat.service.impl;

import ch.qos.logback.core.util.FileUtil;
import edu.rk.camel.jbiocpthb260706_phamdodinhphat.dto.request.BuildingRequest;
import edu.rk.camel.jbiocpthb260706_phamdodinhphat.entity.Building;
import edu.rk.camel.jbiocpthb260706_phamdodinhphat.repository.I_BuildingRepository;
import edu.rk.camel.jbiocpthb260706_phamdodinhphat.service.I_Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Service
public class BuildingServiceImpl implements I_Service {
    private final I_BuildingRepository buildingRepository;

    public BuildingServiceImpl(I_BuildingRepository buildingRepository) {
        this.buildingRepository = buildingRepository;
    }

//    -----------------------------------------------

    public Building getBuildingById(Long id) {
        return buildingRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy tòa nhà với ID: " + id));
    }

    public Building saveBuilding(BuildingRequest buildingRequest) {
        if (buildingRepository.existsByBuildingName(buildingRequest.getBuildingName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Tòa nhà với tên: " + buildingRequest.getBuildingName() + " đã tồn tại");
        }
        Building building = new Building();
        mapData(building, buildingRequest);
        return buildingRepository.save(building);
    }

//    public List<Building> getAllBuildings() {
//        return buildingRepository.findAll();
//    }

    public Page<Building> getAllBuildings(int page) {
        if (page < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Số trang không hợp lệ");

        };
        return buildingRepository.findAll(Pageable.ofSize(5).withPage(page));
    }


    public Building updateBuilding(Long id, BuildingRequest buildingRequest, MultipartFile file) {
        if (!buildingRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy tòa nhà với ID: " + id);
        }
        if (buildingRepository.existsByBuildingName(buildingRequest.getBuildingName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Tòa nhà với tên: " + buildingRequest.getBuildingName() + " đã tồn tại");
        }

        Building building = buildingRepository.findById(id).get();
        buildingRequest.setDesign(buildingRequest.getDesign());
        if (file != null && !file.isEmpty()){
            buildingRequest.setDesign(uploadImage(file));
        }
        mapData(building, buildingRequest);
        return buildingRepository.save(building);
    }

    public Building updateStatus(Long id, Short status) {
        Building building = buildingRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy tòa nhà với ID: " + id));
        if (status < 0 || status > 2 || status == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Trạng thái không hợp lệ");

        }if (building.getStatus() == 2) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Không thể thay đổi trạng thái của tòa nhà đã hoàn thành");
        }
        if (building.getStatus() == status) {
            return building;
        }
        building.setStatus(status);
        return buildingRepository.save(building);
    }

    public List<Building> searchByStatus(Short status) {
        if (status < 0 || status > 2 || status == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Trạng thái không hợp lệ");
        }
        return buildingRepository.findByStatus(status);
    }



    public List<Building> searchByName(String buildingName) {
        return buildingRepository.findByBuildingNameContainingIgnoreCase(buildingName);
    }



    public void mapData(Building building, BuildingRequest buildingRequest) {
        building.setBuildingName(buildingRequest.getBuildingName());
        building.setBuildingArea(buildingRequest.getBuildingArea());
        building.setAreaUnit(buildingRequest.getAreaUnit());
        building.setStartDate(buildingRequest.getStartDate());
        building.setTime(buildingRequest.getTime());
        building.setTimeUnit(buildingRequest.getTimeUnit());
        building.setDesign(buildingRequest.getDesign());
        building.setContent(buildingRequest.getContent());
    }

    @Override
    public String uploadImage(MultipartFile file) {
        String extension;
        if ("image/jpeg".equals(file.getContentType())) {
            extension = ".jpg";
        } else if ("image/png".equals(file.getContentType())) {
            extension = ".png";
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Định dạng file không hợp lệ. Chỉ chấp nhận định dạng JPEG hoặc PNG.");
        }
        try{
            Path uploadPath = Path.of("uploads");
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            String fileName = System.currentTimeMillis() + extension;
            Path filePath = uploadPath.resolve(fileName);
            file.transferTo(filePath.toFile());
            return "/uploads/" + fileName;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Lỗi khi tải lên file: " + e.getMessage());

        }
    }

}
