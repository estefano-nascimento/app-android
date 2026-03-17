package br.com.xpinc.stock.home.investment.data.model;

import br.com.xpinc.stock.home.investment.domain.model.Asset;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J^\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\n\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0017R\u001a\u0010\n\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/home/investment/data/model/AssetResponse;", "", "", "name", "assetDescription", "tradeTime", "status", "lastPriceFormatted", "", "lastPrice", "netChange", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;D)V", "Lbr/com/xpinc/stock/home/investment/domain/model/Asset;", "toDomain", "()Lbr/com/xpinc/stock/home/investment/domain/model/Asset;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Double;", "component7", "()D", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;D)Lbr/com/xpinc/stock/home/investment/data/model/AssetResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getAssetDescription", "getTradeTime", "getStatus", "getLastPriceFormatted", "Ljava/lang/Double;", "getLastPrice", "D", "getNetChange"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AssetResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String assetDescription;
    private final Double lastPrice;
    private final String lastPriceFormatted;
    private final String name;
    private final double netChange;
    private final String status;
    private final String tradeTime;

    public AssetResponse(@Json(name = "name") String str, @Json(name = "assetDescription") String str2, @Json(name = "tradeTime") String str3, @Json(name = "status") String str4, @Json(name = "lastPriceFormated") String str5, @Json(name = "lastPrice") Double d, @Json(name = "netChange") double d2) {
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

    public final Asset toDomain() {
        int i = 2 % 2;
        Asset asset = new Asset(this.name, this.assetDescription, this.tradeTime, this.status, this.lastPriceFormatted, this.lastPrice, this.netChange);
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return asset;
        }
        throw null;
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
        StringBuilder sb = new StringBuilder("AssetResponse(name=");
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
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 58 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        String str;
        int iHashCode2;
        int i;
        int iHashCode3;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 55;
        FlutterError = i3 % 128;
        int iHashCode4 = 1;
        if (i3 % 2 != 0) {
            iHashCode = this.name.hashCode();
            str = this.assetDescription;
            if (str == null) {
                i = 1;
                iHashCode2 = i;
                iHashCode3 = 0;
            } else {
                iHashCode2 = 1;
                iHashCode3 = str.hashCode();
            }
        } else {
            iHashCode = this.name.hashCode();
            str = this.assetDescription;
            if (str == null) {
                i = 0;
                iHashCode2 = i;
                iHashCode3 = 0;
            } else {
                iHashCode2 = 0;
                iHashCode3 = str.hashCode();
            }
        }
        String str2 = this.tradeTime;
        if (str2 == null) {
            int i4 = FlutterError + 43;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                iHashCode4 = 0;
            }
        } else {
            iHashCode4 = str2.hashCode();
        }
        int iHashCode5 = this.status.hashCode();
        String str3 = this.lastPriceFormatted;
        int iHashCode6 = str3 != null ? str3.hashCode() : 0;
        Double d = this.lastPrice;
        if (d != null) {
            iHashCode2 = d.hashCode();
        }
        return (((((((((((iHashCode * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode2) * 31) + UByte$$ExternalSyntheticBackport0.m(this.netChange);
    }

    public final String getTradeTime() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.tradeTime;
        int i4 = i3 + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.status;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return str;
    }

    public final double getNetChange() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.netChange;
        int i4 = i3 + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLastPriceFormatted() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.lastPriceFormatted;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getLastPrice() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.lastPrice;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getAssetDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.assetDescription;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetResponse)) {
            return false;
        }
        AssetResponse assetResponse = (AssetResponse) other;
        if (!Intrinsics.areEqual(this.name, assetResponse.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.assetDescription, assetResponse.assetDescription)) {
            int i4 = FlutterError + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.tradeTime, assetResponse.tradeTime)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.status, assetResponse.status)) {
            int i6 = ColorUtilsCompanion + 37;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.lastPriceFormatted, assetResponse.lastPriceFormatted)) {
            int i8 = FlutterError + 117;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.lastPrice, (Object) assetResponse.lastPrice)) {
            int i10 = ColorUtilsCompanion + 41;
            FlutterError = i10 % 128;
            return i10 % 2 != 0;
        }
        if (Double.compare(this.netChange, assetResponse.netChange) != 0) {
            int i11 = FlutterError + 11;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        int i13 = ColorUtilsCompanion + 111;
        FlutterError = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 80 / 0;
        }
        return true;
    }

    public final AssetResponse copy(@Json(name = "name") String name, @Json(name = "assetDescription") String assetDescription, @Json(name = "tradeTime") String tradeTime, @Json(name = "status") String status, @Json(name = "lastPriceFormated") String lastPriceFormatted, @Json(name = "lastPrice") Double lastPrice, @Json(name = "netChange") double netChange) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(status, "");
        AssetResponse assetResponse = new AssetResponse(name, assetDescription, tradeTime, status, lastPriceFormatted, lastPrice, netChange);
        int i2 = FlutterError + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return assetResponse;
        }
        throw null;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.netChange;
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.lastPrice;
        int i5 = i2 + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.lastPriceFormatted;
        int i5 = i2 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.tradeTime;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.assetDescription;
        int i5 = i3 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ AssetResponse copy$default(AssetResponse assetResponse, String str, String str2, String str3, String str4, String str5, Double d, double d2, int i, Object obj) {
        String str6;
        String str7;
        String str8;
        String str9;
        Double d3;
        int i2 = 2 % 2;
        int i3 = FlutterError + 111;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0 || (i & 1) == 0) {
            str6 = str;
        } else {
            str6 = assetResponse.name;
            int i5 = i4 + 89;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            str7 = assetResponse.assetDescription;
            int i7 = i4 + 123;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        } else {
            str7 = str2;
        }
        String str10 = (i & 4) != 0 ? assetResponse.tradeTime : str3;
        if ((i & 8) != 0) {
            int i9 = i4 + 63;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                String str11 = assetResponse.status;
                throw null;
            }
            str8 = assetResponse.status;
        } else {
            str8 = str4;
        }
        if ((i & 16) != 0) {
            int i10 = FlutterError + 53;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                str9 = assetResponse.lastPriceFormatted;
                int i11 = 4 / 0;
            } else {
                str9 = assetResponse.lastPriceFormatted;
            }
        } else {
            str9 = str5;
        }
        if ((i & 32) != 0) {
            int i12 = FlutterError + 79;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            d3 = assetResponse.lastPrice;
        } else {
            d3 = d;
        }
        return assetResponse.copy(str6, str7, str10, str8, str9, d3, (i & 64) != 0 ? assetResponse.netChange : d2);
    }
}
