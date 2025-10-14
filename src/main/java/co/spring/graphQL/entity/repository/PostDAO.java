package co.spring.graphQL.entity.repository;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.stereotype.Repository;

import co.spring.graphQL.entity.bo.Author;
import co.spring.graphQL.entity.bo.Category;
import co.spring.graphQL.entity.bo.Post;
import co.spring.graphQL.error.CreatedError;
import co.spring.graphQL.error.NotFoundError;
import reactor.core.publisher.Flux;

@Repository
public class PostDAO {

    private final AuthorDAO authorDAO;

    private List<Post> POST = new ArrayList<>();

    @Autowired
    public PostDAO(AuthorDAO authorDAO){

        this.authorDAO = authorDAO;

        POST.add(new Post(1,"AI in health","Lorem Ipsum is simply dummy text of the printing and typesetting industry.",Category.PRIVATE,authorDAO.findById(1),LocalDateTime.now()));

        POST.add(new Post(2,"Java the best","Lorem Ipsum is simply dummy text of the printing and typesetting industry.",Category.PRIVATE,authorDAO.findById(1),LocalDateTime.of(1994, 1, 5, 12, 30, 30)));
        
        POST.add(new Post(3,"Python for IoT","Lorem Ipsum is simply dummy text of the printing and typesetting industry.",Category.PUBLIC,authorDAO.findById(2),LocalDateTime.of(1994, 1, 5, 10, 30, 30)));
    }

    public List<Post> getListPost(){

        if(POST.isEmpty())
            throw new NotFoundError(ErrorType.NOT_FOUND.name(), "List post is empty", null);

        return POST;
    }

    public Post findById(int id){
        return POST
            .stream()
            .filter(
                (post) -> post.getId() == id
            )
            .findFirst()
            .orElseThrow(() -> new NotFoundError(ErrorType.NOT_FOUND.name(), "Post for id ("+id+") not found", null));
    }

    public Post findByTitle(String title){
        return POST
            .stream()
            .filter(
                (post) -> post.getTitle().equals(title)
            )
            .findFirst()
            .orElseThrow(() -> new NotFoundError(ErrorType.NOT_FOUND.name(), "Post for title ("+title+") not found", null));
    }

    public List<Post> findByCategory(Category category){

        List<Post> listPost = POST
            .stream()
            .filter(
                (post) -> post.getCategory().name().equals(category.name())
            )
            .toList();

        if(listPost.isEmpty())
            throw new NotFoundError(ErrorType.NOT_FOUND.name(), "List post for "+category.name()+" is empty", null);
        
        return listPost;
    }

    public List<Post> findByAuthor(Author author){

        List<Post> listPost = POST
            .stream()
            .filter(
                (post) -> post.getAuthor().getId() == author.getId()
            )
            .toList();

        if(listPost.isEmpty())
            throw new NotFoundError(ErrorType.NOT_FOUND.name(), "List post for "+author+" is empty", null);

        return listPost;
    }

    public List<Post> findByPublicationDate(LocalDateTime localDateTime){
        List<Post> listPost = POST
            .stream()
            .filter(
                (post) -> post.equals(localDateTime)
            )
            .toList();

        if(listPost.isEmpty())
            throw new NotFoundError(ErrorType.NOT_FOUND.name(), "List post for "+localDateTime+" is empty", null);
        
        return listPost;
    }

    public Post add(Post post){
        if(POST.add(post))
            return post;
        else
            throw new CreatedError(ErrorType.BAD_REQUEST.name(), "Post created for "+post+" not created", null);
    }    

    public Post update(int id,Post post){
        Post aPost = this.findById(id);
        return POST.set(POST.indexOf(aPost), post);
    }

    public Post delete(int id){
        Post post = this.findById(id);
        if(post != null)
            POST.remove(post);

        return post;
    }

    public Flux<Post> fetchPost() {
        return Flux.fromIterable(POST)
            .delayElements(Duration.ofSeconds(1));
    }

}
