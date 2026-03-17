package io.grpc.internal;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.ConnectivityState;
import io.grpc.ConnectivityStateInfo;
import io.grpc.EquivalentAddressGroup;
import io.grpc.LoadBalancer;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
final class PickFirstLoadBalancer extends LoadBalancer {
    private final LoadBalancer.Helper FlutterError;
    private LoadBalancer.Subchannel IsEnabledMessageCompanion;

    PickFirstLoadBalancer(LoadBalancer.Helper helper) {
        this.FlutterError = (LoadBalancer.Helper) Preconditions.checkNotNull(helper, "helper");
    }

    @Override // io.grpc.LoadBalancer
    public final void ColorUtilsCompanion(Status status) {
        LoadBalancer.Subchannel subchannel = this.IsEnabledMessageCompanion;
        if (subchannel != null) {
            subchannel.WakelockPlusApi();
            this.IsEnabledMessageCompanion = null;
        }
        this.FlutterError.FlutterError(ConnectivityState.TRANSIENT_FAILURE, new Picker(LoadBalancer.PickResult.ColorUtilsCompanion(status)));
    }

    /* JADX INFO: renamed from: io.grpc.internal.PickFirstLoadBalancer$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[ConnectivityState.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[ConnectivityState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[ConnectivityState.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessageCompanion[ConnectivityState.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessageCompanion[ConnectivityState.TRANSIENT_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // io.grpc.LoadBalancer
    public final void IsEnabledMessageCompanion() {
        LoadBalancer.Subchannel subchannel = this.IsEnabledMessageCompanion;
        if (subchannel != null) {
            subchannel.WakelockPlusApi();
        }
    }

    @Override // io.grpc.LoadBalancer
    public final void IsEnabledMessage() {
        LoadBalancer.Subchannel subchannel = this.IsEnabledMessageCompanion;
        if (subchannel != null) {
            subchannel.IsEnabledMessage();
        }
    }

    static final class Picker extends LoadBalancer.SubchannelPicker {
        private final LoadBalancer.PickResult FlutterError;

        Picker(LoadBalancer.PickResult pickResult) {
            this.FlutterError = (LoadBalancer.PickResult) Preconditions.checkNotNull(pickResult, "result");
        }

        public final String toString() {
            return MoreObjects.toStringHelper((Class<?>) Picker.class).add("result", this.FlutterError).toString();
        }

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            return this.FlutterError;
        }
    }

    final class RequestConnectionPicker extends LoadBalancer.SubchannelPicker {
        private final LoadBalancer.Subchannel ColorUtils;
        private final AtomicBoolean FlutterError = new AtomicBoolean(false);

        RequestConnectionPicker(LoadBalancer.Subchannel subchannel) {
            this.ColorUtils = (LoadBalancer.Subchannel) Preconditions.checkNotNull(subchannel, "subchannel");
        }

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            if (this.FlutterError.compareAndSet(false, true)) {
                PickFirstLoadBalancer.this.FlutterError.ColorUtilsCompanion().execute(new Runnable() { // from class: io.grpc.internal.PickFirstLoadBalancer.RequestConnectionPicker.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RequestConnectionPicker.this.ColorUtils.IsEnabledMessage();
                    }
                });
            }
            return LoadBalancer.PickResult.FlutterError();
        }
    }

    static /* synthetic */ void IsEnabledMessageCompanion(PickFirstLoadBalancer pickFirstLoadBalancer, LoadBalancer.Subchannel subchannel, ConnectivityStateInfo connectivityStateInfo) {
        LoadBalancer.SubchannelPicker requestConnectionPicker;
        LoadBalancer.SubchannelPicker picker;
        ConnectivityState connectivityState = connectivityStateInfo.IsEnabledMessageCompanion;
        if (connectivityState != ConnectivityState.SHUTDOWN) {
            if (connectivityStateInfo.IsEnabledMessageCompanion == ConnectivityState.TRANSIENT_FAILURE || connectivityStateInfo.IsEnabledMessageCompanion == ConnectivityState.IDLE) {
                pickFirstLoadBalancer.FlutterError.ColorUtils();
            }
            int i = AnonymousClass2.IsEnabledMessageCompanion[connectivityState.ordinal()];
            if (i == 1) {
                requestConnectionPicker = pickFirstLoadBalancer.new RequestConnectionPicker(subchannel);
            } else {
                if (i == 2) {
                    picker = new Picker(LoadBalancer.PickResult.FlutterError());
                } else if (i == 3) {
                    requestConnectionPicker = new Picker(LoadBalancer.PickResult.IsEnabledMessageCompanion(subchannel));
                } else if (i == 4) {
                    picker = new Picker(LoadBalancer.PickResult.ColorUtilsCompanion(connectivityStateInfo.ColorUtils));
                } else {
                    StringBuilder sb = new StringBuilder("Unsupported state:");
                    sb.append(connectivityState);
                    throw new IllegalArgumentException(sb.toString());
                }
                pickFirstLoadBalancer.FlutterError.FlutterError(connectivityState, picker);
            }
            picker = requestConnectionPicker;
            pickFirstLoadBalancer.FlutterError.FlutterError(connectivityState, picker);
        }
    }

    @Override // io.grpc.LoadBalancer
    public final boolean ColorUtilsCompanion(LoadBalancer.ResolvedAddresses resolvedAddresses) {
        List<EquivalentAddressGroup> list = resolvedAddresses.ColorUtils;
        if (list.isEmpty()) {
            Status status = Status.CoroutineDebuggingKt;
            StringBuilder sb = new StringBuilder("NameResolver returned no usable address. addrs=");
            sb.append(resolvedAddresses.ColorUtils);
            sb.append(", attrs=");
            sb.append(resolvedAddresses.FlutterError);
            String string = sb.toString();
            if (!Objects.equal(status.ICustomTabsServiceDefault, string)) {
                status = new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
            }
            ColorUtilsCompanion(status);
            return false;
        }
        LoadBalancer.Subchannel subchannel = this.IsEnabledMessageCompanion;
        if (subchannel == null) {
            LoadBalancer.Helper helper = this.FlutterError;
            LoadBalancer.CreateSubchannelArgs.Builder builderColorUtilsCompanion = LoadBalancer.CreateSubchannelArgs.ColorUtilsCompanion();
            Preconditions.checkArgument(!list.isEmpty(), "addrs is empty");
            builderColorUtilsCompanion.IsEnabledMessageCompanion = Collections.unmodifiableList(new ArrayList(list));
            final LoadBalancer.Subchannel subchannelIsEnabledMessage = helper.IsEnabledMessage(new LoadBalancer.CreateSubchannelArgs(builderColorUtilsCompanion.IsEnabledMessageCompanion, builderColorUtilsCompanion.FlutterError, builderColorUtilsCompanion.ColorUtilsCompanion, (byte) 0));
            subchannelIsEnabledMessage.ColorUtilsCompanion(new LoadBalancer.SubchannelStateListener() { // from class: io.grpc.internal.PickFirstLoadBalancer.1
                @Override // io.grpc.LoadBalancer.SubchannelStateListener
                public final void IsEnabledMessageCompanion(ConnectivityStateInfo connectivityStateInfo) {
                    PickFirstLoadBalancer.IsEnabledMessageCompanion(PickFirstLoadBalancer.this, subchannelIsEnabledMessage, connectivityStateInfo);
                }
            });
            this.IsEnabledMessageCompanion = subchannelIsEnabledMessage;
            this.FlutterError.FlutterError(ConnectivityState.CONNECTING, new Picker(LoadBalancer.PickResult.IsEnabledMessageCompanion(subchannelIsEnabledMessage)));
            subchannelIsEnabledMessage.IsEnabledMessage();
        } else {
            subchannel.ColorUtilsCompanion(list);
        }
        return true;
    }
}
