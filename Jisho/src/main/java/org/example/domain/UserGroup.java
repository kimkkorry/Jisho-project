package org.example.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "word_table") // DB에 생성될 테이블 이름을 지정합니다
@Getter // 각 필드의 getter 메서드를 자동으로 생성해줍니다
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 기본 생성자를 안전하게 생성합니다
@AllArgsConstructor // 빌더 패턴 사용을 위한 모든 필드 생성자
@Builder // 객체 생성을 편리하게 해주는 빌더 패턴 적용

public class UserGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userGroupId")
    private Long userGroupId;

    @Column(name="groupDate")
    private LocalDateTime groupDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "groupId")
    private Group group;


}
