package co.spring.graphQL.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import co.spring.graphQL.entity.bo.Author;
import co.spring.graphQL.entity.bo.Post;
import co.spring.graphQL.entity.dto.AuthorInput;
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

    @MutationMapping(value = "addAuthor")
    public Author add(@Argument AuthorInput author){
        return authorServ.add(new Author(author.id(), author.name()));
    }

    @MutationMapping(value = "updateAuthor")
    public Author update(@Argument int id, @Argument AuthorInput author){
        return authorServ.update(id, new Author(author.id(), author.name()));
    }

    @MutationMapping(value = "deleteAuthor")
    public Author delete(@Argument int id){
        return authorServ.delete(id);
    }


}
