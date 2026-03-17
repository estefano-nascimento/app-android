package br.com.xpinc.mobile.commons.analytics.metrics.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/metrics/model/AppMetricsAnalyticsEvent;", "", "", "name", "taggingVersion", "Lbr/com/xpinc/mobile/commons/analytics/metrics/model/AppMetricsAnalyticsEntry;", "metric", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/analytics/metrics/model/AppMetricsAnalyticsEntry;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/mobile/commons/analytics/metrics/model/AppMetricsAnalyticsEntry;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/analytics/metrics/model/AppMetricsAnalyticsEntry;)Lbr/com/xpinc/mobile/commons/analytics/metrics/model/AppMetricsAnalyticsEvent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getTaggingVersion", "Lbr/com/xpinc/mobile/commons/analytics/metrics/model/AppMetricsAnalyticsEntry;", "getMetric", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AppMetricsAnalyticsEvent {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EVENT_NAME = "app_xp_metrics";
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final AppMetricsAnalyticsEntry metric;
    private final String name;
    private final String taggingVersion;

    public AppMetricsAnalyticsEvent(String str, String str2, AppMetricsAnalyticsEntry appMetricsAnalyticsEntry) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(appMetricsAnalyticsEntry, "");
        this.name = str;
        this.taggingVersion = str2;
        this.metric = appMetricsAnalyticsEntry;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AppMetricsAnalyticsEvent(String str, String str2, AppMetricsAnalyticsEntry appMetricsAnalyticsEntry, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 51;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str = EVENT_NAME;
            int i3 = 2 % 2;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 1;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            str2 = "v2";
        }
        this(str, str2, appMetricsAnalyticsEntry);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/metrics/model/AppMetricsAnalyticsEvent$Companion;", "", "<init>", "()V", "", "EVENT_NAME", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.taggingVersion;
        AppMetricsAnalyticsEntry appMetricsAnalyticsEntry = this.metric;
        StringBuilder sb = new StringBuilder("AppMetricsAnalyticsEvent(name=");
        sb.append(str);
        sb.append(", taggingVersion=");
        sb.append(str2);
        sb.append(", metric=");
        sb.append(appMetricsAnalyticsEntry);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.name.hashCode() * 31) + this.taggingVersion.hashCode()) * 31) + this.metric.hashCode();
        int i4 = FlutterError + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTaggingVersion() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.taggingVersion;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.name;
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        return str;
    }

    public final AppMetricsAnalyticsEntry getMetric() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AppMetricsAnalyticsEntry appMetricsAnalyticsEntry = this.metric;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return appMetricsAnalyticsEntry;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 105;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof AppMetricsAnalyticsEvent)) {
            return false;
        }
        AppMetricsAnalyticsEvent appMetricsAnalyticsEvent = (AppMetricsAnalyticsEvent) other;
        if (Intrinsics.areEqual(this.name, appMetricsAnalyticsEvent.name)) {
            return Intrinsics.areEqual(this.taggingVersion, appMetricsAnalyticsEvent.taggingVersion) && Intrinsics.areEqual(this.metric, appMetricsAnalyticsEvent.metric);
        }
        int i6 = FlutterError + 71;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AppMetricsAnalyticsEvent copy(String name, String taggingVersion, AppMetricsAnalyticsEntry metric) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(taggingVersion, "");
        Intrinsics.checkNotNullParameter(metric, "");
        AppMetricsAnalyticsEvent appMetricsAnalyticsEvent = new AppMetricsAnalyticsEvent(name, taggingVersion, metric);
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return appMetricsAnalyticsEvent;
    }

    public final AppMetricsAnalyticsEntry component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AppMetricsAnalyticsEntry appMetricsAnalyticsEntry = this.metric;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return appMetricsAnalyticsEntry;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.taggingVersion;
        int i4 = i3 + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.name;
            int i4 = 66 / 0;
        } else {
            str = this.name;
        }
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AppMetricsAnalyticsEvent copy$default(AppMetricsAnalyticsEvent appMetricsAnalyticsEvent, String str, String str2, AppMetricsAnalyticsEntry appMetricsAnalyticsEntry, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 3;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = appMetricsAnalyticsEvent.name;
                throw null;
            }
            str = appMetricsAnalyticsEvent.name;
        }
        if ((i & 2) != 0) {
            str2 = appMetricsAnalyticsEvent.taggingVersion;
        }
        if ((i & 4) != 0) {
            int i7 = i3 + 125;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            appMetricsAnalyticsEntry = appMetricsAnalyticsEvent.metric;
        }
        return appMetricsAnalyticsEvent.copy(str, str2, appMetricsAnalyticsEntry);
    }

    static {
        int i = ColorUtils + 87;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
