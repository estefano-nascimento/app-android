package com.jakewharton.rxbinding2.widget;

import android.widget.SearchView;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class SearchViewQueryTextChangeEventsObservable extends InitialValueObservable<SearchViewQueryTextEvent> {
    private final SearchView IsEnabledMessage;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ SearchViewQueryTextEvent ColorUtils() {
        SearchView searchView = this.IsEnabledMessage;
        return SearchViewQueryTextEvent.IsEnabledMessage(searchView, searchView.getQuery(), false);
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super SearchViewQueryTextEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessage, observer);
            this.IsEnabledMessage.setOnQueryTextListener(listener);
            observer.onSubscribe(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements SearchView.OnQueryTextListener {
        private final Observer<? super SearchViewQueryTextEvent> ColorUtilsCompanion;
        private final SearchView IsEnabledMessage;

        Listener(SearchView searchView, Observer<? super SearchViewQueryTextEvent> observer) {
            this.IsEnabledMessage = searchView;
            this.ColorUtilsCompanion = observer;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public final boolean onQueryTextChange(String str) {
            if (isDisposed()) {
                return false;
            }
            this.ColorUtilsCompanion.onNext(SearchViewQueryTextEvent.IsEnabledMessage(this.IsEnabledMessage, str, false));
            return true;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public final boolean onQueryTextSubmit(String str) {
            if (isDisposed()) {
                return false;
            }
            this.ColorUtilsCompanion.onNext(SearchViewQueryTextEvent.IsEnabledMessage(this.IsEnabledMessage, str, true));
            return true;
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessage.setOnQueryTextListener(null);
        }
    }
}
