package org.example.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "word_table") // DB에 생성될 테이블 이름을 지정합니다
@Getter // 각 필드의 getter 메서드를 자동으로 생성해줍니다
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 기본 생성자를 안전하게 생성합니다
@AllArgsConstructor // 빌더 패턴 사용을 위한 모든 필드 생성자
@Builder // 객체 생성을 편리하게 해주는 빌더 패턴 적용
public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="wordId")
    private Long wordId;

    @Column(name="kanji")
    private String kanji;

    @Column(name = "katakana")
    private String katakana;

    @Column(name = "hiragana")
    private String hiragana;

    @Column(name="koreanMean")
    private String koreanMean;

    @Column(name = "exampleSentence")
    private String exampleSentence;

    @Column(name="exampleKorean")
    private String exampleKorean;

    @Column(name = "synonyms")
    private String synonyms;

    @Column(name = "antonyms")
    private String antonyms;

    @Column(name = "wordMemo")
    private String wordMemo;

    @Column(name="remember")
    private Boolean remember;

}
