package br.com.xp.productoperations.acquisition.domain;

import android.content.Context;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class AcquisitionFlowInteractor$$ExternalSyntheticLambda37 implements Function {
    public static int ColorUtils = 0;
    public static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    public static int FlutterError() {
        int i = ColorUtils;
        int i2 = i % 7064234;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboard;
        FlutterError = i3;
        return i3;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            AcquisitionFlowInteractor.$r8$lambda$rVH2v6jgpLan8nzu9Qci0XbDs5U(this.ColorUtilsCompanion, obj);
            throw null;
        }
        Double d$r8$lambda$rVH2v6jgpLan8nzu9Qci0XbDs5U = AcquisitionFlowInteractor.$r8$lambda$rVH2v6jgpLan8nzu9Qci0XbDs5U(this.ColorUtilsCompanion, obj);
        int i3 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return d$r8$lambda$rVH2v6jgpLan8nzu9Qci0XbDs5U;
        }
        obj2.hashCode();
        throw null;
    }

    public /* synthetic */ AcquisitionFlowInteractor$$ExternalSyntheticLambda37(Function1 function1) {
        this.ColorUtilsCompanion = function1;
    }
}
