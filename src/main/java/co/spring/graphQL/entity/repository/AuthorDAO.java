package co.spring.graphQL.entity.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import co.spring.graphQL.entity.bo.Author;

@Repository
public class AuthorDAO {

    private List<Author> AUTHOR = new ArrayList<>();

    public AuthorDAO(){
        AUTHOR.add(new Author(1, "Miguel de Cervantes"));
        AUTHOR.add(new Author(2, "William Shakespeare"));
        AUTHOR.add(new Author(3, "Julio Verne"));
    }

    public List<Author> getListAuthor(){
        return AUTHOR;
    }

    public Author findById(int id){
        return AUTHOR
            .stream()
            .filter(
                (author) -> author.getId() == id
            )
            .findFirst()
            .orElse(null);
    }

    public Author findByName(String name){
        return AUTHOR
            .stream()
            .filter(
                (author) -> author.getName().equals(name)
            )
            .findFirst()
            .orElse(null);
    }

    public Author add(Author author){
        if(AUTHOR.add(author))
            return author;
        else
            return null;
    }

    public Author update(int id, Author author){
        Author aAuthor = this.findById(id);
        return AUTHOR.set(AUTHOR.indexOf(aAuthor), author);
    }

    public Author delete(int id){
        Author author = this.findById(id);
        if(author != null)
            AUTHOR.remove(author);
        
        return author;
    }

}
