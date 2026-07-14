
package ioc.session08.bookmanagementproject.repository;

import ioc.session08.bookmanagementproject.entity.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BorrowRepository extends JpaRepository<Borrow, Long> {
}