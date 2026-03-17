package com.google.firebase.firestore.remote;

/* JADX INFO: loaded from: classes5.dex */
public final class ExistenceFilter {
    private final int count;

    public ExistenceFilter(int i) {
        this.count = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExistenceFilter{count=");
        sb.append(this.count);
        sb.append('}');
        return sb.toString();
    }

    public final int getCount() {
        return this.count;
    }
}
