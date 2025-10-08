package co.spring.graphQL.entity.repository;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import co.spring.graphQL.entity.bo.Author;
import co.spring.graphQL.entity.bo.Category;
import co.spring.graphQL.entity.bo.Post;
import reactor.core.publisher.Flux;

@Repository
public class PostDAO {

    private final AuthorDAO authorDAO;

    private List<Post> POST = new ArrayList<>();

    @Autowired
    public PostDAO(AuthorDAO authorDAO){

        this.authorDAO = authorDAO;

        POST.add(new Post(1,"AI in health","Lorem Ipsum is simply dummy text of the printing and typesetting industry.",Category.PRIVATE,authorDAO.findById(1)));

        POST.add(new Post(2,"Java the best","Lorem Ipsum is simply dummy text of the printing and typesetting industry.",Category.PRIVATE,authorDAO.findById(1)));
        
        POST.add(new Post(3,"Python for IoT","Lorem Ipsum is simply dummy text of the printing and typesetting industry.",Category.PUBLIC,authorDAO.findById(2)));
    }

    public List<Post> getListPost(){
        return POST;
    }

    public Post findById(int id){
        return POST
            .stream()
            .filter(
                (post) -> post.getId() == id
            )
            .findFirst()
            .orElse(null);
    }

    public Post findByTitle(String title){
        return POST
            .stream()
            .filter(
                (post) -> post.getTitle().equals(title)
            )
            .findFirst()
            .orElse(null);
    }

    public List<Post> findByCategory(Category category){
        return POST
            .stream()
            .filter(
                (post) -> post.getCategory().name().equals(category.name())
            )
            .toList();
    }

    public List<Post> findByAuthor(Author author){
        return POST
            .stream()
            .filter(
                (post) -> post.getAuthor().getId() == author.getId()
            )
            .toList();
    }

    public Post add(Post post){
        if(POST.add(post))
            return post;
        else
            return null;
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
