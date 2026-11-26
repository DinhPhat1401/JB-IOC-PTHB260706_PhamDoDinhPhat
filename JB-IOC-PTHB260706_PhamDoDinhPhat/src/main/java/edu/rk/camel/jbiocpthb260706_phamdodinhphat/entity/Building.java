package edu.rk.camel.jbiocpthb260706_phamdodinhphat.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Entity
@Table(name = "buildings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Building {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên tòa nhà không được rỗng")
    @Size(max = 100, message = "Tên tòa nhà tối đa 100 ký tự")
    @Column(name = "building_name", nullable = false, length = 100, unique = true)
    private String buildingName;

    @NotNull(message = "Diện tích xây dựng được rỗng")
    @Column(name = "building_area", nullable = false)
    private Double buildingArea;

    @NotBlank(message = "Đơn vị diện tích không được rỗng")
    @Size(max = 10, message = "Đơn vị diện tích tối đa 10 ký tự")
    @Column(name = "area_unit", nullable = false, length = 10)
    private String areaUnit;

    @NotNull(message = "Ngày khởi công không được để rỗng")
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @NotNull(message = "Thời gian xây dựng không được rỗng")
    @Column(name = "time", nullable = false)
    private Integer time;

    @NotBlank (message = "Đơn vị thời gian không được rỗng")
    @Size(max = 10, message = "Đơn vị thời gian tối đa 10 ký tự")
    @Column(name = "time_unit", nullable = false, length = 10)
    private String timeUnit;

    @NotBlank(message = "Đường dẫn xem ảnh bản thiết kế tòa nhà không được rỗng")
    @Size(max = 255, message = "Đường dẫn xem ảnh bản thiết kế tòa nhà tối đa 255 ký tự")
    @Column(name = "design", nullable = false, length = 255)
    private String design;

    @NotBlank(message = "Nội dung xây dựng tòa nhà không được rỗng")
    @Size(max = 255, message = "Nội dung xây dựng tòa nhà tối đa 255 ký tự")
    @Column(name = "content", nullable = false, length = 255)
    private String content;

    @NotNull (message = "Trạng thái tòa nhà không được rỗng")
    @Size(min = -1, max = 2, message = "Trạng thái tòa nhà chỉ nhận giá trị 0, 1 hoặc 2")
    @ColumnDefault("1")
    @Column(name = "status", nullable = false)
    private short  Status;

}
