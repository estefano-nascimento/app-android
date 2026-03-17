package br.com.xp.shared.extensions;

import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda0 implements Action {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ Function0 IsEnabledMessage;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ActivityExtensionsKt.m406$r8$lambda$CMfcU1b9Otl9Ossz9M5zdHNOxA(this.IsEnabledMessage);
            throw null;
        }
        ActivityExtensionsKt.m406$r8$lambda$CMfcU1b9Otl9Ossz9M5zdHNOxA(this.IsEnabledMessage);
        int i3 = FlutterError + 115;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
