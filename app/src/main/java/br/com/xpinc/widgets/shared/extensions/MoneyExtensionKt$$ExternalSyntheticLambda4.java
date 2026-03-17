package br.com.xpinc.widgets.shared.extensions;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class MoneyExtensionKt$$ExternalSyntheticLambda4 implements Consumer {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MoneyExtensionKt.FlutterError(this.IsEnabledMessageCompanion, obj);
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 17 / 0;
        }
    }
}
