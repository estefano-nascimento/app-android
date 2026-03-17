package br.com.xpinc.commons.shared.sse.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfoResponse;", "Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfoResponse;)Lbr/com/xpinc/commons/shared/sse/model/ConnectionInfo;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ConnectionInfoMapperKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static final ConnectionInfo ColorUtilsCompanion(ConnectionInfoResponse connectionInfoResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(connectionInfoResponse, "");
        ConnectionInfo connectionInfo = new ConnectionInfo(connectionInfoResponse.getId(), connectionInfoResponse.getConnected(), new AccountData(connectionInfoResponse.getAccountData().getAccount(), connectionInfoResponse.getAccountData().getBrand()));
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return connectionInfo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
