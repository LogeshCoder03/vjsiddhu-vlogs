package com.teachhub.backend.repositories;

import com.teachhub.backend.entities.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post,Long> {
    @Query("""
SELECT DISTINCT p
FROM Post p
LEFT JOIN FETCH p.comments c
LEFT JOIN FETCH c.user
""")
    Page<Post> findAllPostsWithComments(Pageable pageable);
}
