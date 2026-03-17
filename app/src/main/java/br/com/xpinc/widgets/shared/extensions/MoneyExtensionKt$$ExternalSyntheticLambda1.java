package br.com.xpinc.widgets.shared.extensions;

import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class MoneyExtensionKt$$ExternalSyntheticLambda1 implements Action {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ Function0 IsEnabledMessage;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            MoneyExtensionKt.IsEnabledMessage(this.IsEnabledMessage);
            int i3 = 96 / 0;
        } else {
            MoneyExtensionKt.IsEnabledMessage(this.IsEnabledMessage);
        }
        int i4 = FlutterError + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
