package io.grpc.internal;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.grpc.CallOptions;
import io.grpc.InternalConfigSelector;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.RetriableStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class ManagedChannelServiceConfig {

    @Nullable
    private final MethodInfo ColorUtils;

    @Nullable
    final Map<String, ?> ColorUtilsCompanion;
    private final Map<String, MethodInfo> FlutterError;

    @Nullable
    final RetriableStream.Throttle IsEnabledMessage;

    @Nullable
    final Object IsEnabledMessageCompanion;
    private final Map<String, MethodInfo> ToggleMessageCompanion;

    private ManagedChannelServiceConfig(@Nullable MethodInfo methodInfo, Map<String, MethodInfo> map, Map<String, MethodInfo> map2, @Nullable RetriableStream.Throttle throttle, @Nullable Object obj, @Nullable Map<String, ?> map3) {
        this.ColorUtils = methodInfo;
        this.ToggleMessageCompanion = Collections.unmodifiableMap(new HashMap(map));
        this.FlutterError = Collections.unmodifiableMap(new HashMap(map2));
        this.IsEnabledMessage = throttle;
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    static ManagedChannelServiceConfig ColorUtilsCompanion() {
        return new ManagedChannelServiceConfig(null, new HashMap(), new HashMap(), null, null, null);
    }

    static ManagedChannelServiceConfig FlutterError(Map<String, ?> map, boolean z, int i, int i2, @Nullable Object obj) {
        RetriableStream.Throttle throttleICustomTabsCallbackDefault = z ? ServiceConfigUtil.ICustomTabsCallbackDefault(map) : null;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Map<String, ?> mapIsEnabledMessageCompanion = ServiceConfigUtil.IsEnabledMessageCompanion(map);
        List<Map<String, ?>> listArtificialStackFrames = ServiceConfigUtil.ArtificialStackFrames(map);
        if (listArtificialStackFrames == null) {
            return new ManagedChannelServiceConfig(null, map2, map3, throttleICustomTabsCallbackDefault, obj, mapIsEnabledMessageCompanion);
        }
        MethodInfo methodInfo = null;
        for (Map<String, ?> map4 : listArtificialStackFrames) {
            MethodInfo methodInfo2 = new MethodInfo(map4, z, i, i2);
            List<Map<String, ?>> listWakelockPlusApiCompanioncodec2 = ServiceConfigUtil.WakelockPlusApiCompanioncodec2(map4);
            if (listWakelockPlusApiCompanioncodec2 != null && !listWakelockPlusApiCompanioncodec2.isEmpty()) {
                for (Map<String, ?> map5 : listWakelockPlusApiCompanioncodec2) {
                    String strCoroutineDebuggingKt = ServiceConfigUtil.CoroutineDebuggingKt(map5);
                    String strWakelockPlusApiCodec = ServiceConfigUtil.WakelockPlusApiCodec(map5);
                    if (Strings.isNullOrEmpty(strCoroutineDebuggingKt)) {
                        Preconditions.checkArgument(Strings.isNullOrEmpty(strWakelockPlusApiCodec), "missing service name for method %s", strWakelockPlusApiCodec);
                        Preconditions.checkArgument(methodInfo == null, "Duplicate default method config in service config %s", map);
                        methodInfo = methodInfo2;
                    } else if (Strings.isNullOrEmpty(strWakelockPlusApiCodec)) {
                        Preconditions.checkArgument(!map3.containsKey(strCoroutineDebuggingKt), "Duplicate service %s", strCoroutineDebuggingKt);
                        map3.put(strCoroutineDebuggingKt, methodInfo2);
                    } else {
                        String strIsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(strCoroutineDebuggingKt, strWakelockPlusApiCodec);
                        Preconditions.checkArgument(!map2.containsKey(strIsEnabledMessageCompanion), "Duplicate method name %s", strIsEnabledMessageCompanion);
                        map2.put(strIsEnabledMessageCompanion, methodInfo2);
                    }
                }
            }
        }
        return new ManagedChannelServiceConfig(methodInfo, map2, map3, throttleICustomTabsCallbackDefault, obj, mapIsEnabledMessageCompanion);
    }

    @Nullable
    final InternalConfigSelector IsEnabledMessage() {
        if (this.FlutterError.isEmpty() && this.ToggleMessageCompanion.isEmpty() && this.ColorUtils == null) {
            return null;
        }
        return new ServiceConfigConvertedSelector(this, (byte) 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ManagedChannelServiceConfig managedChannelServiceConfig = (ManagedChannelServiceConfig) obj;
        return Objects.equal(this.ColorUtils, managedChannelServiceConfig.ColorUtils) && Objects.equal(this.ToggleMessageCompanion, managedChannelServiceConfig.ToggleMessageCompanion) && Objects.equal(this.FlutterError, managedChannelServiceConfig.FlutterError) && Objects.equal(this.IsEnabledMessage, managedChannelServiceConfig.IsEnabledMessage) && Objects.equal(this.IsEnabledMessageCompanion, managedChannelServiceConfig.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return Objects.hashCode(this.ColorUtils, this.ToggleMessageCompanion, this.FlutterError, this.IsEnabledMessage, this.IsEnabledMessageCompanion);
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("defaultMethodConfig", this.ColorUtils).add("serviceMethodMap", this.ToggleMessageCompanion).add("serviceMap", this.FlutterError).add("retryThrottling", this.IsEnabledMessage).add("loadBalancingConfig", this.IsEnabledMessageCompanion).toString();
    }

    static final class MethodInfo {
        static final CallOptions.Key<MethodInfo> FlutterError = CallOptions.Key.IsEnabledMessage("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");
        final Integer ColorUtils;
        final RetryPolicy ColorUtilsCompanion;
        final Integer IsEnabledMessage;
        final HedgingPolicy IsEnabledMessageCompanion;
        final Boolean ToggleMessage;
        final Long WakelockPlusApi;

        MethodInfo(Map<String, ?> map, boolean z, int i, int i2) {
            RetryPolicy retryPolicy;
            HedgingPolicy hedgingPolicy;
            this.WakelockPlusApi = ServiceConfigUtil.ICustomTabsCallback_Parcel(map);
            this.ToggleMessage = ServiceConfigUtil.ICustomTabsCallbackStub(map);
            Integer numWakelockPlusApiCompanionExternalSyntheticLambda1 = ServiceConfigUtil.WakelockPlusApiCompanionExternalSyntheticLambda1(map);
            this.IsEnabledMessage = numWakelockPlusApiCompanionExternalSyntheticLambda1;
            if (numWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                Preconditions.checkArgument(numWakelockPlusApiCompanionExternalSyntheticLambda1.intValue() >= 0, "maxInboundMessageSize %s exceeds bounds", numWakelockPlusApiCompanionExternalSyntheticLambda1);
            }
            Integer numMessages_gKt = ServiceConfigUtil.Messages_gKt(map);
            this.ColorUtils = numMessages_gKt;
            if (numMessages_gKt != null) {
                Preconditions.checkArgument(numMessages_gKt.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds", numMessages_gKt);
            }
            Map<String, ?> mapICustomTabsCallback = z ? ServiceConfigUtil.ICustomTabsCallback(map) : null;
            if (mapICustomTabsCallback == null) {
                retryPolicy = null;
            } else {
                int iIntValue = ((Integer) Preconditions.checkNotNull(ServiceConfigUtil.WakelockPlusApiCompanion(mapICustomTabsCallback), "maxAttempts cannot be empty")).intValue();
                Preconditions.checkArgument(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
                int iMin = Math.min(iIntValue, i);
                long jLongValue = ((Long) Preconditions.checkNotNull(ServiceConfigUtil.FlutterError(mapICustomTabsCallback), "initialBackoff cannot be empty")).longValue();
                Preconditions.checkArgument(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
                long jLongValue2 = ((Long) Preconditions.checkNotNull(ServiceConfigUtil.ToggleMessageCompanion(mapICustomTabsCallback), "maxBackoff cannot be empty")).longValue();
                Preconditions.checkArgument(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
                double dDoubleValue = ((Double) Preconditions.checkNotNull(ServiceConfigUtil.ColorUtilsCompanion(mapICustomTabsCallback), "backoffMultiplier cannot be empty")).doubleValue();
                Preconditions.checkArgument(dDoubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, "backoffMultiplier must be greater than 0: %s", Double.valueOf(dDoubleValue));
                Long l_BOUNDARY = ServiceConfigUtil._BOUNDARY(mapICustomTabsCallback);
                Preconditions.checkArgument(l_BOUNDARY == null || l_BOUNDARY.longValue() >= 0, "perAttemptRecvTimeout cannot be negative: %s", l_BOUNDARY);
                Set<Status.Code> set_CREATION = ServiceConfigUtil._CREATION(mapICustomTabsCallback);
                Preconditions.checkArgument((l_BOUNDARY == null && set_CREATION.isEmpty()) ? false : true, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
                retryPolicy = new RetryPolicy(iMin, jLongValue, jLongValue2, dDoubleValue, l_BOUNDARY, set_CREATION);
            }
            this.ColorUtilsCompanion = retryPolicy;
            Map<String, ?> mapIsEnabledMessage = z ? ServiceConfigUtil.IsEnabledMessage(map) : null;
            if (mapIsEnabledMessage == null) {
                hedgingPolicy = null;
            } else {
                int iIntValue2 = ((Integer) Preconditions.checkNotNull(ServiceConfigUtil.ToggleMessage(mapIsEnabledMessage), "maxAttempts cannot be empty")).intValue();
                Preconditions.checkArgument(iIntValue2 >= 2, "maxAttempts must be greater than 1: %s", iIntValue2);
                int iMin2 = Math.min(iIntValue2, i2);
                long jLongValue3 = ((Long) Preconditions.checkNotNull(ServiceConfigUtil.ColorUtils(mapIsEnabledMessage), "hedgingDelay cannot be empty")).longValue();
                Preconditions.checkArgument(jLongValue3 >= 0, "hedgingDelay must not be negative: %s", jLongValue3);
                hedgingPolicy = new HedgingPolicy(iMin2, jLongValue3, ServiceConfigUtil.WakelockPlusApiCompanionExternalSyntheticLambda0(mapIsEnabledMessage));
            }
            this.IsEnabledMessageCompanion = hedgingPolicy;
        }

        public final int hashCode() {
            return Objects.hashCode(this.WakelockPlusApi, this.ToggleMessage, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof MethodInfo)) {
                return false;
            }
            MethodInfo methodInfo = (MethodInfo) obj;
            return Objects.equal(this.WakelockPlusApi, methodInfo.WakelockPlusApi) && Objects.equal(this.ToggleMessage, methodInfo.ToggleMessage) && Objects.equal(this.IsEnabledMessage, methodInfo.IsEnabledMessage) && Objects.equal(this.ColorUtils, methodInfo.ColorUtils) && Objects.equal(this.ColorUtilsCompanion, methodInfo.ColorUtilsCompanion) && Objects.equal(this.IsEnabledMessageCompanion, methodInfo.IsEnabledMessageCompanion);
        }

        public final String toString() {
            return MoreObjects.toStringHelper(this).add("timeoutNanos", this.WakelockPlusApi).add("waitForReady", this.ToggleMessage).add("maxInboundMessageSize", this.IsEnabledMessage).add("maxOutboundMessageSize", this.ColorUtils).add("retryPolicy", this.ColorUtilsCompanion).add("hedgingPolicy", this.IsEnabledMessageCompanion).toString();
        }
    }

    static final class ServiceConfigConvertedSelector extends InternalConfigSelector {
        final ManagedChannelServiceConfig FlutterError;

        /* synthetic */ ServiceConfigConvertedSelector(ManagedChannelServiceConfig managedChannelServiceConfig, byte b) {
            this(managedChannelServiceConfig);
        }

        private ServiceConfigConvertedSelector(ManagedChannelServiceConfig managedChannelServiceConfig) {
            this.FlutterError = managedChannelServiceConfig;
        }

        @Override // io.grpc.InternalConfigSelector
        public final InternalConfigSelector.Result ColorUtilsCompanion() {
            InternalConfigSelector.Result.Builder builderIsEnabledMessage = InternalConfigSelector.Result.IsEnabledMessage();
            builderIsEnabledMessage.ColorUtils = Preconditions.checkNotNull(this.FlutterError, ConfigurationDownloader.CONFIG_CACHE_NAME);
            Preconditions.checkState(builderIsEnabledMessage.ColorUtils != null, "config is not set");
            return new InternalConfigSelector.Result(Status.WakelockPlusApiCompanioncodec2, builderIsEnabledMessage.ColorUtils, builderIsEnabledMessage.FlutterError, (byte) 0);
        }
    }

    @Nullable
    final MethodInfo IsEnabledMessage(MethodDescriptor<?, ?> methodDescriptor) {
        MethodInfo methodInfo = this.ToggleMessageCompanion.get(methodDescriptor.ColorUtils);
        if (methodInfo == null) {
            methodInfo = this.FlutterError.get(methodDescriptor.WakelockPlusApiCompanion);
        }
        return methodInfo == null ? this.ColorUtils : methodInfo;
    }
}
