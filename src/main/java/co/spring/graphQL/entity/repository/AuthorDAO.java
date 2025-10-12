package co.spring.graphQL.entity.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.graphql.execution.ErrorType;
import org.springframework.stereotype.Repository;

import co.spring.graphQL.entity.bo.Author;
import co.spring.graphQL.error.CreatedError;
import co.spring.graphQL.error.NotFoundError;

@Repository
public class AuthorDAO {

    private List<Author> AUTHOR = new ArrayList<>();

    public AuthorDAO(){
        AUTHOR.add(new Author(1, "Miguel de Cervantes"));
        AUTHOR.add(new Author(2, "William Shakespeare"));
        AUTHOR.add(new Author(3, "Julio Verne"));
    }

    public List<Author> getListAuthor(){

        if(AUTHOR.isEmpty())
            throw new NotFoundError(ErrorType.NOT_FOUND.name(), "List author is empty", null);

        return AUTHOR;
    }

    public Author findById(int id){
        return AUTHOR
            .stream()
            .filter(
                (author) -> author.getId() == id
            )
            .findFirst()
            .orElseThrow(() -> new NotFoundError(ErrorType.NOT_FOUND.name(),"Author for ("+id+") not found.",null));
    }

    public Author findByName(String name){
        return AUTHOR
            .stream()
            .filter(
                (author) -> author.getName().equals(name)
            )
            .findFirst()
            .orElseThrow(() -> new NotFoundError(ErrorType.NOT_FOUND.name(), "Author for ("+name+") not found", null));
    }

    public Author add(Author author){
        if(AUTHOR.add(author))
            return author;
        else
            throw new CreatedError(ErrorType.BAD_REQUEST.name(), "Author created for "+author+" not created", null);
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
