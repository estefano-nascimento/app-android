package br.com.xpinc.stock.services.serviceswidget.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/domain/model/ServicesWidgetAnalyticsData;", "", "", "serviceName", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/serviceswidget/domain/model/ServicesWidgetAnalyticsData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getServiceName", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServicesWidgetAnalyticsData {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String serviceName;
    private final String status;

    public ServicesWidgetAnalyticsData(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.serviceName = str;
        this.status = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.serviceName;
        String str2 = this.status;
        StringBuilder sb = new StringBuilder("ServicesWidgetAnalyticsData(serviceName=");
        sb.append(str);
        sb.append(", status=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.serviceName.hashCode();
        return i3 == 0 ? (iHashCode + 47) - this.status.hashCode() : (iHashCode * 31) + this.status.hashCode();
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.status;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getServiceName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.serviceName;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServicesWidgetAnalyticsData)) {
            int i2 = IsEnabledMessage + 93;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.serviceName, ((ServicesWidgetAnalyticsData) other).serviceName)) {
            int i4 = IsEnabledMessage + 37;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.status, r6.status))) {
            return true;
        }
        int i6 = IsEnabledMessage + 9;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ServicesWidgetAnalyticsData copy(String serviceName, String status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(serviceName, "");
        Intrinsics.checkNotNullParameter(status, "");
        ServicesWidgetAnalyticsData servicesWidgetAnalyticsData = new ServicesWidgetAnalyticsData(serviceName, status);
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return servicesWidgetAnalyticsData;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.status;
        int i5 = i3 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.serviceName;
        }
        throw null;
    }

    public static /* synthetic */ ServicesWidgetAnalyticsData copy$default(ServicesWidgetAnalyticsData servicesWidgetAnalyticsData, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 125;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 93;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = servicesWidgetAnalyticsData.serviceName;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = servicesWidgetAnalyticsData.serviceName;
            int i7 = i4 + 5;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i & 2) != 0) {
            int i9 = i4 + 101;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            str2 = servicesWidgetAnalyticsData.status;
        }
        return servicesWidgetAnalyticsData.copy(str, str2);
    }
}
