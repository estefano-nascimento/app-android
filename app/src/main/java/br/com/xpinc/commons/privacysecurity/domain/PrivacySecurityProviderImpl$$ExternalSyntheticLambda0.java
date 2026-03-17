package br.com.xpinc.commons.privacysecurity.domain;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class PrivacySecurityProviderImpl$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ PrivacySecurityProviderImpl IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            PrivacySecurityProviderImpl.IsEnabledMessage(this.IsEnabledMessageCompanion, (Response) obj);
            obj2.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = PrivacySecurityProviderImpl.IsEnabledMessage(this.IsEnabledMessageCompanion, (Response) obj);
        int i3 = ColorUtils + 117;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }
}
