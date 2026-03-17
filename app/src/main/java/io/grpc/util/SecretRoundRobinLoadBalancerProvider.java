package io.grpc.util;

import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.NameResolver;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class SecretRoundRobinLoadBalancerProvider {
    private SecretRoundRobinLoadBalancerProvider() {
    }

    public static final class Provider extends LoadBalancerProvider {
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
            return new RoundRobinLoadBalancer(helper);
        }

        @Override // io.grpc.LoadBalancerProvider
        public final NameResolver.ConfigOrError ColorUtils(Map<String, ?> map) {
            return NameResolver.ConfigOrError.IsEnabledMessageCompanion("no service config");
        }

        @Override // io.grpc.LoadBalancerProvider
        public final String IsEnabledMessageCompanion() {
            return "round_robin";
        }
    }
}
