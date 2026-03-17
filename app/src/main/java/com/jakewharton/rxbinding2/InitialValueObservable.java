package com.jakewharton.rxbinding2;

import io.reactivex.Observable;
import io.reactivex.Observer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class InitialValueObservable<T> extends Observable<T> {
    protected abstract T ColorUtils();

    protected abstract void ColorUtils(Observer<? super T> observer);

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        ColorUtils(observer);
        observer.onNext(ColorUtils());
    }

    public final class Skipped extends Observable<T> {
        public Skipped() {
        }

        @Override // io.reactivex.Observable
        public final void subscribeActual(Observer<? super T> observer) {
            InitialValueObservable.this.ColorUtils(observer);
        }
    }
}
