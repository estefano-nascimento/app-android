package br.com.xpinc.acquisition.analytics.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "", "", "taggingVersion", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;", "type", "", "parameters", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;", "component3", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;Ljava/util/Map;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTaggingVersion", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;", "getType", "Ljava/util/Map;", "getParameters", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionAnalyticsEventVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionAnalyticsEventVO DEFAULT = new AcquisitionAnalyticsEventVO("", AcquisitionAnalyticsEventType.UNKNOWN, MapsKt.emptyMap());
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private final Map<String, Object> parameters;
    private final String taggingVersion;
    private final AcquisitionAnalyticsEventType type;

    public AcquisitionAnalyticsEventVO(String str, AcquisitionAnalyticsEventType acquisitionAnalyticsEventType, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventType, "");
        Intrinsics.checkNotNullParameter(map, "");
        this.taggingVersion = str;
        this.type = acquisitionAnalyticsEventType;
        this.parameters = map;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public final AcquisitionAnalyticsEventVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVOAccess$getDEFAULT$cp = AcquisitionAnalyticsEventVO.access$getDEFAULT$cp();
            int i4 = ColorUtilsCompanion + 19;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 95 / 0;
            }
            return acquisitionAnalyticsEventVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 27;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.taggingVersion;
        AcquisitionAnalyticsEventType acquisitionAnalyticsEventType = this.type;
        Map<String, Object> map = this.parameters;
        StringBuilder sb = new StringBuilder("AcquisitionAnalyticsEventVO(taggingVersion=");
        sb.append(str);
        sb.append(", type=");
        sb.append(acquisitionAnalyticsEventType);
        sb.append(", parameters=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = (i2 % 2 != 0 ? ((this.taggingVersion.hashCode() % 125) * this.type.hashCode()) >> 98 : ((this.taggingVersion.hashCode() * 31) + this.type.hashCode()) * 31) + this.parameters.hashCode();
        int i3 = ColorUtilsCompanion + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final AcquisitionAnalyticsEventType getType() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsEventType acquisitionAnalyticsEventType = this.type;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionAnalyticsEventType;
        }
        throw null;
    }

    public final String getTaggingVersion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.taggingVersion;
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return str;
    }

    public final Map<String, Object> getParameters() {
        Map<String, Object> map;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            map = this.parameters;
            int i4 = 18 / 0;
        } else {
            map = this.parameters;
        }
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionAnalyticsEventVO)) {
            return false;
        }
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = (AcquisitionAnalyticsEventVO) other;
        if (!Intrinsics.areEqual(this.taggingVersion, acquisitionAnalyticsEventVO.taggingVersion)) {
            int i3 = FlutterError + 119;
            ColorUtilsCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        if (this.type != acquisitionAnalyticsEventVO.type) {
            return false;
        }
        if (Intrinsics.areEqual(this.parameters, acquisitionAnalyticsEventVO.parameters)) {
            return true;
        }
        int i4 = FlutterError + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AcquisitionAnalyticsEventVO copy(String taggingVersion, AcquisitionAnalyticsEventType type, Map<String, ? extends Object> parameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(taggingVersion, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(parameters, "");
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = new AcquisitionAnalyticsEventVO(taggingVersion, type, parameters);
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionAnalyticsEventVO;
    }

    public final Map<String, Object> component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Map<String, Object> map = this.parameters;
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return map;
        }
        throw null;
    }

    public final AcquisitionAnalyticsEventType component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsEventType acquisitionAnalyticsEventType = this.type;
        int i5 = i3 + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionAnalyticsEventType;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.taggingVersion;
        int i5 = i2 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionAnalyticsEventVO copy$default(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, String str, AcquisitionAnalyticsEventType acquisitionAnalyticsEventType, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = acquisitionAnalyticsEventVO.taggingVersion;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 17;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            if (i5 % 2 != 0) {
                AcquisitionAnalyticsEventType acquisitionAnalyticsEventType2 = acquisitionAnalyticsEventVO.type;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            AcquisitionAnalyticsEventType acquisitionAnalyticsEventType3 = acquisitionAnalyticsEventVO.type;
            int i7 = i6 + 53;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            acquisitionAnalyticsEventType = acquisitionAnalyticsEventType3;
        }
        if ((i & 4) != 0) {
            map = acquisitionAnalyticsEventVO.parameters;
            int i9 = ColorUtilsCompanion + 59;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        }
        return acquisitionAnalyticsEventVO.copy(str, acquisitionAnalyticsEventType, map);
    }

    public static final /* synthetic */ AcquisitionAnalyticsEventVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = DEFAULT;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionAnalyticsEventVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
