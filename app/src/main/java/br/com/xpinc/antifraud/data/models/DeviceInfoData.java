package br.com.xpinc.antifraud.data.models;

import br.com.xpinc.commons.geolocation.model.GeolocationReport;
import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JV\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010\u0017"}, d2 = {"Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;", "", "", "userName", "", "productId", "productAggregateId", AppsFlyerProperties.CHANNEL, "Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;", FirebaseAnalytics.Param.LOCATION, "Lbr/com/xpinc/antifraud/data/models/DeviceInfoNetwork;", "network", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;Lbr/com/xpinc/antifraud/data/models/DeviceInfoNetwork;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "()Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;", "component6", "()Lbr/com/xpinc/antifraud/data/models/DeviceInfoNetwork;", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;Lbr/com/xpinc/antifraud/data/models/DeviceInfoNetwork;)Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getUserName", "I", "getProductId", "getProductAggregateId", "getChannel", "Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;", "getLocation", "Lbr/com/xpinc/antifraud/data/models/DeviceInfoNetwork;", "getNetwork"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DeviceInfoData {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String channel;
    private final GeolocationReport location;
    private final DeviceInfoNetwork network;
    private final String productAggregateId;
    private final int productId;
    private final String userName;

    public DeviceInfoData(String str, int i, String str2, String str3, GeolocationReport geolocationReport, DeviceInfoNetwork deviceInfoNetwork) {
        this.userName = str;
        this.productId = i;
        this.productAggregateId = str2;
        this.channel = str3;
        this.location = geolocationReport;
        this.network = deviceInfoNetwork;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.userName;
        int i2 = this.productId;
        String str2 = this.productAggregateId;
        String str3 = this.channel;
        GeolocationReport geolocationReport = this.location;
        DeviceInfoNetwork deviceInfoNetwork = this.network;
        StringBuilder sb = new StringBuilder("DeviceInfoData(userName=");
        sb.append(str);
        sb.append(", productId=");
        sb.append(i2);
        sb.append(", productAggregateId=");
        sb.append(str2);
        sb.append(", channel=");
        sb.append(str3);
        sb.append(", location=");
        sb.append(geolocationReport);
        sb.append(", network=");
        sb.append(deviceInfoNetwork);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 42 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.userName;
        if (str == null) {
            int i2 = IsEnabledMessage + 45;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i4 = this.productId;
        String str2 = this.productAggregateId;
        if (str2 == null) {
            int i5 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.channel;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        GeolocationReport geolocationReport = this.location;
        if (geolocationReport == null) {
            int i7 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i7 % 128;
            iHashCode3 = i7 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode3 = geolocationReport.hashCode();
        }
        DeviceInfoNetwork deviceInfoNetwork = this.network;
        int iHashCode5 = (((((((((iHashCode * 31) + i4) * 31) + iHashCode2) * 31) + iHashCode4) * 31) + iHashCode3) * 31) + (deviceInfoNetwork != null ? deviceInfoNetwork.hashCode() : 0);
        int i8 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return iHashCode5;
    }

    public final String getUserName() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.userName;
            int i4 = 76 / 0;
        } else {
            str = this.userName;
        }
        int i5 = i2 + 29;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return str;
    }

    public final int getProductId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.productId;
        }
        throw null;
    }

    public final String getProductAggregateId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.productAggregateId;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final DeviceInfoNetwork getNetwork() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.network;
        }
        throw null;
    }

    public final GeolocationReport getLocation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        GeolocationReport geolocationReport = this.location;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return geolocationReport;
    }

    public final String getChannel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.channel;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 8 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInfoData)) {
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        DeviceInfoData deviceInfoData = (DeviceInfoData) other;
        if (!Intrinsics.areEqual(this.userName, deviceInfoData.userName)) {
            return false;
        }
        if (this.productId != deviceInfoData.productId) {
            int i4 = ColorUtilsCompanion + 41;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.productAggregateId, deviceInfoData.productAggregateId)) {
            int i5 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.channel, deviceInfoData.channel)) {
            return false;
        }
        if (Intrinsics.areEqual(this.location, deviceInfoData.location)) {
            return Intrinsics.areEqual(this.network, deviceInfoData.network);
        }
        int i7 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final DeviceInfoData copy(String userName, int productId, String productAggregateId, String channel, GeolocationReport location, DeviceInfoNetwork network) {
        int i = 2 % 2;
        DeviceInfoData deviceInfoData = new DeviceInfoData(userName, productId, productAggregateId, channel, location, network);
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return deviceInfoData;
    }

    public final DeviceInfoNetwork component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        DeviceInfoNetwork deviceInfoNetwork = this.network;
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 32 / 0;
        }
        return deviceInfoNetwork;
    }

    public final GeolocationReport component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        GeolocationReport geolocationReport = this.location;
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return geolocationReport;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.channel;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
        return str;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.productAggregateId;
            int i4 = 17 / 0;
        } else {
            str = this.productAggregateId;
        }
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.productId;
        int i6 = i2 + 41;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.userName;
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        return str;
    }

    public static /* synthetic */ DeviceInfoData copy$default(DeviceInfoData deviceInfoData, String str, int i, String str2, String str3, GeolocationReport geolocationReport, DeviceInfoNetwork deviceInfoNetwork, int i2, Object obj) {
        String str4;
        int i3;
        String str5;
        String str6;
        GeolocationReport geolocationReport2;
        int i4 = 2 % 2;
        int i5 = ColorUtilsCompanion;
        int i6 = i5 + 63;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        if ((i2 & 1) != 0) {
            str4 = deviceInfoData.userName;
            int i8 = i5 + 45;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        } else {
            str4 = str;
        }
        if ((i2 & 2) != 0) {
            int i10 = IsEnabledMessage + 1;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            i3 = deviceInfoData.productId;
        } else {
            i3 = i;
        }
        if ((i2 & 4) != 0) {
            int i12 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                String str7 = deviceInfoData.productAggregateId;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str5 = deviceInfoData.productAggregateId;
        } else {
            str5 = str2;
        }
        if ((i2 & 8) != 0) {
            int i13 = ColorUtilsCompanion + 27;
            int i14 = i13 % 128;
            IsEnabledMessage = i14;
            int i15 = i13 % 2;
            str6 = deviceInfoData.channel;
            int i16 = i14 + 75;
            ColorUtilsCompanion = i16 % 128;
            int i17 = i16 % 2;
        } else {
            str6 = str3;
        }
        if ((i2 & 16) != 0) {
            int i18 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i18 % 128;
            int i19 = i18 % 2;
            geolocationReport2 = deviceInfoData.location;
            if (i19 == 0) {
                int i20 = 90 / 0;
            }
        } else {
            geolocationReport2 = geolocationReport;
        }
        return deviceInfoData.copy(str4, i3, str5, str6, geolocationReport2, (i2 & 32) != 0 ? deviceInfoData.network : deviceInfoNetwork);
    }
}
