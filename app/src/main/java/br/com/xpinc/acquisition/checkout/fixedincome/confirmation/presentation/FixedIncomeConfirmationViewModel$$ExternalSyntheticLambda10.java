package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda10 implements Function1 {
    public static int ColorUtils = 0;
    public static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ FixedIncomeConfirmationViewModel ColorUtilsCompanion;

    public static int ColorUtils() {
        int i = ColorUtils;
        int i2 = i % 5954294;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigation;
        FlutterError = i3;
        return i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel = this.ColorUtilsCompanion;
        if (i3 == 0) {
            return FixedIncomeConfirmationViewModel.IsEnabledMessage(fixedIncomeConfirmationViewModel);
        }
        FixedIncomeConfirmationViewModel.IsEnabledMessage(fixedIncomeConfirmationViewModel);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public /* synthetic */ FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda10(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel) {
        this.ColorUtilsCompanion = fixedIncomeConfirmationViewModel;
    }
}
