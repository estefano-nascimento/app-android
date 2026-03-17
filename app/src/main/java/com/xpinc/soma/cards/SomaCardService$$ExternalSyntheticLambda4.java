package com.xpinc.soma.cards;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class SomaCardService$$ExternalSyntheticLambda4 implements Function0 {
    public static int ColorUtils;
    public static int WakelockPlusApi;
    public final /* synthetic */ int ColorUtilsCompanion;
    public final /* synthetic */ AttributeSet FlutterError;
    public final /* synthetic */ Context IsEnabledMessage;
    public final /* synthetic */ int IsEnabledMessageCompanion;

    public static int ColorUtils() {
        int i = ColorUtils;
        int i2 = i % 5538306;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return WakelockPlusApi;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().uiMode;
        WakelockPlusApi = i3;
        return i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return SomaCardService.FlutterError(this.IsEnabledMessage, this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
    }

    public /* synthetic */ SomaCardService$$ExternalSyntheticLambda4(Context context, AttributeSet attributeSet, int i, int i2) {
        this.IsEnabledMessage = context;
        this.FlutterError = attributeSet;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtilsCompanion = i2;
    }
}
