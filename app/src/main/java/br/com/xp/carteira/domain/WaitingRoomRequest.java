package br.com.xp.carteira.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/carteira/domain/WaitingRoomRequest;", "", "", "id", "privateKeyId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/carteira/domain/WaitingRoomRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getPrivateKeyId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WaitingRoomRequest {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String id;
    private final String privateKeyId;

    public WaitingRoomRequest(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = str;
        this.privateKeyId = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.privateKeyId;
        StringBuilder sb = new StringBuilder("WaitingRoomRequest(id=");
        sb.append(str);
        sb.append(", privateKeyId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.id.hashCode() / 30) - this.privateKeyId.hashCode() : (this.id.hashCode() * 31) + this.privateKeyId.hashCode();
        int i3 = FlutterError + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getPrivateKeyId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.privateKeyId;
        int i4 = i2 + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getId() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.id;
            int i4 = 44 / 0;
        } else {
            str = this.id;
        }
        int i5 = i3 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitingRoomRequest)) {
            return false;
        }
        WaitingRoomRequest waitingRoomRequest = (WaitingRoomRequest) other;
        if (!Intrinsics.areEqual(this.id, waitingRoomRequest.id)) {
            int i3 = FlutterError + 51;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.privateKeyId, waitingRoomRequest.privateKeyId)) {
            return true;
        }
        int i5 = IsEnabledMessageCompanion + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final WaitingRoomRequest copy(String id, String privateKeyId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(privateKeyId, "");
        WaitingRoomRequest waitingRoomRequest = new WaitingRoomRequest(id, privateKeyId);
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return waitingRoomRequest;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.privateKeyId;
        int i4 = i3 + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ WaitingRoomRequest copy$default(WaitingRoomRequest waitingRoomRequest, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            int i5 = i3 + 81;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                String str3 = waitingRoomRequest.id;
                throw null;
            }
            str = waitingRoomRequest.id;
        }
        if ((i & 2) != 0) {
            str2 = waitingRoomRequest.privateKeyId;
            int i6 = i3 + 81;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return waitingRoomRequest.copy(str, str2);
    }
}
