package ioc.session08.bookmanagementproject.common.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse<T> {
    private T error;
    private String path;
    private LocalDateTime createdAt;
}