package io.grpc.util;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import io.grpc.ConnectivityState;
import io.grpc.ConnectivityStateInfo;
import io.grpc.EquivalentAddressGroup;
import io.grpc.LoadBalancer;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes5.dex */
final class RoundRobinLoadBalancer extends LoadBalancer {
    private static final Status ColorUtils;
    static final Attributes.Key<Ref<ConnectivityStateInfo>> FlutterError = Attributes.Key.FlutterError("state-info");
    private ConnectivityState IsEnabledMessage;
    private final LoadBalancer.Helper WakelockPlusApi;
    private final Map<EquivalentAddressGroup, LoadBalancer.Subchannel> WakelockPlusApiCompanion = new HashMap();
    private RoundRobinPicker IsEnabledMessageCompanion = new EmptyPicker(ColorUtils);
    private final Random Messages_gKt = new Random();

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void ColorUtils(RoundRobinLoadBalancer roundRobinLoadBalancer, LoadBalancer.Subchannel subchannel, ConnectivityStateInfo connectivityStateInfo) {
        if (roundRobinLoadBalancer.WakelockPlusApiCompanion.get(new EquivalentAddressGroup(subchannel.ColorUtilsCompanion().ColorUtils)) == subchannel) {
            if (connectivityStateInfo.IsEnabledMessageCompanion == ConnectivityState.TRANSIENT_FAILURE || connectivityStateInfo.IsEnabledMessageCompanion == ConnectivityState.IDLE) {
                roundRobinLoadBalancer.WakelockPlusApi.ColorUtils();
            }
            if (connectivityStateInfo.IsEnabledMessageCompanion == ConnectivityState.IDLE) {
                subchannel.IsEnabledMessage();
            }
            Attributes attributesIsEnabledMessageCompanion = subchannel.IsEnabledMessageCompanion();
            Ref ref = (Ref) Preconditions.checkNotNull((Ref) attributesIsEnabledMessageCompanion.IsEnabledMessage.get(FlutterError), "STATE_INFO");
            if (((ConnectivityStateInfo) ref.FlutterError).IsEnabledMessageCompanion.equals(ConnectivityState.TRANSIENT_FAILURE) && (connectivityStateInfo.IsEnabledMessageCompanion.equals(ConnectivityState.CONNECTING) || connectivityStateInfo.IsEnabledMessageCompanion.equals(ConnectivityState.IDLE))) {
                return;
            }
            ref.FlutterError = connectivityStateInfo;
            roundRobinLoadBalancer.FlutterError();
        }
    }

    static {
        Status status = Status.WakelockPlusApiCompanioncodec2;
        if (!Objects.equal(status.ICustomTabsServiceDefault, "no subchannels ready")) {
            status = new Status(status.ICustomTabsCallbackStub, "no subchannels ready", status.ICustomTabsCallback);
        }
        ColorUtils = status;
    }

    RoundRobinLoadBalancer(LoadBalancer.Helper helper) {
        this.WakelockPlusApi = (LoadBalancer.Helper) Preconditions.checkNotNull(helper, "helper");
    }

    @Override // io.grpc.LoadBalancer
    public final void ColorUtilsCompanion(Status status) {
        if (this.IsEnabledMessage != ConnectivityState.READY) {
            FlutterError(ConnectivityState.TRANSIENT_FAILURE, new EmptyPicker(status));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, io.grpc.ConnectivityStateInfo] */
    private static void IsEnabledMessage(LoadBalancer.Subchannel subchannel) {
        subchannel.WakelockPlusApi();
        Attributes attributesIsEnabledMessageCompanion = subchannel.IsEnabledMessageCompanion();
        ((Ref) Preconditions.checkNotNull((Ref) attributesIsEnabledMessageCompanion.IsEnabledMessage.get(FlutterError), "STATE_INFO")).FlutterError = ConnectivityStateInfo.IsEnabledMessageCompanion(ConnectivityState.SHUTDOWN);
    }

    @Override // io.grpc.LoadBalancer
    public final void IsEnabledMessageCompanion() {
        Iterator<LoadBalancer.Subchannel> it = this.WakelockPlusApiCompanion.values().iterator();
        while (it.hasNext()) {
            IsEnabledMessage(it.next());
        }
        this.WakelockPlusApiCompanion.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void FlutterError() {
        List<LoadBalancer.Subchannel> listIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.WakelockPlusApiCompanion.values());
        if (listIsEnabledMessageCompanion.isEmpty()) {
            Status status = ColorUtils;
            Iterator<LoadBalancer.Subchannel> it = this.WakelockPlusApiCompanion.values().iterator();
            boolean z = false;
            while (it.hasNext()) {
                ConnectivityStateInfo connectivityStateInfo = (ConnectivityStateInfo) ((Ref) Preconditions.checkNotNull((Ref) it.next().IsEnabledMessageCompanion().IsEnabledMessage.get(FlutterError), "STATE_INFO")).FlutterError;
                if (connectivityStateInfo.IsEnabledMessageCompanion == ConnectivityState.CONNECTING || connectivityStateInfo.IsEnabledMessageCompanion == ConnectivityState.IDLE) {
                    z = true;
                }
                if (status == ColorUtils || Status.Code.OK != status.ICustomTabsCallbackStub) {
                    status = connectivityStateInfo.ColorUtils;
                }
            }
            FlutterError(z ? ConnectivityState.CONNECTING : ConnectivityState.TRANSIENT_FAILURE, new EmptyPicker(status));
            return;
        }
        FlutterError(ConnectivityState.READY, new ReadyPicker(listIsEnabledMessageCompanion, this.Messages_gKt.nextInt(listIsEnabledMessageCompanion.size())));
    }

    private void FlutterError(ConnectivityState connectivityState, RoundRobinPicker roundRobinPicker) {
        if (connectivityState == this.IsEnabledMessage && roundRobinPicker.ColorUtils(this.IsEnabledMessageCompanion)) {
            return;
        }
        this.WakelockPlusApi.FlutterError(connectivityState, roundRobinPicker);
        this.IsEnabledMessage = connectivityState;
        this.IsEnabledMessageCompanion = roundRobinPicker;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static List<LoadBalancer.Subchannel> IsEnabledMessageCompanion(Collection<LoadBalancer.Subchannel> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (LoadBalancer.Subchannel subchannel : collection) {
            Attributes attributesIsEnabledMessageCompanion = subchannel.IsEnabledMessageCompanion();
            if (((ConnectivityStateInfo) ((Ref) Preconditions.checkNotNull((Ref) attributesIsEnabledMessageCompanion.IsEnabledMessage.get(FlutterError), "STATE_INFO")).FlutterError).IsEnabledMessageCompanion == ConnectivityState.READY) {
                arrayList.add(subchannel);
            }
        }
        return arrayList;
    }

    static abstract class RoundRobinPicker extends LoadBalancer.SubchannelPicker {
        abstract boolean ColorUtils(RoundRobinPicker roundRobinPicker);

        private RoundRobinPicker() {
        }

        /* synthetic */ RoundRobinPicker(byte b) {
            this();
        }
    }

    static final class ReadyPicker extends RoundRobinPicker {
        private static final AtomicIntegerFieldUpdater<ReadyPicker> ColorUtils = AtomicIntegerFieldUpdater.newUpdater(ReadyPicker.class, "IsEnabledMessage");
        private final List<LoadBalancer.Subchannel> FlutterError;
        private volatile int IsEnabledMessage;

        ReadyPicker(List<LoadBalancer.Subchannel> list, int i) {
            super((byte) 0);
            Preconditions.checkArgument(!list.isEmpty(), "empty list");
            this.FlutterError = list;
            this.IsEnabledMessage = i - 1;
        }

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            int size = this.FlutterError.size();
            AtomicIntegerFieldUpdater<ReadyPicker> atomicIntegerFieldUpdater = ColorUtils;
            int iIncrementAndGet = atomicIntegerFieldUpdater.incrementAndGet(this);
            if (iIncrementAndGet >= size) {
                int i = iIncrementAndGet % size;
                atomicIntegerFieldUpdater.compareAndSet(this, iIncrementAndGet, i);
                iIncrementAndGet = i;
            }
            return LoadBalancer.PickResult.IsEnabledMessageCompanion(this.FlutterError.get(iIncrementAndGet));
        }

        public final String toString() {
            return MoreObjects.toStringHelper((Class<?>) ReadyPicker.class).add("list", this.FlutterError).toString();
        }

        @Override // io.grpc.util.RoundRobinLoadBalancer.RoundRobinPicker
        final boolean ColorUtils(RoundRobinPicker roundRobinPicker) {
            if (!(roundRobinPicker instanceof ReadyPicker)) {
                return false;
            }
            ReadyPicker readyPicker = (ReadyPicker) roundRobinPicker;
            return readyPicker == this || (this.FlutterError.size() == readyPicker.FlutterError.size() && new HashSet(this.FlutterError).containsAll(readyPicker.FlutterError));
        }
    }

    static final class EmptyPicker extends RoundRobinPicker {
        private final Status IsEnabledMessage;

        EmptyPicker(@Nonnull Status status) {
            super((byte) 0);
            this.IsEnabledMessage = (Status) Preconditions.checkNotNull(status, "status");
        }

        @Override // io.grpc.util.RoundRobinLoadBalancer.RoundRobinPicker
        final boolean ColorUtils(RoundRobinPicker roundRobinPicker) {
            if (roundRobinPicker instanceof EmptyPicker) {
                EmptyPicker emptyPicker = (EmptyPicker) roundRobinPicker;
                if (!Objects.equal(this.IsEnabledMessage, emptyPicker.IsEnabledMessage)) {
                    if (Status.Code.OK == this.IsEnabledMessage.ICustomTabsCallbackStub) {
                        if (Status.Code.OK == emptyPicker.IsEnabledMessage.ICustomTabsCallbackStub) {
                        }
                    }
                }
                return true;
            }
            return false;
        }

        public final String toString() {
            return MoreObjects.toStringHelper((Class<?>) EmptyPicker.class).add("status", this.IsEnabledMessage).toString();
        }

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            return Status.Code.OK == this.IsEnabledMessage.ICustomTabsCallbackStub ? LoadBalancer.PickResult.FlutterError() : LoadBalancer.PickResult.ColorUtilsCompanion(this.IsEnabledMessage);
        }
    }

    static final class Ref<T> {
        T FlutterError;

        Ref(T t) {
            this.FlutterError = t;
        }
    }

    @Override // io.grpc.LoadBalancer
    public final boolean ColorUtilsCompanion(LoadBalancer.ResolvedAddresses resolvedAddresses) {
        if (resolvedAddresses.ColorUtils.isEmpty()) {
            Status status = Status.CoroutineDebuggingKt;
            StringBuilder sb = new StringBuilder("NameResolver returned no usable address. addrs=");
            sb.append(resolvedAddresses.ColorUtils);
            sb.append(", attrs=");
            sb.append(resolvedAddresses.FlutterError);
            String string = sb.toString();
            if (!Objects.equal(status.ICustomTabsServiceDefault, string)) {
                status = new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
            }
            if (this.IsEnabledMessage != ConnectivityState.READY) {
                FlutterError(ConnectivityState.TRANSIENT_FAILURE, new EmptyPicker(status));
            }
            return false;
        }
        List<EquivalentAddressGroup> list = resolvedAddresses.ColorUtils;
        Set<EquivalentAddressGroup> setKeySet = this.WakelockPlusApiCompanion.keySet();
        HashMap map = new HashMap(list.size() * 2);
        for (EquivalentAddressGroup equivalentAddressGroup : list) {
            map.put(new EquivalentAddressGroup(equivalentAddressGroup.ColorUtils), equivalentAddressGroup);
        }
        Set setKeySet2 = map.keySet();
        HashSet hashSet = new HashSet(setKeySet);
        hashSet.removeAll(setKeySet2);
        for (Map.Entry entry : map.entrySet()) {
            EquivalentAddressGroup equivalentAddressGroup2 = (EquivalentAddressGroup) entry.getKey();
            EquivalentAddressGroup equivalentAddressGroup3 = (EquivalentAddressGroup) entry.getValue();
            LoadBalancer.Subchannel subchannel = this.WakelockPlusApiCompanion.get(equivalentAddressGroup2);
            if (subchannel != null) {
                subchannel.ColorUtilsCompanion(Collections.singletonList(equivalentAddressGroup3));
            } else {
                Attributes.Builder builderColorUtilsCompanion = Attributes.ColorUtils().ColorUtilsCompanion(FlutterError, new Ref(ConnectivityStateInfo.IsEnabledMessageCompanion(ConnectivityState.IDLE)));
                LoadBalancer.Helper helper = this.WakelockPlusApi;
                LoadBalancer.CreateSubchannelArgs.Builder builderColorUtilsCompanion2 = LoadBalancer.CreateSubchannelArgs.ColorUtilsCompanion();
                builderColorUtilsCompanion2.IsEnabledMessageCompanion = Collections.singletonList(equivalentAddressGroup3);
                builderColorUtilsCompanion2.FlutterError = (Attributes) Preconditions.checkNotNull(builderColorUtilsCompanion.IsEnabledMessage(), "attrs");
                final LoadBalancer.Subchannel subchannel2 = (LoadBalancer.Subchannel) Preconditions.checkNotNull(helper.IsEnabledMessage(new LoadBalancer.CreateSubchannelArgs(builderColorUtilsCompanion2.IsEnabledMessageCompanion, builderColorUtilsCompanion2.FlutterError, builderColorUtilsCompanion2.ColorUtilsCompanion, (byte) 0)), "subchannel");
                subchannel2.ColorUtilsCompanion(new LoadBalancer.SubchannelStateListener() { // from class: io.grpc.util.RoundRobinLoadBalancer.1
                    @Override // io.grpc.LoadBalancer.SubchannelStateListener
                    public final void IsEnabledMessageCompanion(ConnectivityStateInfo connectivityStateInfo) {
                        RoundRobinLoadBalancer.ColorUtils(RoundRobinLoadBalancer.this, subchannel2, connectivityStateInfo);
                    }
                });
                this.WakelockPlusApiCompanion.put(equivalentAddressGroup2, subchannel2);
                subchannel2.IsEnabledMessage();
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(this.WakelockPlusApiCompanion.remove((EquivalentAddressGroup) it.next()));
        }
        FlutterError();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            IsEnabledMessage((LoadBalancer.Subchannel) it2.next());
        }
        return true;
    }
}
