package io.grpc.internal;

import com.google.common.base.Preconditions;
import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class SharedResourceHolder {
    private static final SharedResourceHolder ColorUtils = new SharedResourceHolder(new ScheduledExecutorFactory() { // from class: io.grpc.internal.SharedResourceHolder.1
        @Override // io.grpc.internal.SharedResourceHolder.ScheduledExecutorFactory
        public final ScheduledExecutorService ColorUtils() {
            return Executors.newSingleThreadScheduledExecutor(GrpcUtil.FlutterError("grpc-shared-destroyer-%d"));
        }
    });
    private final ScheduledExecutorFactory ColorUtilsCompanion;
    private ScheduledExecutorService FlutterError;
    private final IdentityHashMap<Resource<?>, Instance> IsEnabledMessage = new IdentityHashMap<>();

    public interface Resource<T> {
        T ColorUtils();

        void FlutterError(T t);
    }

    interface ScheduledExecutorFactory {
        ScheduledExecutorService ColorUtils();
    }

    static /* synthetic */ ScheduledExecutorService ColorUtils(SharedResourceHolder sharedResourceHolder) {
        sharedResourceHolder.FlutterError = null;
        return null;
    }

    private SharedResourceHolder(ScheduledExecutorFactory scheduledExecutorFactory) {
        this.ColorUtilsCompanion = scheduledExecutorFactory;
    }

    public static <T> T IsEnabledMessageCompanion(Resource<T> resource) {
        return (T) ColorUtils.FlutterError(resource);
    }

    public static <T> T ColorUtils(Resource<T> resource, T t) {
        return (T) ColorUtils.IsEnabledMessage(resource, t);
    }

    private <T> T FlutterError(Resource<T> resource) {
        T t;
        synchronized (this) {
            Instance instance = this.IsEnabledMessage.get(resource);
            if (instance == null) {
                instance = new Instance(resource.ColorUtils());
                this.IsEnabledMessage.put(resource, instance);
            }
            if (instance.FlutterError != null) {
                instance.FlutterError.cancel(false);
                instance.FlutterError = null;
            }
            instance.IsEnabledMessage++;
            t = (T) instance.ColorUtilsCompanion;
        }
        return t;
    }

    private <T> T IsEnabledMessage(final Resource<T> resource, final T t) {
        synchronized (this) {
            final Instance instance = this.IsEnabledMessage.get(resource);
            if (instance == null) {
                StringBuilder sb = new StringBuilder("No cached instance found for ");
                sb.append(resource);
                throw new IllegalArgumentException(sb.toString());
            }
            Preconditions.checkArgument(t == instance.ColorUtilsCompanion, "Releasing the wrong instance");
            Preconditions.checkState(instance.IsEnabledMessage > 0, "Refcount has already reached zero");
            instance.IsEnabledMessage--;
            if (instance.IsEnabledMessage == 0) {
                Preconditions.checkState(instance.FlutterError == null, "Destroy task already scheduled");
                if (this.FlutterError == null) {
                    this.FlutterError = this.ColorUtilsCompanion.ColorUtils();
                }
                instance.FlutterError = this.FlutterError.schedule(new LogExceptionRunnable(new Runnable() { // from class: io.grpc.internal.SharedResourceHolder.2
                    /* JADX WARN: Finally extract failed */
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (SharedResourceHolder.this) {
                            if (instance.IsEnabledMessage == 0) {
                                try {
                                    resource.FlutterError(t);
                                    SharedResourceHolder.this.IsEnabledMessage.remove(resource);
                                    if (SharedResourceHolder.this.IsEnabledMessage.isEmpty()) {
                                        SharedResourceHolder.this.FlutterError.shutdown();
                                        SharedResourceHolder.ColorUtils(SharedResourceHolder.this);
                                    }
                                } catch (Throwable th) {
                                    SharedResourceHolder.this.IsEnabledMessage.remove(resource);
                                    if (SharedResourceHolder.this.IsEnabledMessage.isEmpty()) {
                                        SharedResourceHolder.this.FlutterError.shutdown();
                                        SharedResourceHolder.ColorUtils(SharedResourceHolder.this);
                                    }
                                    throw th;
                                }
                            }
                        }
                    }
                }), 1L, TimeUnit.SECONDS);
            }
        }
        return null;
    }

    static class Instance {
        final Object ColorUtilsCompanion;
        ScheduledFuture<?> FlutterError;
        int IsEnabledMessage;

        Instance(Object obj) {
            this.ColorUtilsCompanion = obj;
        }
    }
}
