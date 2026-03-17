package com.jakewharton.rxbinding2.support.v7.widget;

import androidx.appcompat.widget.SearchView;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class SearchViewQueryTextChangeEventsObservable extends InitialValueObservable<SearchViewQueryTextEvent> {
    final SearchView IsEnabledMessageCompanion;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ SearchViewQueryTextEvent ColorUtils() {
        SearchView searchView = this.IsEnabledMessageCompanion;
        return SearchViewQueryTextEvent.IsEnabledMessageCompanion(searchView, searchView.getQuery(), false);
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super SearchViewQueryTextEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessageCompanion, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessageCompanion.setOnQueryTextListener(listener);
        }
    }

    final class Listener extends MainThreadDisposable implements SearchView.OnQueryTextListener {
        private final SearchView FlutterError;
        private final Observer<? super SearchViewQueryTextEvent> IsEnabledMessageCompanion;

        Listener(SearchView searchView, Observer<? super SearchViewQueryTextEvent> observer) {
            this.FlutterError = searchView;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public final boolean IsEnabledMessageCompanion(String str) {
            if (isDisposed()) {
                return false;
            }
            this.IsEnabledMessageCompanion.onNext(SearchViewQueryTextEvent.IsEnabledMessageCompanion(SearchViewQueryTextChangeEventsObservable.this.IsEnabledMessageCompanion, str, false));
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public final boolean ColorUtilsCompanion(String str) {
            if (isDisposed()) {
                return false;
            }
            this.IsEnabledMessageCompanion.onNext(SearchViewQueryTextEvent.IsEnabledMessageCompanion(SearchViewQueryTextChangeEventsObservable.this.IsEnabledMessageCompanion, SearchViewQueryTextChangeEventsObservable.this.IsEnabledMessageCompanion.getQuery(), true));
            return true;
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnQueryTextListener(null);
        }
    }
}
