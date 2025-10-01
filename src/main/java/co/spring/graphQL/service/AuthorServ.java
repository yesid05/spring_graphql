package co.spring.graphQL.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.spring.graphQL.entity.bo.Author;
import co.spring.graphQL.entity.repository.AuthorDAO;

@Service
public class AuthorServ {

    @Autowired
    private AuthorDAO authorDAO;

    public List<Author> getListAuthor(){
        return authorDAO.getListAuthor();
    }

    public Author findById(int id){
        return authorDAO.findById(id);
    }

    public Author findByName(String name){
        return authorDAO.findByName(name);
    }

    public Author add(Author author){
        return authorDAO.add(author);
    }

    public Author update(int id, Author author){
        return authorDAO.update(id, author);
    }

    public Author delete(int id){
        return authorDAO.delete(id);
    }

}
