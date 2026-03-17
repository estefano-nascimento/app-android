package br.com.xpinc.commons.privacysecurity.domain;

import io.reactivex.functions.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class PrivacySecurityProviderImpl$$ExternalSyntheticLambda1 implements Function {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            PrivacySecurityProviderImpl.ColorUtilsCompanion(this.IsEnabledMessage, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = PrivacySecurityProviderImpl.ColorUtilsCompanion(this.IsEnabledMessage, obj);
        int i3 = IsEnabledMessageCompanion + 13;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 35 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
