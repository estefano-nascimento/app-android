package io.grpc;

import com.google.common.base.Preconditions;
import io.grpc.Status;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectivityStateInfo {
    public final Status ColorUtils;
    public final ConnectivityState IsEnabledMessageCompanion;

    public static ConnectivityStateInfo IsEnabledMessageCompanion(ConnectivityState connectivityState) {
        Preconditions.checkArgument(connectivityState != ConnectivityState.TRANSIENT_FAILURE, "state is TRANSIENT_ERROR. Use forError() instead");
        return new ConnectivityStateInfo(connectivityState, Status.WakelockPlusApiCompanioncodec2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ConnectivityStateInfo)) {
            return false;
        }
        ConnectivityStateInfo connectivityStateInfo = (ConnectivityStateInfo) obj;
        return this.IsEnabledMessageCompanion.equals(connectivityStateInfo.IsEnabledMessageCompanion) && this.ColorUtils.equals(connectivityStateInfo.ColorUtils);
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode() ^ this.ColorUtils.hashCode();
    }

    private ConnectivityStateInfo(ConnectivityState connectivityState, Status status) {
        this.IsEnabledMessageCompanion = (ConnectivityState) Preconditions.checkNotNull(connectivityState, "state is null");
        this.ColorUtils = (Status) Preconditions.checkNotNull(status, "status is null");
    }

    public static ConnectivityStateInfo FlutterError(Status status) {
        Preconditions.checkArgument(!(Status.Code.OK == status.ICustomTabsCallbackStub), "The error status must not be OK");
        return new ConnectivityStateInfo(ConnectivityState.TRANSIENT_FAILURE, status);
    }

    public final String toString() {
        if (Status.Code.OK == this.ColorUtils.ICustomTabsCallbackStub) {
            return this.IsEnabledMessageCompanion.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("(");
        sb.append(this.ColorUtils);
        sb.append(")");
        return sb.toString();
    }
}
