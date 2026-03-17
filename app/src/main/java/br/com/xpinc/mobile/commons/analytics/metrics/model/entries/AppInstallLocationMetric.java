package br.com.xpinc.mobile.commons.analytics.metrics.model.entries;

import android.content.pm.ApplicationInfo;
import br.com.xpinc.mobile.commons.analytics.metrics.model.AppMetricsAnalyticsEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R&\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u00198\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric;", "Lbr/com/xpinc/mobile/commons/analytics/metrics/model/AppMetricsAnalyticsEntry;", "Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric$AppInstallLocationType;", "locationType", "", "locationDir", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric$AppInstallLocationType;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric$AppInstallLocationType;", "component2", "()Ljava/lang/String;", "copy", "(Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric$AppInstallLocationType;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric$AppInstallLocationType;", "Ljava/lang/String;", "", "params", "Ljava/util/Map;", "getParams", "()Ljava/util/Map;", "Companion", "AppInstallLocationType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AppInstallLocationMetric implements AppMetricsAnalyticsEntry {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String locationDir;
    private final AppInstallLocationType locationType;
    private final Map<String, Object> params;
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
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric$AppInstallLocationType;", "", "<init>", "(Ljava/lang/String;I)V", "INTERNAL", "EXTERNAL", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AppInstallLocationType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AppInstallLocationType[] $VALUES;
        private static int ColorUtils = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public static final AppInstallLocationType INTERNAL = new AppInstallLocationType("INTERNAL", 0);
        public static final AppInstallLocationType EXTERNAL = new AppInstallLocationType("EXTERNAL", 1);
        public static final AppInstallLocationType UNKNOWN = new AppInstallLocationType("UNKNOWN", 2);

        private AppInstallLocationType(String str, int i) {
        }

        static {
            AppInstallLocationType[] appInstallLocationTypeArr$values = $values();
            $VALUES = appInstallLocationTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(appInstallLocationTypeArr$values);
            int i = IsEnabledMessageCompanion + 27;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }

        public static AppInstallLocationType valueOf(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            AppInstallLocationType appInstallLocationType = (AppInstallLocationType) Enum.valueOf(AppInstallLocationType.class, str);
            int i4 = FlutterError + 107;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return appInstallLocationType;
            }
            throw null;
        }

        public static AppInstallLocationType[] values() {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AppInstallLocationType[] appInstallLocationTypeArr = (AppInstallLocationType[]) $VALUES.clone();
            int i4 = IsEnabledMessage + 11;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return appInstallLocationTypeArr;
            }
            throw null;
        }

        public static EnumEntries<AppInstallLocationType> getEntries() {
            EnumEntries<AppInstallLocationType> enumEntries;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 107;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                enumEntries = $ENTRIES;
                int i4 = 46 / 0;
            } else {
                enumEntries = $ENTRIES;
            }
            int i5 = i2 + 39;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return enumEntries;
        }

        private static final /* synthetic */ AppInstallLocationType[] $values() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 95;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            AppInstallLocationType[] appInstallLocationTypeArr = {INTERNAL, EXTERNAL, UNKNOWN};
            int i5 = i2 + 93;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 / 0;
            }
            return appInstallLocationTypeArr;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0007\u001a\u00020\u0010*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0002¢\u0006\u0004\b\u0007\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric$Companion;", "", "<init>", "()V", "Landroid/content/pm/ApplicationInfo;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric;", "IsEnabledMessage", "(Landroid/content/pm/ApplicationInfo;)Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric;", "Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric$AppInstallLocationType;", "IsEnabledMessageCompanion", "(Landroid/content/pm/ApplicationInfo;)Lbr/com/xpinc/mobile/commons/analytics/metrics/model/entries/AppInstallLocationMetric$AppInstallLocationType;", "", "ColorUtils", "(Landroid/content/pm/ApplicationInfo;)Ljava/lang/String;", "", "", "(Landroid/content/pm/ApplicationInfo;[Ljava/lang/String;)Z", "EXTERNAL_LOCATIONS", "[Ljava/lang/String;", "INTERNAL_LOCATIONS"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public final AppInstallLocationMetric IsEnabledMessage(ApplicationInfo p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            AppInstallLocationMetric appInstallLocationMetric = new AppInstallLocationMetric(IsEnabledMessageCompanion(p0), ColorUtils(p0));
            int i2 = ColorUtilsCompanion + 31;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return appInstallLocationMetric;
            }
            throw null;
        }

        private static AppInstallLocationType IsEnabledMessageCompanion(ApplicationInfo p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                if (!IsEnabledMessage(p0, AppInstallLocationMetric.access$getINTERNAL_LOCATIONS$cp())) {
                    if (IsEnabledMessage(p0, AppInstallLocationMetric.access$getEXTERNAL_LOCATIONS$cp())) {
                        int i3 = IsEnabledMessage + 79;
                        ColorUtilsCompanion = i3 % 128;
                        if (i3 % 2 == 0) {
                            return AppInstallLocationType.EXTERNAL;
                        }
                        AppInstallLocationType appInstallLocationType = AppInstallLocationType.EXTERNAL;
                        obj.hashCode();
                        throw null;
                    }
                    return AppInstallLocationType.UNKNOWN;
                }
                int i4 = ColorUtilsCompanion + 71;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return AppInstallLocationType.INTERNAL;
            }
            IsEnabledMessage(p0, AppInstallLocationMetric.access$getINTERNAL_LOCATIONS$cp());
            throw null;
        }

        private static String ColorUtils(ApplicationInfo p0) {
            int i = 2 % 2;
            String str = p0.sourceDir;
            Intrinsics.checkNotNullExpressionValue(str, "");
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            int i2 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            for (Object obj : listSplit$default) {
                if (((String) obj).length() > 0) {
                    int i4 = ColorUtilsCompanion + 41;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    arrayList.add(obj);
                    int i6 = IsEnabledMessage + 19;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 4 % 3;
                    }
                }
            }
            String str2 = (String) CollectionsKt.firstOrNull((List) arrayList);
            if (str2 == null) {
                return "/";
            }
            int i8 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return str2;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static boolean IsEnabledMessage(android.content.pm.ApplicationInfo r8, java.lang.String[] r9) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.mobile.commons.analytics.metrics.model.entries.AppInstallLocationMetric.Companion.ColorUtilsCompanion
                int r1 = r1 + 33
                int r2 = r1 % 128
                br.com.xpinc.mobile.commons.analytics.metrics.model.entries.AppInstallLocationMetric.Companion.IsEnabledMessage = r2
                int r1 = r1 % r0
                int r1 = r9.length
                r2 = 0
                r3 = r2
                r4 = r3
            L10:
                if (r3 >= r1) goto L38
                int r5 = br.com.xpinc.mobile.commons.analytics.metrics.model.entries.AppInstallLocationMetric.Companion.IsEnabledMessage
                int r5 = r5 + 117
                int r6 = r5 % 128
                br.com.xpinc.mobile.commons.analytics.metrics.model.entries.AppInstallLocationMetric.Companion.ColorUtilsCompanion = r6
                int r5 = r5 % r0
                r6 = 0
                if (r5 != 0) goto L35
                r5 = r9[r3]
                if (r4 != 0) goto L31
                java.lang.String r4 = r8.sourceDir
                java.lang.String r7 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r7)
                boolean r4 = kotlin.text.StringsKt.startsWith$default(r4, r5, r2, r0, r6)
                if (r4 != 0) goto L31
                r4 = r2
                goto L32
            L31:
                r4 = 1
            L32:
                int r3 = r3 + 1
                goto L10
            L35:
                r8 = r9[r3]
                throw r6
            L38:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.analytics.metrics.model.entries.AppInstallLocationMetric.Companion.IsEnabledMessage(android.content.pm.ApplicationInfo, java.lang.String[]):boolean");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 111;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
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
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 33 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.locationType.hashCode();
        return i3 == 0 ? (iHashCode / 65) * this.locationDir.hashCode() : (iHashCode * 31) + this.locationDir.hashCode();
    }

    @Override // br.com.xpinc.mobile.commons.analytics.metrics.model.AppMetricsAnalyticsEntry
    public final Map<String, Object> getParams() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.params;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppInstallLocationMetric)) {
            int i2 = ColorUtilsCompanion + 95;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AppInstallLocationMetric appInstallLocationMetric = (AppInstallLocationMetric) other;
        if (this.locationType != appInstallLocationMetric.locationType) {
            return false;
        }
        if (Intrinsics.areEqual(this.locationDir, appInstallLocationMetric.locationDir)) {
            return true;
        }
        int i4 = ColorUtilsCompanion + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AppInstallLocationMetric copy(AppInstallLocationType locationType, String locationDir) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(locationType, "");
        Intrinsics.checkNotNullParameter(locationDir, "");
        AppInstallLocationMetric appInstallLocationMetric = new AppInstallLocationMetric(locationType, locationDir);
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 6 / 0;
        }
        return appInstallLocationMetric;
    }

    public static /* synthetic */ AppInstallLocationMetric copy$default(AppInstallLocationMetric appInstallLocationMetric, AppInstallLocationType appInstallLocationType, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            appInstallLocationType = appInstallLocationMetric.locationType;
            int i3 = ColorUtilsCompanion + 69;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 59;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                String str2 = appInstallLocationMetric.locationDir;
                throw null;
            }
            str = appInstallLocationMetric.locationDir;
        }
        return appInstallLocationMetric.copy(appInstallLocationType, str);
    }

    private final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.locationDir;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private final AppInstallLocationType component1() {
        AppInstallLocationType appInstallLocationType;
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            appInstallLocationType = this.locationType;
            int i4 = 88 / 0;
        } else {
            appInstallLocationType = this.locationType;
        }
        int i5 = i3 + 27;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return appInstallLocationType;
    }

    public static final /* synthetic */ String[] access$getINTERNAL_LOCATIONS$cp() {
        String[] strArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            strArr = INTERNAL_LOCATIONS;
            int i4 = 10 / 0;
        } else {
            strArr = INTERNAL_LOCATIONS;
        }
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return strArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ String[] access$getEXTERNAL_LOCATIONS$cp() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String[] strArr = EXTERNAL_LOCATIONS;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return strArr;
    }
}
