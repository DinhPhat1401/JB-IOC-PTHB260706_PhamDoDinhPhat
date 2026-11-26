package edu.rk.camel.jbiocpthb260706_phamdodinhphat.repository;

import edu.rk.camel.jbiocpthb260706_phamdodinhphat.entity.Building;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface I_BuildingRepository extends JpaRepository<Building, Long> {

    boolean existsByBuildingName(@NotBlank(message = "Tên tòa nhà không được rỗng") @Size(max = 100, message = "Tên tòa nhà tối đa 100 ký tự") String buildingName);

    List<Building> findByStatus(Short status);

    List<Building> findByBuildingNameContainingIgnoreCase(String buildingName);
}
