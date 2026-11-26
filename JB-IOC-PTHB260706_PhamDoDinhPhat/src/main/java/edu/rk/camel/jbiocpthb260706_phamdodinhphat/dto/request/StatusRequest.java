package edu.rk.camel.jbiocpthb260706_phamdodinhphat.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StatusRequest {
    @NotNull(message = "Trạng thái tòa nhà không được rỗng")
    @Size(min = -1, max = 2, message = "Trạng thái tòa nhà chỉ nhận giá trị 0, 1 hoặc 2")
    @ColumnDefault("1")
    private Short status;
}
