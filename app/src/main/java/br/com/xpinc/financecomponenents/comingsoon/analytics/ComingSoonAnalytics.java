package br.com.xpinc.financecomponenents.comingsoon.analytics;

import android.content.res.Resources;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity;
import br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015"}, d2 = {"Lbr/com/xpinc/financecomponenents/comingsoon/analytics/ComingSoonAnalytics;", "Lbr/com/xpinc/financecomponenents/comingsoon/analytics/IComingSoonAnalytics;", "Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonActivity;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "Landroid/content/res/Resources;", "p2", "Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;", "p3", "<init>", "(Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonActivity;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Landroid/content/res/Resources;Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonActivity;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ComingSoonAnalytics implements IComingSoonAnalytics {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Resources ColorUtils;
    private final ComingSoonActivity FlutterError;
    private final ComingSoon IsEnabledMessageCompanion;

    @Inject
    public ComingSoonAnalytics(ComingSoonActivity comingSoonActivity, IAnalytics iAnalytics, Resources resources, ComingSoon comingSoon) {
        Intrinsics.checkNotNullParameter(comingSoonActivity, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(comingSoon, "");
        this.FlutterError = comingSoonActivity;
        this.ColorUtilsCompanion = iAnalytics;
        this.ColorUtils = resources;
        this.IsEnabledMessageCompanion = comingSoon;
    }

    @Override // br.com.xpinc.financecomponenents.comingsoon.analytics.IComingSoonAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new ComingSoonAnalytics$$ExternalSyntheticLambda0(this));
        int i2 = ToggleMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessage(ComingSoonAnalytics comingSoonAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(comingSoonAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(comingSoonAnalytics.ColorUtils.getString(R.string.ColorUtils, comingSoonAnalytics.ColorUtils.getString(comingSoonAnalytics.IsEnabledMessageCompanion.getAnalyticsTag())));
        analyticsParams.FlutterError(comingSoonAnalytics.ColorUtils.getString(R.string.IsEnabledMessageCompanion));
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(comingSoonAnalytics.ColorUtils.getString(R.string.FlutterError));
        int i4 = IsEnabledMessage + 11;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.comingsoon.analytics.IComingSoonAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.IsEnabledMessage(this.FlutterError, this.ColorUtils.getString(R.string.ColorUtils, this.ColorUtils.getString(this.IsEnabledMessageCompanion.getAnalyticsTag())));
        int i4 = IsEnabledMessage + 1;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(ComingSoonAnalytics comingSoonAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = IsEnabledMessage(comingSoonAnalytics, analyticsParams);
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        int i5 = IsEnabledMessage + 41;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return analyticsParamsIsEnabledMessage;
    }
}
