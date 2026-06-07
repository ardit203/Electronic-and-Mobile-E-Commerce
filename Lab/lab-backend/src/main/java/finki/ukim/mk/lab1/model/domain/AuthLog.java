package finki.ukim.mk.lab1.model.domain;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "auth_logs")
public class AuthLog extends BaseEntity {
    String username;
    String token;
    Date issuedAt;
    Date expiredAt;
}
