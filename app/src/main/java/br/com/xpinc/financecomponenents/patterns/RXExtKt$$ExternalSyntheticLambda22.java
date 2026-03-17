package br.com.xpinc.financecomponenents.patterns;

import androidx.view.MutableLiveData;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda22 implements Action {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ MutableLiveData ColorUtils;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RXExtKt.IsEnabledMessage(this.ColorUtils);
        int i4 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
    }
}
