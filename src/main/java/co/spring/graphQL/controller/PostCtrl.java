package co.spring.graphQL.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.stereotype.Controller;

import co.spring.graphQL.entity.bo.Author;
import co.spring.graphQL.entity.bo.Category;
import co.spring.graphQL.entity.bo.Post;
import co.spring.graphQL.entity.dto.PostInput;
import co.spring.graphQL.service.AuthorServ;
import co.spring.graphQL.service.PostServ;
import reactor.core.publisher.Flux;

@Controller
public class PostCtrl {

    @Autowired
    private PostServ postServ;

    @Autowired
    private AuthorServ authorServ;

    @QueryMapping
    public List<Post> getListPost(){
        return postServ.getListPost();
    }

    @QueryMapping(value = "findPostById")
    public Post findById(@Argument Integer id){
        return postServ.findById(id);
    }

    @QueryMapping(value = "findPostByTitle")
    public Post findByTitle(@Argument String title){
        return postServ.findByTitle(title);
    }

    @QueryMapping(value = "findPostByCategory")
    public List<Post> findByCategory(@Argument String category){   

        Category aCategory = Category.valueOf(category.toUpperCase());        
        return postServ.findByCategory(aCategory);
    
    }

    @QueryMapping(value = "findPostByPublicationDate")
    public List<Post> findByPublicationDate(@Argument LocalDateTime publicationDate){
        return postServ.findByPublicationDate(publicationDate);
    }

    @MutationMapping(value = "addPost")
    public Post add(@Argument PostInput post){

        Author author = authorServ.findById(post.author());
        return postServ.add(new Post(post.id(), post.title(), post.text(), post.category(), author, post.publicationDate()));

    }

    @MutationMapping(value = "updatePost")
    public Post update(@Argument int id, @Argument PostInput post){
        
        Author author = authorServ.findById(post.author());
        return postServ.update(id, new Post(post.id(), post.title(), post.text(), post.category(), author, post.publicationDate()));

    }

    @MutationMapping(value = "deletePost")
    public Post delete(@Argument int id){
        return postServ.delete(id);
    }

    @SubscriptionMapping(value = "fetchPost")
    public Flux<Post> fetchPost(){

        Flux<Post> fluxPost = postServ.fetchPost();
        System.out.println("Post "+fluxPost.blockFirst().getTitle());

        return fluxPost;

    }

}
