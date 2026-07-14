package ioc.session08.bookmanagementproject.controller;

import ioc.session08.bookmanagementproject.common.response.ApiResponse;
import ioc.session08.bookmanagementproject.dto.BookCreateDTO;
import ioc.session08.bookmanagementproject.dto.BookResponseDTO;
import ioc.session08.bookmanagementproject.dto.BookUpdateStockDTO;
import ioc.session08.bookmanagementproject.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BookResponseDTO>> createBook(@ModelAttribute BookCreateDTO dto) {
        BookResponseDTO responseData = bookService.createBook(dto);

        ApiResponse<BookResponseDTO> response = new ApiResponse<>(
                true,
                "Thêm mới sách thành công!",
                responseData,
                null,
                HttpStatus.CREATED
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<ApiResponse<BookResponseDTO>> updateBookStock(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto) {

        BookResponseDTO responseData = bookService.updateBookStock(id, dto);

        ApiResponse<BookResponseDTO> response = new ApiResponse<>(
                true,
                "Cập nhật số lượng tồn kho thành công!",
                responseData,
                null,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookResponseDTO>> getBookById(@PathVariable Long id) {
        BookResponseDTO responseData = bookService.getBookById(id);

        ApiResponse<BookResponseDTO> response = new ApiResponse<>(
                true,
                "Lấy thông tin chi tiết sách thành công!",
                responseData,
                null,
                HttpStatus.OK
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<BookResponseDTO>>> searchBooks(@RequestParam String keyword) {
        List<BookResponseDTO> responseData = bookService.searchBooks(keyword);

        ApiResponse<List<BookResponseDTO>> response = new ApiResponse<>(
                true,
                "Tìm kiếm danh sách sách thành công!",
                responseData,
                null,
                HttpStatus.OK
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}