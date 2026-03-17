package com.jakewharton.rxbinding2.widget;

import android.widget.RatingBar;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxRatingBar$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ RatingBar ColorUtils;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.ColorUtils.setRating(((Float) obj).floatValue());
    }
}
