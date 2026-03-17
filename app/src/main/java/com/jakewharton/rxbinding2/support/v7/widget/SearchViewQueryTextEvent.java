package com.jakewharton.rxbinding2.support.v7.widget;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes10.dex */
public abstract class SearchViewQueryTextEvent {
    public abstract CharSequence ColorUtils();

    public abstract boolean ColorUtilsCompanion();

    public abstract SearchView IsEnabledMessageCompanion();

    public static SearchViewQueryTextEvent IsEnabledMessageCompanion(SearchView searchView, CharSequence charSequence, boolean z) {
        return new AutoValue_SearchViewQueryTextEvent(searchView, charSequence, z);
    }

    SearchViewQueryTextEvent() {
    }
}
