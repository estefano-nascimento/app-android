package androidx.work.impl.utils.futures;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractFuture<V> implements ListenableFuture<V> {
    static final AtomicHelper IsEnabledMessage;
    private static final Object Messages_gKt;
    volatile Listener ColorUtils;
    volatile Waiter ColorUtilsCompanion;
    volatile Object IsEnabledMessageCompanion;
    static final boolean FlutterError = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    private static final Logger ToggleMessageCompanion = Logger.getLogger(AbstractFuture.class.getName());

    static <T> T IsEnabledMessage(T t) {
        return t;
    }

    static {
        AtomicHelper synchronizedHelper;
        try {
            synchronizedHelper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Thread.class, "ColorUtils"), AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Waiter.class, "FlutterError"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Waiter.class, "ColorUtilsCompanion"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Listener.class, "ColorUtils"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "IsEnabledMessageCompanion"));
            th = null;
        } catch (Throwable th) {
            th = th;
            synchronizedHelper = new SynchronizedHelper();
        }
        IsEnabledMessage = synchronizedHelper;
        if (th != null) {
            ToggleMessageCompanion.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        Messages_gKt = new Object();
    }

    static final class Waiter {
        static final Waiter IsEnabledMessage = new Waiter((byte) 0);
        volatile Thread ColorUtils;
        volatile Waiter FlutterError;

        private Waiter(byte b) {
        }

        Waiter() {
            AbstractFuture.IsEnabledMessage.ColorUtils(this, Thread.currentThread());
        }
    }

    private void IsEnabledMessage(Waiter waiter) {
        waiter.ColorUtils = null;
        while (true) {
            Waiter waiter2 = this.ColorUtilsCompanion;
            if (waiter2 == Waiter.IsEnabledMessage) {
                return;
            }
            Waiter waiter3 = null;
            while (waiter2 != null) {
                Waiter waiter4 = waiter2.FlutterError;
                if (waiter2.ColorUtils != null) {
                    waiter3 = waiter2;
                } else if (waiter3 != null) {
                    waiter3.FlutterError = waiter4;
                    if (waiter3.ColorUtils == null) {
                        break;
                    }
                } else if (IsEnabledMessage.IsEnabledMessageCompanion(this, waiter2, waiter4)) {
                }
                waiter2 = waiter4;
            }
            return;
        }
    }

    static final class Listener {
        static final Listener ColorUtilsCompanion = new Listener(null, null);
        final Runnable ColorUtils;
        Listener FlutterError;
        final Executor IsEnabledMessageCompanion;

        Listener(Runnable runnable, Executor executor) {
            this.ColorUtils = runnable;
            this.IsEnabledMessageCompanion = executor;
        }
    }

    static final class Failure {
        static final Failure ColorUtilsCompanion = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.work.impl.utils.futures.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public Throwable fillInStackTrace() {
                synchronized (this) {
                }
                return this;
            }
        });
        final Throwable IsEnabledMessageCompanion;

        Failure(Throwable th) {
            this.IsEnabledMessageCompanion = (Throwable) AbstractFuture.IsEnabledMessage(th);
        }
    }

    static final class Cancellation {
        static final Cancellation ColorUtilsCompanion;
        static final Cancellation IsEnabledMessage;
        final Throwable FlutterError;
        final boolean IsEnabledMessageCompanion;

        static {
            if (AbstractFuture.FlutterError) {
                ColorUtilsCompanion = null;
                IsEnabledMessage = null;
            } else {
                ColorUtilsCompanion = new Cancellation(false, null);
                IsEnabledMessage = new Cancellation(true, null);
            }
        }

        Cancellation(boolean z, Throwable th) {
            this.IsEnabledMessageCompanion = z;
            this.FlutterError = th;
        }
    }

    static final class SetFuture<V> implements Runnable {
        final AbstractFuture<V> ColorUtilsCompanion;
        final ListenableFuture<? extends V> IsEnabledMessageCompanion;

        SetFuture(AbstractFuture<V> abstractFuture, ListenableFuture<? extends V> listenableFuture) {
            this.ColorUtilsCompanion = abstractFuture;
            this.IsEnabledMessageCompanion = listenableFuture;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.ColorUtilsCompanion.IsEnabledMessageCompanion != this) {
                return;
            }
            if (AbstractFuture.IsEnabledMessage.FlutterError(this.ColorUtilsCompanion, this, AbstractFuture.ColorUtilsCompanion((ListenableFuture<?>) this.IsEnabledMessageCompanion))) {
                AbstractFuture.FlutterError((AbstractFuture<?>) this.ColorUtilsCompanion);
            }
        }
    }

    protected AbstractFuture() {
    }

    @Override // java.util.concurrent.Future
    public final V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.IsEnabledMessageCompanion;
        if ((obj != null) & (!(obj instanceof SetFuture))) {
            return (V) ColorUtilsCompanion(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            Waiter waiter = this.ColorUtilsCompanion;
            if (waiter != Waiter.IsEnabledMessage) {
                Waiter waiter2 = new Waiter();
                do {
                    AtomicHelper atomicHelper = IsEnabledMessage;
                    atomicHelper.FlutterError(waiter2, waiter);
                    if (atomicHelper.IsEnabledMessageCompanion(this, waiter, waiter2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                IsEnabledMessage(waiter2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.IsEnabledMessageCompanion;
                            if ((obj2 != null) & (!(obj2 instanceof SetFuture))) {
                                return (V) ColorUtilsCompanion(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        IsEnabledMessage(waiter2);
                    } else {
                        waiter = this.ColorUtilsCompanion;
                    }
                } while (waiter != Waiter.IsEnabledMessage);
            }
            return (V) ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        }
        while (nanos > 0) {
            Object obj3 = this.IsEnabledMessageCompanion;
            if ((obj3 != null) & (!(obj3 instanceof SetFuture))) {
                return (V) ColorUtilsCompanion(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String lowerCase = timeUnit.toString().toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder("Waited ");
        sb.append(j);
        sb.append(" ");
        sb.append(timeUnit.toString().toLowerCase(Locale.ROOT));
        String string2 = sb.toString();
        if (nanos + 1000 < 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string2);
            sb2.append(" (plus ");
            String string3 = sb2.toString();
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(string3);
                sb3.append(jConvert);
                sb3.append(" ");
                sb3.append(lowerCase);
                String string4 = sb3.toString();
                if (z) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(string4);
                    sb4.append(",");
                    string4 = sb4.toString();
                }
                StringBuilder sb5 = new StringBuilder();
                sb5.append(string4);
                sb5.append(" ");
                string3 = sb5.toString();
            }
            if (z) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string3);
                sb6.append(nanos2);
                sb6.append(" nanoseconds ");
                string3 = sb6.toString();
            }
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string3);
            sb7.append("delay)");
            string2 = sb7.toString();
        }
        if (isDone()) {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(string2);
            sb8.append(" but future completed as timeout expired");
            throw new TimeoutException(sb8.toString());
        }
        StringBuilder sb9 = new StringBuilder();
        sb9.append(string2);
        sb9.append(" for ");
        sb9.append(string);
        throw new TimeoutException(sb9.toString());
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.IsEnabledMessageCompanion;
        if ((obj2 != null) & (!(obj2 instanceof SetFuture))) {
            return (V) ColorUtilsCompanion(obj2);
        }
        Waiter waiter = this.ColorUtilsCompanion;
        if (waiter != Waiter.IsEnabledMessage) {
            Waiter waiter2 = new Waiter();
            do {
                AtomicHelper atomicHelper = IsEnabledMessage;
                atomicHelper.FlutterError(waiter2, waiter);
                if (atomicHelper.IsEnabledMessageCompanion(this, waiter, waiter2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            IsEnabledMessage(waiter2);
                            throw new InterruptedException();
                        }
                        obj = this.IsEnabledMessageCompanion;
                    } while (!((obj != null) & (!(obj instanceof SetFuture))));
                    return (V) ColorUtilsCompanion(obj);
                }
                waiter = this.ColorUtilsCompanion;
            } while (waiter != Waiter.IsEnabledMessage);
        }
        return (V) ColorUtilsCompanion(this.IsEnabledMessageCompanion);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static V ColorUtilsCompanion(Object obj) throws ExecutionException {
        if (obj instanceof Cancellation) {
            Throwable th = ((Cancellation) obj).FlutterError;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).IsEnabledMessageCompanion);
        }
        if (obj == Messages_gKt) {
            return null;
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof SetFuture)) & (this.IsEnabledMessageCompanion != null);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.IsEnabledMessageCompanion instanceof Cancellation;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return true;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean cancel(boolean r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.IsEnabledMessageCompanion
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L8
            r3 = r2
            goto L9
        L8:
            r3 = r1
        L9:
            boolean r4 = r0 instanceof androidx.work.impl.utils.futures.AbstractFuture.SetFuture
            r3 = r3 | r4
            if (r3 == 0) goto L5c
            boolean r3 = androidx.work.impl.utils.futures.AbstractFuture.FlutterError
            if (r3 == 0) goto L1f
            androidx.work.impl.utils.futures.AbstractFuture$Cancellation r3 = new androidx.work.impl.utils.futures.AbstractFuture$Cancellation
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r8, r4)
            goto L26
        L1f:
            if (r8 == 0) goto L24
            androidx.work.impl.utils.futures.AbstractFuture$Cancellation r3 = androidx.work.impl.utils.futures.AbstractFuture.Cancellation.IsEnabledMessage
            goto L26
        L24:
            androidx.work.impl.utils.futures.AbstractFuture$Cancellation r3 = androidx.work.impl.utils.futures.AbstractFuture.Cancellation.ColorUtilsCompanion
        L26:
            r4 = r7
            r5 = r1
        L28:
            androidx.work.impl.utils.futures.AbstractFuture$AtomicHelper r6 = androidx.work.impl.utils.futures.AbstractFuture.IsEnabledMessage
            boolean r6 = r6.FlutterError(r4, r0, r3)
            if (r6 == 0) goto L55
            FlutterError(r4)
            boolean r4 = r0 instanceof androidx.work.impl.utils.futures.AbstractFuture.SetFuture
            if (r4 == 0) goto L53
            androidx.work.impl.utils.futures.AbstractFuture$SetFuture r0 = (androidx.work.impl.utils.futures.AbstractFuture.SetFuture) r0
            com.google.common.util.concurrent.ListenableFuture<? extends V> r0 = r0.IsEnabledMessageCompanion
            boolean r4 = r0 instanceof androidx.work.impl.utils.futures.AbstractFuture
            if (r4 == 0) goto L50
            r4 = r0
            androidx.work.impl.utils.futures.AbstractFuture r4 = (androidx.work.impl.utils.futures.AbstractFuture) r4
            java.lang.Object r0 = r4.IsEnabledMessageCompanion
            if (r0 != 0) goto L48
            r5 = r2
            goto L49
        L48:
            r5 = r1
        L49:
            boolean r6 = r0 instanceof androidx.work.impl.utils.futures.AbstractFuture.SetFuture
            r5 = r5 | r6
            if (r5 == 0) goto L53
            r5 = r2
            goto L28
        L50:
            r0.cancel(r8)
        L53:
            r1 = r2
            goto L5c
        L55:
            java.lang.Object r0 = r4.IsEnabledMessageCompanion
            boolean r6 = r0 instanceof androidx.work.impl.utils.futures.AbstractFuture.SetFuture
            if (r6 != 0) goto L28
            r1 = r5
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.futures.AbstractFuture.cancel(boolean):boolean");
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        Listener listener = this.ColorUtils;
        if (listener != Listener.ColorUtilsCompanion) {
            Listener listener2 = new Listener(runnable, executor);
            do {
                listener2.FlutterError = listener;
                if (IsEnabledMessage.ColorUtils(this, listener, listener2)) {
                    return;
                } else {
                    listener = this.ColorUtils;
                }
            } while (listener != Listener.ColorUtilsCompanion);
        }
        FlutterError(runnable, executor);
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
    protected boolean ColorUtils(V v) {
        if (v == null) {
            v = (V) Messages_gKt;
        }
        if (!IsEnabledMessage.FlutterError(this, null, v)) {
            return false;
        }
        FlutterError((AbstractFuture<?>) this);
        return true;
    }

    protected boolean IsEnabledMessage(Throwable th) {
        if (!IsEnabledMessage.FlutterError(this, null, new Failure(th))) {
            return false;
        }
        FlutterError((AbstractFuture<?>) this);
        return true;
    }

    protected boolean FlutterError(ListenableFuture<? extends V> listenableFuture) {
        Failure failure;
        Object obj = this.IsEnabledMessageCompanion;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!IsEnabledMessage.FlutterError(this, null, ColorUtilsCompanion((ListenableFuture<?>) listenableFuture))) {
                    return false;
                }
                FlutterError((AbstractFuture<?>) this);
                return true;
            }
            SetFuture setFuture = new SetFuture(this, listenableFuture);
            if (IsEnabledMessage.FlutterError(this, null, setFuture)) {
                try {
                    listenableFuture.addListener(setFuture, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        failure = new Failure(th);
                    } catch (Throwable unused) {
                        failure = Failure.ColorUtilsCompanion;
                    }
                    IsEnabledMessage.FlutterError(this, setFuture, failure);
                }
                return true;
            }
            obj = this.IsEnabledMessageCompanion;
        }
        if (obj instanceof Cancellation) {
            listenableFuture.cancel(((Cancellation) obj).IsEnabledMessageCompanion);
        }
        return false;
    }

    static Object ColorUtilsCompanion(ListenableFuture<?> listenableFuture) {
        if (listenableFuture instanceof AbstractFuture) {
            Object obj = ((AbstractFuture) listenableFuture).IsEnabledMessageCompanion;
            if (!(obj instanceof Cancellation)) {
                return obj;
            }
            Cancellation cancellation = (Cancellation) obj;
            return cancellation.IsEnabledMessageCompanion ? cancellation.FlutterError != null ? new Cancellation(false, cancellation.FlutterError) : Cancellation.ColorUtilsCompanion : obj;
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!FlutterError) & zIsCancelled) {
            return Cancellation.ColorUtilsCompanion;
        }
        try {
            Object objColorUtilsCompanion = ColorUtilsCompanion((Future<Object>) listenableFuture);
            return objColorUtilsCompanion == null ? Messages_gKt : objColorUtilsCompanion;
        } catch (CancellationException e) {
            if (!zIsCancelled) {
                StringBuilder sb = new StringBuilder("get() threw CancellationException, despite reporting isCancelled() == false: ");
                sb.append(listenableFuture);
                return new Failure(new IllegalArgumentException(sb.toString(), e));
            }
            return new Cancellation(false, e);
        } catch (ExecutionException e2) {
            return new Failure(e2.getCause());
        } catch (Throwable th) {
            return new Failure(th);
        }
    }

    private static <V> V ColorUtilsCompanion(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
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
    static void FlutterError(AbstractFuture<?> abstractFuture) {
        Listener listener;
        Listener listener2;
        Listener listener3 = null;
        while (true) {
            Waiter waiter = abstractFuture.ColorUtilsCompanion;
            if (IsEnabledMessage.IsEnabledMessageCompanion(abstractFuture, waiter, Waiter.IsEnabledMessage)) {
                while (waiter != null) {
                    Thread thread = waiter.ColorUtils;
                    if (thread != null) {
                        waiter.ColorUtils = null;
                        LockSupport.unpark(thread);
                    }
                    waiter = waiter.FlutterError;
                }
                do {
                    listener = abstractFuture.ColorUtils;
                } while (!IsEnabledMessage.ColorUtils(abstractFuture, listener, Listener.ColorUtilsCompanion));
                while (true) {
                    listener2 = listener3;
                    listener3 = listener;
                    if (listener3 == null) {
                        break;
                    }
                    listener = listener3.FlutterError;
                    listener3.FlutterError = listener2;
                }
                while (listener2 != null) {
                    listener3 = listener2.FlutterError;
                    Runnable runnable = listener2.ColorUtils;
                    if (runnable instanceof SetFuture) {
                        SetFuture setFuture = (SetFuture) runnable;
                        abstractFuture = setFuture.ColorUtilsCompanion;
                        if (abstractFuture.IsEnabledMessageCompanion == setFuture) {
                            if (IsEnabledMessage.FlutterError(abstractFuture, setFuture, ColorUtilsCompanion((ListenableFuture<?>) setFuture.IsEnabledMessageCompanion))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        FlutterError(runnable, listener2.IsEnabledMessageCompanion);
                    }
                    listener2 = listener3;
                }
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            ColorUtils(sb);
        } else {
            try {
                Object obj = this.IsEnabledMessageCompanion;
                if (obj instanceof SetFuture) {
                    StringBuilder sb2 = new StringBuilder("setFuture=[");
                    ListenableFuture<? extends V> listenableFuture = ((SetFuture) obj).IsEnabledMessageCompanion;
                    sb2.append(listenableFuture == this ? "this future" : String.valueOf(listenableFuture));
                    sb2.append("]");
                    string = sb2.toString();
                } else if (this instanceof ScheduledFuture) {
                    StringBuilder sb3 = new StringBuilder("remaining delay=[");
                    sb3.append(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS));
                    sb3.append(" ms]");
                    string = sb3.toString();
                } else {
                    string = null;
                }
            } catch (RuntimeException e) {
                StringBuilder sb4 = new StringBuilder("Exception thrown from implementation: ");
                sb4.append(e.getClass());
                string = sb4.toString();
            }
            if (string != null && !string.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(string);
                sb.append("]");
            } else if (isDone()) {
                ColorUtils(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    private void ColorUtils(StringBuilder sb) {
        try {
            Object objColorUtilsCompanion = ColorUtilsCompanion((Future<Object>) this);
            sb.append("SUCCESS, result=[");
            sb.append(objColorUtilsCompanion == this ? "this future" : String.valueOf(objColorUtilsCompanion));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    private static void FlutterError(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = ToggleMessageCompanion;
            Level level = Level.SEVERE;
            StringBuilder sb = new StringBuilder("RuntimeException while executing runnable ");
            sb.append(runnable);
            sb.append(" with executor ");
            sb.append(executor);
            logger.log(level, sb.toString(), (Throwable) e);
        }
    }

    static abstract class AtomicHelper {
        abstract void ColorUtils(Waiter waiter, Thread thread);

        abstract boolean ColorUtils(AbstractFuture<?> abstractFuture, Listener listener, Listener listener2);

        abstract void FlutterError(Waiter waiter, Waiter waiter2);

        abstract boolean FlutterError(AbstractFuture<?> abstractFuture, Object obj, Object obj2);

        abstract boolean IsEnabledMessageCompanion(AbstractFuture<?> abstractFuture, Waiter waiter, Waiter waiter2);

        private AtomicHelper() {
        }

        /* synthetic */ AtomicHelper(byte b) {
            this();
        }
    }

    static final class SafeAtomicHelper extends AtomicHelper {
        final AtomicReferenceFieldUpdater<Waiter, Waiter> ColorUtils;
        final AtomicReferenceFieldUpdater<AbstractFuture, Object> ColorUtilsCompanion;
        final AtomicReferenceFieldUpdater<AbstractFuture, Waiter> FlutterError;
        final AtomicReferenceFieldUpdater<AbstractFuture, Listener> IsEnabledMessage;
        final AtomicReferenceFieldUpdater<Waiter, Thread> IsEnabledMessageCompanion;

        SafeAtomicHelper(AtomicReferenceFieldUpdater<Waiter, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<Waiter, Waiter> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractFuture, Waiter> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractFuture, Listener> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractFuture, Object> atomicReferenceFieldUpdater5) {
            super((byte) 0);
            this.IsEnabledMessageCompanion = atomicReferenceFieldUpdater;
            this.ColorUtils = atomicReferenceFieldUpdater2;
            this.FlutterError = atomicReferenceFieldUpdater3;
            this.IsEnabledMessage = atomicReferenceFieldUpdater4;
            this.ColorUtilsCompanion = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        final void ColorUtils(Waiter waiter, Thread thread) {
            this.IsEnabledMessageCompanion.lazySet(waiter, thread);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        final void FlutterError(Waiter waiter, Waiter waiter2) {
            this.ColorUtils.lazySet(waiter, waiter2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        final boolean IsEnabledMessageCompanion(AbstractFuture<?> abstractFuture, Waiter waiter, Waiter waiter2) {
            return AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.FlutterError, abstractFuture, waiter, waiter2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        final boolean ColorUtils(AbstractFuture<?> abstractFuture, Listener listener, Listener listener2) {
            return AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, abstractFuture, listener, listener2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        final boolean FlutterError(AbstractFuture<?> abstractFuture, Object obj, Object obj2) {
            return AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtilsCompanion, abstractFuture, obj, obj2);
        }
    }

    static final class SynchronizedHelper extends AtomicHelper {
        SynchronizedHelper() {
            super((byte) 0);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        final void ColorUtils(Waiter waiter, Thread thread) {
            waiter.ColorUtils = thread;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        final void FlutterError(Waiter waiter, Waiter waiter2) {
            waiter.FlutterError = waiter2;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        final boolean IsEnabledMessageCompanion(AbstractFuture<?> abstractFuture, Waiter waiter, Waiter waiter2) {
            synchronized (abstractFuture) {
                if (abstractFuture.ColorUtilsCompanion != waiter) {
                    return false;
                }
                abstractFuture.ColorUtilsCompanion = waiter2;
                return true;
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        final boolean ColorUtils(AbstractFuture<?> abstractFuture, Listener listener, Listener listener2) {
            synchronized (abstractFuture) {
                if (abstractFuture.ColorUtils != listener) {
                    return false;
                }
                abstractFuture.ColorUtils = listener2;
                return true;
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        final boolean FlutterError(AbstractFuture<?> abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                if (abstractFuture.IsEnabledMessageCompanion != obj) {
                    return false;
                }
                abstractFuture.IsEnabledMessageCompanion = obj2;
                return true;
            }
        }
    }
}
