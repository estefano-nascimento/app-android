package br.com.xpinc.termspolicy.ui.di;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.koin.core.KoinApplication;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class TermsPolicyKoin$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ List ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = TermsPolicyKoin.ColorUtilsCompanion(this.ColorUtilsCompanion, (KoinApplication) obj);
        int i4 = FlutterError + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
