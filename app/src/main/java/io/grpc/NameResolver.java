package io.grpc;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.firebase.messaging.Constants;
import io.grpc.Status;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NameResolver {

    public static abstract class Factory {
        public abstract String ColorUtils();

        public abstract NameResolver ColorUtilsCompanion(URI uri, Args args);
    }

    public interface Listener {
        void ColorUtils(List<EquivalentAddressGroup> list, Attributes attributes);

        void IsEnabledMessage(Status status);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ResolutionResultAttr {
    }

    public static abstract class ServiceConfigParser {
        public abstract ConfigOrError IsEnabledMessageCompanion(Map<String, ?> map);
    }

    public abstract String ColorUtilsCompanion();

    public void FlutterError() {
    }

    public abstract void IsEnabledMessage();

    public void IsEnabledMessage(final Listener listener) {
        if (listener instanceof Listener2) {
            IsEnabledMessageCompanion((Listener2) listener);
        } else {
            IsEnabledMessageCompanion(new Listener2() { // from class: io.grpc.NameResolver.1
                @Override // io.grpc.NameResolver.Listener2, io.grpc.NameResolver.Listener
                public final void IsEnabledMessage(Status status) {
                    listener.IsEnabledMessage(status);
                }

                @Override // io.grpc.NameResolver.Listener2
                public final void FlutterError(ResolutionResult resolutionResult) {
                    listener.ColorUtils(resolutionResult.ColorUtils, resolutionResult.IsEnabledMessageCompanion);
                }
            });
        }
    }

    public void IsEnabledMessageCompanion(Listener2 listener2) {
        IsEnabledMessage(listener2);
    }

    public static abstract class Listener2 implements Listener {
        public abstract void FlutterError(ResolutionResult resolutionResult);

        @Override // io.grpc.NameResolver.Listener
        public abstract void IsEnabledMessage(Status status);

        @Override // io.grpc.NameResolver.Listener
        @Deprecated
        public final void ColorUtils(List<EquivalentAddressGroup> list, Attributes attributes) {
            ResolutionResult.Builder builderIsEnabledMessageCompanion = ResolutionResult.IsEnabledMessageCompanion();
            builderIsEnabledMessageCompanion.ColorUtilsCompanion = list;
            builderIsEnabledMessageCompanion.IsEnabledMessage = attributes;
            FlutterError(new ResolutionResult(builderIsEnabledMessageCompanion.ColorUtilsCompanion, builderIsEnabledMessageCompanion.IsEnabledMessage, builderIsEnabledMessageCompanion.IsEnabledMessageCompanion));
        }
    }

    public static final class Args {

        @Nullable
        public final Executor ColorUtils;
        public final ProxyDetector ColorUtilsCompanion;
        public final int FlutterError;
        public final SynchronizationContext IsEnabledMessage;
        public final ServiceConfigParser IsEnabledMessageCompanion;

        @Nullable
        private final ChannelLogger Messages_gKt;

        @Nullable
        private final String ToggleMessage;

        @Nullable
        private final ScheduledExecutorService WakelockPlusApi;

        public /* synthetic */ Args(Integer num, ProxyDetector proxyDetector, SynchronizationContext synchronizationContext, ServiceConfigParser serviceConfigParser, ScheduledExecutorService scheduledExecutorService, ChannelLogger channelLogger, Executor executor, String str, byte b) {
            this(num, proxyDetector, synchronizationContext, serviceConfigParser, scheduledExecutorService, channelLogger, executor, str);
        }

        private Args(Integer num, ProxyDetector proxyDetector, SynchronizationContext synchronizationContext, ServiceConfigParser serviceConfigParser, @Nullable ScheduledExecutorService scheduledExecutorService, @Nullable ChannelLogger channelLogger, @Nullable Executor executor, @Nullable String str) {
            this.FlutterError = ((Integer) Preconditions.checkNotNull(num, "defaultPort not set")).intValue();
            this.ColorUtilsCompanion = (ProxyDetector) Preconditions.checkNotNull(proxyDetector, "proxyDetector not set");
            this.IsEnabledMessage = (SynchronizationContext) Preconditions.checkNotNull(synchronizationContext, "syncContext not set");
            this.IsEnabledMessageCompanion = (ServiceConfigParser) Preconditions.checkNotNull(serviceConfigParser, "serviceConfigParser not set");
            this.WakelockPlusApi = scheduledExecutorService;
            this.Messages_gKt = channelLogger;
            this.ColorUtils = executor;
            this.ToggleMessage = str;
        }

        public final String toString() {
            return MoreObjects.toStringHelper(this).add("defaultPort", this.FlutterError).add("proxyDetector", this.ColorUtilsCompanion).add("syncContext", this.IsEnabledMessage).add("serviceConfigParser", this.IsEnabledMessageCompanion).add("scheduledExecutorService", this.WakelockPlusApi).add("channelLogger", this.Messages_gKt).add("executor", this.ColorUtils).add("overrideAuthority", this.ToggleMessage).toString();
        }

        public static Builder IsEnabledMessageCompanion() {
            return new Builder();
        }

        public static final class Builder {
            public ChannelLogger ColorUtils;
            public Executor ColorUtilsCompanion;
            public ProxyDetector FlutterError;
            public Integer IsEnabledMessage;
            public String IsEnabledMessageCompanion;
            public SynchronizationContext Messages_gKt;
            public ServiceConfigParser WakelockPlusApi;
            public ScheduledExecutorService WakelockPlusApiCompanion;

            Builder() {
            }
        }
    }

    public static final class ResolutionResult {
        public final List<EquivalentAddressGroup> ColorUtils;

        @Nullable
        public final ConfigOrError ColorUtilsCompanion;
        public final Attributes IsEnabledMessageCompanion;

        public ResolutionResult(List<EquivalentAddressGroup> list, Attributes attributes, ConfigOrError configOrError) {
            this.ColorUtils = Collections.unmodifiableList(new ArrayList(list));
            this.IsEnabledMessageCompanion = (Attributes) Preconditions.checkNotNull(attributes, "attributes");
            this.ColorUtilsCompanion = configOrError;
        }

        public static Builder IsEnabledMessageCompanion() {
            return new Builder();
        }

        public final String toString() {
            return MoreObjects.toStringHelper(this).add("addresses", this.ColorUtils).add("attributes", this.IsEnabledMessageCompanion).add("serviceConfig", this.ColorUtilsCompanion).toString();
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof ResolutionResult)) {
                return false;
            }
            ResolutionResult resolutionResult = (ResolutionResult) obj;
            return Objects.equal(this.ColorUtils, resolutionResult.ColorUtils) && Objects.equal(this.IsEnabledMessageCompanion, resolutionResult.IsEnabledMessageCompanion) && Objects.equal(this.ColorUtilsCompanion, resolutionResult.ColorUtilsCompanion);
        }

        public final int hashCode() {
            return Objects.hashCode(this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        }

        public static final class Builder {
            public List<EquivalentAddressGroup> ColorUtilsCompanion = Collections.emptyList();
            public Attributes IsEnabledMessage = Attributes.FlutterError;

            @Nullable
            public ConfigOrError IsEnabledMessageCompanion;

            Builder() {
            }
        }
    }

    public static final class ConfigOrError {
        public final Status ColorUtils;
        public final Object IsEnabledMessage;

        public static ConfigOrError IsEnabledMessageCompanion(Object obj) {
            return new ConfigOrError(obj);
        }

        public static ConfigOrError IsEnabledMessageCompanion(Status status) {
            return new ConfigOrError(status);
        }

        private ConfigOrError(Object obj) {
            this.IsEnabledMessage = Preconditions.checkNotNull(obj, ConfigurationDownloader.CONFIG_CACHE_NAME);
            this.ColorUtils = null;
        }

        private ConfigOrError(Status status) {
            this.IsEnabledMessage = null;
            this.ColorUtils = (Status) Preconditions.checkNotNull(status, "status");
            Preconditions.checkArgument(!(Status.Code.OK == status.ICustomTabsCallbackStub), "cannot use OK status: %s", status);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ConfigOrError configOrError = (ConfigOrError) obj;
            return Objects.equal(this.ColorUtils, configOrError.ColorUtils) && Objects.equal(this.IsEnabledMessage, configOrError.IsEnabledMessage);
        }

        public final int hashCode() {
            return Objects.hashCode(this.ColorUtils, this.IsEnabledMessage);
        }

        public final String toString() {
            if (this.IsEnabledMessage != null) {
                return MoreObjects.toStringHelper(this).add(ConfigurationDownloader.CONFIG_CACHE_NAME, this.IsEnabledMessage).toString();
            }
            return MoreObjects.toStringHelper(this).add(Constants.IPC_BUNDLE_KEY_SEND_ERROR, this.ColorUtils).toString();
        }
    }
}
