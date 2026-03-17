package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class StepTransferenceSummaryViewModel$$ExternalSyntheticLambda6 implements Consumer {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryViewModel.IsEnabledMessageCompanion(this.FlutterError, obj);
        int i4 = ColorUtils + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
