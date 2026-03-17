package br.com.xpinc.stock.exchange.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)BM\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0003\u0010\n\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJV\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00022\b\b\u0003\u0010\n\u001a\u00020\u00042\b\b\u0003\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\u000fR\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b(\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/GraphRequest;", "", "", "messageType", "", "stock", "periodicity", "", "byQuantity", FirebaseAnalytics.Param.QUANTITY, RemoteConfigConstants.RequestFieldKey.PLATFORM_VERSION, "requestId", "<init>", "(ILjava/lang/String;IZILjava/lang/String;I)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Z", "component5", "component6", "component7", "copy", "(ILjava/lang/String;IZILjava/lang/String;I)Lbr/com/xpinc/stock/exchange/data/model/GraphRequest;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getMessageType", "Ljava/lang/String;", "getStock", "getPeriodicity", "Z", "getByQuantity", "getQuantity", "getPlatformVersion", "getRequestId", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GraphRequest {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private static final String PLATFORM_VERSION = "13.39.0.0";
    private final boolean byQuantity;
    private final int messageType;
    private final int periodicity;
    private final String platformVersion;
    private final int quantity;
    private final int requestId;
    private final String stock;

    public GraphRequest(@Json(name = "MessageType") int i, @Json(name = "Stock") String str, @Json(name = "Periodicity") int i2, @Json(name = "ByQuantity") boolean z, @Json(name = "Quantity") int i3, @Json(name = "PlatformVersion") String str2, @Json(name = "RequestId") int i4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.messageType = i;
        this.stock = str;
        this.periodicity = i2;
        this.byQuantity = z;
        this.quantity = i3;
        this.platformVersion = str2;
        this.requestId = i4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GraphRequest(int i, String str, int i2, boolean z, int i3, String str2, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        if ((i5 & 32) != 0) {
            int i6 = ColorUtilsCompanion;
            int i7 = i6 + 31;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                throw null;
            }
            int i8 = i6 + 99;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            str3 = PLATFORM_VERSION;
        } else {
            str3 = str2;
        }
        this(i, str, i2, z, i3, str3, i4);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/GraphRequest$Companion;", "", "<init>", "()V", "", "PLATFORM_VERSION", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.messageType;
        String str = this.stock;
        int i3 = this.periodicity;
        boolean z = this.byQuantity;
        int i4 = this.quantity;
        String str2 = this.platformVersion;
        int i5 = this.requestId;
        StringBuilder sb = new StringBuilder("GraphRequest(messageType=");
        sb.append(i2);
        sb.append(", stock=");
        sb.append(str);
        sb.append(", periodicity=");
        sb.append(i3);
        sb.append(", byQuantity=");
        sb.append(z);
        sb.append(", quantity=");
        sb.append(i4);
        sb.append(", platformVersion=");
        sb.append(str2);
        sb.append(", requestId=");
        sb.append(i5);
        sb.append(")");
        String string = sb.toString();
        int i6 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 11 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.messageType * 31) + this.stock.hashCode()) * 31) + this.periodicity) * 31) + UByte$$ExternalSyntheticBackport0.m(this.byQuantity)) * 31) + this.quantity) * 31) + this.platformVersion.hashCode()) * 31) + this.requestId;
        int i4 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getStock() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.stock;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int getRequestId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.requestId;
        int i6 = i2 + 63;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.quantity;
        int i6 = i3 + 67;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getPlatformVersion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.platformVersion;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getPeriodicity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.periodicity;
        int i6 = i3 + 63;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getMessageType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.messageType;
        int i6 = i3 + 47;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean getByQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.byQuantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphRequest)) {
            return false;
        }
        GraphRequest graphRequest = (GraphRequest) other;
        if (this.messageType != graphRequest.messageType) {
            int i2 = IsEnabledMessageCompanion + 81;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 24 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.stock, graphRequest.stock)) {
            return false;
        }
        if (this.periodicity != graphRequest.periodicity) {
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 97;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 11;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.byQuantity != graphRequest.byQuantity) {
            int i9 = ColorUtilsCompanion + 105;
            int i10 = i9 % 128;
            IsEnabledMessageCompanion = i10;
            int i11 = i9 % 2;
            int i12 = i10 + 63;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (this.quantity != graphRequest.quantity || !Intrinsics.areEqual(this.platformVersion, graphRequest.platformVersion)) {
            return false;
        }
        if (this.requestId == graphRequest.requestId) {
            return true;
        }
        int i14 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }

    public final GraphRequest copy(@Json(name = "MessageType") int messageType, @Json(name = "Stock") String stock, @Json(name = "Periodicity") int periodicity, @Json(name = "ByQuantity") boolean byQuantity, @Json(name = "Quantity") int quantity, @Json(name = "PlatformVersion") String platformVersion, @Json(name = "RequestId") int requestId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stock, "");
        Intrinsics.checkNotNullParameter(platformVersion, "");
        GraphRequest graphRequest = new GraphRequest(messageType, stock, periodicity, byQuantity, quantity, platformVersion, requestId);
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 40 / 0;
        }
        return graphRequest;
    }

    public final int component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.requestId;
        int i6 = i2 + 45;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.platformVersion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.quantity;
        int i6 = i2 + 73;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.byQuantity;
        int i4 = i2 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.periodicity;
        int i6 = i3 + 115;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.stock;
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 94 / 0;
        }
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.messageType;
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public static /* synthetic */ GraphRequest copy$default(GraphRequest graphRequest, int i, String str, int i2, boolean z, int i3, String str2, int i4, int i5, Object obj) {
        int i6;
        int i7;
        int i8;
        int i9 = 2 % 2;
        if ((i5 & 1) != 0) {
            int i10 = IsEnabledMessageCompanion + 21;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            i6 = graphRequest.messageType;
        } else {
            i6 = i;
        }
        String str3 = (i5 & 2) != 0 ? graphRequest.stock : str;
        if ((i5 & 4) != 0) {
            int i12 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = graphRequest.periodicity;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            i7 = graphRequest.periodicity;
        } else {
            i7 = i2;
        }
        boolean z2 = (i5 & 8) != 0 ? graphRequest.byQuantity : z;
        if ((i5 & 16) != 0) {
            i8 = graphRequest.quantity;
            int i14 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
        } else {
            i8 = i3;
        }
        return graphRequest.copy(i6, str3, i7, z2, i8, (i5 & 32) != 0 ? graphRequest.platformVersion : str2, (i5 & 64) != 0 ? graphRequest.requestId : i4);
    }

    static {
        int i = FlutterError + 105;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 24 / 0;
        }
    }
}
