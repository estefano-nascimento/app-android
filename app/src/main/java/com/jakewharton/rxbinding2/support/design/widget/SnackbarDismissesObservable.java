package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.snackbar.Snackbar;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class SnackbarDismissesObservable extends Observable<Integer> {
    private final Snackbar FlutterError;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Integer> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            observer.onSubscribe(listener);
            this.FlutterError.addCallback(listener.ColorUtilsCompanion);
        }
    }

    final class Listener extends MainThreadDisposable {
        final Snackbar.Callback ColorUtilsCompanion;
        private final Snackbar FlutterError;

        Listener(Snackbar snackbar, final Observer<? super Integer> observer) {
            this.FlutterError = snackbar;
            this.ColorUtilsCompanion = new Snackbar.Callback() { // from class: com.jakewharton.rxbinding2.support.design.widget.SnackbarDismissesObservable.Listener.1
                @Override // com.google.android.material.snackbar.Snackbar.Callback, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
                public /* bridge */ /* synthetic */ void onDismissed(Snackbar snackbar2, int i) {
                    onDismissed(snackbar2, i);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.android.material.snackbar.Snackbar.Callback
                public void onDismissed(Snackbar snackbar2, int i) {
                    if (Listener.this.isDisposed()) {
                        return;
                    }
                    observer.onNext(Integer.valueOf(i));
                }
            };
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.removeCallback(this.ColorUtilsCompanion);
        }
    }
}
