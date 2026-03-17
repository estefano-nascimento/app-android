package br.com.xpinc.commons.shared.sse.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;", "", "", "id", "", "connected", "Lbr/com/xpinc/commons/shared/sse/model/AccountData;", "accountData", "<init>", "(Ljava/lang/String;ZLbr/com/xpinc/commons/shared/sse/model/AccountData;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()Lbr/com/xpinc/commons/shared/sse/model/AccountData;", "copy", "(Ljava/lang/String;ZLbr/com/xpinc/commons/shared/sse/model/AccountData;)Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Z", "getConnected", "Lbr/com/xpinc/commons/shared/sse/model/AccountData;", "getAccountData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConnectionInfo {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final AccountData accountData;
    private final boolean connected;
    private final String id;

    public ConnectionInfo(String str, boolean z, AccountData accountData) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(accountData, "");
        this.id = str;
        this.connected = z;
        this.accountData = accountData;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        boolean z = this.connected;
        AccountData accountData = this.accountData;
        StringBuilder sb = new StringBuilder("ConnectionInfo(id=");
        sb.append(str);
        sb.append(", connected=");
        sb.append(z);
        sb.append(", accountData=");
        sb.append(accountData);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 32 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.id.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.connected)) * 31) + this.accountData.hashCode();
        int i4 = ColorUtils + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.id;
        int i4 = i2 + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean getConnected() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.connected;
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
        return z;
    }

    public final AccountData getAccountData() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AccountData accountData = this.accountData;
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return accountData;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionInfo)) {
            return false;
        }
        ConnectionInfo connectionInfo = (ConnectionInfo) other;
        if (!Intrinsics.areEqual(this.id, connectionInfo.id)) {
            int i2 = ColorUtils + 55;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (this.connected != connectionInfo.connected) {
            int i3 = IsEnabledMessageCompanion + 117;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.accountData, connectionInfo.accountData)) {
            int i5 = IsEnabledMessageCompanion + 21;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        int i7 = ColorUtils + 49;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final ConnectionInfo copy(String id, boolean connected, AccountData accountData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(accountData, "");
        ConnectionInfo connectionInfo = new ConnectionInfo(id, connected, accountData);
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return connectionInfo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AccountData component3() {
        AccountData accountData;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            accountData = this.accountData;
            int i4 = 10 / 0;
        } else {
            accountData = this.accountData;
        }
        int i5 = i3 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return accountData;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.connected;
        int i5 = i3 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ ConnectionInfo copy$default(ConnectionInfo connectionInfo, String str, boolean z, AccountData accountData, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 5;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 19;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str = connectionInfo.id;
        }
        if ((i & 2) != 0) {
            z = connectionInfo.connected;
        }
        if ((i & 4) != 0) {
            int i8 = i4 + 115;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                AccountData accountData2 = connectionInfo.accountData;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            accountData = connectionInfo.accountData;
        }
        ConnectionInfo connectionInfoCopy = connectionInfo.copy(str, z, accountData);
        int i9 = IsEnabledMessageCompanion + 59;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return connectionInfoCopy;
    }
}
