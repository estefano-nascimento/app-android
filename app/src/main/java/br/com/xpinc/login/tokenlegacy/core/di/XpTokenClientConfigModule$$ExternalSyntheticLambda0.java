package br.com.xpinc.login.tokenlegacy.core.di;

import br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenClientConfigModule$$ExternalSyntheticLambda0 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ XpTokenClientConfigModule ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = XpTokenClientConfigModule.IsEnabledMessage(this.ColorUtils, (XpTokenClientConfig) obj);
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }
}
