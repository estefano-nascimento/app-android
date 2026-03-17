package io.grpc.internal;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Verify;
import com.google.common.base.VerifyException;
import io.grpc.LoadBalancerProvider;
import io.grpc.LoadBalancerRegistry;
import io.grpc.NameResolver;
import io.grpc.Status;
import io.grpc.internal.RetriableStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ServiceConfigUtil {
    private ServiceConfigUtil() {
    }

    @Nullable
    public static Map<String, ?> IsEnabledMessageCompanion(@Nullable Map<String, ?> map) {
        if (map == null) {
            return null;
        }
        return JsonUtil.WakelockPlusApi(map, "healthCheckConfig");
    }

    @Nullable
    static RetriableStream.Throttle ICustomTabsCallbackDefault(@Nullable Map<String, ?> map) {
        Map<String, ?> mapWakelockPlusApi;
        if (map == null || (mapWakelockPlusApi = JsonUtil.WakelockPlusApi(map, "retryThrottling")) == null) {
            return null;
        }
        float fFloatValue = JsonUtil.ColorUtilsCompanion(mapWakelockPlusApi, "maxTokens").floatValue();
        float fFloatValue2 = JsonUtil.ColorUtilsCompanion(mapWakelockPlusApi, "tokenRatio").floatValue();
        Preconditions.checkState(fFloatValue > 0.0f, "maxToken should be greater than zero");
        Preconditions.checkState(fFloatValue2 > 0.0f, "tokenRatio should be greater than zero");
        return new RetriableStream.Throttle(fFloatValue, fFloatValue2);
    }

    @Nullable
    static Integer WakelockPlusApiCompanion(Map<String, ?> map) {
        return JsonUtil.WakelockPlusApiCompanion(map, "maxAttempts");
    }

    @Nullable
    static Long FlutterError(Map<String, ?> map) {
        return JsonUtil.ToggleMessage(map, "initialBackoff");
    }

    @Nullable
    static Long ToggleMessageCompanion(Map<String, ?> map) {
        return JsonUtil.ToggleMessage(map, "maxBackoff");
    }

    @Nullable
    static Double ColorUtilsCompanion(Map<String, ?> map) {
        return JsonUtil.ColorUtilsCompanion(map, "backoffMultiplier");
    }

    @Nullable
    static Long _BOUNDARY(Map<String, ?> map) {
        return JsonUtil.ToggleMessage(map, "perAttemptRecvTimeout");
    }

    private static Set<Status.Code> IsEnabledMessageCompanion(List<?> list) {
        Status.Code codeValueOf;
        EnumSet enumSetNoneOf = EnumSet.noneOf(Status.Code.class);
        for (Object obj : list) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                int iIntValue = d.intValue();
                Verify.verify(((double) iIntValue) == d.doubleValue(), "Status code %s is not integral", obj);
                codeValueOf = Status.FlutterError(iIntValue).ICustomTabsCallbackStub;
                Verify.verify(codeValueOf._BOUNDARY == d.intValue(), "Status code %s is not valid", obj);
            } else if (obj instanceof String) {
                try {
                    codeValueOf = Status.Code.valueOf((String) obj);
                } catch (IllegalArgumentException e) {
                    StringBuilder sb = new StringBuilder("Status code ");
                    sb.append(obj);
                    sb.append(" is not valid");
                    throw new VerifyException(sb.toString(), e);
                }
            } else {
                StringBuilder sb2 = new StringBuilder("Can not convert status code ");
                sb2.append(obj);
                sb2.append(" to Status.Code, because its type is ");
                sb2.append(obj.getClass());
                throw new VerifyException(sb2.toString());
            }
            enumSetNoneOf.add(codeValueOf);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    @Nullable
    static Integer ToggleMessage(Map<String, ?> map) {
        return JsonUtil.WakelockPlusApiCompanion(map, "maxAttempts");
    }

    @Nullable
    static Long ColorUtils(Map<String, ?> map) {
        return JsonUtil.ToggleMessage(map, "hedgingDelay");
    }

    @Nullable
    static String CoroutineDebuggingKt(Map<String, ?> map) {
        return JsonUtil.ToggleMessageCompanion(map, "service");
    }

    @Nullable
    static String WakelockPlusApiCodec(Map<String, ?> map) {
        return JsonUtil.ToggleMessageCompanion(map, "method");
    }

    @Nullable
    static Map<String, ?> ICustomTabsCallback(Map<String, ?> map) {
        return JsonUtil.WakelockPlusApi(map, "retryPolicy");
    }

    @Nullable
    static Map<String, ?> IsEnabledMessage(Map<String, ?> map) {
        return JsonUtil.WakelockPlusApi(map, "hedgingPolicy");
    }

    @Nullable
    static List<Map<String, ?>> WakelockPlusApiCompanioncodec2(Map<String, ?> map) {
        return JsonUtil.IsEnabledMessage(map, "name");
    }

    @Nullable
    static Long ICustomTabsCallback_Parcel(Map<String, ?> map) {
        return JsonUtil.ToggleMessage(map, SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
    }

    @Nullable
    static Boolean ICustomTabsCallbackStub(Map<String, ?> map) {
        return JsonUtil.FlutterError(map, "waitForReady");
    }

    @Nullable
    static Integer Messages_gKt(Map<String, ?> map) {
        return JsonUtil.WakelockPlusApiCompanion(map, "maxRequestMessageBytes");
    }

    @Nullable
    static Integer WakelockPlusApiCompanionExternalSyntheticLambda1(Map<String, ?> map) {
        return JsonUtil.WakelockPlusApiCompanion(map, "maxResponseMessageBytes");
    }

    @Nullable
    static List<Map<String, ?>> ArtificialStackFrames(Map<String, ?> map) {
        return JsonUtil.IsEnabledMessage(map, "methodConfig");
    }

    public static List<Map<String, ?>> WakelockPlusApi(Map<String, ?> map) {
        String strToggleMessageCompanion;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            arrayList.addAll(JsonUtil.IsEnabledMessage(map, "loadBalancingConfig"));
        }
        if (arrayList.isEmpty() && (strToggleMessageCompanion = JsonUtil.ToggleMessageCompanion(map, "loadBalancingPolicy")) != null) {
            arrayList.add(Collections.singletonMap(strToggleMessageCompanion.toLowerCase(Locale.ROOT), Collections.emptyMap()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List<LbConfig> IsEnabledMessage(List<Map<String, ?>> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map<String, ?> map : list) {
            if (map.size() != 1) {
                StringBuilder sb = new StringBuilder("There are ");
                sb.append(map.size());
                sb.append(" fields in a LoadBalancingConfig object. Exactly one is expected. Config=");
                sb.append(map);
                throw new RuntimeException(sb.toString());
            }
            String key = map.entrySet().iterator().next().getKey();
            arrayList.add(new LbConfig(key, JsonUtil.WakelockPlusApi(map, key)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static NameResolver.ConfigOrError ColorUtilsCompanion(List<LbConfig> list, LoadBalancerRegistry loadBalancerRegistry) {
        ArrayList arrayList = new ArrayList();
        for (LbConfig lbConfig : list) {
            String str = lbConfig.ColorUtils;
            LoadBalancerProvider loadBalancerProviderFlutterError = loadBalancerRegistry.FlutterError(str);
            if (loadBalancerProviderFlutterError == null) {
                arrayList.add(str);
            } else {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(ServiceConfigUtil.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                NameResolver.ConfigOrError configOrErrorColorUtils = loadBalancerProviderFlutterError.ColorUtils(lbConfig.IsEnabledMessage);
                return configOrErrorColorUtils.ColorUtils != null ? configOrErrorColorUtils : NameResolver.ConfigOrError.IsEnabledMessageCompanion(new PolicySelection(loadBalancerProviderFlutterError, configOrErrorColorUtils.IsEnabledMessage));
            }
        }
        Status status = Status.ICustomTabsCallbackDefault;
        StringBuilder sb = new StringBuilder("None of ");
        sb.append(arrayList);
        sb.append(" specified by Service Config are available.");
        String string = sb.toString();
        if (!Objects.equal(status.ICustomTabsServiceDefault, string)) {
            status = new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
        }
        return NameResolver.ConfigOrError.IsEnabledMessageCompanion(status);
    }

    public static final class LbConfig {
        final String ColorUtils;
        final Map<String, ?> IsEnabledMessage;

        public LbConfig(String str, Map<String, ?> map) {
            this.ColorUtils = (String) Preconditions.checkNotNull(str, "policyName");
            this.IsEnabledMessage = (Map) Preconditions.checkNotNull(map, "rawConfigValue");
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof LbConfig)) {
                return false;
            }
            LbConfig lbConfig = (LbConfig) obj;
            return this.ColorUtils.equals(lbConfig.ColorUtils) && this.IsEnabledMessage.equals(lbConfig.IsEnabledMessage);
        }

        public final int hashCode() {
            return Objects.hashCode(this.ColorUtils, this.IsEnabledMessage);
        }

        public final String toString() {
            return MoreObjects.toStringHelper(this).add("policyName", this.ColorUtils).add("rawConfigValue", this.IsEnabledMessage).toString();
        }
    }

    public static final class PolicySelection {
        public final LoadBalancerProvider FlutterError;

        @Nullable
        public final Object IsEnabledMessageCompanion;

        public PolicySelection(LoadBalancerProvider loadBalancerProvider, @Nullable Object obj) {
            this.FlutterError = (LoadBalancerProvider) Preconditions.checkNotNull(loadBalancerProvider, "provider");
            this.IsEnabledMessageCompanion = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            PolicySelection policySelection = (PolicySelection) obj;
            return Objects.equal(this.FlutterError, policySelection.FlutterError) && Objects.equal(this.IsEnabledMessageCompanion, policySelection.IsEnabledMessageCompanion);
        }

        public final int hashCode() {
            return Objects.hashCode(this.FlutterError, this.IsEnabledMessageCompanion);
        }

        public final String toString() {
            return MoreObjects.toStringHelper(this).add("provider", this.FlutterError).add(ConfigurationDownloader.CONFIG_CACHE_NAME, this.IsEnabledMessageCompanion).toString();
        }
    }

    static Set<Status.Code> WakelockPlusApiCompanionExternalSyntheticLambda0(Map<String, ?> map) {
        List<?> listIsEnabledMessageCompanion = JsonUtil.IsEnabledMessageCompanion(map, "nonFatalStatusCodes");
        Set<Status.Code> setIsEnabledMessageCompanion = listIsEnabledMessageCompanion == null ? null : IsEnabledMessageCompanion(listIsEnabledMessageCompanion);
        if (setIsEnabledMessageCompanion == null) {
            return Collections.unmodifiableSet(EnumSet.noneOf(Status.Code.class));
        }
        Verify.verify(!setIsEnabledMessageCompanion.contains(Status.Code.OK), "%s must not contain OK", "nonFatalStatusCodes");
        return setIsEnabledMessageCompanion;
    }

    static Set<Status.Code> _CREATION(Map<String, ?> map) {
        List<?> listIsEnabledMessageCompanion = JsonUtil.IsEnabledMessageCompanion(map, "retryableStatusCodes");
        Set<Status.Code> setIsEnabledMessageCompanion = listIsEnabledMessageCompanion == null ? null : IsEnabledMessageCompanion(listIsEnabledMessageCompanion);
        Verify.verify(setIsEnabledMessageCompanion != null, "%s is required in retry policy", "retryableStatusCodes");
        Verify.verify(true ^ setIsEnabledMessageCompanion.contains(Status.Code.OK), "%s must not contain OK", "retryableStatusCodes");
        return setIsEnabledMessageCompanion;
    }
}
