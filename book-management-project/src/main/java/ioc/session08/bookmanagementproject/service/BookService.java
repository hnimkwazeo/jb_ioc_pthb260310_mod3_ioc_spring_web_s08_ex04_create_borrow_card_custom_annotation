package ioc.session08.bookmanagementproject.service;

import ioc.session08.bookmanagementproject.dto.BookCreateDTO;
import ioc.session08.bookmanagementproject.dto.BookResponseDTO; // Import DTO mới
import ioc.session08.bookmanagementproject.dto.BookUpdateStockDTO;
import ioc.session08.bookmanagementproject.entity.Book;
import ioc.session08.bookmanagementproject.exception.ResourceNotFoundException;
import ioc.session08.bookmanagementproject.repository.BookRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;

    @Value("${upload.path:uploads/}")
    private String uploadPath;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookResponseDTO createBook(BookCreateDTO dto) {
        String savedFileName = null;

        if (dto.getCoverImage() != null && !dto.getCoverImage().isEmpty()) {
            MultipartFile file = dto.getCoverImage();
            try {
                Path root = Paths.get(uploadPath);
                if (!Files.exists(root)) {
                    Files.createDirectories(root);
                }
                savedFileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
                Files.copy(file.getInputStream(), root.resolve(savedFileName), StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                throw new RuntimeException("Lỗi lưu file ảnh: " + e.getMessage());
            }
        }

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setStock(dto.getStock());
        book.setCoverUrl(savedFileName);

        Book savedBook = bookRepository.save(book);

        BookResponseDTO responseDTO = new BookResponseDTO();
        responseDTO.setId(savedBook.getId());
        responseDTO.setTitle(savedBook.getTitle());
        responseDTO.setAuthor(savedBook.getAuthor());
        responseDTO.setStock(savedBook.getStock());
        responseDTO.setCoverUrl(savedBook.getCoverUrl());

        return responseDTO;
    }

    public BookResponseDTO updateBookStock(Long id, BookUpdateStockDTO dto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy cuốn sách với ID: " + id));

        book.setStock(dto.getStock());

        Book updatedBook = bookRepository.save(book);

        BookResponseDTO responseDTO = new BookResponseDTO();
        responseDTO.setId(updatedBook.getId());
        responseDTO.setTitle(updatedBook.getTitle());
        responseDTO.setAuthor(updatedBook.getAuthor());
        responseDTO.setStock(updatedBook.getStock());
        responseDTO.setCoverUrl(updatedBook.getCoverUrl());

        return responseDTO;
    }

    public BookResponseDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy cuốn sách với ID: " + id));

        return new BookResponseDTO(book.getId(), book.getTitle(), book.getAuthor(), book.getStock(), book.getCoverUrl());
    }

    public List<BookResponseDTO> searchBooks(String keyword) {
        List<Book> books = bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(keyword, keyword);

        return books.stream()
                .map(book -> new BookResponseDTO(book.getId(), book.getTitle(), book.getAuthor(), book.getStock(), book.getCoverUrl()))
                .collect(Collectors.toList());
    }
}