package br.com.xpinc.commons.shared.sse.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfoResponse;", "", "", "id", "", "connected", "Lbr/com/xpinc/commons/shared/sse/model/AccountDataResponse;", "accountData", "<init>", "(Ljava/lang/String;ZLbr/com/xpinc/commons/shared/sse/model/AccountDataResponse;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()Lbr/com/xpinc/commons/shared/sse/model/AccountDataResponse;", "copy", "(Ljava/lang/String;ZLbr/com/xpinc/commons/shared/sse/model/AccountDataResponse;)Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfoResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Z", "getConnected", "Lbr/com/xpinc/commons/shared/sse/model/AccountDataResponse;", "getAccountData", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConnectionInfoResponse {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    public static final String RESPONSE_SSE_KEY = "ConnectionInfo";
    private final AccountDataResponse accountData;
    private final boolean connected;
    private final String id;

    public ConnectionInfoResponse(@Json(name = "id") String str, @Json(name = "connected") boolean z, @Json(name = "accountData") AccountDataResponse accountDataResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(accountDataResponse, "");
        this.id = str;
        this.connected = z;
        this.accountData = accountDataResponse;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfoResponse$Companion;", "", "<init>", "()V", "", "RESPONSE_SSE_KEY", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        boolean z = this.connected;
        AccountDataResponse accountDataResponse = this.accountData;
        StringBuilder sb = new StringBuilder("ConnectionInfoResponse(id=");
        sb.append(str);
        sb.append(", connected=");
        sb.append(z);
        sb.append(", accountData=");
        sb.append(accountDataResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.id.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.connected)) * 31) + this.accountData.hashCode();
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getId() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.id;
            int i4 = 65 / 0;
        } else {
            str = this.id;
        }
        int i5 = i2 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getConnected() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.connected;
        int i5 = i3 + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final AccountDataResponse getAccountData() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AccountDataResponse accountDataResponse = this.accountData;
        if (i3 != 0) {
            int i4 = 87 / 0;
        }
        return accountDataResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 27;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 59;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof ConnectionInfoResponse)) {
            return false;
        }
        ConnectionInfoResponse connectionInfoResponse = (ConnectionInfoResponse) other;
        if (Intrinsics.areEqual(this.id, connectionInfoResponse.id)) {
            return this.connected == connectionInfoResponse.connected && Intrinsics.areEqual(this.accountData, connectionInfoResponse.accountData);
        }
        int i7 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ConnectionInfoResponse copy(@Json(name = "id") String id, @Json(name = "connected") boolean connected, @Json(name = "accountData") AccountDataResponse accountData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(accountData, "");
        ConnectionInfoResponse connectionInfoResponse = new ConnectionInfoResponse(id, connected, accountData);
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return connectionInfoResponse;
    }

    public final AccountDataResponse component3() {
        AccountDataResponse accountDataResponse;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            accountDataResponse = this.accountData;
            int i4 = 37 / 0;
        } else {
            accountDataResponse = this.accountData;
        }
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return accountDataResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.connected;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.id;
        int i4 = i3 + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
        return str;
    }

    public static /* synthetic */ ConnectionInfoResponse copy$default(ConnectionInfoResponse connectionInfoResponse, String str, boolean z, AccountDataResponse accountDataResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = connectionInfoResponse.id;
            int i3 = ColorUtilsCompanion + 123;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 67;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                boolean z2 = connectionInfoResponse.connected;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            z = connectionInfoResponse.connected;
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtilsCompanion + 125;
            int i7 = i6 % 128;
            IsEnabledMessageCompanion = i7;
            if (i6 % 2 != 0) {
                accountDataResponse = connectionInfoResponse.accountData;
                int i8 = 47 / 0;
            } else {
                accountDataResponse = connectionInfoResponse.accountData;
            }
            int i9 = i7 + 91;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 2 / 3;
            }
        }
        ConnectionInfoResponse connectionInfoResponseCopy = connectionInfoResponse.copy(str, z, accountDataResponse);
        int i11 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 28 / 0;
        }
        return connectionInfoResponseCopy;
    }

    static {
        int i = IsEnabledMessage + 39;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
