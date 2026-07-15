package com.example.constructionscm.exception;

/** API が参照した業務データを特定できない場合に使用する例外。 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

