package org.example.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "word_table") // DB에 생성될 테이블 이름을 지정합니다
@Getter // 각 필드의 getter 메서드를 자동으로 생성해줍니다
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 기본 생성자를 안전하게 생성합니다
@AllArgsConstructor // 빌더 패턴 사용을 위한 모든 필드 생성자
@Builder // 객체 생성을 편리하게 해주는 빌더 패턴 적용

public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "groupId")
    private Long groupId;

    @Column(name = "groupName", nullable = false)
    private String groupName;

    @Column(name = "groupMemo")
    private String groupMemo;

    // 🔥 포린키(FK) 설정 포인트!
    // @ManyToOne: 그룹(Many)은 유저(One) 한 명에게 속함
    // @JoinColumn: 실제 DB 테이블에 생성될 포린키 컬럼 이름을 지정
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId") // DB에 user_id라는 이름으로 FK 컬럼이 생김
    private User creator; // 유저 ID 번호가 아니라 User 객체 자체를 연결합니다!

}
