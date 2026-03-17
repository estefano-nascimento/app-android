package br.com.xpinc.antifraud.data.models;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/data/models/AntifraudChannelData;", "", "", "productId", "", AppsFlyerProperties.CHANNEL, "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/antifraud/data/models/AntifraudChannelData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getProductId", "Ljava/lang/String;", "getChannel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudChannelData {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String channel;
    private final int productId;

    public AntifraudChannelData(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.productId = i;
        this.channel = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.productId;
        String str = this.channel;
        StringBuilder sb = new StringBuilder("AntifraudChannelData(productId=");
        sb.append(i2);
        sb.append(", channel=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.productId * 31) + this.channel.hashCode();
        int i4 = ColorUtils + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final int getProductId() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 61;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0) {
            i = this.productId;
            int i5 = 22 / 0;
        } else {
            i = this.productId;
        }
        int i6 = i4 + 119;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String getChannel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.channel;
        int i5 = i3 + 111;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 11;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof AntifraudChannelData)) {
            return false;
        }
        AntifraudChannelData antifraudChannelData = (AntifraudChannelData) other;
        if (this.productId == antifraudChannelData.productId) {
            return Intrinsics.areEqual(this.channel, antifraudChannelData.channel);
        }
        int i3 = IsEnabledMessage + 111;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AntifraudChannelData copy(int productId, String channel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(channel, "");
        AntifraudChannelData antifraudChannelData = new AntifraudChannelData(productId, channel);
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return antifraudChannelData;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.channel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.productId;
        int i6 = i3 + 33;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public static /* synthetic */ AntifraudChannelData copy$default(AntifraudChannelData antifraudChannelData, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 75;
        int i5 = i4 % 128;
        ColorUtils = i5;
        if (i4 % 2 == 0 && (i2 & 1) != 0) {
            i = antifraudChannelData.productId;
        }
        if ((i2 & 2) != 0) {
            int i6 = i5 + 29;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                String str2 = antifraudChannelData.channel;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = antifraudChannelData.channel;
        }
        return antifraudChannelData.copy(i, str);
    }
}
