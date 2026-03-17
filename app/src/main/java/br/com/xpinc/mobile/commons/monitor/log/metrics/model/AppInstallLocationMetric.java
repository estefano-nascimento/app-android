package br.com.xpinc.mobile.commons.monitor.log.metrics.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR&\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001a8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xpinc/mobile/commons/monitor/log/metrics/model/AppInstallLocationMetric;", "", "Lbr/com/xpinc/mobile/commons/monitor/log/metrics/model/AppInstallLocationMetric$AppInstallLocationType;", "locationType", "", "locationDir", "<init>", "(Lbr/com/xpinc/mobile/commons/monitor/log/metrics/model/AppInstallLocationMetric$AppInstallLocationType;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/mobile/commons/monitor/log/metrics/model/AppInstallLocationMetric$AppInstallLocationType;", "component2", "()Ljava/lang/String;", "copy", "(Lbr/com/xpinc/mobile/commons/monitor/log/metrics/model/AppInstallLocationMetric$AppInstallLocationType;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/monitor/log/metrics/model/AppInstallLocationMetric;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/mobile/commons/monitor/log/metrics/model/AppInstallLocationMetric$AppInstallLocationType;", "getLocationType", "Ljava/lang/String;", "getLocationDir", "", "params", "Ljava/util/Map;", "getParams", "()Ljava/util/Map;", "Companion", "AppInstallLocationType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AppInstallLocationMetric {
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String locationDir;
    private final AppInstallLocationType locationType;
    private final Map<String, Object> params;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String[] EXTERNAL_LOCATIONS = {"/mnt/", "/sdcard/"};
    private static final String[] INTERNAL_LOCATIONS = {"/data/"};

    public AppInstallLocationMetric(AppInstallLocationType appInstallLocationType, String str) {
        Intrinsics.checkNotNullParameter(appInstallLocationType, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.locationType = appInstallLocationType;
        this.locationDir = str;
        this.params = MapsKt.mapOf(TuplesKt.to("app_install_location", appInstallLocationType.name()), TuplesKt.to("app_install_location_dir", str));
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/monitor/log/metrics/model/AppInstallLocationMetric$AppInstallLocationType;", "", "<init>", "(Ljava/lang/String;I)V", "INTERNAL", "EXTERNAL", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AppInstallLocationType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AppInstallLocationType[] $VALUES;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessage;
        public static final AppInstallLocationType INTERNAL = new AppInstallLocationType("INTERNAL", 0);
        public static final AppInstallLocationType EXTERNAL = new AppInstallLocationType("EXTERNAL", 1);
        public static final AppInstallLocationType UNKNOWN = new AppInstallLocationType("UNKNOWN", 2);

        private AppInstallLocationType(String str, int i) {
        }

        static {
            AppInstallLocationType[] appInstallLocationTypeArr$values = $values();
            $VALUES = appInstallLocationTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(appInstallLocationTypeArr$values);
            int i = FlutterError + 59;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }

        public static AppInstallLocationType valueOf(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 39;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            AppInstallLocationType appInstallLocationType = (AppInstallLocationType) Enum.valueOf(AppInstallLocationType.class, str);
            int i3 = ColorUtils + 11;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return appInstallLocationType;
        }

        public static AppInstallLocationType[] values() {
            int i = 2 % 2;
            int i2 = ColorUtils + 15;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AppInstallLocationType[] appInstallLocationTypeArr = (AppInstallLocationType[]) $VALUES.clone();
            int i4 = IsEnabledMessage + 63;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return appInstallLocationTypeArr;
            }
            throw null;
        }

        public static EnumEntries<AppInstallLocationType> getEntries() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 125;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            EnumEntries<AppInstallLocationType> enumEntries = $ENTRIES;
            int i5 = i3 + 81;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return enumEntries;
        }

        private static final /* synthetic */ AppInstallLocationType[] $values() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 33;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            AppInstallLocationType[] appInstallLocationTypeArr = {INTERNAL, EXTERNAL, UNKNOWN};
            int i5 = i2 + 3;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return appInstallLocationTypeArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/monitor/log/metrics/model/AppInstallLocationMetric$Companion;", "", "<init>", "()V", "", "", "EXTERNAL_LOCATIONS", "[Ljava/lang/String;", "INTERNAL_LOCATIONS"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        AppInstallLocationType appInstallLocationType = this.locationType;
        String str = this.locationDir;
        StringBuilder sb = new StringBuilder("AppInstallLocationMetric(locationType=");
        sb.append(appInstallLocationType);
        sb.append(", locationDir=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.locationType.hashCode();
        return i3 != 0 ? (iHashCode / 91) % this.locationDir.hashCode() : (iHashCode * 31) + this.locationDir.hashCode();
    }

    public final Map<String, Object> getParams() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Map<String, Object> map = this.params;
        int i5 = i2 + 77;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AppInstallLocationType getLocationType() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AppInstallLocationType appInstallLocationType = this.locationType;
        int i5 = i3 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return appInstallLocationType;
        }
        throw null;
    }

    public final String getLocationDir() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.locationDir;
        int i4 = i2 + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 67;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof AppInstallLocationMetric)) {
            return false;
        }
        if (this.locationType != ((AppInstallLocationMetric) other).locationType) {
            int i8 = i2 + 11;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.locationDir, r7.locationDir))) {
            int i10 = ColorUtils + 69;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return true;
        }
        int i12 = ColorUtils + 47;
        FlutterError = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final AppInstallLocationMetric copy(AppInstallLocationType locationType, String locationDir) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(locationType, "");
        Intrinsics.checkNotNullParameter(locationDir, "");
        AppInstallLocationMetric appInstallLocationMetric = new AppInstallLocationMetric(locationType, locationDir);
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return appInstallLocationMetric;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.locationDir;
        }
        throw null;
    }

    public final AppInstallLocationType component1() {
        AppInstallLocationType appInstallLocationType;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            appInstallLocationType = this.locationType;
            int i4 = 67 / 0;
        } else {
            appInstallLocationType = this.locationType;
        }
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return appInstallLocationType;
    }

    public static /* synthetic */ AppInstallLocationMetric copy$default(AppInstallLocationMetric appInstallLocationMetric, AppInstallLocationType appInstallLocationType, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            appInstallLocationType = appInstallLocationMetric.locationType;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 13;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str = appInstallLocationMetric.locationDir;
            int i7 = i3 + 7;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        return appInstallLocationMetric.copy(appInstallLocationType, str);
    }

    public static final /* synthetic */ String[] access$getINTERNAL_LOCATIONS$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String[] strArr = INTERNAL_LOCATIONS;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return strArr;
    }

    public static final /* synthetic */ String[] access$getEXTERNAL_LOCATIONS$cp() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String[] strArr = EXTERNAL_LOCATIONS;
        int i4 = i2 + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strArr;
        }
        throw null;
    }
}
