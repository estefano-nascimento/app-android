package br.com.xpinc.mobile.commons.rasp.domain;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.rasp.data.RaspCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\f\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/domain/RaspInteractorImpl;", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspInteractor;", "Lbr/com/xpinc/mobile/commons/rasp/data/RaspCache;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/rasp/data/RaspCache;Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "ColorUtils", "()V", "", "FlutterError", "(Ljava/lang/String;)V", "", "(Z)Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/rasp/data/RaspCache;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RaspInteractorImpl implements RaspInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Analytics IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RaspCache ColorUtilsCompanion;

    @Inject
    public RaspInteractorImpl(RaspCache raspCache, Analytics analytics) {
        Intrinsics.checkNotNullParameter(raspCache, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        this.ColorUtilsCompanion = raspCache;
        this.IsEnabledMessage = analytics;
    }

    @Override // br.com.xpinc.mobile.commons.rasp.domain.RaspInteractor
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError("rasp_home_logada");
        int i4 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        this.IsEnabledMessage.IsEnabledMessage(p0, new Function1() { // from class: br.com.xpinc.mobile.commons.rasp.domain.RaspInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RaspInteractorImpl raspInteractorImpl = this.IsEnabledMessageCompanion;
                CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) obj;
                if (i4 != 0) {
                    return RaspInteractorImpl.ColorUtilsCompanion(raspInteractorImpl, customAnalyticsEventBuilder);
                }
                RaspInteractorImpl.ColorUtilsCompanion(raspInteractorImpl, customAnalyticsEventBuilder);
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(RaspInteractorImpl raspInteractorImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(raspInteractorImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("rasp_root", FlutterError(raspInteractorImpl.ColorUtilsCompanion.Messages_gKt()));
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("rasp_hook", FlutterError(raspInteractorImpl.ColorUtilsCompanion.IsEnabledMessage()));
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("rasp_tamper", FlutterError(raspInteractorImpl.ColorUtilsCompanion.WakelockPlusApi()));
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("rasp_emulator", FlutterError(raspInteractorImpl.ColorUtilsCompanion.ColorUtilsCompanion()));
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("rasp_virtual_environment", FlutterError(raspInteractorImpl.ColorUtilsCompanion.ToggleMessage()));
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("rasp_certificate", FlutterError(raspInteractorImpl.ColorUtilsCompanion.FlutterError()));
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("rasp_debug", FlutterError(raspInteractorImpl.ColorUtilsCompanion.ColorUtils()));
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("rasp_file", FlutterError(raspInteractorImpl.ColorUtilsCompanion.IsEnabledMessageCompanion()));
        int i4 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    private static String FlutterError(boolean p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return String.valueOf(p0 ? 1 : 0);
        }
        String.valueOf(p0 ? 1 : 0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(RaspInteractorImpl raspInteractorImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(raspInteractorImpl, customAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
