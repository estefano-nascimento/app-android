package com.jakewharton.rxbinding2.view;

import android.view.View;
import android.view.ViewGroup;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewGroupHierarchyChangeEventObservable extends Observable<ViewGroupHierarchyChangeEvent> {
    private final ViewGroup IsEnabledMessage;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super ViewGroupHierarchyChangeEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessage, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessage.setOnHierarchyChangeListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements ViewGroup.OnHierarchyChangeListener {
        private final Observer<? super ViewGroupHierarchyChangeEvent> ColorUtilsCompanion;
        private final ViewGroup FlutterError;

        Listener(ViewGroup viewGroup, Observer<? super ViewGroupHierarchyChangeEvent> observer) {
            this.FlutterError = viewGroup;
            this.ColorUtilsCompanion = observer;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtilsCompanion.onNext(ViewGroupHierarchyChildViewAddEvent.ColorUtils(this.FlutterError, view2));
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtilsCompanion.onNext(ViewGroupHierarchyChildViewRemoveEvent.FlutterError(this.FlutterError, view2));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnHierarchyChangeListener(null);
        }
    }
}
