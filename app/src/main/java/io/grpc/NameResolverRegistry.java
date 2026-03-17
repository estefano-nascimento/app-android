package io.grpc;

import com.dynatrace.android.agent.Global;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import io.grpc.NameResolver;
import io.grpc.ServiceProviders;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class NameResolverRegistry {
    private static final Logger ColorUtils = Logger.getLogger(NameResolverRegistry.class.getName());
    private static NameResolverRegistry ColorUtilsCompanion;
    public final NameResolver.Factory IsEnabledMessageCompanion = new NameResolverFactory(this, 0);
    private String IsEnabledMessage = Global.UNKNOWN;
    private final LinkedHashSet<NameResolverProvider> FlutterError = new LinkedHashSet<>();
    private ImmutableMap<String, NameResolverProvider> ToggleMessage = ImmutableMap.of();

    public static NameResolverRegistry ColorUtilsCompanion() {
        NameResolverRegistry nameResolverRegistry;
        synchronized (NameResolverRegistry.class) {
            if (ColorUtilsCompanion == null) {
                List<NameResolverProvider> listIsEnabledMessageCompanion = ServiceProviders.IsEnabledMessageCompanion(NameResolverProvider.class, IsEnabledMessageCompanion(), NameResolverProvider.class.getClassLoader(), new NameResolverPriorityAccessor((byte) 0));
                if (listIsEnabledMessageCompanion.isEmpty()) {
                    ColorUtils.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                }
                ColorUtilsCompanion = new NameResolverRegistry();
                for (NameResolverProvider nameResolverProvider : listIsEnabledMessageCompanion) {
                    Logger logger = ColorUtils;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Service loader found ");
                    sb.append(nameResolverProvider);
                    logger.fine(sb.toString());
                    NameResolverRegistry nameResolverRegistry2 = ColorUtilsCompanion;
                    synchronized (nameResolverRegistry2) {
                        Preconditions.checkArgument(nameResolverProvider.FlutterError(), "isAvailable() returned false");
                        nameResolverRegistry2.FlutterError.add(nameResolverProvider);
                    }
                }
                NameResolverRegistry nameResolverRegistry3 = ColorUtilsCompanion;
                synchronized (nameResolverRegistry3) {
                    HashMap map = new HashMap();
                    String strColorUtils = Global.UNKNOWN;
                    int iIsEnabledMessageCompanion = Integer.MIN_VALUE;
                    for (NameResolverProvider nameResolverProvider2 : nameResolverRegistry3.FlutterError) {
                        String strColorUtils2 = nameResolverProvider2.ColorUtils();
                        if (((NameResolverProvider) map.get(strColorUtils2)) == null) {
                            map.put(strColorUtils2, nameResolverProvider2);
                        }
                        if (iIsEnabledMessageCompanion < nameResolverProvider2.IsEnabledMessageCompanion()) {
                            iIsEnabledMessageCompanion = nameResolverProvider2.IsEnabledMessageCompanion();
                            strColorUtils = nameResolverProvider2.ColorUtils();
                        }
                    }
                    nameResolverRegistry3.ToggleMessage = ImmutableMap.copyOf((Map) map);
                    nameResolverRegistry3.IsEnabledMessage = strColorUtils;
                }
            }
            nameResolverRegistry = ColorUtilsCompanion;
        }
        return nameResolverRegistry;
    }

    final Map<String, NameResolverProvider> FlutterError() {
        ImmutableMap<String, NameResolverProvider> immutableMap;
        synchronized (this) {
            immutableMap = this.ToggleMessage;
        }
        return immutableMap;
    }

    private static List<Class<?>> IsEnabledMessageCompanion() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(Class.forName("io.grpc.internal.DnsNameResolverProvider"));
        } catch (ClassNotFoundException e) {
            ColorUtils.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e);
        }
        return Collections.unmodifiableList(arrayList);
    }

    final class NameResolverFactory extends NameResolver.Factory {
        private NameResolverFactory() {
        }

        /* synthetic */ NameResolverFactory(NameResolverRegistry nameResolverRegistry, byte b) {
            this();
        }

        @Override // io.grpc.NameResolver.Factory
        @Nullable
        public final NameResolver ColorUtilsCompanion(URI uri, NameResolver.Args args) {
            NameResolverProvider nameResolverProvider = NameResolverRegistry.this.FlutterError().get(uri.getScheme());
            if (nameResolverProvider == null) {
                return null;
            }
            return nameResolverProvider.ColorUtilsCompanion(uri, args);
        }

        @Override // io.grpc.NameResolver.Factory
        public final String ColorUtils() {
            String str;
            synchronized (NameResolverRegistry.this) {
                str = NameResolverRegistry.this.IsEnabledMessage;
            }
            return str;
        }
    }

    static final class NameResolverPriorityAccessor implements ServiceProviders.PriorityAccessor<NameResolverProvider> {
        private NameResolverPriorityAccessor() {
        }

        /* synthetic */ NameResolverPriorityAccessor(byte b) {
            this();
        }

        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final /* synthetic */ boolean ColorUtils(NameResolverProvider nameResolverProvider) {
            return nameResolverProvider.FlutterError();
        }

        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final /* synthetic */ int FlutterError(NameResolverProvider nameResolverProvider) {
            return nameResolverProvider.IsEnabledMessageCompanion();
        }
    }
}
