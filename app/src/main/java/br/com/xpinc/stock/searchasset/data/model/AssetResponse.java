package br.com.xpinc.stock.searchasset.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ$\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/searchasset/data/model/AssetResponse;", "", "", "symbol", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/searchasset/data/model/Asset;", "toDomain", "()Lbr/com/xpinc/stock/searchasset/data/model/Asset;", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/searchasset/data/model/AssetResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getSymbol", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AssetResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final String symbol;

    public AssetResponse(@Json(name = "symbol") String str, @Json(name = "description") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.symbol = str;
        this.description = str2;
    }

    public final Asset toDomain() {
        int i = 2 % 2;
        Asset asset = new Asset(this.symbol, this.description);
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return asset;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.symbol;
        String str2 = this.description;
        StringBuilder sb = new StringBuilder("AssetResponse(symbol=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.symbol.hashCode();
        return i3 == 0 ? (iHashCode << 20) >>> this.description.hashCode() : (iHashCode * 31) + this.description.hashCode();
    }

    public final String getSymbol() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.symbol;
            int i4 = 40 / 0;
        } else {
            str = this.symbol;
        }
        int i5 = i3 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 28 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetResponse)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.symbol, ((AssetResponse) other).symbol)) {
            int i2 = FlutterError + 105;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.description, r6.description))) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AssetResponse copy(@Json(name = "symbol") String symbol, @Json(name = "description") String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(description, "");
        AssetResponse assetResponse = new AssetResponse(symbol, description);
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return assetResponse;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.symbol;
        int i4 = i2 + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AssetResponse copy$default(AssetResponse assetResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 5;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = assetResponse.symbol;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 67;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = assetResponse.description;
        }
        return assetResponse.copy(str, str2);
    }
}
