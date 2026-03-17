package com.jakewharton.rxbinding2.support.v7.widget;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_SearchViewQueryTextEvent extends SearchViewQueryTextEvent {
    private final boolean ColorUtils;
    private final SearchView ColorUtilsCompanion;
    private final CharSequence IsEnabledMessage;

    AutoValue_SearchViewQueryTextEvent(SearchView searchView, CharSequence charSequence, boolean z) {
        if (searchView == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtilsCompanion = searchView;
        if (charSequence == null) {
            throw new NullPointerException("Null queryText");
        }
        this.IsEnabledMessage = charSequence;
        this.ColorUtils = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchViewQueryTextEvent{view=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", queryText=");
        sb.append((Object) this.IsEnabledMessage);
        sb.append(", isSubmitted=");
        sb.append(this.ColorUtils);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SearchViewQueryTextEvent)) {
            return false;
        }
        SearchViewQueryTextEvent searchViewQueryTextEvent = (SearchViewQueryTextEvent) obj;
        return this.ColorUtilsCompanion.equals(searchViewQueryTextEvent.IsEnabledMessageCompanion()) && this.IsEnabledMessage.equals(searchViewQueryTextEvent.ColorUtils()) && this.ColorUtils == searchViewQueryTextEvent.ColorUtilsCompanion();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        return ((((iHashCode ^ 1000003) * 1000003) ^ this.IsEnabledMessage.hashCode()) * 1000003) ^ (this.ColorUtils ? 1231 : 1237);
    }

    @Override // com.jakewharton.rxbinding2.support.v7.widget.SearchViewQueryTextEvent
    public final SearchView IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.support.v7.widget.SearchViewQueryTextEvent
    public final CharSequence ColorUtils() {
        return this.IsEnabledMessage;
    }

    @Override // com.jakewharton.rxbinding2.support.v7.widget.SearchViewQueryTextEvent
    public final boolean ColorUtilsCompanion() {
        return this.ColorUtils;
    }
}
