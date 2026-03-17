package br.com.xpinc.antifraud.controller;

import br.com.xpinc.antifraud.domain.models.AntifraudPreTransactionAnalysisResponse;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class AntifraudControllerImpl$$ExternalSyntheticLambda6 implements Function1 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse = (AntifraudPreTransactionAnalysisResponse) obj;
        if (i2 % 2 == 0) {
            return AntifraudControllerImpl.IsEnabledMessageCompanion(antifraudPreTransactionAnalysisResponse);
        }
        AntifraudControllerImpl.IsEnabledMessageCompanion(antifraudPreTransactionAnalysisResponse);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
