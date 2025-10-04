package co.spring.graphQL.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import co.spring.graphQL.entity.bo.Author;
import co.spring.graphQL.entity.bo.Post;
import co.spring.graphQL.service.AuthorServ;
import co.spring.graphQL.service.PostServ;

@Controller
public class AuthorCtrl {

    @Autowired
    private AuthorServ authorServ;

    @Autowired
    private PostServ postServ;

    @QueryMapping
    public List<Author> getListAuthor(){
        return authorServ.getListAuthor();
    }

    @QueryMapping(value = "findAuthorById")
    public Author findById(@Argument Integer id){
        return authorServ.findById(id);
    }

    @QueryMapping(value = "findAuthorByName")
    public Author findByName(@Argument String name){
        return authorServ.findByName(name);
    }

    @SchemaMapping(typeName = "Author", field = "post")
    public List<Post> findPostByAuthor(Author author){
        return postServ.findByAuthor(author);
    }

    public Author add(Author author){
        return authorServ.add(author);
    }

    public Author update(int id, Author author){
        return authorServ.update(id, author);
    }

    public Author delete(int id){
        return authorServ.delete(id);
    }


}
