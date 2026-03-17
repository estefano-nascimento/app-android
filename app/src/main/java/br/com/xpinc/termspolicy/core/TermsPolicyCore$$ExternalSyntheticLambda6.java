package br.com.xpinc.termspolicy.core;

import br.com.xpinc.termspolicy.core.data.service.TermsPolicyCustomRemoteService;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class TermsPolicyCore$$ExternalSyntheticLambda6 implements Function0 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ TermsPolicyCore IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyCustomRemoteService termsPolicyCustomRemoteServiceIsEnabledMessage = TermsPolicyCore.IsEnabledMessage(this.IsEnabledMessageCompanion);
        int i4 = IsEnabledMessage + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return termsPolicyCustomRemoteServiceIsEnabledMessage;
        }
        throw null;
    }
}
