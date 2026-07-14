
package ioc.session08.bookmanagementproject.controller;

import ioc.session08.bookmanagementproject.common.response.ApiResponse;
import ioc.session08.bookmanagementproject.dto.BorrowCreateDTO;
import ioc.session08.bookmanagementproject.entity.Borrow;
import ioc.session08.bookmanagementproject.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Borrow>> createBorrow(@Valid @RequestBody BorrowCreateDTO dto) {
        Borrow savedBorrow = borrowService.createBorrow(dto);

        ApiResponse<Borrow> response = new ApiResponse<>(
                true,
                "Tạo phiếu mượn sách thành công!",
                savedBorrow,
                null,
                HttpStatus.CREATED
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}