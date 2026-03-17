package io.grpc.util;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.firebase.messaging.Constants;
import io.grpc.ConnectivityState;
import io.grpc.LoadBalancer;
import io.grpc.Status;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class GracefulSwitchLoadBalancer extends ForwardingLoadBalancer {
    static final LoadBalancer.SubchannelPicker FlutterError = new LoadBalancer.SubchannelPicker() { // from class: io.grpc.util.GracefulSwitchLoadBalancer.2
        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            return LoadBalancer.PickResult.FlutterError();
        }

        public String toString() {
            return "BUFFER_PICKER";
        }
    };
    boolean ColorUtils;

    @Nullable
    LoadBalancer.Factory IsEnabledMessage;
    final LoadBalancer IsEnabledMessageCompanion;
    LoadBalancer.SubchannelPicker Messages_gKt;
    ConnectivityState ToggleMessage;
    private LoadBalancer ToggleMessageCompanion;
    LoadBalancer WakelockPlusApi;

    @Nullable
    LoadBalancer.Factory WakelockPlusApiCompanion;
    private final LoadBalancer.Helper WakelockPlusApiCompanioncodec2;

    public GracefulSwitchLoadBalancer(LoadBalancer.Helper helper) {
        LoadBalancer loadBalancer = new LoadBalancer() { // from class: io.grpc.util.GracefulSwitchLoadBalancer.1
            @Override // io.grpc.LoadBalancer
            public final void IsEnabledMessageCompanion() {
            }

            @Override // io.grpc.LoadBalancer
            public final void FlutterError(LoadBalancer.ResolvedAddresses resolvedAddresses) {
                throw new IllegalStateException("GracefulSwitchLoadBalancer must switch to a load balancing policy before handling ResolvedAddresses");
            }

            @Override // io.grpc.LoadBalancer
            public final void ColorUtilsCompanion(final Status status) {
                GracefulSwitchLoadBalancer.this.WakelockPlusApiCompanioncodec2.FlutterError(ConnectivityState.TRANSIENT_FAILURE, new LoadBalancer.SubchannelPicker() { // from class: io.grpc.util.GracefulSwitchLoadBalancer.1.1ErrorPicker
                    @Override // io.grpc.LoadBalancer.SubchannelPicker
                    public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
                        return LoadBalancer.PickResult.ColorUtilsCompanion(status);
                    }

                    public String toString() {
                        return MoreObjects.toStringHelper((Class<?>) C1ErrorPicker.class).add(Constants.IPC_BUNDLE_KEY_SEND_ERROR, status).toString();
                    }
                });
            }
        };
        this.IsEnabledMessageCompanion = loadBalancer;
        this.ToggleMessageCompanion = loadBalancer;
        this.WakelockPlusApi = loadBalancer;
        this.WakelockPlusApiCompanioncodec2 = (LoadBalancer.Helper) Preconditions.checkNotNull(helper, "helper");
    }

    /* JADX INFO: renamed from: io.grpc.util.GracefulSwitchLoadBalancer$1PendingHelper, reason: invalid class name */
    class C1PendingHelper extends ForwardingLoadBalancerHelper {
        LoadBalancer IsEnabledMessageCompanion;

        C1PendingHelper() {
        }

        @Override // io.grpc.util.ForwardingLoadBalancerHelper
        protected final LoadBalancer.Helper IsEnabledMessageCompanion() {
            return GracefulSwitchLoadBalancer.this.WakelockPlusApiCompanioncodec2;
        }

        @Override // io.grpc.util.ForwardingLoadBalancerHelper, io.grpc.LoadBalancer.Helper
        public final void FlutterError(ConnectivityState connectivityState, LoadBalancer.SubchannelPicker subchannelPicker) {
            if (this.IsEnabledMessageCompanion == GracefulSwitchLoadBalancer.this.WakelockPlusApi) {
                Preconditions.checkState(GracefulSwitchLoadBalancer.this.ColorUtils, "there's pending lb while current lb has been out of READY");
                GracefulSwitchLoadBalancer.this.ToggleMessage = connectivityState;
                GracefulSwitchLoadBalancer.this.Messages_gKt = subchannelPicker;
                if (connectivityState == ConnectivityState.READY) {
                    GracefulSwitchLoadBalancer.this.ColorUtils();
                    return;
                }
                return;
            }
            if (this.IsEnabledMessageCompanion == GracefulSwitchLoadBalancer.this.ToggleMessageCompanion) {
                GracefulSwitchLoadBalancer.this.ColorUtils = connectivityState == ConnectivityState.READY;
                if (GracefulSwitchLoadBalancer.this.ColorUtils || GracefulSwitchLoadBalancer.this.WakelockPlusApi == GracefulSwitchLoadBalancer.this.IsEnabledMessageCompanion) {
                    GracefulSwitchLoadBalancer.this.WakelockPlusApiCompanioncodec2.FlutterError(connectivityState, subchannelPicker);
                } else {
                    GracefulSwitchLoadBalancer.this.ColorUtils();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void ColorUtils() {
        this.WakelockPlusApiCompanioncodec2.FlutterError(this.ToggleMessage, this.Messages_gKt);
        this.ToggleMessageCompanion.IsEnabledMessageCompanion();
        this.ToggleMessageCompanion = this.WakelockPlusApi;
        this.IsEnabledMessage = this.WakelockPlusApiCompanion;
        this.WakelockPlusApi = this.IsEnabledMessageCompanion;
        this.WakelockPlusApiCompanion = null;
    }

    @Override // io.grpc.util.ForwardingLoadBalancer, io.grpc.LoadBalancer
    public final void IsEnabledMessageCompanion() {
        this.WakelockPlusApi.IsEnabledMessageCompanion();
        this.ToggleMessageCompanion.IsEnabledMessageCompanion();
    }

    @Override // io.grpc.util.ForwardingLoadBalancer
    protected final LoadBalancer FlutterError() {
        LoadBalancer loadBalancer = this.WakelockPlusApi;
        return loadBalancer == this.IsEnabledMessageCompanion ? this.ToggleMessageCompanion : loadBalancer;
    }
}
