package br.com.xpinc.acquisition.checkout.fixedincome.term.presentation;

import android.content.Context;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FixedIncomeTermFragment$$ExternalSyntheticLambda4 implements Function1 {
    public static int ColorUtils = 0;
    private static int FlutterError = 1;
    public static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ FixedIncomeTermFragment ColorUtilsCompanion;

    public static int ColorUtils() {
        int i = IsEnabledMessage;
        int i2 = i % 9452912;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenWidthDp;
        ColorUtils = i3;
        return i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = FixedIncomeTermFragment.ColorUtilsCompanion(this.ColorUtilsCompanion, (AcquisitionActionVO) obj);
        int i4 = IsEnabledMessageCompanion + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public /* synthetic */ FixedIncomeTermFragment$$ExternalSyntheticLambda4(FixedIncomeTermFragment fixedIncomeTermFragment) {
        this.ColorUtilsCompanion = fixedIncomeTermFragment;
    }
}
