package edu.rk.camel.jbiocpthb260706_phamdodinhphat.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BuildingRequest {
    @NotBlank(message = "Tên tòa nhà không được rỗng")
    @Size(max = 100, message = "Tên tòa nhà tối đa 100 ký tự")
    private String buildingName;

    @NotNull(message = "Diện tích xây dựng được rỗng")
    private Double buildingArea;

    @NotBlank(message = "Đơn vị diện tích không được rỗng")
    @Size(max = 10, message = "Đơn vị diện tích tối đa 10 ký tự")
    private String areaUnit;

    @NotNull(message = "Ngày khởi công không được để rỗng")
    private LocalDate startDate;

    @NotNull(message = "Thời gian xây dựng không được rỗng")
    private Integer time;

    @NotBlank (message = "Đơn vị thời gian không được rỗng")
    @Size(max = 10, message = "Đơn vị thời gian tối đa 10 ký tự")
    private String timeUnit;

    @NotBlank(message = "Đường dẫn xem ảnh bản thiết kế tòa nhà không được rỗng")
    @Size(max = 255, message = "Đường dẫn xem ảnh bản thiết kế tòa nhà tối đa 255 ký tự")
    private String design;

    @NotBlank(message = "Nội dung xây dựng tòa nhà không được rỗng")
    @Size(max = 255, message = "Nội dung xây dựng tòa nhà tối đa 255 ký tự")
    private String content;
}

