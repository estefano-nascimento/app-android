package com.jakewharton.rxbinding2.widget;

import android.widget.Toolbar;
import io.reactivex.functions.Consumer;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class RxToolbar$$ExternalSyntheticLambda1 implements Consumer {
    public static int ColorUtils;
    public static int IsEnabledMessageCompanion;
    public final /* synthetic */ Toolbar IsEnabledMessage;

    public static int ColorUtilsCompanion() {
        int i = ColorUtils;
        int i2 = i % 5583756;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int iNextInt = new Random().nextInt();
        IsEnabledMessageCompanion = iNextInt;
        return iNextInt;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.IsEnabledMessage.setTitle((CharSequence) obj);
    }
}
