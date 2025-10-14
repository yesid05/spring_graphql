package co.spring.graphQL.entity.dto;

import java.time.LocalDateTime;

import co.spring.graphQL.entity.bo.Category;

public record PostInput(int id,String title,String text,Category category,int author,LocalDateTime publicationDate) {}
