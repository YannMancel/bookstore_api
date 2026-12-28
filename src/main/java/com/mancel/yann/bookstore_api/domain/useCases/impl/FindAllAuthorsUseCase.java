package com.mancel.yann.bookstore_api.domain.useCases.impl;

import com.mancel.yann.bookstore_api.domain.models.AuthorModel;
import com.mancel.yann.bookstore_api.domain.repositories.AuthorRepository;
import com.mancel.yann.bookstore_api.domain.useCases.FindAllUseCase;

import java.util.List;

public class FindAllAuthorsUseCase implements FindAllUseCase<AuthorModel> {
    private final AuthorRepository authorRepository;

    public FindAllAuthorsUseCase(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public List<AuthorModel> execute() {
        return authorRepository.findAll();
    }
}
