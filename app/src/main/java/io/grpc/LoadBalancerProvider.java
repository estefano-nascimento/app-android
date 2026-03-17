package io.grpc;

import com.google.common.base.MoreObjects;
import io.grpc.LoadBalancer;
import io.grpc.NameResolver;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LoadBalancerProvider extends LoadBalancer.Factory {
    private static final NameResolver.ConfigOrError IsEnabledMessageCompanion = NameResolver.ConfigOrError.IsEnabledMessageCompanion(new UnknownConfig());

    public abstract int ColorUtils();

    public abstract boolean ColorUtilsCompanion();

    public abstract String IsEnabledMessageCompanion();

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("policy", IsEnabledMessageCompanion()).add("priority", ColorUtils()).add("available", ColorUtilsCompanion()).toString();
    }

    public final int hashCode() {
        return super.hashCode();
    }

    static final class UnknownConfig {
        UnknownConfig() {
        }

        public final String toString() {
            return "service config is unused";
        }
    }

    public NameResolver.ConfigOrError ColorUtils(Map<String, ?> map) {
        return IsEnabledMessageCompanion;
    }
}
