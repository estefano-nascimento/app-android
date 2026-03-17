package br.com.xp.shared.legacy.extensions;

import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda5 implements Action {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function0 FlutterError;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityExtensionsKt.$r8$lambda$ew9HCPPOO7AtpoEOZg1MwuByR5Y(this.FlutterError);
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
    }
}
