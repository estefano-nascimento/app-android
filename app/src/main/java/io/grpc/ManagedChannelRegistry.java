package io.grpc;

import com.google.common.base.Preconditions;
import io.grpc.ServiceProviders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagedChannelRegistry {
    private static final Logger FlutterError = Logger.getLogger(ManagedChannelRegistry.class.getName());
    private static ManagedChannelRegistry IsEnabledMessageCompanion;
    private final LinkedHashSet<ManagedChannelProvider> IsEnabledMessage = new LinkedHashSet<>();
    private List<ManagedChannelProvider> ColorUtilsCompanion = Collections.emptyList();

    /* JADX INFO: loaded from: classes10.dex */
    public static final class ProviderNotFoundException extends RuntimeException {
    }

    public static ManagedChannelRegistry IsEnabledMessage() {
        ManagedChannelRegistry managedChannelRegistry;
        synchronized (ManagedChannelRegistry.class) {
            if (IsEnabledMessageCompanion == null) {
                List<ManagedChannelProvider> listIsEnabledMessageCompanion = ServiceProviders.IsEnabledMessageCompanion(ManagedChannelProvider.class, ColorUtilsCompanion(), ManagedChannelProvider.class.getClassLoader(), new ManagedChannelPriorityAccessor((byte) 0));
                IsEnabledMessageCompanion = new ManagedChannelRegistry();
                for (ManagedChannelProvider managedChannelProvider : listIsEnabledMessageCompanion) {
                    Logger logger = FlutterError;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Service loader found ");
                    sb.append(managedChannelProvider);
                    logger.fine(sb.toString());
                    ManagedChannelRegistry managedChannelRegistry2 = IsEnabledMessageCompanion;
                    synchronized (managedChannelRegistry2) {
                        Preconditions.checkArgument(managedChannelProvider.FlutterError(), "isAvailable() returned false");
                        managedChannelRegistry2.IsEnabledMessage.add(managedChannelProvider);
                    }
                }
                ManagedChannelRegistry managedChannelRegistry3 = IsEnabledMessageCompanion;
                synchronized (managedChannelRegistry3) {
                    ArrayList arrayList = new ArrayList(managedChannelRegistry3.IsEnabledMessage);
                    Collections.sort(arrayList, Collections.reverseOrder(new Comparator<ManagedChannelProvider>() { // from class: io.grpc.ManagedChannelRegistry.1
                        @Override // java.util.Comparator
                        public /* synthetic */ int compare(ManagedChannelProvider managedChannelProvider2, ManagedChannelProvider managedChannelProvider3) {
                            return managedChannelProvider2.ColorUtilsCompanion() - managedChannelProvider3.ColorUtilsCompanion();
                        }
                    }));
                    managedChannelRegistry3.ColorUtilsCompanion = Collections.unmodifiableList(arrayList);
                }
            }
            managedChannelRegistry = IsEnabledMessageCompanion;
        }
        return managedChannelRegistry;
    }

    final List<ManagedChannelProvider> ColorUtils() {
        List<ManagedChannelProvider> list;
        synchronized (this) {
            list = this.ColorUtilsCompanion;
        }
        return list;
    }

    private static List<Class<?>> ColorUtilsCompanion() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(Class.forName("io.grpc.okhttp.OkHttpChannelProvider"));
        } catch (ClassNotFoundException e) {
            FlutterError.log(Level.FINE, "Unable to find OkHttpChannelProvider", (Throwable) e);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.NettyChannelProvider"));
        } catch (ClassNotFoundException e2) {
            FlutterError.log(Level.FINE, "Unable to find NettyChannelProvider", (Throwable) e2);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));
        } catch (ClassNotFoundException e3) {
            FlutterError.log(Level.FINE, "Unable to find UdsNettyChannelProvider", (Throwable) e3);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static final class ManagedChannelPriorityAccessor implements ServiceProviders.PriorityAccessor<ManagedChannelProvider> {
        private ManagedChannelPriorityAccessor() {
        }

        /* synthetic */ ManagedChannelPriorityAccessor(byte b) {
            this();
        }

        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final /* synthetic */ boolean ColorUtils(ManagedChannelProvider managedChannelProvider) {
            return managedChannelProvider.FlutterError();
        }

        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final /* synthetic */ int FlutterError(ManagedChannelProvider managedChannelProvider) {
            return managedChannelProvider.ColorUtilsCompanion();
        }
    }
}
