package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.textfield.TextInputLayout;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxTextInputLayout$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ TextInputLayout ColorUtils;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.ColorUtils.setHint((CharSequence) obj);
    }
}
