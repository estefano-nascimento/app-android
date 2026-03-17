package com.google.firebase.firestore.auth;

/* JADX INFO: loaded from: classes10.dex */
public final class Token {
    private final User user;
    private final String value;

    public Token(String str, User user) {
        this.value = str;
        this.user = user;
    }

    public final String getValue() {
        return this.value;
    }

    public final User getUser() {
        return this.user;
    }
}
