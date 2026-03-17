package rico.com.br.library.bull.socketsdk.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)BM\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0003\u0010\n\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJV\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00022\b\b\u0003\u0010\n\u001a\u00020\u00042\b\b\u0003\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\u000fR\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b(\u0010\u000f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/GraphRequest;", "", "", "messageType", "", "stock", "periodicity", "", "byQuantity", FirebaseAnalytics.Param.QUANTITY, RemoteConfigConstants.RequestFieldKey.PLATFORM_VERSION, "requestId", "<init>", "(ILjava/lang/String;IZILjava/lang/String;I)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Z", "component5", "component6", "component7", "copy", "(ILjava/lang/String;IZILjava/lang/String;I)Lrico/com/br/library/bull/socketsdk/data/model/GraphRequest;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getMessageType", "Ljava/lang/String;", "getStock", "getPeriodicity", "Z", "getByQuantity", "getQuantity", "getPlatformVersion", "getRequestId", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GraphRequest {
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

    public /* synthetic */ GraphRequest(int i, String str, int i2, boolean z, int i3, String str2, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, i2, z, i3, (i5 & 32) != 0 ? PLATFORM_VERSION : str2, i4);
    }

    public final String toString() {
        int i = this.messageType;
        String str = this.stock;
        int i2 = this.periodicity;
        boolean z = this.byQuantity;
        int i3 = this.quantity;
        String str2 = this.platformVersion;
        int i4 = this.requestId;
        StringBuilder sb = new StringBuilder("GraphRequest(messageType=");
        sb.append(i);
        sb.append(", stock=");
        sb.append(str);
        sb.append(", periodicity=");
        sb.append(i2);
        sb.append(", byQuantity=");
        sb.append(z);
        sb.append(", quantity=");
        sb.append(i3);
        sb.append(", platformVersion=");
        sb.append(str2);
        sb.append(", requestId=");
        sb.append(i4);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((this.messageType * 31) + this.stock.hashCode()) * 31) + this.periodicity) * 31) + UByte$$ExternalSyntheticBackport0.m(this.byQuantity)) * 31) + this.quantity) * 31) + this.platformVersion.hashCode()) * 31) + this.requestId;
    }

    public final String getStock() {
        return this.stock;
    }

    public final int getRequestId() {
        return this.requestId;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getPlatformVersion() {
        return this.platformVersion;
    }

    public final int getPeriodicity() {
        return this.periodicity;
    }

    public final int getMessageType() {
        return this.messageType;
    }

    public final boolean getByQuantity() {
        return this.byQuantity;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphRequest)) {
            return false;
        }
        GraphRequest graphRequest = (GraphRequest) other;
        return this.messageType == graphRequest.messageType && Intrinsics.areEqual(this.stock, graphRequest.stock) && this.periodicity == graphRequest.periodicity && this.byQuantity == graphRequest.byQuantity && this.quantity == graphRequest.quantity && Intrinsics.areEqual(this.platformVersion, graphRequest.platformVersion) && this.requestId == graphRequest.requestId;
    }

    public final GraphRequest copy(@Json(name = "MessageType") int messageType, @Json(name = "Stock") String stock, @Json(name = "Periodicity") int periodicity, @Json(name = "ByQuantity") boolean byQuantity, @Json(name = "Quantity") int quantity, @Json(name = "PlatformVersion") String platformVersion, @Json(name = "RequestId") int requestId) {
        Intrinsics.checkNotNullParameter(stock, "");
        Intrinsics.checkNotNullParameter(platformVersion, "");
        return new GraphRequest(messageType, stock, periodicity, byQuantity, quantity, platformVersion, requestId);
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPlatformVersion() {
        return this.platformVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getByQuantity() {
        return this.byQuantity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPeriodicity() {
        return this.periodicity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStock() {
        return this.stock;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMessageType() {
        return this.messageType;
    }

    public static /* synthetic */ GraphRequest copy$default(GraphRequest graphRequest, int i, String str, int i2, boolean z, int i3, String str2, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = graphRequest.messageType;
        }
        if ((i5 & 2) != 0) {
            str = graphRequest.stock;
        }
        String str3 = str;
        if ((i5 & 4) != 0) {
            i2 = graphRequest.periodicity;
        }
        int i6 = i2;
        if ((i5 & 8) != 0) {
            z = graphRequest.byQuantity;
        }
        boolean z2 = z;
        if ((i5 & 16) != 0) {
            i3 = graphRequest.quantity;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            str2 = graphRequest.platformVersion;
        }
        String str4 = str2;
        if ((i5 & 64) != 0) {
            i4 = graphRequest.requestId;
        }
        return graphRequest.copy(i, str3, i6, z2, i7, str4, i4);
    }
}
