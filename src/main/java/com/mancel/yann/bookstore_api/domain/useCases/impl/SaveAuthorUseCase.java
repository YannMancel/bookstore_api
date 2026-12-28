package com.mancel.yann.bookstore_api.domain.useCases.impl;

import com.mancel.yann.bookstore_api.domain.delegates.TransactionDelegate;
import com.mancel.yann.bookstore_api.domain.models.AuthorModel;
import com.mancel.yann.bookstore_api.domain.exceptions.DomainException;
import com.mancel.yann.bookstore_api.domain.exceptions.TransactionException;
import com.mancel.yann.bookstore_api.domain.repositories.AuthorRepository;
import com.mancel.yann.bookstore_api.domain.useCases.SaveUseCase;

public class SaveAuthorUseCase implements SaveUseCase<AuthorModel> {
    private final TransactionDelegate transactionDelegate;
    private final AuthorRepository authorRepository;

    public SaveAuthorUseCase(TransactionDelegate transactionDelegate,
                             AuthorRepository authorRepository) {
        this.transactionDelegate = transactionDelegate;
        this.authorRepository = authorRepository;
    }

    @Override
    public AuthorModel execute(AuthorModel transientModel) {
        try {
            return transactionDelegate.execute(() -> {
                transientModel.validOrThrow();
                return authorRepository.save(transientModel);
            });
        } catch (DomainException exception) {
            throw exception;
        } catch (Exception exception) {
            throw new TransactionException(exception.getMessage(), exception);
        }
    }
}
