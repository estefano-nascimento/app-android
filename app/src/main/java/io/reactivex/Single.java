package io.reactivex;

import io.ktor.http.LinkHeader;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function3;
import io.reactivex.functions.Function4;
import io.reactivex.functions.Function5;
import io.reactivex.functions.Function6;
import io.reactivex.functions.Function7;
import io.reactivex.functions.Function8;
import io.reactivex.functions.Function9;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.fuseable.FuseToMaybe;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.observers.BiConsumerSingleObserver;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.observers.FutureSingleObserver;
import io.reactivex.internal.operators.completable.CompletableFromSingle;
import io.reactivex.internal.operators.completable.CompletableToFlowable;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.operators.flowable.FlowableConcatMapPublisher;
import io.reactivex.internal.operators.flowable.FlowableFlatMapPublisher;
import io.reactivex.internal.operators.flowable.FlowableSingleSingle;
import io.reactivex.internal.operators.maybe.MaybeFilterSingle;
import io.reactivex.internal.operators.maybe.MaybeFromSingle;
import io.reactivex.internal.operators.mixed.SingleFlatMapObservable;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.observable.ObservableSingleSingle;
import io.reactivex.internal.operators.single.SingleAmb;
import io.reactivex.internal.operators.single.SingleCache;
import io.reactivex.internal.operators.single.SingleContains;
import io.reactivex.internal.operators.single.SingleCreate;
import io.reactivex.internal.operators.single.SingleDefer;
import io.reactivex.internal.operators.single.SingleDelay;
import io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import io.reactivex.internal.operators.single.SingleDelayWithObservable;
import io.reactivex.internal.operators.single.SingleDelayWithPublisher;
import io.reactivex.internal.operators.single.SingleDelayWithSingle;
import io.reactivex.internal.operators.single.SingleDematerialize;
import io.reactivex.internal.operators.single.SingleDetach;
import io.reactivex.internal.operators.single.SingleDoAfterSuccess;
import io.reactivex.internal.operators.single.SingleDoAfterTerminate;
import io.reactivex.internal.operators.single.SingleDoFinally;
import io.reactivex.internal.operators.single.SingleDoOnDispose;
import io.reactivex.internal.operators.single.SingleDoOnError;
import io.reactivex.internal.operators.single.SingleDoOnEvent;
import io.reactivex.internal.operators.single.SingleDoOnSubscribe;
import io.reactivex.internal.operators.single.SingleDoOnSuccess;
import io.reactivex.internal.operators.single.SingleDoOnTerminate;
import io.reactivex.internal.operators.single.SingleEquals;
import io.reactivex.internal.operators.single.SingleError;
import io.reactivex.internal.operators.single.SingleFlatMap;
import io.reactivex.internal.operators.single.SingleFlatMapCompletable;
import io.reactivex.internal.operators.single.SingleFlatMapIterableFlowable;
import io.reactivex.internal.operators.single.SingleFlatMapIterableObservable;
import io.reactivex.internal.operators.single.SingleFlatMapMaybe;
import io.reactivex.internal.operators.single.SingleFlatMapPublisher;
import io.reactivex.internal.operators.single.SingleFromCallable;
import io.reactivex.internal.operators.single.SingleFromPublisher;
import io.reactivex.internal.operators.single.SingleFromUnsafeSource;
import io.reactivex.internal.operators.single.SingleHide;
import io.reactivex.internal.operators.single.SingleInternalHelper;
import io.reactivex.internal.operators.single.SingleJust;
import io.reactivex.internal.operators.single.SingleLift;
import io.reactivex.internal.operators.single.SingleMap;
import io.reactivex.internal.operators.single.SingleMaterialize;
import io.reactivex.internal.operators.single.SingleNever;
import io.reactivex.internal.operators.single.SingleObserveOn;
import io.reactivex.internal.operators.single.SingleOnErrorReturn;
import io.reactivex.internal.operators.single.SingleResumeNext;
import io.reactivex.internal.operators.single.SingleSubscribeOn;
import io.reactivex.internal.operators.single.SingleTakeUntil;
import io.reactivex.internal.operators.single.SingleTimeout;
import io.reactivex.internal.operators.single.SingleTimer;
import io.reactivex.internal.operators.single.SingleToFlowable;
import io.reactivex.internal.operators.single.SingleToObservable;
import io.reactivex.internal.operators.single.SingleUnsubscribeOn;
import io.reactivex.internal.operators.single.SingleUsing;
import io.reactivex.internal.operators.single.SingleZipArray;
import io.reactivex.internal.operators.single.SingleZipIterable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes.dex */
public abstract class Single<T> implements SingleSource<T> {
    protected abstract void subscribeActual(SingleObserver<? super T> singleObserver);

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> amb(Iterable<? extends SingleSource<? extends T>> iterable) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleAmb(null, iterable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> ambArray(SingleSource<? extends T>... singleSourceArr) {
        if (singleSourceArr.length == 0) {
            return error(SingleInternalHelper.IsEnabledMessageCompanion());
        }
        if (singleSourceArr.length == 1) {
            return wrap(singleSourceArr[0]);
        }
        return RxJavaPlugins.ColorUtilsCompanion(new SingleAmb(singleSourceArr, null));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Iterable<? extends SingleSource<? extends T>> iterable) {
        return concat(Flowable.fromIterable(iterable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Observable<T> concat(ObservableSource<? extends SingleSource<? extends T>> observableSource) {
        ObjectHelper.ColorUtils(observableSource, "sources is null");
        return RxJavaPlugins.ColorUtils(new ObservableConcatMap(observableSource, SingleInternalHelper.ColorUtilsCompanion(), 2, ErrorMode.IMMEDIATE));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Publisher<? extends SingleSource<? extends T>> publisher) {
        return concat(publisher, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Publisher<? extends SingleSource<? extends T>> publisher, int i) {
        ObjectHelper.ColorUtils(publisher, "sources is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMapPublisher(publisher, SingleInternalHelper.ColorUtils(), i, ErrorMode.IMMEDIATE));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        return concat(Flowable.fromArray(singleSource, singleSource2));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        return concat(Flowable.fromArray(singleSource, singleSource2, singleSource3));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3, SingleSource<? extends T> singleSource4) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        ObjectHelper.ColorUtils(singleSource4, "source4 is null");
        return concat(Flowable.fromArray(singleSource, singleSource2, singleSource3, singleSource4));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatArray(SingleSource<? extends T>... singleSourceArr) {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMap(Flowable.fromArray(singleSourceArr), SingleInternalHelper.ColorUtils(), 2, ErrorMode.BOUNDARY));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatArrayEager(SingleSource<? extends T>... singleSourceArr) {
        return Flowable.fromArray(singleSourceArr).concatMapEager(SingleInternalHelper.ColorUtils());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(Publisher<? extends SingleSource<? extends T>> publisher) {
        return Flowable.fromPublisher(publisher).concatMapEager(SingleInternalHelper.ColorUtils());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(Iterable<? extends SingleSource<? extends T>> iterable) {
        return Flowable.fromIterable(iterable).concatMapEager(SingleInternalHelper.ColorUtils());
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> create(SingleOnSubscribe<T> singleOnSubscribe) {
        ObjectHelper.ColorUtils(singleOnSubscribe, "source is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleCreate(singleOnSubscribe));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> defer(Callable<? extends SingleSource<? extends T>> callable) {
        ObjectHelper.ColorUtils(callable, "singleSupplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDefer(callable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> error(Callable<? extends Throwable> callable) {
        ObjectHelper.ColorUtils(callable, "errorSupplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleError(callable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> error(Throwable th) {
        ObjectHelper.ColorUtils(th, "exception is null");
        return error((Callable<? extends Throwable>) Functions.IsEnabledMessage(th));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> fromCallable(Callable<? extends T> callable) {
        ObjectHelper.ColorUtils(callable, "callable is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleFromCallable(callable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future) {
        return toSingle(Flowable.fromFuture(future));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        return toSingle(Flowable.fromFuture(future, j, timeUnit));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return toSingle(Flowable.fromFuture(future, j, timeUnit, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future, Scheduler scheduler) {
        return toSingle(Flowable.fromFuture(future, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Single<T> fromPublisher(Publisher<? extends T> publisher) {
        ObjectHelper.ColorUtils(publisher, "publisher is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleFromPublisher(publisher));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> fromObservable(ObservableSource<? extends T> observableSource) {
        ObjectHelper.ColorUtils(observableSource, "observableSource is null");
        return RxJavaPlugins.ColorUtilsCompanion(new ObservableSingleSingle(observableSource, null));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> just(T t) {
        ObjectHelper.ColorUtils((Object) t, "item is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleJust(t));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Iterable<? extends SingleSource<? extends T>> iterable) {
        return merge(Flowable.fromIterable(iterable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Publisher<? extends SingleSource<? extends T>> publisher) {
        ObjectHelper.ColorUtils(publisher, "sources is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFlatMapPublisher(publisher, SingleInternalHelper.ColorUtils(), false, Integer.MAX_VALUE, Flowable.bufferSize()));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> merge(SingleSource<? extends SingleSource<? extends T>> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "source is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleFlatMap(singleSource, Functions.ColorUtils()));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        return merge(Flowable.fromArray(singleSource, singleSource2));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        return merge(Flowable.fromArray(singleSource, singleSource2, singleSource3));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3, SingleSource<? extends T> singleSource4) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        ObjectHelper.ColorUtils(singleSource4, "source4 is null");
        return merge(Flowable.fromArray(singleSource, singleSource2, singleSource3, singleSource4));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Iterable<? extends SingleSource<? extends T>> iterable) {
        return mergeDelayError(Flowable.fromIterable(iterable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Publisher<? extends SingleSource<? extends T>> publisher) {
        ObjectHelper.ColorUtils(publisher, "sources is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFlatMapPublisher(publisher, SingleInternalHelper.ColorUtils(), true, Integer.MAX_VALUE, Flowable.bufferSize()));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        return mergeDelayError(Flowable.fromArray(singleSource, singleSource2));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        return mergeDelayError(Flowable.fromArray(singleSource, singleSource2, singleSource3));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3, SingleSource<? extends T> singleSource4) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        ObjectHelper.ColorUtils(singleSource4, "source4 is null");
        return mergeDelayError(Flowable.fromArray(singleSource, singleSource2, singleSource3, singleSource4));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> never() {
        return RxJavaPlugins.ColorUtilsCompanion(SingleNever.ColorUtils);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Single<Long> timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Single<Long> timer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleTimer(j, timeUnit, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<Boolean> equals(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        ObjectHelper.ColorUtils(singleSource, "first is null");
        ObjectHelper.ColorUtils(singleSource2, "second is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleEquals(singleSource, singleSource2));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> unsafeCreate(SingleSource<T> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "onSubscribe is null");
        if (singleSource instanceof Single) {
            throw new IllegalArgumentException("unsafeCreate(Single) should be upgraded");
        }
        return RxJavaPlugins.ColorUtilsCompanion(new SingleFromUnsafeSource(singleSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T, U> Single<T> using(Callable<U> callable, Function<? super U, ? extends SingleSource<? extends T>> function, Consumer<? super U> consumer) {
        return using(callable, function, consumer, true);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T, U> Single<T> using(Callable<U> callable, Function<? super U, ? extends SingleSource<? extends T>> function, Consumer<? super U> consumer, boolean z) {
        ObjectHelper.ColorUtils(callable, "resourceSupplier is null");
        ObjectHelper.ColorUtils(function, "singleFunction is null");
        ObjectHelper.ColorUtils(consumer, "disposer is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleUsing(callable, function, consumer, z));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<T> wrap(SingleSource<T> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "source is null");
        if (singleSource instanceof Single) {
            return RxJavaPlugins.ColorUtilsCompanion((Single) singleSource);
        }
        return RxJavaPlugins.ColorUtilsCompanion(new SingleFromUnsafeSource(singleSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T, R> Single<R> zip(Iterable<? extends SingleSource<? extends T>> iterable, Function<? super Object[], ? extends R> function) {
        ObjectHelper.ColorUtils(function, "zipper is null");
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleZipIterable(iterable, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        return zipArray(Functions.FlutterError(biFunction), singleSource, singleSource2);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, Function3<? super T1, ? super T2, ? super T3, ? extends R> function3) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        return zipArray(Functions.FlutterError(function3), singleSource, singleSource2, singleSource3);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> function4) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        ObjectHelper.ColorUtils(singleSource4, "source4 is null");
        return zipArray(Functions.ColorUtils((Function4) function4), singleSource, singleSource2, singleSource3, singleSource4);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> function5) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        ObjectHelper.ColorUtils(singleSource4, "source4 is null");
        ObjectHelper.ColorUtils(singleSource5, "source5 is null");
        return zipArray(Functions.IsEnabledMessageCompanion(function5), singleSource, singleSource2, singleSource3, singleSource4, singleSource5);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> function6) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        ObjectHelper.ColorUtils(singleSource4, "source4 is null");
        ObjectHelper.ColorUtils(singleSource5, "source5 is null");
        ObjectHelper.ColorUtils(singleSource6, "source6 is null");
        return zipArray(Functions.IsEnabledMessage((Function6) function6), singleSource, singleSource2, singleSource3, singleSource4, singleSource5, singleSource6);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, SingleSource<? extends T7> singleSource7, Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> function7) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        ObjectHelper.ColorUtils(singleSource4, "source4 is null");
        ObjectHelper.ColorUtils(singleSource5, "source5 is null");
        ObjectHelper.ColorUtils(singleSource6, "source6 is null");
        ObjectHelper.ColorUtils(singleSource7, "source7 is null");
        return zipArray(Functions.FlutterError(function7), singleSource, singleSource2, singleSource3, singleSource4, singleSource5, singleSource6, singleSource7);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, SingleSource<? extends T7> singleSource7, SingleSource<? extends T8> singleSource8, Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> function8) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        ObjectHelper.ColorUtils(singleSource4, "source4 is null");
        ObjectHelper.ColorUtils(singleSource5, "source5 is null");
        ObjectHelper.ColorUtils(singleSource6, "source6 is null");
        ObjectHelper.ColorUtils(singleSource7, "source7 is null");
        ObjectHelper.ColorUtils(singleSource8, "source8 is null");
        return zipArray(Functions.IsEnabledMessage((Function8) function8), singleSource, singleSource2, singleSource3, singleSource4, singleSource5, singleSource6, singleSource7, singleSource8);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, SingleSource<? extends T7> singleSource7, SingleSource<? extends T8> singleSource8, SingleSource<? extends T9> singleSource9, Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> function9) {
        ObjectHelper.ColorUtils(singleSource, "source1 is null");
        ObjectHelper.ColorUtils(singleSource2, "source2 is null");
        ObjectHelper.ColorUtils(singleSource3, "source3 is null");
        ObjectHelper.ColorUtils(singleSource4, "source4 is null");
        ObjectHelper.ColorUtils(singleSource5, "source5 is null");
        ObjectHelper.ColorUtils(singleSource6, "source6 is null");
        ObjectHelper.ColorUtils(singleSource7, "source7 is null");
        ObjectHelper.ColorUtils(singleSource8, "source8 is null");
        ObjectHelper.ColorUtils(singleSource9, "source9 is null");
        return zipArray(Functions.IsEnabledMessageCompanion(function9), singleSource, singleSource2, singleSource3, singleSource4, singleSource5, singleSource6, singleSource7, singleSource8, singleSource9);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T, R> Single<R> zipArray(Function<? super Object[], ? extends R> function, SingleSource<? extends T>... singleSourceArr) {
        ObjectHelper.ColorUtils(function, "zipper is null");
        ObjectHelper.ColorUtils(singleSourceArr, "sources is null");
        if (singleSourceArr.length == 0) {
            return error(new NoSuchElementException());
        }
        return RxJavaPlugins.ColorUtilsCompanion(new SingleZipArray(singleSourceArr, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> ambWith(SingleSource<? extends T> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "other is null");
        return ambArray(this, singleSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> R as(SingleConverter<T, ? extends R> singleConverter) {
        return (R) ((SingleConverter) ObjectHelper.ColorUtils(singleConverter, "converter is null")).apply(this);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> hide() {
        return RxJavaPlugins.ColorUtilsCompanion(new SingleHide(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Single<R> compose(SingleTransformer<? super T, ? extends R> singleTransformer) {
        return wrap(((SingleTransformer) ObjectHelper.ColorUtils(singleTransformer, "transformer is null")).apply(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> cache() {
        return RxJavaPlugins.ColorUtilsCompanion(new SingleCache(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U> Single<U> cast(Class<? extends U> cls) {
        ObjectHelper.ColorUtils(cls, "clazz is null");
        return (Single<U>) map(Functions.ColorUtils((Class) cls));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> concatWith(SingleSource<? extends T> singleSource) {
        return concat(this, singleSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), false);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit, boolean z) {
        return delay(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), z);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delay(j, timeUnit, scheduler, false);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDelay(this, j, timeUnit, scheduler, z));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> delaySubscription(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDelayWithCompletable(this, completableSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U> Single<T> delaySubscription(SingleSource<U> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDelayWithSingle(this, singleSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U> Single<T> delaySubscription(ObservableSource<U> observableSource) {
        ObjectHelper.ColorUtils(observableSource, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDelayWithObservable(this, observableSource));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Single<T> delaySubscription(Publisher<U> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDelayWithPublisher(this, publisher));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> delaySubscription(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delaySubscription(Observable.timer(j, timeUnit, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Maybe<R> dematerialize(Function<? super T, Notification<R>> function) {
        ObjectHelper.ColorUtils(function, "selector is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new SingleDematerialize(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> doAfterSuccess(Consumer<? super T> consumer) {
        ObjectHelper.ColorUtils(consumer, "onAfterSuccess is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDoAfterSuccess(this, consumer));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> doAfterTerminate(Action action) {
        ObjectHelper.ColorUtils(action, "onAfterTerminate is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDoAfterTerminate(this, action));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> doFinally(Action action) {
        ObjectHelper.ColorUtils(action, "onFinally is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDoFinally(this, action));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> doOnSubscribe(Consumer<? super Disposable> consumer) {
        ObjectHelper.ColorUtils(consumer, "onSubscribe is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDoOnSubscribe(this, consumer));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> doOnTerminate(Action action) {
        ObjectHelper.ColorUtils(action, "onTerminate is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDoOnTerminate(this, action));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> doOnSuccess(Consumer<? super T> consumer) {
        ObjectHelper.ColorUtils(consumer, "onSuccess is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDoOnSuccess(this, consumer));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> doOnEvent(BiConsumer<? super T, ? super Throwable> biConsumer) {
        ObjectHelper.ColorUtils(biConsumer, "onEvent is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDoOnEvent(this, biConsumer));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> doOnError(Consumer<? super Throwable> consumer) {
        ObjectHelper.ColorUtils(consumer, "onError is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDoOnError(this, consumer));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> doOnDispose(Action action) {
        ObjectHelper.ColorUtils(action, "onDispose is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDoOnDispose(this, action));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> filter(Predicate<? super T> predicate) {
        ObjectHelper.ColorUtils(predicate, "predicate is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFilterSingle(this, predicate));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Single<R> flatMap(Function<? super T, ? extends SingleSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleFlatMap(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Maybe<R> flatMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new SingleFlatMapMaybe(this, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMapPublisher(Function<? super T, ? extends Publisher<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleFlatMapPublisher(this, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<U> flattenAsFlowable(Function<? super T, ? extends Iterable<? extends U>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleFlatMapIterableFlowable(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U> Observable<U> flattenAsObservable(Function<? super T, ? extends Iterable<? extends U>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtils(new SingleFlatMapIterableObservable(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Observable<R> flatMapObservable(Function<? super T, ? extends ObservableSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtils(new SingleFlatMapObservable(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable flatMapCompletable(Function<? super T, ? extends CompletableSource> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new SingleFlatMapCompletable(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final T blockingGet() {
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        return (T) blockingMultiObserver.IsEnabledMessageCompanion();
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Single<R> lift(SingleOperator<? extends R, ? super T> singleOperator) {
        ObjectHelper.ColorUtils(singleOperator, "lift is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleLift(this, singleOperator));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Single<R> map(Function<? super T, ? extends R> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleMap(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<Notification<T>> materialize() {
        return RxJavaPlugins.ColorUtilsCompanion(new SingleMaterialize(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<Boolean> contains(Object obj) {
        return contains(obj, ObjectHelper.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<Boolean> contains(Object obj, BiPredicate<Object, Object> biPredicate) {
        ObjectHelper.ColorUtils(obj, "value is null");
        ObjectHelper.ColorUtils(biPredicate, "comparer is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleContains(this, obj, biPredicate));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> mergeWith(SingleSource<? extends T> singleSource) {
        return merge(this, singleSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> observeOn(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleObserveOn(this, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> onErrorReturn(Function<Throwable, ? extends T> function) {
        ObjectHelper.ColorUtils(function, "resumeFunction is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleOnErrorReturn(this, function, null));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> onErrorReturnItem(T t) {
        ObjectHelper.ColorUtils((Object) t, "value is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleOnErrorReturn(this, null, t));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> onErrorResumeNext(Single<? extends T> single) {
        ObjectHelper.ColorUtils(single, "resumeSingleInCaseOfError is null");
        return onErrorResumeNext(Functions.ColorUtilsCompanion(single));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> onErrorResumeNext(Function<? super Throwable, ? extends SingleSource<? extends T>> function) {
        ObjectHelper.ColorUtils(function, "resumeFunctionInCaseOfError is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleResumeNext(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> onTerminateDetach() {
        return RxJavaPlugins.ColorUtilsCompanion(new SingleDetach(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> repeat() {
        return toFlowable().repeat();
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> repeat(long j) {
        return toFlowable().repeat(j);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> repeatWhen(Function<? super Flowable<Object>, ? extends Publisher<?>> function) {
        return toFlowable().repeatWhen(function);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> repeatUntil(BooleanSupplier booleanSupplier) {
        return toFlowable().repeatUntil(booleanSupplier);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> retry() {
        return toSingle(toFlowable().retry());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> retry(long j) {
        return toSingle(toFlowable().retry(j));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> retry(BiPredicate<? super Integer, ? super Throwable> biPredicate) {
        return toSingle(toFlowable().retry(biPredicate));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> retry(long j, Predicate<? super Throwable> predicate) {
        return toSingle(toFlowable().retry(j, predicate));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> retry(Predicate<? super Throwable> predicate) {
        return toSingle(toFlowable().retry(predicate));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> retryWhen(Function<? super Flowable<Throwable>, ? extends Publisher<?>> function) {
        return toSingle(toFlowable().retryWhen(function));
    }

    @SchedulerSupport
    public final Disposable subscribe() {
        return subscribe(Functions.IsEnabledMessageCompanion(), Functions.WakelockPlusApiCompanioncodec2);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Disposable subscribe(BiConsumer<? super T, ? super Throwable> biConsumer) {
        ObjectHelper.ColorUtils(biConsumer, "onCallback is null");
        BiConsumerSingleObserver biConsumerSingleObserver = new BiConsumerSingleObserver(biConsumer);
        subscribe(biConsumerSingleObserver);
        return biConsumerSingleObserver;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer) {
        return subscribe(consumer, Functions.WakelockPlusApiCompanioncodec2);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        ObjectHelper.ColorUtils(consumer, "onSuccess is null");
        ObjectHelper.ColorUtils(consumer2, "onError is null");
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(consumer, consumer2);
        subscribe(consumerSingleObserver);
        return consumerSingleObserver;
    }

    @Override // io.reactivex.SingleSource
    @SchedulerSupport
    public final void subscribe(SingleObserver<? super T> singleObserver) {
        ObjectHelper.ColorUtils(singleObserver, "observer is null");
        SingleObserver<? super T> singleObserverColorUtilsCompanion = RxJavaPlugins.ColorUtilsCompanion(this, singleObserver);
        ObjectHelper.ColorUtils(singleObserverColorUtilsCompanion, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            subscribeActual(singleObserverColorUtilsCompanion);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <E extends SingleObserver<? super T>> E subscribeWith(E e) {
        subscribe(e);
        return e;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> subscribeOn(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleSubscribeOn(this, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> takeUntil(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "other is null");
        return takeUntil(new CompletableToFlowable(completableSource));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <E> Single<T> takeUntil(Publisher<E> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleTakeUntil(this, publisher));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <E> Single<T> takeUntil(SingleSource<? extends E> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "other is null");
        return takeUntil(new SingleToFlowable(singleSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit) {
        return timeout0(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), null);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return timeout0(j, timeUnit, scheduler, null);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler, SingleSource<? extends T> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "other is null");
        return timeout0(j, timeUnit, scheduler, singleSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit, SingleSource<? extends T> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "other is null");
        return timeout0(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), singleSource);
    }

    private Single<T> timeout0(long j, TimeUnit timeUnit, Scheduler scheduler, SingleSource<? extends T> singleSource) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleTimeout(this, j, timeUnit, scheduler, singleSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> R to(Function<? super Single<T>, R> function) {
        try {
            return (R) ((Function) ObjectHelper.ColorUtils(function, "convert is null")).apply(this);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    @SchedulerSupport
    @CheckReturnValue
    @Deprecated
    public final Completable toCompletable() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableFromSingle(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable ignoreElement() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new CompletableFromSingle(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> toFlowable() {
        if (this instanceof FuseToFlowable) {
            return ((FuseToFlowable) this).ColorUtilsCompanion();
        }
        return RxJavaPlugins.ColorUtilsCompanion(new SingleToFlowable(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new FutureSingleObserver());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> toMaybe() {
        if (this instanceof FuseToMaybe) {
            return ((FuseToMaybe) this).FlutterError();
        }
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFromSingle(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @CheckReturnValue
    public final Observable<T> toObservable() {
        if (this instanceof FuseToObservable) {
            return ((FuseToObservable) this).FlutterError();
        }
        return RxJavaPlugins.ColorUtils(new SingleToObservable(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> unsubscribeOn(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new SingleUnsubscribeOn(this, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U, R> Single<R> zipWith(SingleSource<U> singleSource, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        return zip(this, singleSource, biFunction);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final TestObserver<T> test() {
        TestObserver<T> testObserver = new TestObserver<>();
        subscribe(testObserver);
        return testObserver;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final TestObserver<T> test(boolean z) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z) {
            testObserver.dispose();
        }
        subscribe(testObserver);
        return testObserver;
    }

    private static <T> Single<T> toSingle(Flowable<T> flowable) {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSingleSingle(flowable, null));
    }
}
