package br.com.xp.main.v2.main.data;

import android.os.Bundle;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\n\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015"}, d2 = {"Lbr/com/xp/main/v2/main/data/MainAnalyticsImpl;", "Lbr/com/xp/main/v2/main/data/MainAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "", "FlutterError", "(Ljava/lang/String;)V", "", "ColorUtilsCompanion", "(Ljava/lang/Throwable;)V", "", "(Z)V", "IsEnabledMessageCompanion", "(Z)Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MainAnalyticsImpl implements MainAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IReporter FlutterError;

    @Inject
    public MainAnalyticsImpl(IAnalytics iAnalytics, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.IsEnabledMessageCompanion = iAnalytics;
        this.FlutterError = iReporter;
    }

    @Override // br.com.xp.main.v2.main.data.MainAnalytics
    public final void FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xp.main.v2.main.data.MainAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 19;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    MainAnalyticsImpl.$r8$lambda$QYB9VUOsBeK9LYxv3YdP8I9yQ_4(p0, (Bundle) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$QYB9VUOsBeK9LYxv3YdP8I9yQ_4 = MainAnalyticsImpl.$r8$lambda$QYB9VUOsBeK9LYxv3YdP8I9yQ_4(p0, (Bundle) obj);
                int i4 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 / 0;
                }
                return unit$r8$lambda$QYB9VUOsBeK9LYxv3YdP8I9yQ_4;
            }
        });
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("menu", str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("menu", str);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    @Override // br.com.xp.main.v2.main.data.MainAnalytics
    public final void ColorUtilsCompanion(Throwable p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.FlutterError(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.FlutterError(p0);
        int i3 = IsEnabledMessage + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.main.v2.main.data.MainAnalytics
    public final void FlutterError(final boolean p0) {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError("release", new Function1() { // from class: br.com.xp.main.v2.main.data.MainAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 97;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    MainAnalyticsImpl.$r8$lambda$Br3Dr4L6OAsFT9MPcduWPPrJpdE(this.IsEnabledMessageCompanion, p0, (Bundle) obj);
                    throw null;
                }
                Unit unit$r8$lambda$Br3Dr4L6OAsFT9MPcduWPPrJpdE = MainAnalyticsImpl.$r8$lambda$Br3Dr4L6OAsFT9MPcduWPPrJpdE(this.IsEnabledMessageCompanion, p0, (Bundle) obj);
                int i4 = FlutterError + 5;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unit$r8$lambda$Br3Dr4L6OAsFT9MPcduWPPrJpdE;
                }
                throw null;
            }
        });
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(MainAnalyticsImpl mainAnalyticsImpl, boolean z, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mainAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(z);
        StringBuilder sb = new StringBuilder("produtos_");
        sb.append(strIsEnabledMessageCompanion);
        bundle.putString("tabbar", sb.toString());
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/main/v2/main/data/MainAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static String IsEnabledMessageCompanion(boolean p0) {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (!(!p0)) {
            int i5 = i2 + 21;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str = "ligado";
        } else {
            str = "desligado";
        }
        int i7 = FlutterError + 97;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return str;
    }

    static {
        int i = IsEnabledMessageCompanion + 33;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$QYB9VUOsBeK9LYxv3YdP8I9yQ_4(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(str, bundle);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(str, bundle);
        int i3 = FlutterError + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit $r8$lambda$Br3Dr4L6OAsFT9MPcduWPPrJpdE(MainAnalyticsImpl mainAnalyticsImpl, boolean z, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(mainAnalyticsImpl, z, bundle);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(mainAnalyticsImpl, z, bundle);
        int i3 = IsEnabledMessage + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }
}
