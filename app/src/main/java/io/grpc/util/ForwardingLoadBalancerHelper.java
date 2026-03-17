package io.grpc.util;

import com.google.common.base.MoreObjects;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.LoadBalancer;
import io.grpc.SynchronizationContext;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ForwardingLoadBalancerHelper extends LoadBalancer.Helper {
    protected abstract LoadBalancer.Helper IsEnabledMessageCompanion();

    @Override // io.grpc.LoadBalancer.Helper
    public LoadBalancer.Subchannel IsEnabledMessage(LoadBalancer.CreateSubchannelArgs createSubchannelArgs) {
        return IsEnabledMessageCompanion().IsEnabledMessage(createSubchannelArgs);
    }

    @Override // io.grpc.LoadBalancer.Helper
    public void FlutterError(ConnectivityState connectivityState, LoadBalancer.SubchannelPicker subchannelPicker) {
        IsEnabledMessageCompanion().FlutterError(connectivityState, subchannelPicker);
    }

    @Override // io.grpc.LoadBalancer.Helper
    public final void ColorUtils() {
        IsEnabledMessageCompanion().ColorUtils();
    }

    @Override // io.grpc.LoadBalancer.Helper
    public final SynchronizationContext ColorUtilsCompanion() {
        return IsEnabledMessageCompanion().ColorUtilsCompanion();
    }

    @Override // io.grpc.LoadBalancer.Helper
    public final ScheduledExecutorService FlutterError() {
        return IsEnabledMessageCompanion().FlutterError();
    }

    @Override // io.grpc.LoadBalancer.Helper
    public final ChannelLogger IsEnabledMessage() {
        return IsEnabledMessageCompanion().IsEnabledMessage();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", IsEnabledMessageCompanion()).toString();
    }
}
