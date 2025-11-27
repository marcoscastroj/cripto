package com.unifacisa.cripto.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "matches")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "player_move", nullable = false)
    private String playerMove;

    @Column(name = "cpu_move", nullable = false)
    private String cpuMove;

    @Column(nullable = false)
    private String result;

    @JdbcTypeCode(SqlTypes.VARBINARY)
    @Column(name = "encrypted_note")
    private byte[] encryptedNote; // AES

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
