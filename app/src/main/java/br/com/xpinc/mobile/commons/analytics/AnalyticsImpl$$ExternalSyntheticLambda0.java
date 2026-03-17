package br.com.xpinc.mobile.commons.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import com.google.android.recaptcha.internal.zzmp;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class AnalyticsImpl$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtils;
    public final /* synthetic */ String IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (AnalyticsImpl.AnalyticsParams) AnalyticsImpl.IsEnabledMessageCompanion(-800817889, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), new Object[]{this.IsEnabledMessage, this.ColorUtils, (AnalyticsImpl.AnalyticsParams) obj}, 800817891);
        }
        throw null;
    }
}
