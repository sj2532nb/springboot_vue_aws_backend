package com.dohui.user_service.domain.post.dto.entity;

import com.dohui.user_service.domain.user.User;
import com.dohui.user_service.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Post extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private int commentCount = 0;

    @Column(nullable = false)
    private int likeCount = 0;

    @Column(nullable = false)
    private int viewCount = 0;

    @Column(nullable = false)
    private boolean deleted = false;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Attachment> attachments = new ArrayList<>();

    @Column(nullable = false, columnDefinition = "boolean default false")
    private boolean isPrivate = false;

    @Builder
    public Post(User user, String title, String content, String username, boolean isPrivate) {
        this.user = user;
        this.title = title;
        this.content = content;
        this.username = username;
        this.commentCount = 0;
        this.isPrivate = isPrivate;
    }

    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public void increaseCommentCount() {
        this.commentCount++;
    }

    public void decreaseCommentCount() {
        this.commentCount--;
    }

    public void increaseLikeCount(){
        this.likeCount++;
    }

    public void decreaseLikeCount(){
        if (this.likeCount > 0){
            this.likeCount--;
        }
    }

    public void increaseViewCount(){
        this.viewCount++;
    }

    public void softDelete() {
        this.deleted = true;
    }

    // 공개 글이거나 작성자 본인이면 읽기 가능
    public boolean isReadableBy(Long viewerId) {
        return !isPrivate() || this.user.getId().equals(viewerId);
    }
}
