package co.spring.graphQL.service;

import java.time.LocalDateTime;
import java.util.List;
import graphql.schema.GraphQLScalarType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.spring.graphQL.entity.bo.Author;
import co.spring.graphQL.entity.bo.Category;
import co.spring.graphQL.entity.bo.Post;
import co.spring.graphQL.entity.repository.PostDAO;
import reactor.core.publisher.Flux;

@Service
public class PostServ {

    private final GraphQLScalarType localDateTime;

    @Autowired
    private PostDAO postDAO;

    PostServ(GraphQLScalarType localDateTime) {
        this.localDateTime = localDateTime;
    }

    public List<Post> getListPost(){
        return postDAO.getListPost();
    }

    public Post findById(int id){
        return postDAO.findById(id);
    }

    public Post findByTitle(String title){
        return postDAO.findByTitle(title);
    }
    
    public List<Post> findByCategory(Category category){
        return postDAO.findByCategory(category);
    }

    public List<Post> findByAuthor(Author author){
        return postDAO.findByAuthor(author);
    }

    public List<Post> findByPublicationDate(LocalDateTime localDateTime){
        return postDAO.findByPublicationDate(localDateTime);
    }

    public Post add(Post post){
        return postDAO.add(post);
    }

    public Post update(int id,Post post){
        return postDAO.update(id, post);
    }

    public Post delete(int id){
        return postDAO.delete(id);
    }

    public Flux<Post> fetchPost() {
        return postDAO.fetchPost();
    }

}
