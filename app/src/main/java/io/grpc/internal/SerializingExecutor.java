package io.grpc.internal;

import com.google.common.base.Preconditions;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class SerializingExecutor implements Executor, Runnable {
    Executor ColorUtilsCompanion;
    private static final Logger IsEnabledMessage = Logger.getLogger(SerializingExecutor.class.getName());
    private static final AtomicHelper FlutterError = FlutterError();
    private final Queue<Runnable> IsEnabledMessageCompanion = new ConcurrentLinkedQueue();
    private volatile int ColorUtils = 0;

    private static AtomicHelper FlutterError() {
        byte b = 0;
        try {
            return new FieldUpdaterAtomicHelper(AtomicIntegerFieldUpdater.newUpdater(SerializingExecutor.class, "ColorUtils"), b);
        } catch (Throwable th) {
            IsEnabledMessage.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th);
            return new SynchronizedAtomicHelper(b);
        }
    }

    public SerializingExecutor(Executor executor) {
        Preconditions.checkNotNull(executor, "'executor' must not be null.");
        this.ColorUtilsCompanion = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(runnable, "'r' must not be null."));
        ColorUtilsCompanion(runnable);
    }

    private void ColorUtilsCompanion(@Nullable Runnable runnable) {
        if (FlutterError.IsEnabledMessage(this)) {
            try {
                this.ColorUtilsCompanion.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.IsEnabledMessageCompanion.remove(runnable);
                }
                FlutterError.ColorUtilsCompanion(this);
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnablePoll;
        try {
            Executor executor = this.ColorUtilsCompanion;
            while (executor == this.ColorUtilsCompanion && (runnablePoll = this.IsEnabledMessageCompanion.poll()) != null) {
                try {
                    runnablePoll.run();
                } catch (RuntimeException e) {
                    Logger logger = IsEnabledMessage;
                    Level level = Level.SEVERE;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Exception while executing runnable ");
                    sb.append(runnablePoll);
                    logger.log(level, sb.toString(), (Throwable) e);
                }
            }
            FlutterError.ColorUtilsCompanion(this);
            if (this.IsEnabledMessageCompanion.isEmpty()) {
                return;
            }
            ColorUtilsCompanion((Runnable) null);
        } catch (Throwable th) {
            FlutterError.ColorUtilsCompanion(this);
            throw th;
        }
    }

    static abstract class AtomicHelper {
        public abstract void ColorUtilsCompanion(SerializingExecutor serializingExecutor);

        public abstract boolean IsEnabledMessage(SerializingExecutor serializingExecutor);

        private AtomicHelper() {
        }

        /* synthetic */ AtomicHelper(byte b) {
            this();
        }
    }

    static final class FieldUpdaterAtomicHelper extends AtomicHelper {
        private final AtomicIntegerFieldUpdater<SerializingExecutor> FlutterError;

        /* synthetic */ FieldUpdaterAtomicHelper(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, byte b) {
            this(atomicIntegerFieldUpdater);
        }

        private FieldUpdaterAtomicHelper(AtomicIntegerFieldUpdater<SerializingExecutor> atomicIntegerFieldUpdater) {
            super((byte) 0);
            this.FlutterError = atomicIntegerFieldUpdater;
        }

        @Override // io.grpc.internal.SerializingExecutor.AtomicHelper
        public final boolean IsEnabledMessage(SerializingExecutor serializingExecutor) {
            return this.FlutterError.compareAndSet(serializingExecutor, 0, -1);
        }

        @Override // io.grpc.internal.SerializingExecutor.AtomicHelper
        public final void ColorUtilsCompanion(SerializingExecutor serializingExecutor) {
            this.FlutterError.set(serializingExecutor, 0);
        }
    }

    static final class SynchronizedAtomicHelper extends AtomicHelper {
        private SynchronizedAtomicHelper() {
            super((byte) 0);
        }

        /* synthetic */ SynchronizedAtomicHelper(byte b) {
            this();
        }

        @Override // io.grpc.internal.SerializingExecutor.AtomicHelper
        public final boolean IsEnabledMessage(SerializingExecutor serializingExecutor) {
            synchronized (serializingExecutor) {
                if (serializingExecutor.ColorUtils != 0) {
                    return false;
                }
                serializingExecutor.ColorUtils = -1;
                return true;
            }
        }

        @Override // io.grpc.internal.SerializingExecutor.AtomicHelper
        public final void ColorUtilsCompanion(SerializingExecutor serializingExecutor) {
            synchronized (serializingExecutor) {
                serializingExecutor.ColorUtils = 0;
            }
        }
    }
}
