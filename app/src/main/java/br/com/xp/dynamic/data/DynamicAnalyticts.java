package br.com.xp.dynamic.data;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/dynamic/data/DynamicAnalyticts;", "", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "ColorUtilsCompanion", "", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynamicAnalyticts {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    @Inject
    public DynamicAnalyticts(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtilsCompanion = iAnalytics;
        this.IsEnabledMessageCompanion = "";
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessage(String str, String str2, String str3, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(str);
        analyticsParams.FlutterError(str2);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(str3);
        int i4 = IsEnabledMessageCompanion + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessage(String str, String str2, AnalyticsImpl.AnalyticsParams analyticsParams) {
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError("download");
            analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(str2);
            int i3 = 85 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError("download");
            analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(str2);
        }
        int i4 = FlutterError + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/dynamic/data/DynamicAnalyticts$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 111;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams $r8$lambda$YpFSbhhGochx5NcuZumXgzvf0gc(String str, String str2, String str3, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = IsEnabledMessage(str, str2, str3, analyticsParams);
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams $r8$lambda$QTe2uTr1DHfdehwNckb83yh0GYA(String str, String str2, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = IsEnabledMessage(str, str2, analyticsParams);
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return analyticsParamsIsEnabledMessage;
    }
}
