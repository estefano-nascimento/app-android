package br.com.xpinc.stock.commons.data.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commons/data/model/ServicesTagAnalyticsItem;", "", "", "value", Constants.KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/commons/data/model/ServicesTagAnalyticsItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValue", "getKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServicesTagAnalyticsItem {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String key;
    private final String value;

    public ServicesTagAnalyticsItem(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.value = str;
        this.key = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.value;
        String str2 = this.key;
        StringBuilder sb = new StringBuilder("ServicesTagAnalyticsItem(value=");
        sb.append(str);
        sb.append(", key=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 27;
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
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int iHashCode = (i2 % 2 != 0 ? this.value.hashCode() << 127 : this.value.hashCode() * 31) + this.key.hashCode();
        int i3 = IsEnabledMessage + 83;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return str;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.key;
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServicesTagAnalyticsItem)) {
            int i2 = IsEnabledMessage + 43;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        ServicesTagAnalyticsItem servicesTagAnalyticsItem = (ServicesTagAnalyticsItem) other;
        if (!Intrinsics.areEqual(this.value, servicesTagAnalyticsItem.value)) {
            int i3 = IsEnabledMessage + 73;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.key, servicesTagAnalyticsItem.key)) {
            int i5 = FlutterError + 9;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 13 / 0;
            }
            return false;
        }
        int i7 = FlutterError + 71;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ServicesTagAnalyticsItem copy(String value, String key) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(key, "");
        ServicesTagAnalyticsItem servicesTagAnalyticsItem = new ServicesTagAnalyticsItem(value, key);
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return servicesTagAnalyticsItem;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.value;
            int i4 = 98 / 0;
        } else {
            str = this.value;
        }
        int i5 = i2 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ ServicesTagAnalyticsItem copy$default(ServicesTagAnalyticsItem servicesTagAnalyticsItem, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 103;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 == 0) {
                String str3 = servicesTagAnalyticsItem.value;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = servicesTagAnalyticsItem.value;
            int i5 = i4 + 73;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = IsEnabledMessage + 107;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            str2 = servicesTagAnalyticsItem.key;
        }
        return servicesTagAnalyticsItem.copy(str, str2);
    }
}
