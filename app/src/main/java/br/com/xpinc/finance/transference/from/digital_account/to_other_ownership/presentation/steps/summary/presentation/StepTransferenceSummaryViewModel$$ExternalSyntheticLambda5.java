package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class StepTransferenceSummaryViewModel$$ExternalSyntheticLambda5 implements Function1 {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ StepTransferenceSummaryViewModel ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            StepTransferenceSummaryViewModel.IsEnabledMessageCompanion(this.ColorUtils, (Throwable) obj);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = StepTransferenceSummaryViewModel.IsEnabledMessageCompanion(this.ColorUtils, (Throwable) obj);
        int i3 = FlutterError + 121;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }
}
