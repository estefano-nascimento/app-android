package br.com.xpinc.termspolicy.core;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class TermsPolicyCore$$ExternalSyntheticLambda2 implements Function0 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ TermsPolicyCore FlutterError;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyCore termsPolicyCore = this.FlutterError;
        if (i3 == 0) {
            return TermsPolicyCore.ToggleMessage(termsPolicyCore);
        }
        TermsPolicyCore.ToggleMessage(termsPolicyCore);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
