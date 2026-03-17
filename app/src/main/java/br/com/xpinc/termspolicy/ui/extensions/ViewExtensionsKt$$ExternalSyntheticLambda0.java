package br.com.xpinc.termspolicy.ui.extensions;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class ViewExtensionsKt$$ExternalSyntheticLambda0 implements Function1 {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ViewExtensionsKt.ColorUtilsCompanion((View) obj);
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
