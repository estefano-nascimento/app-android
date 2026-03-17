package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import io.grpc.ClientStreamTracer;
import io.grpc.Status;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LoadBalancer {
    public static final Attributes.Key<Map<String, ?>> ColorUtilsCompanion = Attributes.Key.FlutterError("internal:health-checking-config");
    private int FlutterError;

    public static abstract class Factory {
        public abstract LoadBalancer IsEnabledMessage(Helper helper);
    }

    public static abstract class PickSubchannelArgs {
        public abstract Metadata ColorUtils();

        public abstract MethodDescriptor<?, ?> ColorUtilsCompanion();

        public abstract CallOptions IsEnabledMessageCompanion();
    }

    public static abstract class SubchannelPicker {
        public abstract PickResult ColorUtilsCompanion(PickSubchannelArgs pickSubchannelArgs);
    }

    public interface SubchannelStateListener {
        void IsEnabledMessageCompanion(ConnectivityStateInfo connectivityStateInfo);
    }

    public abstract void ColorUtilsCompanion(Status status);

    public boolean ColorUtilsCompanion() {
        return false;
    }

    public void IsEnabledMessage() {
    }

    public abstract void IsEnabledMessageCompanion();

    public void FlutterError(ResolvedAddresses resolvedAddresses) {
        int i = this.FlutterError;
        this.FlutterError = i + 1;
        if (i == 0) {
            ColorUtilsCompanion(resolvedAddresses);
        }
        this.FlutterError = 0;
    }

    public static final class ResolvedAddresses {
        public final List<EquivalentAddressGroup> ColorUtils;
        public final Attributes FlutterError;

        @Nullable
        public final Object IsEnabledMessage;

        public /* synthetic */ ResolvedAddresses(List list, Attributes attributes, Object obj, byte b) {
            this(list, attributes, obj);
        }

        private ResolvedAddresses(List<EquivalentAddressGroup> list, Attributes attributes, Object obj) {
            this.ColorUtils = Collections.unmodifiableList(new ArrayList((Collection) Preconditions.checkNotNull(list, "addresses")));
            this.FlutterError = (Attributes) Preconditions.checkNotNull(attributes, "attributes");
            this.IsEnabledMessage = obj;
        }

        public static Builder IsEnabledMessageCompanion() {
            return new Builder();
        }

        public static final class Builder {
            public Attributes ColorUtilsCompanion = Attributes.FlutterError;
            public List<EquivalentAddressGroup> FlutterError;

            @Nullable
            public Object IsEnabledMessageCompanion;

            Builder() {
            }
        }

        public final String toString() {
            return MoreObjects.toStringHelper(this).add("addresses", this.ColorUtils).add("attributes", this.FlutterError).add("loadBalancingPolicyConfig", this.IsEnabledMessage).toString();
        }

        public final int hashCode() {
            return Objects.hashCode(this.ColorUtils, this.FlutterError, this.IsEnabledMessage);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof ResolvedAddresses)) {
                return false;
            }
            ResolvedAddresses resolvedAddresses = (ResolvedAddresses) obj;
            return Objects.equal(this.ColorUtils, resolvedAddresses.ColorUtils) && Objects.equal(this.FlutterError, resolvedAddresses.FlutterError) && Objects.equal(this.IsEnabledMessage, resolvedAddresses.IsEnabledMessage);
        }
    }

    public static final class PickResult {
        private static final PickResult ColorUtilsCompanion = new PickResult(null, null, Status.WakelockPlusApiCompanioncodec2, false);

        @Nullable
        public final ClientStreamTracer.Factory ColorUtils;
        public final boolean FlutterError;

        @Nullable
        public final Subchannel IsEnabledMessage;
        public final Status IsEnabledMessageCompanion;

        private PickResult(@Nullable Subchannel subchannel, @Nullable ClientStreamTracer.Factory factory, Status status, boolean z) {
            this.IsEnabledMessage = subchannel;
            this.ColorUtils = factory;
            this.IsEnabledMessageCompanion = (Status) Preconditions.checkNotNull(status, "status");
            this.FlutterError = z;
        }

        public static PickResult ColorUtilsCompanion(Subchannel subchannel, @Nullable ClientStreamTracer.Factory factory) {
            return new PickResult((Subchannel) Preconditions.checkNotNull(subchannel, "subchannel"), factory, Status.WakelockPlusApiCompanioncodec2, false);
        }

        public final String toString() {
            return MoreObjects.toStringHelper(this).add("subchannel", this.IsEnabledMessage).add("streamTracerFactory", this.ColorUtils).add("status", this.IsEnabledMessageCompanion).add("drop", this.FlutterError).toString();
        }

        public final int hashCode() {
            return Objects.hashCode(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtils, Boolean.valueOf(this.FlutterError));
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof PickResult)) {
                return false;
            }
            PickResult pickResult = (PickResult) obj;
            return Objects.equal(this.IsEnabledMessage, pickResult.IsEnabledMessage) && Objects.equal(this.IsEnabledMessageCompanion, pickResult.IsEnabledMessageCompanion) && Objects.equal(this.ColorUtils, pickResult.ColorUtils) && this.FlutterError == pickResult.FlutterError;
        }

        public static PickResult FlutterError(Status status) {
            Preconditions.checkArgument(!(Status.Code.OK == status.ICustomTabsCallbackStub), "drop status shouldn't be OK");
            return new PickResult(null, null, status, true);
        }

        public static PickResult ColorUtilsCompanion(Status status) {
            Preconditions.checkArgument(!(Status.Code.OK == status.ICustomTabsCallbackStub), "error status shouldn't be OK");
            return new PickResult(null, null, status, false);
        }

        public static PickResult IsEnabledMessageCompanion(Subchannel subchannel) {
            return new PickResult((Subchannel) Preconditions.checkNotNull(subchannel, "subchannel"), null, Status.WakelockPlusApiCompanioncodec2, false);
        }

        public static PickResult FlutterError() {
            return ColorUtilsCompanion;
        }
    }

    public static final class CreateSubchannelArgs {
        public final Attributes FlutterError;
        public final List<EquivalentAddressGroup> IsEnabledMessage;
        public final Object[][] IsEnabledMessageCompanion;

        public /* synthetic */ CreateSubchannelArgs(List list, Attributes attributes, Object[][] objArr, byte b) {
            this(list, attributes, objArr);
        }

        private CreateSubchannelArgs(List<EquivalentAddressGroup> list, Attributes attributes, Object[][] objArr) {
            this.IsEnabledMessage = (List) Preconditions.checkNotNull(list, "addresses are not set");
            this.FlutterError = (Attributes) Preconditions.checkNotNull(attributes, "attrs");
            this.IsEnabledMessageCompanion = (Object[][]) Preconditions.checkNotNull(objArr, "customOptions");
        }

        public static Builder ColorUtilsCompanion() {
            return new Builder();
        }

        public final String toString() {
            return MoreObjects.toStringHelper(this).add("addrs", this.IsEnabledMessage).add("attrs", this.FlutterError).add("customOptions", Arrays.deepToString(this.IsEnabledMessageCompanion)).toString();
        }

        public static final class Builder {
            public List<EquivalentAddressGroup> IsEnabledMessageCompanion;
            public Attributes FlutterError = Attributes.FlutterError;
            public Object[][] ColorUtilsCompanion = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);

            Builder() {
            }

            public static /* synthetic */ Builder IsEnabledMessage(Builder builder, Object[][] objArr) {
                Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length, 2);
                builder.ColorUtilsCompanion = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
                return builder;
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        public static final class Key<T> {
            private final String ColorUtils;

            public final String toString() {
                return this.ColorUtils;
            }
        }
    }

    public static abstract class Helper {
        public abstract void FlutterError(@Nonnull ConnectivityState connectivityState, @Nonnull SubchannelPicker subchannelPicker);

        public Subchannel IsEnabledMessage(CreateSubchannelArgs createSubchannelArgs) {
            throw new UnsupportedOperationException();
        }

        public void ColorUtils() {
            throw new UnsupportedOperationException();
        }

        public SynchronizationContext ColorUtilsCompanion() {
            throw new UnsupportedOperationException();
        }

        public ScheduledExecutorService FlutterError() {
            throw new UnsupportedOperationException();
        }

        public ChannelLogger IsEnabledMessage() {
            throw new UnsupportedOperationException();
        }
    }

    public boolean ColorUtilsCompanion(ResolvedAddresses resolvedAddresses) {
        if (!resolvedAddresses.ColorUtils.isEmpty() || ColorUtilsCompanion()) {
            int i = this.FlutterError;
            this.FlutterError = i + 1;
            if (i == 0) {
                FlutterError(resolvedAddresses);
            }
            this.FlutterError = 0;
            return true;
        }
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

    public static abstract class Subchannel {
        public abstract void IsEnabledMessage();

        public abstract Attributes IsEnabledMessageCompanion();

        public abstract void WakelockPlusApi();

        public void ColorUtilsCompanion(SubchannelStateListener subchannelStateListener) {
            throw new UnsupportedOperationException("Not implemented");
        }

        public final EquivalentAddressGroup ColorUtilsCompanion() {
            List<EquivalentAddressGroup> listColorUtils = ColorUtils();
            Preconditions.checkState(listColorUtils.size() == 1, "%s does not have exactly one group", listColorUtils);
            return listColorUtils.get(0);
        }

        public List<EquivalentAddressGroup> ColorUtils() {
            throw new UnsupportedOperationException();
        }

        public void ColorUtilsCompanion(List<EquivalentAddressGroup> list) {
            throw new UnsupportedOperationException();
        }

        public Object FlutterError() {
            throw new UnsupportedOperationException();
        }
    }
}
