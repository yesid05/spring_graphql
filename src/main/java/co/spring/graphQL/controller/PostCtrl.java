package co.spring.graphQL.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import co.spring.graphQL.entity.bo.Category;
import co.spring.graphQL.entity.bo.Post;
import co.spring.graphQL.service.PostServ;

@Controller
public class PostCtrl {

    @Autowired
    private PostServ postServ;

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

    public Post add(Post post){
        return postServ.add(post);
    }

    public Post update(int id, Post post){
        return postServ.update(id, post);
    }

    public Post delete(int id){
        return postServ.delete(id);
    }

}
