package io.grpc.util;

import com.google.common.base.MoreObjects;
import io.grpc.Attributes;
import io.grpc.EquivalentAddressGroup;
import io.grpc.LoadBalancer;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ForwardingSubchannel extends LoadBalancer.Subchannel {
    protected abstract LoadBalancer.Subchannel WakelockPlusApiCompanion();

    @Override // io.grpc.LoadBalancer.Subchannel
    public void ColorUtilsCompanion(LoadBalancer.SubchannelStateListener subchannelStateListener) {
        WakelockPlusApiCompanion().ColorUtilsCompanion(subchannelStateListener);
    }

    @Override // io.grpc.LoadBalancer.Subchannel
    public final void WakelockPlusApi() {
        WakelockPlusApiCompanion().WakelockPlusApi();
    }

    @Override // io.grpc.LoadBalancer.Subchannel
    public final void IsEnabledMessage() {
        WakelockPlusApiCompanion().IsEnabledMessage();
    }

    @Override // io.grpc.LoadBalancer.Subchannel
    public final List<EquivalentAddressGroup> ColorUtils() {
        return WakelockPlusApiCompanion().ColorUtils();
    }

    @Override // io.grpc.LoadBalancer.Subchannel
    public Attributes IsEnabledMessageCompanion() {
        return WakelockPlusApiCompanion().IsEnabledMessageCompanion();
    }

    @Override // io.grpc.LoadBalancer.Subchannel
    public final Object FlutterError() {
        return WakelockPlusApiCompanion().FlutterError();
    }

    @Override // io.grpc.LoadBalancer.Subchannel
    public void ColorUtilsCompanion(List<EquivalentAddressGroup> list) {
        WakelockPlusApiCompanion().ColorUtilsCompanion(list);
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", WakelockPlusApiCompanion()).toString();
    }
}
