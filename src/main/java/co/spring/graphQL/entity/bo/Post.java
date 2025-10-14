package co.spring.graphQL.entity.bo;

import java.time.LocalDateTime;

public class Post {

    private int id;

    private String title;

    private String text;

    private Category category;

    private Author author;

    private LocalDateTime publicationDate;

    public Post(){}

    public Post(int id, String title, String text, Category category, Author author, LocalDateTime publicationDate) {
        this.id = id;
        this.title = title;
        this.text = text;
        this.category = category;
        this.author = author;
        this.publicationDate = publicationDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setCategory(Category category){
        this.category = category;
    }

    public Category getCategory(){
        return category;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public LocalDateTime getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDateTime publicationDate) {
        this.publicationDate = publicationDate;
    }

    @Override
    public boolean equals(Object obj) {

        boolean isEquals = false;

        if(obj instanceof LocalDateTime localDateTime){
            if((localDateTime.getYear() == publicationDate.getYear()) && (localDateTime.getMonthValue() == publicationDate.getMonthValue()) && (localDateTime.getDayOfMonth() == publicationDate.getDayOfMonth()))
                isEquals = true;
        }

        return isEquals;
    }

    @Override
    public String toString() {
        return "Post [id=" + id + ", title=" + title + ", text=" + text + ", category=" + category + ", author="
                + author + ", publicationDate=" + publicationDate + "]";
    }

}
