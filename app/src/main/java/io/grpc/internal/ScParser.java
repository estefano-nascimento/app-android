package io.grpc.internal;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.NameResolver;
import io.grpc.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class ScParser extends NameResolver.ServiceConfigParser {
    private final boolean ColorUtils;
    private final AutoConfiguredLoadBalancerFactory FlutterError;
    private final int IsEnabledMessage;
    private final int IsEnabledMessageCompanion;

    public ScParser(boolean z, int i, int i2, AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory) {
        this.ColorUtils = z;
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = i2;
        this.FlutterError = (AutoConfiguredLoadBalancerFactory) Preconditions.checkNotNull(autoConfiguredLoadBalancerFactory, "autoLoadBalancerFactory");
    }

    @Override // io.grpc.NameResolver.ServiceConfigParser
    public final NameResolver.ConfigOrError IsEnabledMessageCompanion(Map<String, ?> map) {
        Object obj;
        try {
            NameResolver.ConfigOrError configOrErrorIsEnabledMessage = this.FlutterError.IsEnabledMessage(map);
            if (configOrErrorIsEnabledMessage == null) {
                obj = null;
            } else {
                if (configOrErrorIsEnabledMessage.ColorUtils != null) {
                    return NameResolver.ConfigOrError.IsEnabledMessageCompanion(configOrErrorIsEnabledMessage.ColorUtils);
                }
                obj = configOrErrorIsEnabledMessage.IsEnabledMessage;
            }
            return NameResolver.ConfigOrError.IsEnabledMessageCompanion(ManagedChannelServiceConfig.FlutterError(map, this.ColorUtils, this.IsEnabledMessageCompanion, this.IsEnabledMessage, obj));
        } catch (RuntimeException e) {
            Status status = Status.ICustomTabsCallbackDefault;
            if (!Objects.equal(status.ICustomTabsServiceDefault, "failed to parse service config")) {
                status = new Status(status.ICustomTabsCallbackStub, "failed to parse service config", status.ICustomTabsCallback);
            }
            if (!Objects.equal(status.ICustomTabsCallback, e)) {
                status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, e);
            }
            return NameResolver.ConfigOrError.IsEnabledMessageCompanion(status);
        }
    }
}
