package br.com.xpinc.stock.home.investment.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J^\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u001a\u0010\n\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/home/investment/domain/model/Asset;", "", "", "name", "assetDescription", "tradeTime", "status", "lastPriceFormatted", "", "lastPrice", "netChange", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;D)V", "getAssetImageUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Double;", "component7", "()D", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;D)Lbr/com/xpinc/stock/home/investment/domain/model/Asset;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getAssetDescription", "getTradeTime", "getStatus", "getLastPriceFormatted", "Ljava/lang/Double;", "getLastPrice", "D", "getNetChange"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Asset {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String assetDescription;
    private final Double lastPrice;
    private final String lastPriceFormatted;
    private final String name;
    private final double netChange;
    private final String status;
    private final String tradeTime;

    public Asset(String str, String str2, String str3, String str4, String str5, Double d, double d2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.name = str;
        this.assetDescription = str2;
        this.tradeTime = str3;
        this.status = str4;
        this.lastPriceFormatted = str5;
        this.lastPrice = d;
        this.netChange = d2;
    }

    public final String getAssetImageUrl() {
        String strSubstring;
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this.name.length() >= 4) {
            strSubstring = this.name.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            int i4 = ColorUtilsCompanion + 19;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            strSubstring = this.name;
        }
        StringBuilder sb = new StringBuilder("https://xpmobilestatic.xpi.com.br/tickers/");
        sb.append(strSubstring);
        sb.append(".png");
        return sb.toString();
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.assetDescription;
        String str3 = this.tradeTime;
        String str4 = this.status;
        String str5 = this.lastPriceFormatted;
        Double d = this.lastPrice;
        double d2 = this.netChange;
        StringBuilder sb = new StringBuilder("Asset(name=");
        sb.append(str);
        sb.append(", assetDescription=");
        sb.append(str2);
        sb.append(", tradeTime=");
        sb.append(str3);
        sb.append(", status=");
        sb.append(str4);
        sb.append(", lastPriceFormatted=");
        sb.append(str5);
        sb.append(", lastPrice=");
        sb.append(d);
        sb.append(", netChange=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.name.hashCode();
        String str = this.assetDescription;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 25;
            ColorUtils = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.tradeTime;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        int iHashCode5 = this.status.hashCode();
        String str3 = this.lastPriceFormatted;
        if (str3 == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
            int i3 = ColorUtilsCompanion + 63;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        Double d = this.lastPrice;
        return (((((((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode2) * 31) + (d != null ? d.hashCode() : 0)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.netChange);
    }

    public final String getTradeTime() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.tradeTime;
        int i5 = i3 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getStatus() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.status;
            int i4 = 48 / 0;
        } else {
            str = this.status;
        }
        int i5 = i3 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final double getNetChange() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.netChange;
        int i4 = i3 + 37;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return d;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.name;
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
        return str;
    }

    public final String getLastPriceFormatted() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.lastPriceFormatted;
            int i4 = 32 / 0;
        } else {
            str = this.lastPriceFormatted;
        }
        int i5 = i3 + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getLastPrice() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.lastPrice;
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 52 / 0;
        }
        return d;
    }

    public final String getAssetDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.assetDescription;
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Asset)) {
            int i5 = i3 + 17;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        Asset asset = (Asset) other;
        if (!Intrinsics.areEqual(this.name, asset.name)) {
            int i7 = ColorUtils + 59;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.assetDescription, asset.assetDescription)) {
            int i9 = ColorUtilsCompanion + 47;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.tradeTime, asset.tradeTime)) {
            int i11 = ColorUtils + 57;
            ColorUtilsCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.status, asset.status)) {
            int i12 = ColorUtils + 47;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 17 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.lastPriceFormatted, asset.lastPriceFormatted)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.lastPrice, (Object) asset.lastPrice)) {
            int i14 = ColorUtils + 105;
            ColorUtilsCompanion = i14 % 128;
            int i15 = i14 % 2;
            return false;
        }
        if (Double.compare(this.netChange, asset.netChange) == 0) {
            return true;
        }
        int i16 = ColorUtils + 33;
        ColorUtilsCompanion = i16 % 128;
        return i16 % 2 == 0;
    }

    public final Asset copy(String name, String assetDescription, String tradeTime, String status, String lastPriceFormatted, Double lastPrice, double netChange) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(status, "");
        Asset asset = new Asset(name, assetDescription, tradeTime, status, lastPriceFormatted, lastPrice, netChange);
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return asset;
        }
        throw null;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.netChange;
        if (i4 == 0) {
            int i5 = 9 / 0;
        }
        int i6 = i3 + 125;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final Double component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.lastPrice;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.lastPriceFormatted;
            int i4 = 70 / 0;
        } else {
            str = this.lastPriceFormatted;
        }
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.status;
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.tradeTime;
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.assetDescription;
        int i5 = i3 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        throw null;
    }

    public static /* synthetic */ Asset copy$default(Asset asset, String str, String str2, String str3, String str4, String str5, Double d, double d2, int i, Object obj) {
        String str6;
        String str7;
        String str8;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 71;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str6 = asset.name;
        } else {
            str6 = str;
        }
        String str9 = (i & 2) != 0 ? asset.assetDescription : str2;
        if ((i & 4) != 0) {
            int i8 = ColorUtils + 41;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                String str10 = asset.tradeTime;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str7 = asset.tradeTime;
        } else {
            str7 = str3;
        }
        String str11 = (i & 8) != 0 ? asset.status : str4;
        if ((i & 16) != 0) {
            int i9 = ColorUtilsCompanion + 23;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            str8 = asset.lastPriceFormatted;
        } else {
            str8 = str5;
        }
        Asset assetCopy = asset.copy(str6, str9, str7, str11, str8, (i & 32) != 0 ? asset.lastPrice : d, (i & 64) != 0 ? asset.netChange : d2);
        int i11 = ColorUtils + 57;
        ColorUtilsCompanion = i11 % 128;
        int i12 = i11 % 2;
        return assetCopy;
    }
}
