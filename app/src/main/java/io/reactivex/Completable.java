package io.reactivex;

import io.ktor.http.LinkHeader;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.fuseable.FuseToMaybe;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.internal.observers.CallbackCompletableObserver;
import io.reactivex.internal.observers.EmptyCompletableObserver;
import io.reactivex.internal.operators.completable.CompletableAmb;
import io.reactivex.internal.operators.completable.CompletableAndThenCompletable;
import io.reactivex.internal.operators.completable.CompletableCache;
import io.reactivex.internal.operators.completable.CompletableConcat;
import io.reactivex.internal.operators.completable.CompletableConcatArray;
import io.reactivex.internal.operators.completable.CompletableConcatIterable;
import io.reactivex.internal.operators.completable.CompletableCreate;
import io.reactivex.internal.operators.completable.CompletableDefer;
import io.reactivex.internal.operators.completable.CompletableDelay;
import io.reactivex.internal.operators.completable.CompletableDetach;
import io.reactivex.internal.operators.completable.CompletableDisposeOn;
import io.reactivex.internal.operators.completable.CompletableDoFinally;
import io.reactivex.internal.operators.completable.CompletableDoOnEvent;
import io.reactivex.internal.operators.completable.CompletableEmpty;
import io.reactivex.internal.operators.completable.CompletableError;
import io.reactivex.internal.operators.completable.CompletableErrorSupplier;
import io.reactivex.internal.operators.completable.CompletableFromAction;
import io.reactivex.internal.operators.completable.CompletableFromCallable;
import io.reactivex.internal.operators.completable.CompletableFromObservable;
import io.reactivex.internal.operators.completable.CompletableFromPublisher;
import io.reactivex.internal.operators.completable.CompletableFromRunnable;
import io.reactivex.internal.operators.completable.CompletableFromSingle;
import io.reactivex.internal.operators.completable.CompletableFromUnsafeSource;
import io.reactivex.internal.operators.completable.CompletableHide;
import io.reactivex.internal.operators.completable.CompletableLift;
import io.reactivex.internal.operators.completable.CompletableMaterialize;
import io.reactivex.internal.operators.completable.CompletableMerge;
import io.reactivex.internal.operators.completable.CompletableMergeArray;
import io.reactivex.internal.operators.completable.CompletableMergeDelayErrorArray;
import io.reactivex.internal.operators.completable.CompletableMergeDelayErrorIterable;
import io.reactivex.internal.operators.completable.CompletableMergeIterable;
import io.reactivex.internal.operators.completable.CompletableNever;
import io.reactivex.internal.operators.completable.CompletableObserveOn;
import io.reactivex.internal.operators.completable.CompletableOnErrorComplete;
import io.reactivex.internal.operators.completable.CompletablePeek;
import io.reactivex.internal.operators.completable.CompletableResumeNext;
import io.reactivex.internal.operators.completable.CompletableSubscribeOn;
import io.reactivex.internal.operators.completable.CompletableTakeUntilCompletable;
import io.reactivex.internal.operators.completable.CompletableTimeout;
import io.reactivex.internal.operators.completable.CompletableTimer;
import io.reactivex.internal.operators.completable.CompletableToFlowable;
import io.reactivex.internal.operators.completable.CompletableToObservable;
import io.reactivex.internal.operators.completable.CompletableToSingle;
import io.reactivex.internal.operators.completable.CompletableUsing;
import io.reactivex.internal.operators.maybe.MaybeDelayWithCompletable;
import io.reactivex.internal.operators.maybe.MaybeFromCompletable;
import io.reactivex.internal.operators.maybe.MaybeIgnoreElementCompletable;
import io.reactivex.internal.operators.mixed.CompletableAndThenObservable;
import io.reactivex.internal.operators.mixed.CompletableAndThenPublisher;
import io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes.dex */
public abstract class Completable implements CompletableSource {
    protected abstract void subscribeActual(CompletableObserver completableObserver);

    @SchedulerSupport
    @CheckReturnValue
    public static Completable ambArray(CompletableSource... completableSourceArr) {
        ObjectHelper.ColorUtils(completableSourceArr, "sources is null");
        if (completableSourceArr.length == 0) {
            return complete();
        }
        if (completableSourceArr.length == 1) {
            return wrap(completableSourceArr[0]);
        }
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableAmb(completableSourceArr, null));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable amb(Iterable<? extends CompletableSource> iterable) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableAmb(null, iterable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable complete() {
        return RxJavaPlugins.IsEnabledMessageCompanion(CompletableEmpty.ColorUtils);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable concatArray(CompletableSource... completableSourceArr) {
        ObjectHelper.ColorUtils(completableSourceArr, "sources is null");
        if (completableSourceArr.length == 0) {
            return complete();
        }
        if (completableSourceArr.length == 1) {
            return wrap(completableSourceArr[0]);
        }
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableConcatArray(completableSourceArr));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable concat(Iterable<? extends CompletableSource> iterable) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableConcatIterable(iterable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Completable concat(Publisher<? extends CompletableSource> publisher) {
        return concat(publisher, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Completable concat(Publisher<? extends CompletableSource> publisher, int i) {
        ObjectHelper.ColorUtils(publisher, "sources is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableConcat(publisher, i));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable create(CompletableOnSubscribe completableOnSubscribe) {
        ObjectHelper.ColorUtils(completableOnSubscribe, "source is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableCreate(completableOnSubscribe));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable unsafeCreate(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "source is null");
        if (completableSource instanceof Completable) {
            throw new IllegalArgumentException("Use of unsafeCreate(Completable)!");
        }
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableFromUnsafeSource(completableSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable defer(Callable<? extends CompletableSource> callable) {
        ObjectHelper.ColorUtils(callable, "completableSupplier");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableDefer(callable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable error(Callable<? extends Throwable> callable) {
        ObjectHelper.ColorUtils(callable, "errorSupplier is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableErrorSupplier(callable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable error(Throwable th) {
        ObjectHelper.ColorUtils(th, "error is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableError(th));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable fromAction(Action action) {
        ObjectHelper.ColorUtils(action, "run is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableFromAction(action));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable fromCallable(Callable<?> callable) {
        ObjectHelper.ColorUtils(callable, "callable is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableFromCallable(callable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable fromFuture(Future<?> future) {
        ObjectHelper.ColorUtils(future, "future is null");
        return fromAction(Functions.ColorUtilsCompanion(future));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Completable fromMaybe(MaybeSource<T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "maybe is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeIgnoreElementCompletable(maybeSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable fromRunnable(Runnable runnable) {
        ObjectHelper.ColorUtils(runnable, "run is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableFromRunnable(runnable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Completable fromObservable(ObservableSource<T> observableSource) {
        ObjectHelper.ColorUtils(observableSource, "observable is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableFromObservable(observableSource));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Completable fromPublisher(Publisher<T> publisher) {
        ObjectHelper.ColorUtils(publisher, "publisher is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableFromPublisher(publisher));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Completable fromSingle(SingleSource<T> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "single is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableFromSingle(singleSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable mergeArray(CompletableSource... completableSourceArr) {
        ObjectHelper.ColorUtils(completableSourceArr, "sources is null");
        if (completableSourceArr.length == 0) {
            return complete();
        }
        if (completableSourceArr.length == 1) {
            return wrap(completableSourceArr[0]);
        }
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableMergeArray(completableSourceArr));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable merge(Iterable<? extends CompletableSource> iterable) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableMergeIterable(iterable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Completable merge(Publisher<? extends CompletableSource> publisher) {
        return merge0(publisher, Integer.MAX_VALUE, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Completable merge(Publisher<? extends CompletableSource> publisher, int i) {
        return merge0(publisher, i, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    private static Completable merge0(Publisher<? extends CompletableSource> publisher, int i, boolean z) {
        ObjectHelper.ColorUtils(publisher, "sources is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableMerge(publisher, i, z));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable mergeArrayDelayError(CompletableSource... completableSourceArr) {
        ObjectHelper.ColorUtils(completableSourceArr, "sources is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableMergeDelayErrorArray(completableSourceArr));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable mergeDelayError(Iterable<? extends CompletableSource> iterable) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableMergeDelayErrorIterable(iterable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Completable mergeDelayError(Publisher<? extends CompletableSource> publisher) {
        return merge0(publisher, Integer.MAX_VALUE, true);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Completable mergeDelayError(Publisher<? extends CompletableSource> publisher, int i) {
        return merge0(publisher, i, true);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable never() {
        return RxJavaPlugins.IsEnabledMessageCompanion(CompletableNever.FlutterError);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable timer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableTimer(j, timeUnit, scheduler));
    }

    private static NullPointerException toNpe(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <R> Completable using(Callable<R> callable, Function<? super R, ? extends CompletableSource> function, Consumer<? super R> consumer) {
        return using(callable, function, consumer, true);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <R> Completable using(Callable<R> callable, Function<? super R, ? extends CompletableSource> function, Consumer<? super R> consumer, boolean z) {
        ObjectHelper.ColorUtils(callable, "resourceSupplier is null");
        ObjectHelper.ColorUtils(function, "completableFunction is null");
        ObjectHelper.ColorUtils(consumer, "disposer is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableUsing(callable, function, consumer, z));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Completable wrap(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "source is null");
        if (completableSource instanceof Completable) {
            return RxJavaPlugins.IsEnabledMessageCompanion((Completable) completableSource);
        }
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableFromUnsafeSource(completableSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable ambWith(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "other is null");
        return ambArray(this, completableSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T> Observable<T> andThen(ObservableSource<T> observableSource) {
        ObjectHelper.ColorUtils(observableSource, "next is null");
        return RxJavaPlugins.ColorUtils(new CompletableAndThenObservable(this, observableSource));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <T> Flowable<T> andThen(Publisher<T> publisher) {
        ObjectHelper.ColorUtils(publisher, "next is null");
        return RxJavaPlugins.ColorUtilsCompanion(new CompletableAndThenPublisher(this, publisher));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T> Single<T> andThen(SingleSource<T> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "next is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDelayWithCompletable(singleSource, this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T> Maybe<T> andThen(MaybeSource<T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "next is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeDelayWithCompletable(maybeSource, this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable andThen(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "next is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableAndThenCompletable(this, completableSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> R as(CompletableConverter<? extends R> completableConverter) {
        return (R) ((CompletableConverter) ObjectHelper.ColorUtils(completableConverter, "converter is null")).apply(this);
    }

    @SchedulerSupport
    public final void blockingAwait() {
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        blockingMultiObserver.IsEnabledMessageCompanion();
    }

    @SchedulerSupport
    @CheckReturnValue
    public final boolean blockingAwait(long j, TimeUnit timeUnit) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        return blockingMultiObserver.ColorUtils(j, timeUnit);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Throwable blockingGet() {
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        return blockingMultiObserver.ColorUtils();
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Throwable blockingGet(long j, TimeUnit timeUnit) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        return blockingMultiObserver.FlutterError(j, timeUnit);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable cache() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableCache(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable compose(CompletableTransformer completableTransformer) {
        return wrap(((CompletableTransformer) ObjectHelper.ColorUtils(completableTransformer, "transformer is null")).apply(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable concatWith(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "other is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableAndThenCompletable(this, completableSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), false);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable delay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delay(j, timeUnit, scheduler, false);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable delay(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableDelay(this, j, timeUnit, scheduler, z));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable delaySubscription(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return timer(j, timeUnit, scheduler).andThen(this);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable doOnComplete(Action action) {
        Consumer<? super Disposable> consumerIsEnabledMessageCompanion = Functions.IsEnabledMessageCompanion();
        Consumer<? super Throwable> consumerIsEnabledMessageCompanion2 = Functions.IsEnabledMessageCompanion();
        Action action2 = Functions.ColorUtilsCompanion;
        return doOnLifecycle(consumerIsEnabledMessageCompanion, consumerIsEnabledMessageCompanion2, action, action2, action2, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable doOnDispose(Action action) {
        Consumer<? super Disposable> consumerIsEnabledMessageCompanion = Functions.IsEnabledMessageCompanion();
        Consumer<? super Throwable> consumerIsEnabledMessageCompanion2 = Functions.IsEnabledMessageCompanion();
        Action action2 = Functions.ColorUtilsCompanion;
        return doOnLifecycle(consumerIsEnabledMessageCompanion, consumerIsEnabledMessageCompanion2, action2, action2, Functions.ColorUtilsCompanion, action);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable doOnError(Consumer<? super Throwable> consumer) {
        Consumer<? super Disposable> consumerIsEnabledMessageCompanion = Functions.IsEnabledMessageCompanion();
        Action action = Functions.ColorUtilsCompanion;
        Action action2 = Functions.ColorUtilsCompanion;
        return doOnLifecycle(consumerIsEnabledMessageCompanion, consumer, action, action, action2, action2);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable doOnEvent(Consumer<? super Throwable> consumer) {
        ObjectHelper.ColorUtils(consumer, "onEvent is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableDoOnEvent(this, consumer));
    }

    @SchedulerSupport
    @CheckReturnValue
    private Completable doOnLifecycle(Consumer<? super Disposable> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2, Action action3, Action action4) {
        ObjectHelper.ColorUtils(consumer, "onSubscribe is null");
        ObjectHelper.ColorUtils(consumer2, "onError is null");
        ObjectHelper.ColorUtils(action, "onComplete is null");
        ObjectHelper.ColorUtils(action2, "onTerminate is null");
        ObjectHelper.ColorUtils(action3, "onAfterTerminate is null");
        ObjectHelper.ColorUtils(action4, "onDispose is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletablePeek(this, consumer, consumer2, action, action2, action3, action4));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable doOnSubscribe(Consumer<? super Disposable> consumer) {
        Consumer<? super Throwable> consumerIsEnabledMessageCompanion = Functions.IsEnabledMessageCompanion();
        Action action = Functions.ColorUtilsCompanion;
        Action action2 = Functions.ColorUtilsCompanion;
        return doOnLifecycle(consumer, consumerIsEnabledMessageCompanion, action, action, action2, action2);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable doOnTerminate(Action action) {
        Consumer<? super Disposable> consumerIsEnabledMessageCompanion = Functions.IsEnabledMessageCompanion();
        Consumer<? super Throwable> consumerIsEnabledMessageCompanion2 = Functions.IsEnabledMessageCompanion();
        Action action2 = Functions.ColorUtilsCompanion;
        Action action3 = Functions.ColorUtilsCompanion;
        return doOnLifecycle(consumerIsEnabledMessageCompanion, consumerIsEnabledMessageCompanion2, action2, action, action3, action3);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable doAfterTerminate(Action action) {
        return doOnLifecycle(Functions.IsEnabledMessageCompanion(), Functions.IsEnabledMessageCompanion(), Functions.ColorUtilsCompanion, Functions.ColorUtilsCompanion, action, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable doFinally(Action action) {
        ObjectHelper.ColorUtils(action, "onFinally is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableDoFinally(this, action));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable lift(CompletableOperator completableOperator) {
        ObjectHelper.ColorUtils(completableOperator, "onLift is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableLift(this, completableOperator));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T> Single<Notification<T>> materialize() {
        return RxJavaPlugins.ColorUtilsCompanion(new CompletableMaterialize(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable mergeWith(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "other is null");
        return mergeArray(this, completableSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable observeOn(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableObserveOn(this, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable onErrorComplete() {
        return onErrorComplete(Functions.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable onErrorComplete(Predicate<? super Throwable> predicate) {
        ObjectHelper.ColorUtils(predicate, "predicate is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableOnErrorComplete(this, predicate));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable onErrorResumeNext(Function<? super Throwable, ? extends CompletableSource> function) {
        ObjectHelper.ColorUtils(function, "errorMapper is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableResumeNext(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable onTerminateDetach() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableDetach(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable repeat() {
        return fromPublisher(toFlowable().repeat());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable repeat(long j) {
        return fromPublisher(toFlowable().repeat(j));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable repeatUntil(BooleanSupplier booleanSupplier) {
        return fromPublisher(toFlowable().repeatUntil(booleanSupplier));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable repeatWhen(Function<? super Flowable<Object>, ? extends Publisher<?>> function) {
        return fromPublisher(toFlowable().repeatWhen(function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable retry() {
        return fromPublisher(toFlowable().retry());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable retry(BiPredicate<? super Integer, ? super Throwable> biPredicate) {
        return fromPublisher(toFlowable().retry(biPredicate));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable retry(long j) {
        return fromPublisher(toFlowable().retry(j));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable retry(long j, Predicate<? super Throwable> predicate) {
        return fromPublisher(toFlowable().retry(j, predicate));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable retry(Predicate<? super Throwable> predicate) {
        return fromPublisher(toFlowable().retry(predicate));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable retryWhen(Function<? super Flowable<Throwable>, ? extends Publisher<?>> function) {
        return fromPublisher(toFlowable().retryWhen(function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable startWith(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "other is null");
        return concatArray(completableSource, this);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T> Observable<T> startWith(Observable<T> observable) {
        ObjectHelper.ColorUtils(observable, "other is null");
        return observable.concatWith(toObservable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <T> Flowable<T> startWith(Publisher<T> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return toFlowable().startWith((Publisher) publisher);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable hide() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableHide(this));
    }

    @SchedulerSupport
    public final Disposable subscribe() {
        EmptyCompletableObserver emptyCompletableObserver = new EmptyCompletableObserver();
        subscribe(emptyCompletableObserver);
        return emptyCompletableObserver;
    }

    @Override // io.reactivex.CompletableSource
    @SchedulerSupport
    public final void subscribe(CompletableObserver completableObserver) {
        ObjectHelper.ColorUtils(completableObserver, "observer is null");
        try {
            CompletableObserver completableObserverColorUtilsCompanion = RxJavaPlugins.ColorUtilsCompanion(this, completableObserver);
            ObjectHelper.ColorUtils(completableObserverColorUtilsCompanion, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(completableObserverColorUtilsCompanion);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            throw toNpe(th);
        }
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <E extends CompletableObserver> E subscribeWith(E e) {
        subscribe(e);
        return e;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Disposable subscribe(Action action, Consumer<? super Throwable> consumer) {
        ObjectHelper.ColorUtils(consumer, "onError is null");
        ObjectHelper.ColorUtils(action, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(consumer, action);
        subscribe(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Disposable subscribe(Action action) {
        ObjectHelper.ColorUtils(action, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(action);
        subscribe(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable subscribeOn(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableSubscribeOn(this, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable takeUntil(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "other is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableTakeUntilCompletable(this, completableSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable timeout(long j, TimeUnit timeUnit) {
        return timeout0(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), null);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable timeout(long j, TimeUnit timeUnit, CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "other is null");
        return timeout0(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), completableSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable timeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return timeout0(j, timeUnit, scheduler, null);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable timeout(long j, TimeUnit timeUnit, Scheduler scheduler, CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "other is null");
        return timeout0(j, timeUnit, scheduler, completableSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    private Completable timeout0(long j, TimeUnit timeUnit, Scheduler scheduler, CompletableSource completableSource) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableTimeout(this, j, timeUnit, scheduler, completableSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U> U to(Function<? super Completable, U> function) {
        try {
            return (U) ((Function) ObjectHelper.ColorUtils(function, "converter is null")).apply(this);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <T> Flowable<T> toFlowable() {
        if (this instanceof FuseToFlowable) {
            return ((FuseToFlowable) this).ColorUtilsCompanion();
        }
        return RxJavaPlugins.ColorUtilsCompanion(new CompletableToFlowable(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @CheckReturnValue
    public final <T> Maybe<T> toMaybe() {
        if (this instanceof FuseToMaybe) {
            return ((FuseToMaybe) this).FlutterError();
        }
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFromCompletable(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @CheckReturnValue
    public final <T> Observable<T> toObservable() {
        if (this instanceof FuseToObservable) {
            return ((FuseToObservable) this).FlutterError();
        }
        return RxJavaPlugins.ColorUtils(new CompletableToObservable(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T> Single<T> toSingle(Callable<? extends T> callable) {
        ObjectHelper.ColorUtils(callable, "completionValueSupplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new CompletableToSingle(this, callable, null));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <T> Single<T> toSingleDefault(T t) {
        ObjectHelper.ColorUtils((Object) t, "completionValue is null");
        return RxJavaPlugins.ColorUtilsCompanion(new CompletableToSingle(this, null, t));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable unsubscribeOn(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableDisposeOn(this, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final TestObserver<Void> test() {
        TestObserver<Void> testObserver = new TestObserver<>();
        subscribe(testObserver);
        return testObserver;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final TestObserver<Void> test(boolean z) {
        TestObserver<Void> testObserver = new TestObserver<>();
        if (z) {
            testObserver.dispose();
        }
        subscribe(testObserver);
        return testObserver;
    }
}
