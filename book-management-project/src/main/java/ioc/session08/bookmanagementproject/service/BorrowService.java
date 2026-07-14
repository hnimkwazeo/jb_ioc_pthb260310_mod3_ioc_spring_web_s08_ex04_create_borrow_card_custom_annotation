
package ioc.session08.bookmanagementproject.service;

import ioc.session08.bookmanagementproject.dto.BorrowCreateDTO;
import ioc.session08.bookmanagementproject.entity.Borrow;
import ioc.session08.bookmanagementproject.repository.BorrowRepository;
import org.springframework.stereotype.Service;

@Service
public class BorrowService {

    private final BorrowRepository borrowRepository;

    public BorrowService(BorrowRepository borrowRepository) {
        this.borrowRepository = borrowRepository;
    }

    public Borrow createBorrow(BorrowCreateDTO dto) {
        Borrow borrow = new Borrow();
        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        return borrowRepository.save(borrow);
    }
}