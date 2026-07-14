package ioc.session08.bookmanagementproject.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "borrows")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Borrow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @Column(name = "book_id")
    private Long bookId;
}