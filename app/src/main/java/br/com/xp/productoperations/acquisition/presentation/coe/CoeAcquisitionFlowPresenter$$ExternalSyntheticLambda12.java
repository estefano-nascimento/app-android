package br.com.xp.productoperations.acquisition.presentation.coe;

import android.content.Context;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda12 implements Consumer {
    public static int ColorUtils = 0;
    public static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    public static int IsEnabledMessage() {
        int i = ColorUtils;
        int i2 = i % 9269888;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenWidthDp;
        FlutterError = i3;
        return i3;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CoeAcquisitionFlowPresenter.$r8$lambda$duNuphmUrjjoggC78V7_bCZwjKo(this.ColorUtilsCompanion, obj);
        int i4 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public /* synthetic */ CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda12(Function1 function1) {
        this.ColorUtilsCompanion = function1;
    }
}
