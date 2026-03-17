package io.grpc.util;

import com.google.common.base.Preconditions;
import com.google.common.collect.ForwardingMap;
import com.google.common.collect.ImmutableList;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.grpc.Attributes;
import io.grpc.ClientStreamTracer;
import io.grpc.ConnectivityState;
import io.grpc.ConnectivityStateInfo;
import io.grpc.EquivalentAddressGroup;
import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.Status;
import io.grpc.SynchronizationContext;
import io.grpc.SynchronizationContext.AnonymousClass2;
import io.grpc.internal.ServiceConfigUtil;
import io.grpc.internal.TimeProvider;
import io.grpc.util.GracefulSwitchLoadBalancer;
import io.grpc.util.GracefulSwitchLoadBalancer.C1PendingHelper;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class OutlierDetectionLoadBalancer extends LoadBalancer {
    private static final Attributes.Key<AddressTracker> IsEnabledMessage = Attributes.Key.FlutterError("addressTrackerKey");
    private final LoadBalancer.Helper ColorUtils;
    final AddressTrackerMap FlutterError;
    private SynchronizationContext.ScheduledHandle IsEnabledMessageCompanion;
    private final ScheduledExecutorService Messages_gKt;
    private final GracefulSwitchLoadBalancer ToggleMessage;
    private TimeProvider ToggleMessageCompanion;
    private final SynchronizationContext WakelockPlusApi;
    private Long WakelockPlusApiCompanion;

    public OutlierDetectionLoadBalancer(LoadBalancer.Helper helper, TimeProvider timeProvider) {
        ChildHelper childHelper = new ChildHelper((LoadBalancer.Helper) Preconditions.checkNotNull(helper, "helper"));
        this.ColorUtils = childHelper;
        this.ToggleMessage = new GracefulSwitchLoadBalancer(childHelper);
        this.FlutterError = new AddressTrackerMap();
        this.WakelockPlusApi = (SynchronizationContext) Preconditions.checkNotNull(helper.ColorUtilsCompanion(), "syncContext");
        this.Messages_gKt = (ScheduledExecutorService) Preconditions.checkNotNull(helper.FlutterError(), "timeService");
        this.ToggleMessageCompanion = timeProvider;
    }

    @Override // io.grpc.LoadBalancer
    public final void ColorUtilsCompanion(Status status) {
        this.ToggleMessage.ColorUtilsCompanion(status);
    }

    @Override // io.grpc.LoadBalancer
    public final void IsEnabledMessageCompanion() {
        this.ToggleMessage.IsEnabledMessageCompanion();
    }

    class DetectionTimer implements Runnable {
        OutlierDetectionLoadBalancerConfig FlutterError;

        DetectionTimer(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig) {
            this.FlutterError = outlierDetectionLoadBalancerConfig;
        }

        @Override // java.lang.Runnable
        public void run() {
            OutlierDetectionLoadBalancer outlierDetectionLoadBalancer = OutlierDetectionLoadBalancer.this;
            outlierDetectionLoadBalancer.WakelockPlusApiCompanion = Long.valueOf(outlierDetectionLoadBalancer.ToggleMessageCompanion.ColorUtils());
            for (AddressTracker addressTracker : OutlierDetectionLoadBalancer.this.FlutterError.ColorUtilsCompanion.values()) {
                AddressTracker.CallCounter callCounter = addressTracker.IsEnabledMessageCompanion;
                callCounter.FlutterError.set(0L);
                callCounter.ColorUtils.set(0L);
                AddressTracker.CallCounter callCounter2 = addressTracker.ColorUtils;
                addressTracker.ColorUtils = addressTracker.IsEnabledMessageCompanion;
                addressTracker.IsEnabledMessageCompanion = callCounter2;
            }
            Iterator<OutlierEjectionAlgorithm> it = OutlierEjectionAlgorithm.CC.FlutterError(this.FlutterError).iterator();
            while (it.hasNext()) {
                it.next().ColorUtils(OutlierDetectionLoadBalancer.this.FlutterError, OutlierDetectionLoadBalancer.this.WakelockPlusApiCompanion.longValue());
            }
            AddressTrackerMap addressTrackerMap = OutlierDetectionLoadBalancer.this.FlutterError;
            Long l = OutlierDetectionLoadBalancer.this.WakelockPlusApiCompanion;
            for (AddressTracker addressTracker2 : addressTrackerMap.ColorUtilsCompanion.values()) {
                if (addressTracker2.ColorUtilsCompanion == null) {
                    int i = addressTracker2.IsEnabledMessage;
                    addressTracker2.IsEnabledMessage = i == 0 ? 0 : i - 1;
                }
                if (addressTracker2.ColorUtilsCompanion != null) {
                    if (l.longValue() > addressTracker2.ColorUtilsCompanion.longValue() + Math.min(addressTracker2.FlutterError.FlutterError.longValue() * ((long) addressTracker2.IsEnabledMessage), Math.max(addressTracker2.FlutterError.FlutterError.longValue(), addressTracker2.FlutterError.ToggleMessage.longValue()))) {
                        addressTracker2.ColorUtils();
                    }
                }
            }
        }
    }

    class ChildHelper extends ForwardingLoadBalancerHelper {
        private LoadBalancer.Helper IsEnabledMessage;

        ChildHelper(LoadBalancer.Helper helper) {
            this.IsEnabledMessage = helper;
        }

        @Override // io.grpc.util.ForwardingLoadBalancerHelper, io.grpc.LoadBalancer.Helper
        public final LoadBalancer.Subchannel IsEnabledMessage(LoadBalancer.CreateSubchannelArgs createSubchannelArgs) {
            OutlierDetectionSubchannel outlierDetectionSubchannel = OutlierDetectionLoadBalancer.this.new OutlierDetectionSubchannel(this.IsEnabledMessage.IsEnabledMessage(createSubchannelArgs));
            List<EquivalentAddressGroup> list = createSubchannelArgs.IsEnabledMessage;
            if (OutlierDetectionLoadBalancer.FlutterError(list) && OutlierDetectionLoadBalancer.this.FlutterError.containsKey(list.get(0).ColorUtils.get(0))) {
                AddressTracker addressTracker = OutlierDetectionLoadBalancer.this.FlutterError.get(list.get(0).ColorUtils.get(0));
                addressTracker.FlutterError(outlierDetectionSubchannel);
                if (addressTracker.ColorUtilsCompanion != null) {
                    outlierDetectionSubchannel.IsEnabledMessageCompanion = true;
                    outlierDetectionSubchannel.IsEnabledMessage.IsEnabledMessageCompanion(ConnectivityStateInfo.FlutterError(Status.CoroutineDebuggingKt));
                }
            }
            return outlierDetectionSubchannel;
        }

        @Override // io.grpc.util.ForwardingLoadBalancerHelper, io.grpc.LoadBalancer.Helper
        public final void FlutterError(ConnectivityState connectivityState, LoadBalancer.SubchannelPicker subchannelPicker) {
            this.IsEnabledMessage.FlutterError(connectivityState, OutlierDetectionLoadBalancer.this.new OutlierDetectionPicker(subchannelPicker));
        }

        @Override // io.grpc.util.ForwardingLoadBalancerHelper
        protected final LoadBalancer.Helper IsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }
    }

    class OutlierDetectionSubchannel extends ForwardingSubchannel {
        ConnectivityStateInfo ColorUtils;
        AddressTracker FlutterError;
        LoadBalancer.SubchannelStateListener IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        private final LoadBalancer.Subchannel ToggleMessageCompanion;

        OutlierDetectionSubchannel(LoadBalancer.Subchannel subchannel) {
            this.ToggleMessageCompanion = subchannel;
        }

        @Override // io.grpc.util.ForwardingSubchannel, io.grpc.LoadBalancer.Subchannel
        public final void ColorUtilsCompanion(LoadBalancer.SubchannelStateListener subchannelStateListener) {
            this.IsEnabledMessage = subchannelStateListener;
            super.ColorUtilsCompanion(new OutlierDetectionSubchannelStateListener(subchannelStateListener));
        }

        @Override // io.grpc.util.ForwardingSubchannel, io.grpc.LoadBalancer.Subchannel
        public final Attributes IsEnabledMessageCompanion() {
            if (this.FlutterError != null) {
                return new Attributes.Builder(this.ToggleMessageCompanion.IsEnabledMessageCompanion(), (byte) 0).ColorUtilsCompanion(OutlierDetectionLoadBalancer.IsEnabledMessage, this.FlutterError).IsEnabledMessage();
            }
            return this.ToggleMessageCompanion.IsEnabledMessageCompanion();
        }

        @Override // io.grpc.util.ForwardingSubchannel, io.grpc.LoadBalancer.Subchannel
        public final void ColorUtilsCompanion(List<EquivalentAddressGroup> list) {
            if (OutlierDetectionLoadBalancer.FlutterError(ColorUtils()) && OutlierDetectionLoadBalancer.FlutterError(list)) {
                if (OutlierDetectionLoadBalancer.this.FlutterError.containsValue(this.FlutterError)) {
                    AddressTracker addressTracker = this.FlutterError;
                    this.FlutterError = null;
                    addressTracker.WakelockPlusApi.remove(this);
                }
                SocketAddress socketAddress = list.get(0).ColorUtils.get(0);
                if (OutlierDetectionLoadBalancer.this.FlutterError.containsKey(socketAddress)) {
                    OutlierDetectionLoadBalancer.this.FlutterError.get(socketAddress).FlutterError(this);
                }
            } else if (OutlierDetectionLoadBalancer.FlutterError(ColorUtils()) && !OutlierDetectionLoadBalancer.FlutterError(list)) {
                if (OutlierDetectionLoadBalancer.this.FlutterError.containsKey(ColorUtilsCompanion().ColorUtils.get(0))) {
                    AddressTracker addressTracker2 = OutlierDetectionLoadBalancer.this.FlutterError.get(ColorUtilsCompanion().ColorUtils.get(0));
                    this.FlutterError = null;
                    addressTracker2.WakelockPlusApi.remove(this);
                    AddressTracker.CallCounter callCounter = addressTracker2.ColorUtils;
                    callCounter.FlutterError.set(0L);
                    callCounter.ColorUtils.set(0L);
                    AddressTracker.CallCounter callCounter2 = addressTracker2.IsEnabledMessageCompanion;
                    callCounter2.FlutterError.set(0L);
                    callCounter2.ColorUtils.set(0L);
                }
            } else if (!OutlierDetectionLoadBalancer.FlutterError(ColorUtils()) && OutlierDetectionLoadBalancer.FlutterError(list)) {
                SocketAddress socketAddress2 = list.get(0).ColorUtils.get(0);
                if (OutlierDetectionLoadBalancer.this.FlutterError.containsKey(socketAddress2)) {
                    OutlierDetectionLoadBalancer.this.FlutterError.get(socketAddress2).FlutterError(this);
                }
            }
            this.ToggleMessageCompanion.ColorUtilsCompanion(list);
        }

        class OutlierDetectionSubchannelStateListener implements LoadBalancer.SubchannelStateListener {
            private final LoadBalancer.SubchannelStateListener IsEnabledMessage;

            OutlierDetectionSubchannelStateListener(LoadBalancer.SubchannelStateListener subchannelStateListener) {
                this.IsEnabledMessage = subchannelStateListener;
            }

            @Override // io.grpc.LoadBalancer.SubchannelStateListener
            public final void IsEnabledMessageCompanion(ConnectivityStateInfo connectivityStateInfo) {
                OutlierDetectionSubchannel.this.ColorUtils = connectivityStateInfo;
                if (OutlierDetectionSubchannel.this.IsEnabledMessageCompanion) {
                    return;
                }
                this.IsEnabledMessage.IsEnabledMessageCompanion(connectivityStateInfo);
            }
        }

        @Override // io.grpc.util.ForwardingSubchannel
        protected final LoadBalancer.Subchannel WakelockPlusApiCompanion() {
            return this.ToggleMessageCompanion;
        }
    }

    class OutlierDetectionPicker extends LoadBalancer.SubchannelPicker {
        private final LoadBalancer.SubchannelPicker ColorUtils;

        OutlierDetectionPicker(LoadBalancer.SubchannelPicker subchannelPicker) {
            this.ColorUtils = subchannelPicker;
        }

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            LoadBalancer.PickResult pickResultColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(pickSubchannelArgs);
            LoadBalancer.Subchannel subchannel = pickResultColorUtilsCompanion.IsEnabledMessage;
            if (subchannel == null) {
                return pickResultColorUtilsCompanion;
            }
            Attributes attributesIsEnabledMessageCompanion = subchannel.IsEnabledMessageCompanion();
            return LoadBalancer.PickResult.ColorUtilsCompanion(subchannel, new ResultCountingClientStreamTracerFactory((AddressTracker) attributesIsEnabledMessageCompanion.IsEnabledMessage.get(OutlierDetectionLoadBalancer.IsEnabledMessage)));
        }

        class ResultCountingClientStreamTracerFactory extends ClientStreamTracer.Factory {
            private final AddressTracker FlutterError;

            ResultCountingClientStreamTracerFactory(AddressTracker addressTracker) {
                this.FlutterError = addressTracker;
            }

            @Override // io.grpc.ClientStreamTracer.Factory
            public final ClientStreamTracer ColorUtils() {
                return OutlierDetectionPicker.this.new ResultCountingClientStreamTracer(this.FlutterError);
            }
        }

        class ResultCountingClientStreamTracer extends ClientStreamTracer {
            AddressTracker IsEnabledMessage;

            public ResultCountingClientStreamTracer(AddressTracker addressTracker) {
                this.IsEnabledMessage = addressTracker;
            }

            @Override // io.grpc.StreamTracer
            public final void ColorUtilsCompanion(Status status) {
                AddressTracker addressTracker = this.IsEnabledMessage;
                boolean z = Status.Code.OK == status.ICustomTabsCallbackStub;
                if (addressTracker.FlutterError.ToggleMessageCompanion == null && addressTracker.FlutterError.ColorUtils == null) {
                    return;
                }
                if (z) {
                    addressTracker.ColorUtils.FlutterError.getAndIncrement();
                } else {
                    addressTracker.ColorUtils.ColorUtils.getAndIncrement();
                }
            }
        }
    }

    static class AddressTracker {
        volatile CallCounter ColorUtils;
        Long ColorUtilsCompanion;
        OutlierDetectionLoadBalancerConfig FlutterError;
        int IsEnabledMessage;
        CallCounter IsEnabledMessageCompanion;
        final Set<OutlierDetectionSubchannel> WakelockPlusApi = new HashSet();

        AddressTracker(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig) {
            byte b = 0;
            this.ColorUtils = new CallCounter(b);
            this.IsEnabledMessageCompanion = new CallCounter(b);
            this.FlutterError = outlierDetectionLoadBalancerConfig;
        }

        final double IsEnabledMessage() {
            return this.IsEnabledMessageCompanion.FlutterError.get() / (this.IsEnabledMessageCompanion.FlutterError.get() + this.IsEnabledMessageCompanion.ColorUtils.get());
        }

        final void IsEnabledMessageCompanion(long j) {
            this.ColorUtilsCompanion = Long.valueOf(j);
            this.IsEnabledMessage++;
            for (OutlierDetectionSubchannel outlierDetectionSubchannel : this.WakelockPlusApi) {
                outlierDetectionSubchannel.IsEnabledMessageCompanion = true;
                outlierDetectionSubchannel.IsEnabledMessage.IsEnabledMessageCompanion(ConnectivityStateInfo.FlutterError(Status.CoroutineDebuggingKt));
            }
        }

        final void ColorUtils() {
            Preconditions.checkState(this.ColorUtilsCompanion != null, "not currently ejected");
            this.ColorUtilsCompanion = null;
            for (OutlierDetectionSubchannel outlierDetectionSubchannel : this.WakelockPlusApi) {
                outlierDetectionSubchannel.IsEnabledMessageCompanion = false;
                ConnectivityStateInfo connectivityStateInfo = outlierDetectionSubchannel.ColorUtils;
                if (connectivityStateInfo != null) {
                    outlierDetectionSubchannel.IsEnabledMessage.IsEnabledMessageCompanion(connectivityStateInfo);
                }
            }
        }

        static class CallCounter {
            AtomicLong ColorUtils;
            AtomicLong FlutterError;

            private CallCounter() {
                this.FlutterError = new AtomicLong();
                this.ColorUtils = new AtomicLong();
            }

            /* synthetic */ CallCounter(byte b) {
                this();
            }
        }

        final boolean FlutterError(OutlierDetectionSubchannel outlierDetectionSubchannel) {
            if (this.ColorUtilsCompanion != null && !outlierDetectionSubchannel.IsEnabledMessageCompanion) {
                outlierDetectionSubchannel.IsEnabledMessageCompanion = true;
                outlierDetectionSubchannel.IsEnabledMessage.IsEnabledMessageCompanion(ConnectivityStateInfo.FlutterError(Status.CoroutineDebuggingKt));
            } else if (this.ColorUtilsCompanion == null && outlierDetectionSubchannel.IsEnabledMessageCompanion) {
                outlierDetectionSubchannel.IsEnabledMessageCompanion = false;
                ConnectivityStateInfo connectivityStateInfo = outlierDetectionSubchannel.ColorUtils;
                if (connectivityStateInfo != null) {
                    outlierDetectionSubchannel.IsEnabledMessage.IsEnabledMessageCompanion(connectivityStateInfo);
                }
            }
            outlierDetectionSubchannel.FlutterError = this;
            return this.WakelockPlusApi.add(outlierDetectionSubchannel);
        }
    }

    static class AddressTrackerMap extends ForwardingMap<SocketAddress, AddressTracker> {
        final Map<SocketAddress, AddressTracker> ColorUtilsCompanion = new HashMap();

        AddressTrackerMap() {
        }

        final double ColorUtils() {
            if (this.ColorUtilsCompanion.isEmpty()) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            Iterator<AddressTracker> it = this.ColorUtilsCompanion.values().iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                i2++;
                if (it.next().ColorUtilsCompanion != null) {
                    i++;
                }
            }
            return (((double) i) / ((double) i2)) * 100.0d;
        }

        @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        public Map<SocketAddress, AddressTracker> delegate() {
            return this.ColorUtilsCompanion;
        }
    }

    interface OutlierEjectionAlgorithm {
        void ColorUtils(AddressTrackerMap addressTrackerMap, long j);

        /* JADX INFO: renamed from: io.grpc.util.OutlierDetectionLoadBalancer$OutlierEjectionAlgorithm$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            @Nullable
            public static List<OutlierEjectionAlgorithm> FlutterError(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig) {
                ImmutableList.Builder builder = ImmutableList.builder();
                if (outlierDetectionLoadBalancerConfig.ToggleMessageCompanion != null) {
                    builder.add(new SuccessRateOutlierEjectionAlgorithm(outlierDetectionLoadBalancerConfig));
                }
                if (outlierDetectionLoadBalancerConfig.ColorUtils != null) {
                    builder.add(new FailurePercentageOutlierEjectionAlgorithm(outlierDetectionLoadBalancerConfig));
                }
                return builder.build();
            }
        }
    }

    static class SuccessRateOutlierEjectionAlgorithm implements OutlierEjectionAlgorithm {
        private final OutlierDetectionLoadBalancerConfig ColorUtils;

        SuccessRateOutlierEjectionAlgorithm(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig) {
            Preconditions.checkArgument(outlierDetectionLoadBalancerConfig.ToggleMessageCompanion != null, "success rate ejection config is null");
            this.ColorUtils = outlierDetectionLoadBalancerConfig;
        }

        @Override // io.grpc.util.OutlierDetectionLoadBalancer.OutlierEjectionAlgorithm
        public final void ColorUtils(AddressTrackerMap addressTrackerMap, long j) {
            List<AddressTracker> listIsEnabledMessageCompanion = OutlierDetectionLoadBalancer.IsEnabledMessageCompanion(addressTrackerMap, this.ColorUtils.ToggleMessageCompanion.ColorUtils.intValue());
            if (listIsEnabledMessageCompanion.size() < this.ColorUtils.ToggleMessageCompanion.IsEnabledMessage.intValue() || listIsEnabledMessageCompanion.size() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = listIsEnabledMessageCompanion.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((AddressTracker) it.next()).IsEnabledMessage()));
            }
            Iterator it2 = arrayList.iterator();
            double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            double dDoubleValue = 0.0d;
            while (it2.hasNext()) {
                dDoubleValue += ((Double) it2.next()).doubleValue();
            }
            double size = dDoubleValue / ((double) arrayList.size());
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                double dDoubleValue2 = ((Double) it3.next()).doubleValue() - size;
                d += dDoubleValue2 * dDoubleValue2;
            }
            double dSqrt = Math.sqrt(d / ((double) arrayList.size()));
            double dIntValue = this.ColorUtils.ToggleMessageCompanion.FlutterError.intValue() / 1000.0f;
            for (AddressTracker addressTracker : listIsEnabledMessageCompanion) {
                if (addressTrackerMap.ColorUtils() >= this.ColorUtils.IsEnabledMessage.intValue()) {
                    return;
                }
                if (addressTracker.IsEnabledMessage() < size - (dSqrt * dIntValue) && new Random().nextInt(100) < this.ColorUtils.ToggleMessageCompanion.IsEnabledMessageCompanion.intValue()) {
                    addressTracker.IsEnabledMessageCompanion(j);
                }
            }
        }
    }

    static class FailurePercentageOutlierEjectionAlgorithm implements OutlierEjectionAlgorithm {
        private final OutlierDetectionLoadBalancerConfig IsEnabledMessageCompanion;

        FailurePercentageOutlierEjectionAlgorithm(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig) {
            this.IsEnabledMessageCompanion = outlierDetectionLoadBalancerConfig;
        }

        @Override // io.grpc.util.OutlierDetectionLoadBalancer.OutlierEjectionAlgorithm
        public final void ColorUtils(AddressTrackerMap addressTrackerMap, long j) {
            List<AddressTracker> listIsEnabledMessageCompanion = OutlierDetectionLoadBalancer.IsEnabledMessageCompanion(addressTrackerMap, this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessage.intValue());
            if (listIsEnabledMessageCompanion.size() < this.IsEnabledMessageCompanion.ColorUtils.FlutterError.intValue() || listIsEnabledMessageCompanion.size() == 0) {
                return;
            }
            for (AddressTracker addressTracker : listIsEnabledMessageCompanion) {
                if (addressTrackerMap.ColorUtils() >= this.IsEnabledMessageCompanion.IsEnabledMessage.intValue()) {
                    return;
                }
                if (addressTracker.IsEnabledMessageCompanion.FlutterError.get() + addressTracker.IsEnabledMessageCompanion.ColorUtils.get() >= this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessage.intValue()) {
                    if (addressTracker.IsEnabledMessageCompanion.ColorUtils.get() / (addressTracker.IsEnabledMessageCompanion.FlutterError.get() + addressTracker.IsEnabledMessageCompanion.ColorUtils.get()) > ((double) this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessageCompanion.intValue()) / 100.0d && new Random().nextInt(100) < this.IsEnabledMessageCompanion.ColorUtils.ColorUtils.intValue()) {
                        addressTracker.IsEnabledMessageCompanion(j);
                    }
                }
            }
        }
    }

    public static final class OutlierDetectionLoadBalancerConfig {
        public final FailurePercentageEjection ColorUtils;
        public final Long ColorUtilsCompanion;
        public final Long FlutterError;
        public final Integer IsEnabledMessage;
        public final ServiceConfigUtil.PolicySelection IsEnabledMessageCompanion;
        public final Long ToggleMessage;
        public final SuccessRateEjection ToggleMessageCompanion;

        public static class Builder {
            FailurePercentageEjection ColorUtils;
            ServiceConfigUtil.PolicySelection FlutterError;
            SuccessRateEjection ToggleMessageCompanion;
            Long ColorUtilsCompanion = 10000000000L;
            Long IsEnabledMessage = 30000000000L;
            Long ToggleMessage = 30000000000L;
            Integer IsEnabledMessageCompanion = 10;
        }

        /* synthetic */ OutlierDetectionLoadBalancerConfig(Long l, Long l2, Long l3, Integer num, SuccessRateEjection successRateEjection, FailurePercentageEjection failurePercentageEjection, ServiceConfigUtil.PolicySelection policySelection, byte b) {
            this(l, l2, l3, num, successRateEjection, failurePercentageEjection, policySelection);
        }

        private OutlierDetectionLoadBalancerConfig(Long l, Long l2, Long l3, Integer num, SuccessRateEjection successRateEjection, FailurePercentageEjection failurePercentageEjection, ServiceConfigUtil.PolicySelection policySelection) {
            this.ColorUtilsCompanion = l;
            this.FlutterError = l2;
            this.ToggleMessage = l3;
            this.IsEnabledMessage = num;
            this.ToggleMessageCompanion = successRateEjection;
            this.ColorUtils = failurePercentageEjection;
            this.IsEnabledMessageCompanion = policySelection;
        }

        public static class SuccessRateEjection {
            public final Integer ColorUtils;
            public final Integer FlutterError;
            public final Integer IsEnabledMessage;
            public final Integer IsEnabledMessageCompanion;

            public static final class Builder {
                Integer ColorUtils = 1900;
                Integer ColorUtilsCompanion = 100;
                Integer FlutterError = 5;
                Integer IsEnabledMessage = 100;
            }

            SuccessRateEjection(Integer num, Integer num2, Integer num3, Integer num4) {
                this.FlutterError = num;
                this.IsEnabledMessageCompanion = num2;
                this.IsEnabledMessage = num3;
                this.ColorUtils = num4;
            }
        }

        public static class FailurePercentageEjection {
            public final Integer ColorUtils;
            public final Integer FlutterError;
            public final Integer IsEnabledMessage;
            public final Integer IsEnabledMessageCompanion;

            public static class Builder {
                Integer ColorUtils = 85;
                Integer FlutterError = 100;
                Integer IsEnabledMessage = 5;
                Integer ColorUtilsCompanion = 50;
            }

            FailurePercentageEjection(Integer num, Integer num2, Integer num3, Integer num4) {
                this.IsEnabledMessageCompanion = num;
                this.ColorUtils = num2;
                this.FlutterError = num3;
                this.IsEnabledMessage = num4;
            }
        }
    }

    static /* synthetic */ boolean FlutterError(List list) {
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((EquivalentAddressGroup) it.next()).ColorUtils.size();
            if (size > 1) {
                return false;
            }
        }
        return true;
    }

    static /* synthetic */ List IsEnabledMessageCompanion(AddressTrackerMap addressTrackerMap, int i) {
        ArrayList arrayList = new ArrayList();
        for (AddressTracker addressTracker : addressTrackerMap.values()) {
            if (addressTracker.IsEnabledMessageCompanion.FlutterError.get() + addressTracker.IsEnabledMessageCompanion.ColorUtils.get() >= i) {
                arrayList.add(addressTracker);
            }
        }
        return arrayList;
    }

    @Override // io.grpc.LoadBalancer
    public final boolean ColorUtilsCompanion(LoadBalancer.ResolvedAddresses resolvedAddresses) {
        Long lValueOf;
        OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig = (OutlierDetectionLoadBalancerConfig) resolvedAddresses.IsEnabledMessage;
        ArrayList<SocketAddress> arrayList = new ArrayList();
        Iterator<EquivalentAddressGroup> it = resolvedAddresses.ColorUtils.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().ColorUtils);
        }
        this.FlutterError.keySet().retainAll(arrayList);
        Iterator<AddressTracker> it2 = this.FlutterError.ColorUtilsCompanion.values().iterator();
        while (it2.hasNext()) {
            it2.next().FlutterError = outlierDetectionLoadBalancerConfig;
        }
        AddressTrackerMap addressTrackerMap = this.FlutterError;
        for (SocketAddress socketAddress : arrayList) {
            if (!addressTrackerMap.ColorUtilsCompanion.containsKey(socketAddress)) {
                addressTrackerMap.ColorUtilsCompanion.put(socketAddress, new AddressTracker(outlierDetectionLoadBalancerConfig));
            }
        }
        GracefulSwitchLoadBalancer gracefulSwitchLoadBalancer = this.ToggleMessage;
        LoadBalancerProvider loadBalancerProvider = outlierDetectionLoadBalancerConfig.IsEnabledMessageCompanion.FlutterError;
        Preconditions.checkNotNull(loadBalancerProvider, "newBalancerFactory");
        if (!loadBalancerProvider.equals(gracefulSwitchLoadBalancer.WakelockPlusApiCompanion)) {
            gracefulSwitchLoadBalancer.WakelockPlusApi.IsEnabledMessageCompanion();
            gracefulSwitchLoadBalancer.WakelockPlusApi = gracefulSwitchLoadBalancer.IsEnabledMessageCompanion;
            gracefulSwitchLoadBalancer.WakelockPlusApiCompanion = null;
            gracefulSwitchLoadBalancer.ToggleMessage = ConnectivityState.CONNECTING;
            gracefulSwitchLoadBalancer.Messages_gKt = GracefulSwitchLoadBalancer.FlutterError;
            if (!loadBalancerProvider.equals(gracefulSwitchLoadBalancer.IsEnabledMessage)) {
                GracefulSwitchLoadBalancer.C1PendingHelper c1PendingHelper = gracefulSwitchLoadBalancer.new C1PendingHelper();
                c1PendingHelper.IsEnabledMessageCompanion = loadBalancerProvider.IsEnabledMessage(c1PendingHelper);
                gracefulSwitchLoadBalancer.WakelockPlusApi = c1PendingHelper.IsEnabledMessageCompanion;
                gracefulSwitchLoadBalancer.WakelockPlusApiCompanion = loadBalancerProvider;
                if (!gracefulSwitchLoadBalancer.ColorUtils) {
                    gracefulSwitchLoadBalancer.ColorUtils();
                }
            }
        }
        if (outlierDetectionLoadBalancerConfig.ToggleMessageCompanion != null || outlierDetectionLoadBalancerConfig.ColorUtils != null) {
            if (this.WakelockPlusApiCompanion == null) {
                lValueOf = outlierDetectionLoadBalancerConfig.ColorUtilsCompanion;
            } else {
                lValueOf = Long.valueOf(Math.max(0L, outlierDetectionLoadBalancerConfig.ColorUtilsCompanion.longValue() - (this.ToggleMessageCompanion.ColorUtils() - this.WakelockPlusApiCompanion.longValue())));
            }
            SynchronizationContext.ScheduledHandle scheduledHandle = this.IsEnabledMessageCompanion;
            if (scheduledHandle != null) {
                scheduledHandle.IsEnabledMessage.ColorUtils = true;
                scheduledHandle.ColorUtils.cancel(false);
                for (AddressTracker addressTracker : this.FlutterError.ColorUtilsCompanion.values()) {
                    AddressTracker.CallCounter callCounter = addressTracker.ColorUtils;
                    callCounter.FlutterError.set(0L);
                    callCounter.ColorUtils.set(0L);
                    AddressTracker.CallCounter callCounter2 = addressTracker.IsEnabledMessageCompanion;
                    callCounter2.FlutterError.set(0L);
                    callCounter2.ColorUtils.set(0L);
                }
            }
            SynchronizationContext synchronizationContext = this.WakelockPlusApi;
            DetectionTimer detectionTimer = new DetectionTimer(outlierDetectionLoadBalancerConfig);
            long jLongValue = lValueOf.longValue();
            long jLongValue2 = outlierDetectionLoadBalancerConfig.ColorUtilsCompanion.longValue();
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            ScheduledExecutorService scheduledExecutorService = this.Messages_gKt;
            SynchronizationContext.ManagedRunnable managedRunnable = new SynchronizationContext.ManagedRunnable(detectionTimer);
            this.IsEnabledMessageCompanion = new SynchronizationContext.ScheduledHandle(managedRunnable, scheduledExecutorService.scheduleWithFixedDelay(synchronizationContext.new AnonymousClass2(managedRunnable, detectionTimer, jLongValue2), jLongValue, jLongValue2, timeUnit), (byte) 0);
        } else {
            SynchronizationContext.ScheduledHandle scheduledHandle2 = this.IsEnabledMessageCompanion;
            if (scheduledHandle2 != null) {
                scheduledHandle2.IsEnabledMessage.ColorUtils = true;
                scheduledHandle2.ColorUtils.cancel(false);
                this.WakelockPlusApiCompanion = null;
                for (AddressTracker addressTracker2 : this.FlutterError.ColorUtilsCompanion.values()) {
                    if (addressTracker2.ColorUtilsCompanion != null) {
                        addressTracker2.ColorUtils();
                    }
                    addressTracker2.IsEnabledMessage = 0;
                }
            }
        }
        GracefulSwitchLoadBalancer gracefulSwitchLoadBalancer2 = this.ToggleMessage;
        LoadBalancer.ResolvedAddresses.Builder builderIsEnabledMessageCompanion = LoadBalancer.ResolvedAddresses.IsEnabledMessageCompanion();
        builderIsEnabledMessageCompanion.FlutterError = resolvedAddresses.ColorUtils;
        builderIsEnabledMessageCompanion.ColorUtilsCompanion = resolvedAddresses.FlutterError;
        builderIsEnabledMessageCompanion.IsEnabledMessageCompanion = resolvedAddresses.IsEnabledMessage;
        builderIsEnabledMessageCompanion.IsEnabledMessageCompanion = outlierDetectionLoadBalancerConfig.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        gracefulSwitchLoadBalancer2.FlutterError(new LoadBalancer.ResolvedAddresses(builderIsEnabledMessageCompanion.FlutterError, builderIsEnabledMessageCompanion.ColorUtilsCompanion, builderIsEnabledMessageCompanion.IsEnabledMessageCompanion, (byte) 0));
        return true;
    }
}
