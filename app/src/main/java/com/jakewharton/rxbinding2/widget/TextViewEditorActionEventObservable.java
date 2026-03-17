package com.jakewharton.rxbinding2.widget;

import android.view.KeyEvent;
import android.widget.TextView;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes10.dex */
final class TextViewEditorActionEventObservable extends Observable<TextViewEditorActionEvent> {
    private final Predicate<? super TextViewEditorActionEvent> ColorUtils;
    private final TextView IsEnabledMessage;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super TextViewEditorActionEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessage, observer, this.ColorUtils);
            observer.onSubscribe(listener);
            this.IsEnabledMessage.setOnEditorActionListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements TextView.OnEditorActionListener {
        private final Predicate<? super TextViewEditorActionEvent> ColorUtils;
        private final Observer<? super TextViewEditorActionEvent> ColorUtilsCompanion;
        private final TextView FlutterError;

        Listener(TextView textView, Observer<? super TextViewEditorActionEvent> observer, Predicate<? super TextViewEditorActionEvent> predicate) {
            this.FlutterError = textView;
            this.ColorUtilsCompanion = observer;
            this.ColorUtils = predicate;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            TextViewEditorActionEvent textViewEditorActionEventIsEnabledMessageCompanion = TextViewEditorActionEvent.IsEnabledMessageCompanion(this.FlutterError, i, keyEvent);
            try {
                if (isDisposed() || !this.ColorUtils.test(textViewEditorActionEventIsEnabledMessageCompanion)) {
                    return false;
                }
                this.ColorUtilsCompanion.onNext(textViewEditorActionEventIsEnabledMessageCompanion);
                return true;
            } catch (Exception e) {
                this.ColorUtilsCompanion.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnEditorActionListener(null);
        }
    }
}
