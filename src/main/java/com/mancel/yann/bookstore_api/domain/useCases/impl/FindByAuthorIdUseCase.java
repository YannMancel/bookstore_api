package com.mancel.yann.bookstore_api.domain.useCases.impl;

import com.mancel.yann.bookstore_api.domain.models.AuthorModel;
import com.mancel.yann.bookstore_api.domain.exceptions.EntityNotFoundException;
import com.mancel.yann.bookstore_api.domain.repositories.AuthorRepository;
import com.mancel.yann.bookstore_api.domain.useCases.FindByIdUseCase;

import java.text.MessageFormat;
import java.util.UUID;

public class FindByAuthorIdUseCase implements FindByIdUseCase<AuthorModel> {
    private final AuthorRepository authorRepository;

    public FindByAuthorIdUseCase(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public AuthorModel execute(UUID id) {
        return authorRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        MessageFormat.format("Author is not found with {0}", id.toString())));
    }
}
