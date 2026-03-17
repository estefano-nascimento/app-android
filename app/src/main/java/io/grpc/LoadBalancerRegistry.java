package io.grpc;

import com.google.common.base.Preconditions;
import io.grpc.ServiceProviders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class LoadBalancerRegistry {
    private static LoadBalancerRegistry FlutterError;
    private final LinkedHashSet<LoadBalancerProvider> ColorUtils = new LinkedHashSet<>();
    private final LinkedHashMap<String, LoadBalancerProvider> IsEnabledMessage = new LinkedHashMap<>();
    private static final Logger ColorUtilsCompanion = Logger.getLogger(LoadBalancerRegistry.class.getName());
    private static final Iterable<Class<?>> IsEnabledMessageCompanion = FlutterError();

    public static LoadBalancerRegistry IsEnabledMessage() {
        LoadBalancerRegistry loadBalancerRegistry;
        synchronized (LoadBalancerRegistry.class) {
            if (FlutterError == null) {
                List<LoadBalancerProvider> listIsEnabledMessageCompanion = ServiceProviders.IsEnabledMessageCompanion(LoadBalancerProvider.class, IsEnabledMessageCompanion, LoadBalancerProvider.class.getClassLoader(), new LoadBalancerPriorityAccessor());
                FlutterError = new LoadBalancerRegistry();
                for (LoadBalancerProvider loadBalancerProvider : listIsEnabledMessageCompanion) {
                    Logger logger = ColorUtilsCompanion;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Service loader found ");
                    sb.append(loadBalancerProvider);
                    logger.fine(sb.toString());
                    LoadBalancerRegistry loadBalancerRegistry2 = FlutterError;
                    synchronized (loadBalancerRegistry2) {
                        Preconditions.checkArgument(loadBalancerProvider.ColorUtilsCompanion(), "isAvailable() returned false");
                        loadBalancerRegistry2.ColorUtils.add(loadBalancerProvider);
                    }
                }
                LoadBalancerRegistry loadBalancerRegistry3 = FlutterError;
                synchronized (loadBalancerRegistry3) {
                    loadBalancerRegistry3.IsEnabledMessage.clear();
                    for (LoadBalancerProvider loadBalancerProvider2 : loadBalancerRegistry3.ColorUtils) {
                        String strIsEnabledMessageCompanion = loadBalancerProvider2.IsEnabledMessageCompanion();
                        if (loadBalancerRegistry3.IsEnabledMessage.get(strIsEnabledMessageCompanion) == null) {
                            loadBalancerRegistry3.IsEnabledMessage.put(strIsEnabledMessageCompanion, loadBalancerProvider2);
                        }
                    }
                }
            }
            loadBalancerRegistry = FlutterError;
        }
        return loadBalancerRegistry;
    }

    @Nullable
    public final LoadBalancerProvider FlutterError(String str) {
        LoadBalancerProvider loadBalancerProvider;
        synchronized (this) {
            loadBalancerProvider = this.IsEnabledMessage.get(Preconditions.checkNotNull(str, "policy"));
        }
        return loadBalancerProvider;
    }

    private static List<Class<?>> FlutterError() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(Class.forName("io.grpc.internal.PickFirstLoadBalancerProvider"));
        } catch (ClassNotFoundException e) {
            ColorUtilsCompanion.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e);
        }
        try {
            arrayList.add(Class.forName("io.grpc.util.SecretRoundRobinLoadBalancerProvider$Provider"));
        } catch (ClassNotFoundException e2) {
            ColorUtilsCompanion.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e2);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static final class LoadBalancerPriorityAccessor implements ServiceProviders.PriorityAccessor<LoadBalancerProvider> {
        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final /* synthetic */ boolean ColorUtils(LoadBalancerProvider loadBalancerProvider) {
            return loadBalancerProvider.ColorUtilsCompanion();
        }

        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final /* synthetic */ int FlutterError(LoadBalancerProvider loadBalancerProvider) {
            return loadBalancerProvider.ColorUtils();
        }

        LoadBalancerPriorityAccessor() {
        }
    }
}
