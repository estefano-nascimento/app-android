package io.grpc.internal;

import io.grpc.ManagedChannel;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
final class ManagedChannelOrphanWrapper extends ForwardingManagedChannel {
    private final ManagedChannelReference ColorUtils;
    private static final ReferenceQueue<ManagedChannelOrphanWrapper> FlutterError = new ReferenceQueue<>();
    private static final ConcurrentMap<ManagedChannelReference, ManagedChannelReference> IsEnabledMessage = new ConcurrentHashMap();
    private static final Logger ColorUtilsCompanion = Logger.getLogger(ManagedChannelOrphanWrapper.class.getName());

    ManagedChannelOrphanWrapper(ManagedChannel managedChannel) {
        this(managedChannel, FlutterError, IsEnabledMessage);
    }

    private ManagedChannelOrphanWrapper(ManagedChannel managedChannel, ReferenceQueue<ManagedChannelOrphanWrapper> referenceQueue, ConcurrentMap<ManagedChannelReference, ManagedChannelReference> concurrentMap) {
        super(managedChannel);
        this.ColorUtils = new ManagedChannelReference(this, managedChannel, referenceQueue, concurrentMap);
    }

    @Override // io.grpc.internal.ForwardingManagedChannel, io.grpc.ManagedChannel
    public final ManagedChannel IsEnabledMessageCompanion() {
        ManagedChannelReference.ColorUtilsCompanion(this.ColorUtils);
        return super.IsEnabledMessageCompanion();
    }

    @Override // io.grpc.internal.ForwardingManagedChannel, io.grpc.ManagedChannel
    public final ManagedChannel IsEnabledMessage() {
        ManagedChannelReference.ColorUtilsCompanion(this.ColorUtils);
        return super.IsEnabledMessage();
    }

    static final class ManagedChannelReference extends WeakReference<ManagedChannelOrphanWrapper> {
        private static final RuntimeException ColorUtils;
        private static final boolean IsEnabledMessageCompanion = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));
        private final ReferenceQueue<ManagedChannelOrphanWrapper> ColorUtilsCompanion;
        private final Reference<RuntimeException> FlutterError;
        private final String IsEnabledMessage;
        private final ConcurrentMap<ManagedChannelReference, ManagedChannelReference> Messages_gKt;
        private final AtomicBoolean ToggleMessageCompanion;

        static /* synthetic */ void ColorUtilsCompanion(ManagedChannelReference managedChannelReference) {
            if (managedChannelReference.ToggleMessageCompanion.getAndSet(true)) {
                return;
            }
            managedChannelReference.clear();
        }

        static {
            RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
            runtimeException.setStackTrace(new StackTraceElement[0]);
            ColorUtils = runtimeException;
        }

        ManagedChannelReference(ManagedChannelOrphanWrapper managedChannelOrphanWrapper, ManagedChannel managedChannel, ReferenceQueue<ManagedChannelOrphanWrapper> referenceQueue, ConcurrentMap<ManagedChannelReference, ManagedChannelReference> concurrentMap) {
            super(managedChannelOrphanWrapper, referenceQueue);
            this.ToggleMessageCompanion = new AtomicBoolean();
            this.FlutterError = new SoftReference(IsEnabledMessageCompanion ? new RuntimeException("ManagedChannel allocation site") : ColorUtils);
            this.IsEnabledMessage = managedChannel.toString();
            this.ColorUtilsCompanion = referenceQueue;
            this.Messages_gKt = concurrentMap;
            concurrentMap.put(this, this);
            IsEnabledMessage(referenceQueue);
        }

        private static int IsEnabledMessage(ReferenceQueue<ManagedChannelOrphanWrapper> referenceQueue) {
            int i = 0;
            while (true) {
                ManagedChannelReference managedChannelReference = (ManagedChannelReference) referenceQueue.poll();
                if (managedChannelReference == null) {
                    return i;
                }
                RuntimeException runtimeException = managedChannelReference.FlutterError.get();
                super.clear();
                managedChannelReference.Messages_gKt.remove(managedChannelReference);
                managedChannelReference.FlutterError.clear();
                if (!managedChannelReference.ToggleMessageCompanion.get()) {
                    i++;
                    Level level = Level.SEVERE;
                    if (ManagedChannelOrphanWrapper.ColorUtilsCompanion.isLoggable(level)) {
                        StringBuilder sb = new StringBuilder("*~*~*~ Previous channel {0} was not shutdown properly!!! ~*~*~*");
                        sb.append(System.getProperty("line.separator"));
                        sb.append("    Make sure to call shutdown()/shutdownNow() and wait until awaitTermination() returns true.");
                        LogRecord logRecord = new LogRecord(level, sb.toString());
                        logRecord.setLoggerName(ManagedChannelOrphanWrapper.ColorUtilsCompanion.getName());
                        logRecord.setParameters(new Object[]{managedChannelReference.IsEnabledMessage});
                        logRecord.setThrown(runtimeException);
                        ManagedChannelOrphanWrapper.ColorUtilsCompanion.log(logRecord);
                    }
                }
            }
        }

        @Override // java.lang.ref.Reference
        public final void clear() {
            super.clear();
            this.Messages_gKt.remove(this);
            this.FlutterError.clear();
            IsEnabledMessage(this.ColorUtilsCompanion);
        }
    }
}
