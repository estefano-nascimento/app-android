package io.grpc;

import io.grpc.PersistentHashArrayMappedTrie;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class Context {
    final int ColorUtils;
    final CancellableContext ColorUtilsCompanion;
    public final PersistentHashArrayMappedTrie.Node<Key<?>, Object> IsEnabledMessage;
    static final Logger IsEnabledMessageCompanion = Logger.getLogger(Context.class.getName());
    public static final Context FlutterError = new Context();

    /* JADX INFO: loaded from: classes2.dex */
    @interface CanIgnoreReturnValue {
    }

    public interface CancellationListener {
        void ColorUtils(Context context);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @interface CheckReturnValue {
    }

    /* synthetic */ Context(Context context, PersistentHashArrayMappedTrie.Node node, byte b) {
        this(context, node);
    }

    static final class LazyStorage {
        static final Storage IsEnabledMessage;

        private LazyStorage() {
        }

        static {
            AtomicReference atomicReference = new AtomicReference();
            IsEnabledMessage = FlutterError(atomicReference);
            Throwable th = (Throwable) atomicReference.get();
            if (th != null) {
                Context.IsEnabledMessageCompanion.log(Level.FINE, "Storage override doesn't exist. Using default", th);
            }
        }

        private static Storage FlutterError(AtomicReference<? super ClassNotFoundException> atomicReference) {
            try {
                return (Storage) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(Storage.class).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException e) {
                atomicReference.set(e);
                return new ThreadLocalContextStorage();
            } catch (Exception e2) {
                throw new RuntimeException("Storage override failed to initialize", e2);
            }
        }
    }

    public static <T> Key<T> IsEnabledMessageCompanion(String str) {
        return new Key<>(str);
    }

    public Context(Context context, PersistentHashArrayMappedTrie.Node<Key<?>, Object> node) {
        CancellableContext cancellableContext;
        if (context instanceof CancellableContext) {
            cancellableContext = (CancellableContext) context;
        } else {
            cancellableContext = context.ColorUtilsCompanion;
        }
        this.ColorUtilsCompanion = cancellableContext;
        this.IsEnabledMessage = node;
        int i = context.ColorUtils + 1;
        this.ColorUtils = i;
        if (i == 1000) {
            IsEnabledMessageCompanion.log(Level.SEVERE, "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", (Throwable) new Exception());
        }
    }

    private Context() {
        this.ColorUtilsCompanion = null;
        this.IsEnabledMessage = null;
        this.ColorUtils = 0;
    }

    public boolean IsEnabledMessageCompanion() {
        CancellableContext cancellableContext = this.ColorUtilsCompanion;
        if (cancellableContext == null) {
            return false;
        }
        return cancellableContext.IsEnabledMessageCompanion();
    }

    public void ColorUtilsCompanion(CancellationListener cancellationListener, Executor executor) {
        if (cancellationListener == null) {
            throw new NullPointerException("cancellationListener");
        }
        if (executor != null) {
            CancellableContext cancellableContext = this.ColorUtilsCompanion;
            if (cancellableContext == null) {
                return;
            }
            cancellableContext.IsEnabledMessage(new ExecutableListener(executor, cancellationListener, this));
            return;
        }
        throw new NullPointerException("executor");
    }

    public void IsEnabledMessage(CancellationListener cancellationListener) {
        CancellableContext cancellableContext = this.ColorUtilsCompanion;
        if (cancellableContext == null) {
            return;
        }
        cancellableContext.IsEnabledMessageCompanion(cancellationListener, this);
    }

    /* JADX INFO: renamed from: io.grpc.Context$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ Runnable IsEnabledMessage;

        AnonymousClass1(Runnable runnable) {
            this.IsEnabledMessage = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context contextFlutterError = Context.this.FlutterError();
            try {
                this.IsEnabledMessage.run();
            } finally {
                Context.this.IsEnabledMessageCompanion(contextFlutterError);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [C] */
    /* JADX INFO: renamed from: io.grpc.Context$2, reason: invalid class name */
    class AnonymousClass2<C> implements Callable<C> {
        final /* synthetic */ Context ColorUtils;
        final /* synthetic */ Callable IsEnabledMessage;

        @Override // java.util.concurrent.Callable
        public C call() throws Exception {
            Context contextFlutterError = this.ColorUtils.FlutterError();
            try {
                return (C) this.IsEnabledMessage.call();
            } finally {
                this.ColorUtils.IsEnabledMessageCompanion(contextFlutterError);
            }
        }
    }

    /* JADX INFO: renamed from: io.grpc.Context$1CurrentContextExecutor, reason: invalid class name */
    final class C1CurrentContextExecutor implements Executor {
        final /* synthetic */ Executor IsEnabledMessage;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.IsEnabledMessage.execute(Context.IsEnabledMessage().new AnonymousClass1(runnable));
        }
    }

    public static final class CancellableContext extends Context implements Closeable {
        final Deadline Messages_gKt;
        Throwable ToggleMessage;
        private boolean ToggleMessageCompanion;
        private CancellationListener WakelockPlusApi;
        private ScheduledFuture<?> WakelockPlusApiCodec;
        private ArrayList<ExecutableListener> WakelockPlusApiCompanion;
        private final Context WakelockPlusApiCompanioncodec2;

        public /* synthetic */ CancellableContext(Context context, byte b) {
            this(context);
        }

        public /* synthetic */ CancellableContext(Context context, Deadline deadline, byte b) {
            this(context, deadline);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private CancellableContext(Context context) {
            byte b = 0;
            super(context, context.IsEnabledMessage, b);
            this.Messages_gKt = context.ColorUtilsCompanion();
            this.WakelockPlusApiCompanioncodec2 = new Context(this, this.IsEnabledMessage, b);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private CancellableContext(Context context, Deadline deadline) {
            byte b = 0;
            super(context, context.IsEnabledMessage, b);
            this.Messages_gKt = deadline;
            this.WakelockPlusApiCompanioncodec2 = new Context(this, this.IsEnabledMessage, b);
        }

        @Override // io.grpc.Context
        public final Context FlutterError() {
            return this.WakelockPlusApiCompanioncodec2.FlutterError();
        }

        @Override // io.grpc.Context
        public final void IsEnabledMessageCompanion(Context context) {
            this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(context);
        }

        @Override // io.grpc.Context
        public final void ColorUtilsCompanion(CancellationListener cancellationListener, Executor executor) {
            if (cancellationListener == null) {
                throw new NullPointerException("cancellationListener");
            }
            if (executor != null) {
                IsEnabledMessage(new ExecutableListener(executor, cancellationListener, this));
                return;
            }
            throw new NullPointerException("executor");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void IsEnabledMessage(ExecutableListener executableListener) {
            synchronized (this) {
                if (!IsEnabledMessageCompanion()) {
                    ArrayList<ExecutableListener> arrayList = this.WakelockPlusApiCompanion;
                    if (arrayList == null) {
                        ArrayList<ExecutableListener> arrayList2 = new ArrayList<>();
                        this.WakelockPlusApiCompanion = arrayList2;
                        arrayList2.add(executableListener);
                        if (this.ColorUtilsCompanion != null) {
                            this.WakelockPlusApi = new CancellationListener() { // from class: io.grpc.Context.CancellableContext.1
                                @Override // io.grpc.Context.CancellationListener
                                public final void ColorUtils(Context context) {
                                    CancellableContext.this.ColorUtilsCompanion(context.ColorUtils());
                                }
                            };
                            this.ColorUtilsCompanion.IsEnabledMessage(new ExecutableListener(DirectExecutor.INSTANCE, this.WakelockPlusApi, this));
                        }
                    } else {
                        arrayList.add(executableListener);
                    }
                } else {
                    try {
                        executableListener.IsEnabledMessageCompanion.execute(executableListener);
                    } catch (Throwable th) {
                        Context.IsEnabledMessageCompanion.log(Level.INFO, "Exception notifying context listener", th);
                    }
                }
            }
        }

        @Override // io.grpc.Context
        public final void IsEnabledMessage(CancellationListener cancellationListener) {
            IsEnabledMessageCompanion(cancellationListener, this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void IsEnabledMessageCompanion(CancellationListener cancellationListener, Context context) {
            synchronized (this) {
                ArrayList<ExecutableListener> arrayList = this.WakelockPlusApiCompanion;
                if (arrayList != null) {
                    int size = arrayList.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        ExecutableListener executableListener = this.WakelockPlusApiCompanion.get(size);
                        if (executableListener.FlutterError == cancellationListener && executableListener.ColorUtils == context) {
                            this.WakelockPlusApiCompanion.remove(size);
                            break;
                        }
                        size--;
                    }
                    if (this.WakelockPlusApiCompanion.isEmpty()) {
                        if (this.ColorUtilsCompanion != null) {
                            CancellableContext cancellableContext = this.ColorUtilsCompanion;
                            cancellableContext.IsEnabledMessageCompanion(this.WakelockPlusApi, cancellableContext);
                        }
                        this.WakelockPlusApi = null;
                        this.WakelockPlusApiCompanion = null;
                    }
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final boolean ColorUtilsCompanion(Throwable th) {
            boolean z;
            ScheduledFuture<?> scheduledFuture;
            synchronized (this) {
                if (this.ToggleMessageCompanion) {
                    z = false;
                    scheduledFuture = null;
                } else {
                    z = true;
                    this.ToggleMessageCompanion = true;
                    scheduledFuture = this.WakelockPlusApiCodec;
                    if (scheduledFuture != null) {
                        this.WakelockPlusApiCodec = null;
                    } else {
                        scheduledFuture = null;
                    }
                    this.ToggleMessage = th;
                }
            }
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            if (z) {
                synchronized (this) {
                    ArrayList<ExecutableListener> arrayList = this.WakelockPlusApiCompanion;
                    if (arrayList != null) {
                        CancellationListener cancellationListener = this.WakelockPlusApi;
                        this.WakelockPlusApi = null;
                        this.WakelockPlusApiCompanion = null;
                        for (ExecutableListener executableListener : arrayList) {
                            if (executableListener.ColorUtils == this) {
                                try {
                                    executableListener.IsEnabledMessageCompanion.execute(executableListener);
                                } catch (Throwable th2) {
                                    Context.IsEnabledMessageCompanion.log(Level.INFO, "Exception notifying context listener", th2);
                                }
                            }
                        }
                        for (ExecutableListener executableListener2 : arrayList) {
                            if (executableListener2.ColorUtils != this) {
                                try {
                                    executableListener2.IsEnabledMessageCompanion.execute(executableListener2);
                                } catch (Throwable th3) {
                                    Context.IsEnabledMessageCompanion.log(Level.INFO, "Exception notifying context listener", th3);
                                }
                            }
                        }
                        if (this.ColorUtilsCompanion != null) {
                            CancellableContext cancellableContext = this.ColorUtilsCompanion;
                            cancellableContext.IsEnabledMessageCompanion(cancellationListener, cancellableContext);
                        }
                    }
                }
            }
            return z;
        }

        @Override // io.grpc.Context
        public final boolean IsEnabledMessageCompanion() {
            synchronized (this) {
                if (this.ToggleMessageCompanion) {
                    return true;
                }
                if (!super.IsEnabledMessageCompanion()) {
                    return false;
                }
                ColorUtilsCompanion(super.ColorUtils());
                return true;
            }
        }

        @Override // io.grpc.Context
        public final Throwable ColorUtils() {
            if (IsEnabledMessageCompanion()) {
                return this.ToggleMessage;
            }
            return null;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            ColorUtilsCompanion(null);
        }

        public static /* synthetic */ void IsEnabledMessage(CancellableContext cancellableContext, Deadline deadline, ScheduledExecutorService scheduledExecutorService) {
            if (!deadline.ColorUtilsCompanion()) {
                synchronized (cancellableContext) {
                    Runnable runnable = new Runnable() { // from class: io.grpc.Context.CancellableContext.1CancelOnExpiration
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                CancellableContext.this.ColorUtilsCompanion(new TimeoutException("context timed out"));
                            } catch (Throwable th) {
                                Context.IsEnabledMessageCompanion.log(Level.SEVERE, "Cancel threw an exception, which should not happen", th);
                            }
                        }
                    };
                    Deadline.ColorUtils(runnable, "task");
                    Deadline.ColorUtils(scheduledExecutorService, "scheduler");
                    cancellableContext.WakelockPlusApiCodec = scheduledExecutorService.schedule(runnable, deadline.FlutterError - deadline.ColorUtilsCompanion.IsEnabledMessage(), TimeUnit.NANOSECONDS);
                }
                return;
            }
            cancellableContext.ColorUtilsCompanion(new TimeoutException("context timed out"));
        }

        @Override // io.grpc.Context
        public final Deadline ColorUtilsCompanion() {
            return this.Messages_gKt;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Key<T> {
        private final T ColorUtils;
        private final String IsEnabledMessageCompanion;

        Key(String str) {
            this(str, (byte) 0);
        }

        private Key(String str, byte b) {
            this.IsEnabledMessageCompanion = (String) Context.IsEnabledMessage(str, "name");
            this.ColorUtils = null;
        }

        public final String toString() {
            return this.IsEnabledMessageCompanion;
        }
    }

    public static abstract class Storage {
        public abstract void FlutterError(Context context, Context context2);

        public abstract Context IsEnabledMessageCompanion();

        public Context FlutterError(Context context) {
            IsEnabledMessageCompanion();
            throw new UnsupportedOperationException("Deprecated. Do not call.");
        }
    }

    static final class ExecutableListener implements Runnable {
        private final Context ColorUtils;
        final CancellationListener FlutterError;
        final Executor IsEnabledMessageCompanion;

        ExecutableListener(Executor executor, CancellationListener cancellationListener, Context context) {
            this.IsEnabledMessageCompanion = executor;
            this.FlutterError = cancellationListener;
            this.ColorUtils = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.FlutterError.ColorUtils(this.ColorUtils);
        }
    }

    public static <T> T IsEnabledMessage(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    enum DirectExecutor implements Executor {
        INSTANCE;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "Context.DirectExecutor";
        }
    }

    /* JADX INFO: renamed from: io.grpc.Context$1FixedContextExecutor, reason: invalid class name */
    final class C1FixedContextExecutor implements Executor {
        final /* synthetic */ Executor ColorUtilsCompanion;
        final /* synthetic */ Context IsEnabledMessageCompanion;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.ColorUtilsCompanion.execute(this.IsEnabledMessageCompanion.new AnonymousClass1(runnable));
        }
    }

    public static Context IsEnabledMessage() {
        Context contextIsEnabledMessageCompanion = LazyStorage.IsEnabledMessage.IsEnabledMessageCompanion();
        return contextIsEnabledMessageCompanion == null ? FlutterError : contextIsEnabledMessageCompanion;
    }

    public Context FlutterError() {
        Context contextFlutterError = LazyStorage.IsEnabledMessage.FlutterError(this);
        return contextFlutterError == null ? FlutterError : contextFlutterError;
    }

    public Throwable ColorUtils() {
        CancellableContext cancellableContext = this.ColorUtilsCompanion;
        if (cancellableContext != null && cancellableContext.IsEnabledMessageCompanion()) {
            return cancellableContext.ToggleMessage;
        }
        return null;
    }

    public void IsEnabledMessageCompanion(Context context) {
        if (context != null) {
            LazyStorage.IsEnabledMessage.FlutterError(this, context);
            return;
        }
        throw new NullPointerException("toAttach");
    }

    public Deadline ColorUtilsCompanion() {
        CancellableContext cancellableContext = this.ColorUtilsCompanion;
        if (cancellableContext == null) {
            return null;
        }
        return cancellableContext.Messages_gKt;
    }
}
