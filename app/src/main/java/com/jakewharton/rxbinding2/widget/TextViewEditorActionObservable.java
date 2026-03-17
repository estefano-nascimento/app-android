package com.jakewharton.rxbinding2.widget;

import android.view.KeyEvent;
import android.widget.TextView;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes10.dex */
final class TextViewEditorActionObservable extends Observable<Integer> {
    private final Predicate<? super Integer> ColorUtils;
    private final TextView IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Integer> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessageCompanion, observer, this.ColorUtils);
            observer.onSubscribe(listener);
            this.IsEnabledMessageCompanion.setOnEditorActionListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements TextView.OnEditorActionListener {
        private final Predicate<? super Integer> ColorUtils;
        private final TextView ColorUtilsCompanion;
        private final Observer<? super Integer> IsEnabledMessageCompanion;

        Listener(TextView textView, Observer<? super Integer> observer, Predicate<? super Integer> predicate) {
            this.ColorUtilsCompanion = textView;
            this.IsEnabledMessageCompanion = observer;
            this.ColorUtils = predicate;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            try {
                if (isDisposed() || !this.ColorUtils.test(Integer.valueOf(i))) {
                    return false;
                }
                this.IsEnabledMessageCompanion.onNext(Integer.valueOf(i));
                return true;
            } catch (Exception e) {
                this.IsEnabledMessageCompanion.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtilsCompanion.setOnEditorActionListener(null);
        }
    }
}
