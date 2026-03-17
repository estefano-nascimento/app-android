package br.com.xpinc.antifraud.data.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/antifraud/data/models/DeviceInfoNetwork;", "", "", "deviceIpv6", "deviceIpv4", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/antifraud/data/models/DeviceInfoNetwork;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeviceIpv6", "getDeviceIpv4"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DeviceInfoNetwork {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String deviceIpv4;
    private final String deviceIpv6;

    public DeviceInfoNetwork(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "");
        this.deviceIpv6 = str;
        this.deviceIpv4 = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.deviceIpv6;
        String str2 = this.deviceIpv4;
        StringBuilder sb = new StringBuilder("DeviceInfoNetwork(deviceIpv6=");
        sb.append(str);
        sb.append(", deviceIpv4=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.deviceIpv6;
        if (str == null) {
            int i4 = i2 + 13;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (iHashCode * 31) + this.deviceIpv4.hashCode();
    }

    public final String getDeviceIpv6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.deviceIpv6;
        int i4 = i2 + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
        return str;
    }

    public final String getDeviceIpv4() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.deviceIpv4;
        int i4 = i3 + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInfoNetwork)) {
            int i2 = FlutterError + 5;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        DeviceInfoNetwork deviceInfoNetwork = (DeviceInfoNetwork) other;
        if (!Intrinsics.areEqual(this.deviceIpv6, deviceInfoNetwork.deviceIpv6)) {
            return false;
        }
        if (Intrinsics.areEqual(this.deviceIpv4, deviceInfoNetwork.deviceIpv4)) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final DeviceInfoNetwork copy(String deviceIpv6, String deviceIpv4) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(deviceIpv4, "");
        DeviceInfoNetwork deviceInfoNetwork = new DeviceInfoNetwork(deviceIpv6, deviceIpv4);
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return deviceInfoNetwork;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.deviceIpv4;
            int i4 = 9 / 0;
        } else {
            str = this.deviceIpv4;
        }
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.deviceIpv6;
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ DeviceInfoNetwork copy$default(DeviceInfoNetwork deviceInfoNetwork, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            str = deviceInfoNetwork.deviceIpv6;
        }
        if ((i & 2) != 0) {
            str2 = deviceInfoNetwork.deviceIpv4;
        }
        DeviceInfoNetwork deviceInfoNetworkCopy = deviceInfoNetwork.copy(str, str2);
        int i5 = IsEnabledMessageCompanion + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return deviceInfoNetworkCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
