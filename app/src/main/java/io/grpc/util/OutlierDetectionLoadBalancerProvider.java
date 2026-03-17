package io.grpc.util;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.LoadBalancerRegistry;
import io.grpc.NameResolver;
import io.grpc.Status;
import io.grpc.internal.JsonUtil;
import io.grpc.internal.ServiceConfigUtil;
import io.grpc.internal.TimeProvider;
import io.grpc.util.OutlierDetectionLoadBalancer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class OutlierDetectionLoadBalancerProvider extends LoadBalancerProvider {
    @Override // io.grpc.LoadBalancerProvider
    public final int ColorUtils() {
        return 5;
    }

    @Override // io.grpc.LoadBalancerProvider
    public final boolean ColorUtilsCompanion() {
        return true;
    }

    @Override // io.grpc.LoadBalancer.Factory
    public final LoadBalancer IsEnabledMessage(LoadBalancer.Helper helper) {
        return new OutlierDetectionLoadBalancer(helper, TimeProvider.FlutterError);
    }

    @Override // io.grpc.LoadBalancerProvider
    public final NameResolver.ConfigOrError ColorUtils(Map<String, ?> map) {
        Long lToggleMessage = JsonUtil.ToggleMessage(map, "interval");
        Long lToggleMessage2 = JsonUtil.ToggleMessage(map, "baseEjectionTime");
        Long lToggleMessage3 = JsonUtil.ToggleMessage(map, "maxEjectionTime");
        Integer numWakelockPlusApiCompanion = JsonUtil.WakelockPlusApiCompanion(map, "maxEjectionPercentage");
        OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.Builder builder = new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.Builder();
        if (lToggleMessage != null) {
            Preconditions.checkArgument(lToggleMessage != null);
            builder.ColorUtilsCompanion = lToggleMessage;
        }
        if (lToggleMessage2 != null) {
            Preconditions.checkArgument(lToggleMessage2 != null);
            builder.IsEnabledMessage = lToggleMessage2;
        }
        if (lToggleMessage3 != null) {
            Preconditions.checkArgument(lToggleMessage3 != null);
            builder.ToggleMessage = lToggleMessage3;
        }
        if (numWakelockPlusApiCompanion != null) {
            Preconditions.checkArgument(numWakelockPlusApiCompanion != null);
            builder.IsEnabledMessageCompanion = numWakelockPlusApiCompanion;
        }
        Map<String, ?> mapWakelockPlusApi = JsonUtil.WakelockPlusApi(map, "successRateEjection");
        if (mapWakelockPlusApi != null) {
            OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.SuccessRateEjection.Builder builder2 = new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.SuccessRateEjection.Builder();
            Integer numWakelockPlusApiCompanion2 = JsonUtil.WakelockPlusApiCompanion(mapWakelockPlusApi, "stdevFactor");
            Integer numWakelockPlusApiCompanion3 = JsonUtil.WakelockPlusApiCompanion(mapWakelockPlusApi, "enforcementPercentage");
            Integer numWakelockPlusApiCompanion4 = JsonUtil.WakelockPlusApiCompanion(mapWakelockPlusApi, "minimumHosts");
            Integer numWakelockPlusApiCompanion5 = JsonUtil.WakelockPlusApiCompanion(mapWakelockPlusApi, "requestVolume");
            if (numWakelockPlusApiCompanion2 != null) {
                Preconditions.checkArgument(numWakelockPlusApiCompanion2 != null);
                builder2.ColorUtils = numWakelockPlusApiCompanion2;
            }
            if (numWakelockPlusApiCompanion3 != null) {
                Preconditions.checkArgument(numWakelockPlusApiCompanion3 != null);
                Preconditions.checkArgument(numWakelockPlusApiCompanion3.intValue() >= 0 && numWakelockPlusApiCompanion3.intValue() <= 100);
                builder2.ColorUtilsCompanion = numWakelockPlusApiCompanion3;
            }
            if (numWakelockPlusApiCompanion4 != null) {
                Preconditions.checkArgument(numWakelockPlusApiCompanion4 != null);
                Preconditions.checkArgument(numWakelockPlusApiCompanion4.intValue() >= 0);
                builder2.FlutterError = numWakelockPlusApiCompanion4;
            }
            if (numWakelockPlusApiCompanion5 != null) {
                Preconditions.checkArgument(numWakelockPlusApiCompanion5 != null);
                Preconditions.checkArgument(numWakelockPlusApiCompanion5.intValue() >= 0);
                builder2.IsEnabledMessage = numWakelockPlusApiCompanion5;
            }
            builder.ToggleMessageCompanion = new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.SuccessRateEjection(builder2.ColorUtils, builder2.ColorUtilsCompanion, builder2.FlutterError, builder2.IsEnabledMessage);
        }
        Map<String, ?> mapWakelockPlusApi2 = JsonUtil.WakelockPlusApi(map, "failurePercentageEjection");
        if (mapWakelockPlusApi2 != null) {
            OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.FailurePercentageEjection.Builder builder3 = new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.FailurePercentageEjection.Builder();
            Integer numWakelockPlusApiCompanion6 = JsonUtil.WakelockPlusApiCompanion(mapWakelockPlusApi2, "threshold");
            Integer numWakelockPlusApiCompanion7 = JsonUtil.WakelockPlusApiCompanion(mapWakelockPlusApi2, "enforcementPercentage");
            Integer numWakelockPlusApiCompanion8 = JsonUtil.WakelockPlusApiCompanion(mapWakelockPlusApi2, "minimumHosts");
            Integer numWakelockPlusApiCompanion9 = JsonUtil.WakelockPlusApiCompanion(mapWakelockPlusApi2, "requestVolume");
            if (numWakelockPlusApiCompanion6 != null) {
                Preconditions.checkArgument(numWakelockPlusApiCompanion6 != null);
                Preconditions.checkArgument(numWakelockPlusApiCompanion6.intValue() >= 0 && numWakelockPlusApiCompanion6.intValue() <= 100);
                builder3.ColorUtils = numWakelockPlusApiCompanion6;
            }
            if (numWakelockPlusApiCompanion7 != null) {
                Preconditions.checkArgument(numWakelockPlusApiCompanion7 != null);
                Preconditions.checkArgument(numWakelockPlusApiCompanion7.intValue() >= 0 && numWakelockPlusApiCompanion7.intValue() <= 100);
                builder3.FlutterError = numWakelockPlusApiCompanion7;
            }
            if (numWakelockPlusApiCompanion8 != null) {
                Preconditions.checkArgument(numWakelockPlusApiCompanion8 != null);
                Preconditions.checkArgument(numWakelockPlusApiCompanion8.intValue() >= 0);
                builder3.IsEnabledMessage = numWakelockPlusApiCompanion8;
            }
            if (numWakelockPlusApiCompanion9 != null) {
                Preconditions.checkArgument(numWakelockPlusApiCompanion9 != null);
                Preconditions.checkArgument(numWakelockPlusApiCompanion9.intValue() >= 0);
                builder3.ColorUtilsCompanion = numWakelockPlusApiCompanion9;
            }
            builder.ColorUtils = new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.FailurePercentageEjection(builder3.ColorUtils, builder3.FlutterError, builder3.IsEnabledMessage, builder3.ColorUtilsCompanion);
        }
        List<ServiceConfigUtil.LbConfig> listIsEnabledMessage = ServiceConfigUtil.IsEnabledMessage(JsonUtil.IsEnabledMessage(map, "childPolicy"));
        if (listIsEnabledMessage == null || listIsEnabledMessage.isEmpty()) {
            Status status = Status.WakelockPlusApi;
            StringBuilder sb = new StringBuilder("No child policy in outlier_detection_experimental LB policy: ");
            sb.append(map);
            String string = sb.toString();
            if (!Objects.equal(status.ICustomTabsServiceDefault, string)) {
                status = new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
            }
            return NameResolver.ConfigOrError.IsEnabledMessageCompanion(status);
        }
        NameResolver.ConfigOrError configOrErrorColorUtilsCompanion = ServiceConfigUtil.ColorUtilsCompanion(listIsEnabledMessage, LoadBalancerRegistry.IsEnabledMessage());
        if (configOrErrorColorUtilsCompanion.ColorUtils != null) {
            return configOrErrorColorUtilsCompanion;
        }
        ServiceConfigUtil.PolicySelection policySelection = (ServiceConfigUtil.PolicySelection) configOrErrorColorUtilsCompanion.IsEnabledMessage;
        Preconditions.checkState(policySelection != null);
        builder.FlutterError = policySelection;
        Preconditions.checkState(builder.FlutterError != null);
        return NameResolver.ConfigOrError.IsEnabledMessageCompanion(new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig(builder.ColorUtilsCompanion, builder.IsEnabledMessage, builder.ToggleMessage, builder.IsEnabledMessageCompanion, builder.ToggleMessageCompanion, builder.ColorUtils, builder.FlutterError, (byte) 0));
    }

    @Override // io.grpc.LoadBalancerProvider
    public final String IsEnabledMessageCompanion() {
        return "outlier_detection_experimental";
    }
}
