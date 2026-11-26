package edu.rk.camel.jbiocpthb260706_phamdodinhphat.controller;

import edu.rk.camel.jbiocpthb260706_phamdodinhphat.dto.request.BuildingRequest;
import edu.rk.camel.jbiocpthb260706_phamdodinhphat.dto.request.StatusRequest;
import edu.rk.camel.jbiocpthb260706_phamdodinhphat.dto.response.ApiResponse;
import edu.rk.camel.jbiocpthb260706_phamdodinhphat.service.impl.BuildingServiceImpl;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/buildings")
@RequiredArgsConstructor
public class BuildingController {
    private final BuildingServiceImpl buildingService;
// Lấy danh sách tòa nhà
    @GetMapping
    public ResponseEntity<?> findAllBuildings(@RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Lấy danh sách tòa nhà thành công",
                buildingService.getAllBuildings(page),
                null,
                200));

    }


    @GetMapping("/{id}")
    public ResponseEntity<?> findBuildingById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Lấy thông tin tòa nhà thành công",
                buildingService.getBuildingById(id),
                null,
                200));
    }



    @PostMapping
    public ResponseEntity<?> saveBuilding(@Valid @RequestBody BuildingRequest buildingRequest) {
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Thêm tòa nhà thành công",
                buildingService.saveBuilding(buildingRequest),
                null,
                200));

    }

//    Cập nhật thông tin tòa nhà theo ID

    @PutMapping(value = "/{id}" , consumes = {"multipart/form-data"})
    public ResponseEntity<?> updateBuilding(@PathVariable Long id,
                                            @Valid @ModelAttribute BuildingRequest buildingRequest,
                                            @RequestParam(required = false, value = "file") MultipartFile file) {
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Cập nhật tòa nhà thành công",
                buildingService.updateBuilding(id, buildingRequest, file),
                null,
                200));
    }

//    Cập nhật trạng thái tòa nhà theo ID
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateBuildingStatus(@PathVariable Long id, @Valid @RequestBody StatusRequest statusRequest) {
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Cập nhật trạng thái tòa nhà thành công",
                buildingService.updateStatus(id, statusRequest.getStatus()),
                null,
                200));
    }

    @GetMapping("/search/name")
    public ResponseEntity<?> searchBuildingsByName(@RequestParam String name) {
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Tìm kiếm tòa nhà theo tên thành công",
                buildingService.searchByName(name),
                null,
                200));
    }

    @GetMapping("/search/status")
    public ResponseEntity<?> searchBuildingsByStatus(@RequestParam @Pattern(regexp = "0|1|2", message = "Trạng thái tòa nhà chỉ nhận giá trị 0, 1 hoặc 2") short status) {
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Tìm kiếm tòa nhà theo trạng thái thành công",
                buildingService.searchByStatus(status),
                null,
                200));
    }


}