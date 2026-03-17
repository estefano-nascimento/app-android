package com.google.firebase.firestore.core;

/* JADX INFO: loaded from: classes5.dex */
final class QueryView {
    private final Query query;
    private final int targetId;
    private final View view;

    QueryView(Query query, int i, View view) {
        this.query = query;
        this.targetId = i;
        this.view = view;
    }

    public final View getView() {
        return this.view;
    }

    public final int getTargetId() {
        return this.targetId;
    }

    public final Query getQuery() {
        return this.query;
    }
}
