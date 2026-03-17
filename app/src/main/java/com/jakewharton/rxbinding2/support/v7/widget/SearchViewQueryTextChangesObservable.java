package com.jakewharton.rxbinding2.support.v7.widget;

import androidx.appcompat.widget.SearchView;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class SearchViewQueryTextChangesObservable extends InitialValueObservable<CharSequence> {
    private final SearchView ColorUtils;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ CharSequence ColorUtils() {
        return this.ColorUtils.getQuery();
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super CharSequence> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtils, observer);
            observer.onSubscribe(listener);
            this.ColorUtils.setOnQueryTextListener(listener);
        }
    }

    final class Listener extends MainThreadDisposable implements SearchView.OnQueryTextListener {
        private final SearchView ColorUtils;
        private final Observer<? super CharSequence> IsEnabledMessageCompanion;

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public final boolean ColorUtilsCompanion(String str) {
            return false;
        }

        Listener(SearchView searchView, Observer<? super CharSequence> observer) {
            this.ColorUtils = searchView;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public final boolean IsEnabledMessageCompanion(String str) {
            if (isDisposed()) {
                return false;
            }
            this.IsEnabledMessageCompanion.onNext(str);
            return true;
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.setOnQueryTextListener(null);
        }
    }
}
