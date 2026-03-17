package io.grpc.internal;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.LoadBalancerRegistry;
import io.grpc.NameResolver;
import io.grpc.Status;
import io.grpc.internal.ServiceConfigUtil;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class AutoConfiguredLoadBalancerFactory {
    private final String ColorUtils;
    private final LoadBalancerRegistry ColorUtilsCompanion;

    static /* synthetic */ LoadBalancerProvider IsEnabledMessage(AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory, String str, String str2) throws PolicyException {
        LoadBalancerProvider loadBalancerProviderFlutterError = autoConfiguredLoadBalancerFactory.ColorUtilsCompanion.FlutterError(str);
        if (loadBalancerProviderFlutterError != null) {
            return loadBalancerProviderFlutterError;
        }
        StringBuilder sb = new StringBuilder("Trying to load '");
        sb.append(str);
        sb.append("' because ");
        sb.append(str2);
        sb.append(", but it's unavailable");
        throw new PolicyException(sb.toString(), (byte) 0);
    }

    public AutoConfiguredLoadBalancerFactory(String str) {
        this(LoadBalancerRegistry.IsEnabledMessage(), str);
    }

    private AutoConfiguredLoadBalancerFactory(LoadBalancerRegistry loadBalancerRegistry, String str) {
        this.ColorUtilsCompanion = (LoadBalancerRegistry) Preconditions.checkNotNull(loadBalancerRegistry, "registry");
        this.ColorUtils = (String) Preconditions.checkNotNull(str, "defaultPolicy");
    }

    static final class NoopLoadBalancer extends LoadBalancer {
        @Override // io.grpc.LoadBalancer
        public final void ColorUtilsCompanion(Status status) {
        }

        @Override // io.grpc.LoadBalancer
        public final boolean ColorUtilsCompanion(LoadBalancer.ResolvedAddresses resolvedAddresses) {
            return true;
        }

        @Override // io.grpc.LoadBalancer
        @Deprecated
        public final void FlutterError(LoadBalancer.ResolvedAddresses resolvedAddresses) {
        }

        @Override // io.grpc.LoadBalancer
        public final void IsEnabledMessageCompanion() {
        }

        private NoopLoadBalancer() {
        }

        /* synthetic */ NoopLoadBalancer(byte b) {
            this();
        }
    }

    public final class AutoConfiguredLoadBalancer {
        private final LoadBalancer.Helper ColorUtilsCompanion;
        LoadBalancer FlutterError;
        private LoadBalancerProvider IsEnabledMessage;

        AutoConfiguredLoadBalancer(LoadBalancer.Helper helper) {
            this.ColorUtilsCompanion = helper;
            LoadBalancerProvider loadBalancerProviderFlutterError = AutoConfiguredLoadBalancerFactory.this.ColorUtilsCompanion.FlutterError(AutoConfiguredLoadBalancerFactory.this.ColorUtils);
            this.IsEnabledMessage = loadBalancerProviderFlutterError;
            if (loadBalancerProviderFlutterError == null) {
                StringBuilder sb = new StringBuilder("Could not find policy '");
                sb.append(AutoConfiguredLoadBalancerFactory.this.ColorUtils);
                sb.append("'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
                throw new IllegalStateException(sb.toString());
            }
            this.FlutterError = loadBalancerProviderFlutterError.IsEnabledMessage(helper);
        }

        final boolean IsEnabledMessageCompanion(LoadBalancer.ResolvedAddresses resolvedAddresses) {
            ServiceConfigUtil.PolicySelection policySelection = (ServiceConfigUtil.PolicySelection) resolvedAddresses.IsEnabledMessage;
            byte b = 0;
            if (policySelection == null) {
                try {
                    AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory = AutoConfiguredLoadBalancerFactory.this;
                    policySelection = new ServiceConfigUtil.PolicySelection(AutoConfiguredLoadBalancerFactory.IsEnabledMessage(autoConfiguredLoadBalancerFactory, autoConfiguredLoadBalancerFactory.ColorUtils, "using default policy"), null);
                } catch (PolicyException e) {
                    Status status = Status.WakelockPlusApi;
                    String message = e.getMessage();
                    if (!Objects.equal(status.ICustomTabsServiceDefault, message)) {
                        status = new Status(status.ICustomTabsCallbackStub, message, status.ICustomTabsCallback);
                    }
                    this.ColorUtilsCompanion.FlutterError(ConnectivityState.TRANSIENT_FAILURE, new FailingPicker(status));
                    this.FlutterError.IsEnabledMessageCompanion();
                    this.IsEnabledMessage = null;
                    this.FlutterError = new NoopLoadBalancer(b);
                    return true;
                }
            }
            if (this.IsEnabledMessage == null || !policySelection.FlutterError.IsEnabledMessageCompanion().equals(this.IsEnabledMessage.IsEnabledMessageCompanion())) {
                this.ColorUtilsCompanion.FlutterError(ConnectivityState.CONNECTING, new EmptyPicker(b));
                this.FlutterError.IsEnabledMessageCompanion();
                LoadBalancerProvider loadBalancerProvider = policySelection.FlutterError;
                this.IsEnabledMessage = loadBalancerProvider;
                LoadBalancer loadBalancer = this.FlutterError;
                this.FlutterError = loadBalancerProvider.IsEnabledMessage(this.ColorUtilsCompanion);
                this.ColorUtilsCompanion.IsEnabledMessage().IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Load balancer changed from {0} to {1}", loadBalancer.getClass().getSimpleName(), this.FlutterError.getClass().getSimpleName());
            }
            Object obj = policySelection.IsEnabledMessageCompanion;
            if (obj != null) {
                this.ColorUtilsCompanion.IsEnabledMessage().IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.DEBUG, "Load-balancing config: {0}", policySelection.IsEnabledMessageCompanion);
            }
            LoadBalancer loadBalancer2 = this.FlutterError;
            LoadBalancer.ResolvedAddresses.Builder builderIsEnabledMessageCompanion = LoadBalancer.ResolvedAddresses.IsEnabledMessageCompanion();
            builderIsEnabledMessageCompanion.FlutterError = resolvedAddresses.ColorUtils;
            builderIsEnabledMessageCompanion.ColorUtilsCompanion = resolvedAddresses.FlutterError;
            builderIsEnabledMessageCompanion.IsEnabledMessageCompanion = obj;
            return loadBalancer2.ColorUtilsCompanion(new LoadBalancer.ResolvedAddresses(builderIsEnabledMessageCompanion.FlutterError, builderIsEnabledMessageCompanion.ColorUtilsCompanion, builderIsEnabledMessageCompanion.IsEnabledMessageCompanion, (byte) 0));
        }
    }

    @Nullable
    final NameResolver.ConfigOrError IsEnabledMessage(Map<String, ?> map) {
        List<ServiceConfigUtil.LbConfig> listIsEnabledMessage;
        if (map != null) {
            try {
                listIsEnabledMessage = ServiceConfigUtil.IsEnabledMessage(ServiceConfigUtil.WakelockPlusApi(map));
            } catch (RuntimeException e) {
                Status status = Status.ICustomTabsCallbackDefault;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "can't parse load balancer configuration")) {
                    status = new Status(status.ICustomTabsCallbackStub, "can't parse load balancer configuration", status.ICustomTabsCallback);
                }
                if (!Objects.equal(status.ICustomTabsCallback, e)) {
                    status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, e);
                }
                return NameResolver.ConfigOrError.IsEnabledMessageCompanion(status);
            }
        } else {
            listIsEnabledMessage = null;
        }
        if (listIsEnabledMessage == null || listIsEnabledMessage.isEmpty()) {
            return null;
        }
        return ServiceConfigUtil.ColorUtilsCompanion(listIsEnabledMessage, this.ColorUtilsCompanion);
    }

    static final class PolicyException extends Exception {
        /* synthetic */ PolicyException(String str, byte b) {
            this(str);
        }

        private PolicyException(String str) {
            super(str);
        }
    }

    static final class EmptyPicker extends LoadBalancer.SubchannelPicker {
        private EmptyPicker() {
        }

        /* synthetic */ EmptyPicker(byte b) {
            this();
        }

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            return LoadBalancer.PickResult.FlutterError();
        }

        public final String toString() {
            return MoreObjects.toStringHelper((Class<?>) EmptyPicker.class).toString();
        }
    }

    static final class FailingPicker extends LoadBalancer.SubchannelPicker {
        private final Status IsEnabledMessage;

        FailingPicker(Status status) {
            this.IsEnabledMessage = status;
        }

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            return LoadBalancer.PickResult.ColorUtilsCompanion(this.IsEnabledMessage);
        }
    }
}
