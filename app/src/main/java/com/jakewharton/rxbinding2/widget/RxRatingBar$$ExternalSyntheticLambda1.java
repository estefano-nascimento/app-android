package com.jakewharton.rxbinding2.widget;

import android.widget.RatingBar;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxRatingBar$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ RatingBar ColorUtilsCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.ColorUtilsCompanion.setIsIndicator(((Boolean) obj).booleanValue());
    }
}
