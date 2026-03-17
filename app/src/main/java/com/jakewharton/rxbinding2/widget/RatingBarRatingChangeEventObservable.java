package com.jakewharton.rxbinding2.widget;

import android.widget.RatingBar;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class RatingBarRatingChangeEventObservable extends InitialValueObservable<RatingBarChangeEvent> {
    private final RatingBar IsEnabledMessageCompanion;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ RatingBarChangeEvent ColorUtils() {
        RatingBar ratingBar = this.IsEnabledMessageCompanion;
        return RatingBarChangeEvent.ColorUtilsCompanion(ratingBar, ratingBar.getRating(), false);
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super RatingBarChangeEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessageCompanion, observer);
            this.IsEnabledMessageCompanion.setOnRatingBarChangeListener(listener);
            observer.onSubscribe(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements RatingBar.OnRatingBarChangeListener {
        private final RatingBar ColorUtilsCompanion;
        private final Observer<? super RatingBarChangeEvent> FlutterError;

        Listener(RatingBar ratingBar, Observer<? super RatingBarChangeEvent> observer) {
            this.ColorUtilsCompanion = ratingBar;
            this.FlutterError = observer;
        }

        @Override // android.widget.RatingBar.OnRatingBarChangeListener
        public final void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
            if (isDisposed()) {
                return;
            }
            this.FlutterError.onNext(RatingBarChangeEvent.ColorUtilsCompanion(ratingBar, f, z));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtilsCompanion.setOnRatingBarChangeListener(null);
        }
    }
}
