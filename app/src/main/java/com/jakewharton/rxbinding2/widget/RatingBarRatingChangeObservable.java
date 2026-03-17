package com.jakewharton.rxbinding2.widget;

import android.widget.RatingBar;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class RatingBarRatingChangeObservable extends InitialValueObservable<Float> {
    private final RatingBar ColorUtils;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ Float ColorUtils() {
        return Float.valueOf(this.ColorUtils.getRating());
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super Float> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtils, observer);
            this.ColorUtils.setOnRatingBarChangeListener(listener);
            observer.onSubscribe(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements RatingBar.OnRatingBarChangeListener {
        private final RatingBar FlutterError;
        private final Observer<? super Float> IsEnabledMessage;

        Listener(RatingBar ratingBar, Observer<? super Float> observer) {
            this.FlutterError = ratingBar;
            this.IsEnabledMessage = observer;
        }

        @Override // android.widget.RatingBar.OnRatingBarChangeListener
        public final void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
            if (isDisposed()) {
                return;
            }
            this.IsEnabledMessage.onNext(Float.valueOf(f));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnRatingBarChangeListener(null);
        }
    }
}
