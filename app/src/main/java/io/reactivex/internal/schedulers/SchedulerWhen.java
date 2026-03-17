package io.reactivex.internal.schedulers;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Function;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.processors.FlowableProcessor;
import io.reactivex.processors.SerializedProcessor;
import io.reactivex.processors.UnicastProcessor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes11.dex */
public class SchedulerWhen extends Scheduler implements Disposable {
    private final FlowableProcessor<Flowable<Completable>> ColorUtilsCompanion;
    private Disposable IsEnabledMessage;
    private final Scheduler IsEnabledMessageCompanion;
    static final Disposable FlutterError = new SubscribedDisposable();
    static final Disposable ColorUtils = Disposables.ColorUtilsCompanion();

    public SchedulerWhen(Function<Flowable<Flowable<Completable>>, Completable> function, Scheduler scheduler) {
        this.IsEnabledMessageCompanion = scheduler;
        SerializedProcessor serializedProcessor = new SerializedProcessor(UnicastProcessor.ColorUtils());
        this.ColorUtilsCompanion = serializedProcessor;
        try {
            this.IsEnabledMessage = function.apply(serializedProcessor).subscribe();
        } catch (Throwable th) {
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.IsEnabledMessage.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.IsEnabledMessage.isDisposed();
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
    @Override // io.reactivex.Scheduler
    public Scheduler.Worker createWorker() {
        Scheduler.Worker workerCreateWorker = this.IsEnabledMessageCompanion.createWorker();
        SerializedProcessor serializedProcessor = new SerializedProcessor(UnicastProcessor.ColorUtils());
        Publisher map = serializedProcessor.map(new CreateWorkerFunction(workerCreateWorker));
        QueueWorker queueWorker = new QueueWorker(serializedProcessor, workerCreateWorker);
        this.ColorUtilsCompanion.onNext(map);
        return queueWorker;
    }

    static abstract class ScheduledAction extends AtomicReference<Disposable> implements Disposable {
        protected abstract Disposable ColorUtilsCompanion(Scheduler.Worker worker, CompletableObserver completableObserver);

        ScheduledAction() {
            super(SchedulerWhen.FlutterError);
        }

        final void IsEnabledMessage(Scheduler.Worker worker, CompletableObserver completableObserver) {
            Disposable disposable = get();
            if (disposable != SchedulerWhen.ColorUtils && disposable == SchedulerWhen.FlutterError) {
                Disposable disposableColorUtilsCompanion = ColorUtilsCompanion(worker, completableObserver);
                if (compareAndSet(SchedulerWhen.FlutterError, disposableColorUtilsCompanion)) {
                    return;
                }
                disposableColorUtilsCompanion.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return get().isDisposed();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            Disposable disposable;
            Disposable disposable2 = SchedulerWhen.ColorUtils;
            do {
                disposable = get();
                if (disposable == SchedulerWhen.ColorUtils) {
                    return;
                }
            } while (!compareAndSet(disposable, disposable2));
            if (disposable != SchedulerWhen.FlutterError) {
                disposable.dispose();
            }
        }
    }

    static class ImmediateAction extends ScheduledAction {
        private final Runnable ColorUtils;

        ImmediateAction(Runnable runnable) {
            this.ColorUtils = runnable;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        protected final Disposable ColorUtilsCompanion(Scheduler.Worker worker, CompletableObserver completableObserver) {
            return worker.schedule(new OnCompletedAction(this.ColorUtils, completableObserver));
        }
    }

    static class DelayedAction extends ScheduledAction {
        private final long ColorUtilsCompanion;
        private final TimeUnit FlutterError;
        private final Runnable IsEnabledMessage;

        DelayedAction(Runnable runnable, long j, TimeUnit timeUnit) {
            this.IsEnabledMessage = runnable;
            this.ColorUtilsCompanion = j;
            this.FlutterError = timeUnit;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        protected final Disposable ColorUtilsCompanion(Scheduler.Worker worker, CompletableObserver completableObserver) {
            return worker.schedule(new OnCompletedAction(this.IsEnabledMessage, completableObserver), this.ColorUtilsCompanion, this.FlutterError);
        }
    }

    static class OnCompletedAction implements Runnable {
        final Runnable ColorUtils;
        final CompletableObserver ColorUtilsCompanion;

        OnCompletedAction(Runnable runnable, CompletableObserver completableObserver) {
            this.ColorUtils = runnable;
            this.ColorUtilsCompanion = completableObserver;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.ColorUtils.run();
            } finally {
                this.ColorUtilsCompanion.onComplete();
            }
        }
    }

    static final class CreateWorkerFunction implements Function<ScheduledAction, Completable> {
        final Scheduler.Worker IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Completable apply(ScheduledAction scheduledAction) throws Exception {
            return new WorkerCompletable(scheduledAction);
        }

        CreateWorkerFunction(Scheduler.Worker worker) {
            this.IsEnabledMessageCompanion = worker;
        }

        final class WorkerCompletable extends Completable {
            final ScheduledAction ColorUtilsCompanion;

            WorkerCompletable(ScheduledAction scheduledAction) {
                this.ColorUtilsCompanion = scheduledAction;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(CompletableObserver completableObserver) {
                completableObserver.onSubscribe(this.ColorUtilsCompanion);
                this.ColorUtilsCompanion.IsEnabledMessage(CreateWorkerFunction.this.IsEnabledMessageCompanion, completableObserver);
            }
        }
    }

    static final class QueueWorker extends Scheduler.Worker {
        private final FlowableProcessor<ScheduledAction> ColorUtils;
        private final Scheduler.Worker ColorUtilsCompanion;
        private final AtomicBoolean FlutterError = new AtomicBoolean();

        QueueWorker(FlowableProcessor<ScheduledAction> flowableProcessor, Scheduler.Worker worker) {
            this.ColorUtils = flowableProcessor;
            this.ColorUtilsCompanion = worker;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.FlutterError.compareAndSet(false, true)) {
                this.ColorUtils.onComplete();
                this.ColorUtilsCompanion.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError.get();
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            DelayedAction delayedAction = new DelayedAction(runnable, j, timeUnit);
            this.ColorUtils.onNext(delayedAction);
            return delayedAction;
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable) {
            ImmediateAction immediateAction = new ImmediateAction(runnable);
            this.ColorUtils.onNext(immediateAction);
            return immediateAction;
        }
    }

    static final class SubscribedDisposable implements Disposable {
        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return false;
        }

        SubscribedDisposable() {
        }
    }
}
