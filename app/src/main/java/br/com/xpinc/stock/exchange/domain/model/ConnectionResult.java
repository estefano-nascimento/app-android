package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "", "", "connected", "", "serverName", "", "throwable", "<init>", "(ZLjava/lang/String;Ljava/lang/Throwable;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Throwable;", "copy", "(ZLjava/lang/String;Ljava/lang/Throwable;)Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Z", "getConnected", "Ljava/lang/String;", "getServerName", "Ljava/lang/Throwable;", "getThrowable"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConnectionResult {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean connected;
    private final String serverName;
    private final Throwable throwable;

    public ConnectionResult(boolean z, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "");
        this.connected = z;
        this.serverName = str;
        this.throwable = th;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ConnectionResult(boolean z, String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str = "";
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 15 / 0;
            }
            int i6 = 2 % 2;
            th = null;
        }
        this(z, str, th);
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.connected;
        String str = this.serverName;
        Throwable th = this.throwable;
        StringBuilder sb = new StringBuilder("ConnectionResult(connected=");
        sb.append(z);
        sb.append(", serverName=");
        sb.append(str);
        sb.append(", throwable=");
        sb.append(th);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            UByte$$ExternalSyntheticBackport0.m(this.connected);
            this.serverName.hashCode();
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.connected);
        int iHashCode2 = this.serverName.hashCode();
        Throwable th = this.throwable;
        if (th == null) {
            int i3 = IsEnabledMessageCompanion + 45;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = th.hashCode();
        }
        return (((iM * 31) + iHashCode2) * 31) + iHashCode;
    }

    public final Throwable getThrowable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Throwable th = this.throwable;
        int i4 = i3 + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return th;
    }

    public final String getServerName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.serverName;
        }
        throw null;
    }

    public final boolean getConnected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.connected;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionResult)) {
            int i2 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (this.connected != ((ConnectionResult) other).connected) {
            int i3 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.serverName, r6.serverName)) {
            int i4 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.throwable, r6.throwable))) {
            return true;
        }
        int i6 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ConnectionResult copy(boolean connected, String serverName, Throwable throwable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(serverName, "");
        ConnectionResult connectionResult = new ConnectionResult(connected, serverName, throwable);
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return connectionResult;
    }

    public final Throwable component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.throwable;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.serverName;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.connected;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ ConnectionResult copy$default(ConnectionResult connectionResult, boolean z, String str, Throwable th, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            z = connectionResult.connected;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str = connectionResult.serverName;
        }
        if ((i & 4) != 0) {
            th = connectionResult.throwable;
        }
        ConnectionResult connectionResultCopy = connectionResult.copy(z, str, th);
        int i5 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 56 / 0;
        }
        return connectionResultCopy;
    }
}
