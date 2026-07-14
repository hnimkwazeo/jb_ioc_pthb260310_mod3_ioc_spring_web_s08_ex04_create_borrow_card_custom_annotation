
package ioc.session08.bookmanagementproject.dto;

import ioc.session08.bookmanagementproject.validation.ExistingBookId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class BorrowCreateDTO {

    @NotBlank(message = "Tên người dùng không được để trống")
    private String username;

    @NotNull(message = "Mã sách không được để trống")
    @ExistingBookId
    private Long bookId;
}