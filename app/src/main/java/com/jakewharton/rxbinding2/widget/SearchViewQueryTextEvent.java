package com.jakewharton.rxbinding2.widget;

import android.widget.SearchView;

/* JADX INFO: loaded from: classes10.dex */
public abstract class SearchViewQueryTextEvent {
    public abstract SearchView ColorUtils();

    public abstract CharSequence FlutterError();

    public abstract boolean IsEnabledMessage();

    public static SearchViewQueryTextEvent IsEnabledMessage(SearchView searchView, CharSequence charSequence, boolean z) {
        return new AutoValue_SearchViewQueryTextEvent(searchView, charSequence, z);
    }

    SearchViewQueryTextEvent() {
    }
}
