package br.com.xpinc.login.tokenlegacy.core.library.reactivex;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ApplySchedulersKt$$ExternalSyntheticLambda0 implements ObservableTransformer {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ SchedulerProvider ColorUtils;

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceIsEnabledMessageCompanion = ApplySchedulersKt.IsEnabledMessageCompanion(this.ColorUtils, observable);
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        return observableSourceIsEnabledMessageCompanion;
    }
}
