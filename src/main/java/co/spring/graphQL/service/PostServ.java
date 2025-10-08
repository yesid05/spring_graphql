package co.spring.graphQL.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.spring.graphQL.entity.bo.Author;
import co.spring.graphQL.entity.bo.Category;
import co.spring.graphQL.entity.bo.Post;
import co.spring.graphQL.entity.repository.PostDAO;
import reactor.core.publisher.Flux;

@Service
public class PostServ {

    @Autowired
    private PostDAO postDAO;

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
