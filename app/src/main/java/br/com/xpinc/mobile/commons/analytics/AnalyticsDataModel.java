package br.com.xpinc.mobile.commons.analytics;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0018\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/AnalyticsDataModel;", "", "", "", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsItemModel;", FirebaseAnalytics.Param.ITEMS, "screenView", "taggingVersion", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/Map;", "getItems", "()Ljava/util/Map;", "Ljava/lang/String;", "getScreenView", "getTaggingVersion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnalyticsDataModel {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Map<String, AnalyticsItemModel> items;
    private final String screenView;
    private final String taggingVersion;

    public AnalyticsDataModel(Map<String, AnalyticsItemModel> map, String str, String str2) {
        this.items = map;
        this.screenView = str;
        this.taggingVersion = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnalyticsDataModel(Map map, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 79;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 69;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str2 = null;
        }
        this(map, str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        Map<String, AnalyticsItemModel> map = this.items;
        String str = this.screenView;
        String str2 = this.taggingVersion;
        StringBuilder sb = new StringBuilder("AnalyticsDataModel(items=");
        sb.append(map);
        sb.append(", screenView=");
        sb.append(str);
        sb.append(", taggingVersion=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        Map<String, AnalyticsItemModel> map = this.items;
        int iHashCode2 = 0;
        if (map == null) {
            int i2 = FlutterError + 69;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = map.hashCode();
            int i4 = FlutterError + 13;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        String str = this.screenView;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.taggingVersion;
        if (str2 != null) {
            int i6 = ColorUtils + 99;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                str2.hashCode();
                throw null;
            }
            iHashCode2 = str2.hashCode();
            int i7 = ColorUtils + 19;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        return (((iHashCode * 31) + iHashCode3) * 31) + iHashCode2;
    }

    public final String getTaggingVersion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.taggingVersion;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getScreenView() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.screenView;
        int i4 = i2 + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Map<String, AnalyticsItemModel> getItems() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.items;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtils + 53;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 22 / 0;
            }
            return true;
        }
        if (!(p0 instanceof AnalyticsDataModel)) {
            int i4 = ColorUtils + 89;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AnalyticsDataModel analyticsDataModel = (AnalyticsDataModel) p0;
        if (!Intrinsics.areEqual(this.items, analyticsDataModel.items)) {
            int i6 = ColorUtils + 1;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.screenView, analyticsDataModel.screenView)) {
            int i8 = ColorUtils + 93;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.taggingVersion, analyticsDataModel.taggingVersion)) {
            return true;
        }
        int i10 = FlutterError + 101;
        ColorUtils = i10 % 128;
        return i10 % 2 == 0;
    }
}
