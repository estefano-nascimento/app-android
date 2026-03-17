package com.jakewharton.rxbinding2.widget;

import android.widget.SearchView;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_SearchViewQueryTextEvent extends SearchViewQueryTextEvent {
    private final SearchView ColorUtilsCompanion;
    private final boolean FlutterError;
    private final CharSequence IsEnabledMessageCompanion;

    AutoValue_SearchViewQueryTextEvent(SearchView searchView, CharSequence charSequence, boolean z) {
        if (searchView == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtilsCompanion = searchView;
        if (charSequence == null) {
            throw new NullPointerException("Null queryText");
        }
        this.IsEnabledMessageCompanion = charSequence;
        this.FlutterError = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchViewQueryTextEvent{view=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", queryText=");
        sb.append((Object) this.IsEnabledMessageCompanion);
        sb.append(", isSubmitted=");
        sb.append(this.FlutterError);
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
        return this.ColorUtilsCompanion.equals(searchViewQueryTextEvent.ColorUtils()) && this.IsEnabledMessageCompanion.equals(searchViewQueryTextEvent.FlutterError()) && this.FlutterError == searchViewQueryTextEvent.IsEnabledMessage();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        return ((((iHashCode ^ 1000003) * 1000003) ^ this.IsEnabledMessageCompanion.hashCode()) * 1000003) ^ (this.FlutterError ? 1231 : 1237);
    }

    @Override // com.jakewharton.rxbinding2.widget.SearchViewQueryTextEvent
    public final SearchView ColorUtils() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.SearchViewQueryTextEvent
    public final CharSequence FlutterError() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.SearchViewQueryTextEvent
    public final boolean IsEnabledMessage() {
        return this.FlutterError;
    }
}
