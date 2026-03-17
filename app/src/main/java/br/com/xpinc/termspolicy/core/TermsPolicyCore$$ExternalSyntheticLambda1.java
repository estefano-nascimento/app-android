package br.com.xpinc.termspolicy.core;

import br.com.xpinc.termspolicy.core.data.service.TermsPolicyRicoRemoteServiceLegacy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class TermsPolicyCore$$ExternalSyntheticLambda1 implements Function0 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ TermsPolicyCore IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyRicoRemoteServiceLegacy termsPolicyRicoRemoteServiceLegacyIsEnabledMessageCompanion = TermsPolicyCore.IsEnabledMessageCompanion(this.IsEnabledMessage);
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return termsPolicyRicoRemoteServiceLegacyIsEnabledMessageCompanion;
    }
}
