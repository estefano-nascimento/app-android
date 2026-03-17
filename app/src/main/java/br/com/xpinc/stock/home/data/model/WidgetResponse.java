package br.com.xpinc.stock.home.data.model;

import br.com.xpinc.stock.home.data.model.WidgetKeys;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/home/data/model/WidgetResponse;", "", "", Constants.KEY, "", Constants.TIMESTAMP, "<init>", "(Ljava/lang/String;Ljava/lang/Double;)V", "Lbr/com/xpinc/stock/home/data/model/Widget;", "toDomain", "()Lbr/com/xpinc/stock/home/data/model/Widget;", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "copy", "(Ljava/lang/String;Ljava/lang/Double;)Lbr/com/xpinc/stock/home/data/model/WidgetResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getKey", "Ljava/lang/Double;", "getTimestamp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WidgetResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String key;
    private final Double timestamp;

    public WidgetResponse(String str, Double d) {
        Intrinsics.checkNotNullParameter(str, "");
        this.key = str;
        this.timestamp = d;
    }

    public final Widget toDomain() {
        int i = 2 % 2;
        WidgetKeys.Companion companion = WidgetKeys.INSTANCE;
        Widget widget = new Widget(WidgetKeys.Companion.ColorUtilsCompanion(this.key), this.timestamp);
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 0 / 0;
        }
        return widget;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.key;
        Double d = this.timestamp;
        StringBuilder sb = new StringBuilder("WidgetResponse(key=");
        sb.append(str);
        sb.append(", timestamp=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.key.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode2 = this.key.hashCode();
        Double d = this.timestamp;
        if (d == null) {
            int i3 = FlutterError + 31;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final Double getTimestamp() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.timestamp;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetResponse)) {
            return false;
        }
        WidgetResponse widgetResponse = (WidgetResponse) other;
        if (Intrinsics.areEqual(this.key, widgetResponse.key)) {
            return Intrinsics.areEqual((Object) this.timestamp, (Object) widgetResponse.timestamp);
        }
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        return i4 % 2 == 0;
    }

    public final WidgetResponse copy(String key, Double timestamp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        WidgetResponse widgetResponse = new WidgetResponse(key, timestamp);
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return widgetResponse;
        }
        throw null;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.timestamp;
        int i5 = i3 + 27;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ WidgetResponse copy$default(WidgetResponse widgetResponse, String str, Double d, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 39;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = widgetResponse.key;
        }
        if ((i & 2) != 0) {
            d = widgetResponse.timestamp;
        }
        WidgetResponse widgetResponseCopy = widgetResponse.copy(str, d);
        int i4 = FlutterError + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return widgetResponseCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
