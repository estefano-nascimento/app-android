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
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.internal.operators.flowable.FlowableConcatMapPublisher;
import io.reactivex.internal.operators.flowable.FlowableFlatMapPublisher;
import io.reactivex.internal.operators.maybe.MaybeAmb;
import io.reactivex.internal.operators.maybe.MaybeCache;
import io.reactivex.internal.operators.maybe.MaybeCallbackObserver;
import io.reactivex.internal.operators.maybe.MaybeConcatArray;
import io.reactivex.internal.operators.maybe.MaybeConcatArrayDelayError;
import io.reactivex.internal.operators.maybe.MaybeConcatIterable;
import io.reactivex.internal.operators.maybe.MaybeContains;
import io.reactivex.internal.operators.maybe.MaybeCount;
import io.reactivex.internal.operators.maybe.MaybeCreate;
import io.reactivex.internal.operators.maybe.MaybeDefer;
import io.reactivex.internal.operators.maybe.MaybeDelay;
import io.reactivex.internal.operators.maybe.MaybeDelayOtherPublisher;
import io.reactivex.internal.operators.maybe.MaybeDelaySubscriptionOtherPublisher;
import io.reactivex.internal.operators.maybe.MaybeDetach;
import io.reactivex.internal.operators.maybe.MaybeDoAfterSuccess;
import io.reactivex.internal.operators.maybe.MaybeDoFinally;
import io.reactivex.internal.operators.maybe.MaybeDoOnEvent;
import io.reactivex.internal.operators.maybe.MaybeDoOnTerminate;
import io.reactivex.internal.operators.maybe.MaybeEmpty;
import io.reactivex.internal.operators.maybe.MaybeEqualSingle;
import io.reactivex.internal.operators.maybe.MaybeError;
import io.reactivex.internal.operators.maybe.MaybeErrorCallable;
import io.reactivex.internal.operators.maybe.MaybeFilter;
import io.reactivex.internal.operators.maybe.MaybeFlatMapBiSelector;
import io.reactivex.internal.operators.maybe.MaybeFlatMapCompletable;
import io.reactivex.internal.operators.maybe.MaybeFlatMapIterableFlowable;
import io.reactivex.internal.operators.maybe.MaybeFlatMapIterableObservable;
import io.reactivex.internal.operators.maybe.MaybeFlatMapNotification;
import io.reactivex.internal.operators.maybe.MaybeFlatMapSingle;
import io.reactivex.internal.operators.maybe.MaybeFlatMapSingleElement;
import io.reactivex.internal.operators.maybe.MaybeFlatten;
import io.reactivex.internal.operators.maybe.MaybeFromAction;
import io.reactivex.internal.operators.maybe.MaybeFromCallable;
import io.reactivex.internal.operators.maybe.MaybeFromCompletable;
import io.reactivex.internal.operators.maybe.MaybeFromFuture;
import io.reactivex.internal.operators.maybe.MaybeFromRunnable;
import io.reactivex.internal.operators.maybe.MaybeFromSingle;
import io.reactivex.internal.operators.maybe.MaybeHide;
import io.reactivex.internal.operators.maybe.MaybeIgnoreElementCompletable;
import io.reactivex.internal.operators.maybe.MaybeIsEmptySingle;
import io.reactivex.internal.operators.maybe.MaybeJust;
import io.reactivex.internal.operators.maybe.MaybeLift;
import io.reactivex.internal.operators.maybe.MaybeMap;
import io.reactivex.internal.operators.maybe.MaybeMaterialize;
import io.reactivex.internal.operators.maybe.MaybeMergeArray;
import io.reactivex.internal.operators.maybe.MaybeNever;
import io.reactivex.internal.operators.maybe.MaybeObserveOn;
import io.reactivex.internal.operators.maybe.MaybeOnErrorComplete;
import io.reactivex.internal.operators.maybe.MaybeOnErrorNext;
import io.reactivex.internal.operators.maybe.MaybeOnErrorReturn;
import io.reactivex.internal.operators.maybe.MaybePeek;
import io.reactivex.internal.operators.maybe.MaybeSubscribeOn;
import io.reactivex.internal.operators.maybe.MaybeSwitchIfEmpty;
import io.reactivex.internal.operators.maybe.MaybeSwitchIfEmptySingle;
import io.reactivex.internal.operators.maybe.MaybeTakeUntilMaybe;
import io.reactivex.internal.operators.maybe.MaybeTakeUntilPublisher;
import io.reactivex.internal.operators.maybe.MaybeTimeoutMaybe;
import io.reactivex.internal.operators.maybe.MaybeTimeoutPublisher;
import io.reactivex.internal.operators.maybe.MaybeTimer;
import io.reactivex.internal.operators.maybe.MaybeToFlowable;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.maybe.MaybeToPublisher;
import io.reactivex.internal.operators.maybe.MaybeToSingle;
import io.reactivex.internal.operators.maybe.MaybeUnsafeCreate;
import io.reactivex.internal.operators.maybe.MaybeUnsubscribeOn;
import io.reactivex.internal.operators.maybe.MaybeUsing;
import io.reactivex.internal.operators.maybe.MaybeZipArray;
import io.reactivex.internal.operators.maybe.MaybeZipIterable;
import io.reactivex.internal.operators.mixed.MaybeFlatMapObservable;
import io.reactivex.internal.operators.mixed.MaybeFlatMapPublisher;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes.dex */
public abstract class Maybe<T> implements MaybeSource<T> {
    protected abstract void subscribeActual(MaybeObserver<? super T> maybeObserver);

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> amb(Iterable<? extends MaybeSource<? extends T>> iterable) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeAmb(null, iterable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> ambArray(MaybeSource<? extends T>... maybeSourceArr) {
        if (maybeSourceArr.length == 0) {
            return empty();
        }
        if (maybeSourceArr.length == 1) {
            return wrap(maybeSourceArr[0]);
        }
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeAmb(maybeSourceArr, null));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Iterable<? extends MaybeSource<? extends T>> iterable) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeConcatIterable(iterable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        return concatArray(maybeSource, maybeSource2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2, MaybeSource<? extends T> maybeSource3) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        return concatArray(maybeSource, maybeSource2, maybeSource3);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2, MaybeSource<? extends T> maybeSource3, MaybeSource<? extends T> maybeSource4) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        ObjectHelper.ColorUtils(maybeSource4, "source4 is null");
        return concatArray(maybeSource, maybeSource2, maybeSource3, maybeSource4);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Publisher<? extends MaybeSource<? extends T>> publisher) {
        return concat(publisher, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Publisher<? extends MaybeSource<? extends T>> publisher, int i) {
        ObjectHelper.ColorUtils(publisher, "sources is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMapPublisher(publisher, MaybeToPublisher.ColorUtilsCompanion(), i, ErrorMode.IMMEDIATE));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatArray(MaybeSource<? extends T>... maybeSourceArr) {
        ObjectHelper.ColorUtils(maybeSourceArr, "sources is null");
        if (maybeSourceArr.length == 0) {
            return Flowable.empty();
        }
        if (maybeSourceArr.length == 1) {
            return RxJavaPlugins.ColorUtilsCompanion(new MaybeToFlowable(maybeSourceArr[0]));
        }
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeConcatArray(maybeSourceArr));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatArrayDelayError(MaybeSource<? extends T>... maybeSourceArr) {
        if (maybeSourceArr.length == 0) {
            return Flowable.empty();
        }
        if (maybeSourceArr.length == 1) {
            return RxJavaPlugins.ColorUtilsCompanion(new MaybeToFlowable(maybeSourceArr[0]));
        }
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeConcatArrayDelayError(maybeSourceArr));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatArrayEager(MaybeSource<? extends T>... maybeSourceArr) {
        return Flowable.fromArray(maybeSourceArr).concatMapEager(MaybeToPublisher.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatDelayError(Iterable<? extends MaybeSource<? extends T>> iterable) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return Flowable.fromIterable(iterable).concatMapDelayError(MaybeToPublisher.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatDelayError(Publisher<? extends MaybeSource<? extends T>> publisher) {
        return Flowable.fromPublisher(publisher).concatMapDelayError(MaybeToPublisher.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(Iterable<? extends MaybeSource<? extends T>> iterable) {
        return Flowable.fromIterable(iterable).concatMapEager(MaybeToPublisher.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(Publisher<? extends MaybeSource<? extends T>> publisher) {
        return Flowable.fromPublisher(publisher).concatMapEager(MaybeToPublisher.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> create(MaybeOnSubscribe<T> maybeOnSubscribe) {
        ObjectHelper.ColorUtils(maybeOnSubscribe, "onSubscribe is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeCreate(maybeOnSubscribe));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> defer(Callable<? extends MaybeSource<? extends T>> callable) {
        ObjectHelper.ColorUtils(callable, "maybeSupplier is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeDefer(callable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> empty() {
        return RxJavaPlugins.IsEnabledMessageCompanion((Maybe) MaybeEmpty.ColorUtils);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> error(Throwable th) {
        ObjectHelper.ColorUtils(th, "exception is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeError(th));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> error(Callable<? extends Throwable> callable) {
        ObjectHelper.ColorUtils(callable, "errorSupplier is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeErrorCallable(callable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> fromAction(Action action) {
        ObjectHelper.ColorUtils(action, "run is null");
        return RxJavaPlugins.IsEnabledMessageCompanion((Maybe) new MaybeFromAction(action));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> fromCompletable(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "completableSource is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFromCompletable(completableSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> fromSingle(SingleSource<T> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "singleSource is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFromSingle(singleSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> fromCallable(Callable<? extends T> callable) {
        ObjectHelper.ColorUtils(callable, "callable is null");
        return RxJavaPlugins.IsEnabledMessageCompanion((Maybe) new MaybeFromCallable(callable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> fromFuture(Future<? extends T> future) {
        ObjectHelper.ColorUtils(future, "future is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFromFuture(future, 0L, null));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        ObjectHelper.ColorUtils(future, "future is null");
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFromFuture(future, j, timeUnit));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> fromRunnable(Runnable runnable) {
        ObjectHelper.ColorUtils(runnable, "run is null");
        return RxJavaPlugins.IsEnabledMessageCompanion((Maybe) new MaybeFromRunnable(runnable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> just(T t) {
        ObjectHelper.ColorUtils((Object) t, "item is null");
        return RxJavaPlugins.IsEnabledMessageCompanion((Maybe) new MaybeJust(t));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Iterable<? extends MaybeSource<? extends T>> iterable) {
        return merge(Flowable.fromIterable(iterable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Publisher<? extends MaybeSource<? extends T>> publisher) {
        return merge(publisher, Integer.MAX_VALUE);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Publisher<? extends MaybeSource<? extends T>> publisher, int i) {
        ObjectHelper.ColorUtils(publisher, "source is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFlatMapPublisher(publisher, MaybeToPublisher.ColorUtilsCompanion(), false, i, 1));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> merge(MaybeSource<? extends MaybeSource<? extends T>> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "source is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFlatten(maybeSource, Functions.ColorUtils()));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        return mergeArray(maybeSource, maybeSource2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2, MaybeSource<? extends T> maybeSource3) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        return mergeArray(maybeSource, maybeSource2, maybeSource3);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2, MaybeSource<? extends T> maybeSource3, MaybeSource<? extends T> maybeSource4) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        ObjectHelper.ColorUtils(maybeSource4, "source4 is null");
        return mergeArray(maybeSource, maybeSource2, maybeSource3, maybeSource4);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeArray(MaybeSource<? extends T>... maybeSourceArr) {
        ObjectHelper.ColorUtils(maybeSourceArr, "sources is null");
        if (maybeSourceArr.length == 0) {
            return Flowable.empty();
        }
        if (maybeSourceArr.length == 1) {
            return RxJavaPlugins.ColorUtilsCompanion(new MaybeToFlowable(maybeSourceArr[0]));
        }
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeMergeArray(maybeSourceArr));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeArrayDelayError(MaybeSource<? extends T>... maybeSourceArr) {
        if (maybeSourceArr.length == 0) {
            return Flowable.empty();
        }
        return Flowable.fromArray(maybeSourceArr).flatMap(MaybeToPublisher.ColorUtilsCompanion(), true, maybeSourceArr.length);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Iterable<? extends MaybeSource<? extends T>> iterable) {
        return Flowable.fromIterable(iterable).flatMap(MaybeToPublisher.ColorUtilsCompanion(), true);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Publisher<? extends MaybeSource<? extends T>> publisher) {
        return mergeDelayError(publisher, Integer.MAX_VALUE);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Publisher<? extends MaybeSource<? extends T>> publisher, int i) {
        ObjectHelper.ColorUtils(publisher, "source is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFlatMapPublisher(publisher, MaybeToPublisher.ColorUtilsCompanion(), true, i, 1));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        return mergeArrayDelayError(maybeSource, maybeSource2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2, MaybeSource<? extends T> maybeSource3) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        return mergeArrayDelayError(maybeSource, maybeSource2, maybeSource3);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2, MaybeSource<? extends T> maybeSource3, MaybeSource<? extends T> maybeSource4) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        ObjectHelper.ColorUtils(maybeSource4, "source4 is null");
        return mergeArrayDelayError(maybeSource, maybeSource2, maybeSource3, maybeSource4);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> never() {
        return RxJavaPlugins.IsEnabledMessageCompanion(MaybeNever.IsEnabledMessageCompanion);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<Boolean> sequenceEqual(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2) {
        return sequenceEqual(maybeSource, maybeSource2, ObjectHelper.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Single<Boolean> sequenceEqual(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2, BiPredicate<? super T, ? super T> biPredicate) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(biPredicate, "isEqual is null");
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeEqualSingle(maybeSource, maybeSource2, biPredicate));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Maybe<Long> timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public static Maybe<Long> timer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeTimer(Math.max(0L, j), timeUnit, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> unsafeCreate(MaybeSource<T> maybeSource) {
        if (maybeSource instanceof Maybe) {
            throw new IllegalArgumentException("unsafeCreate(Maybe) should be upgraded");
        }
        ObjectHelper.ColorUtils(maybeSource, "onSubscribe is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeUnsafeCreate(maybeSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T, D> Maybe<T> using(Callable<? extends D> callable, Function<? super D, ? extends MaybeSource<? extends T>> function, Consumer<? super D> consumer) {
        return using(callable, function, consumer, true);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T, D> Maybe<T> using(Callable<? extends D> callable, Function<? super D, ? extends MaybeSource<? extends T>> function, Consumer<? super D> consumer, boolean z) {
        ObjectHelper.ColorUtils(callable, "resourceSupplier is null");
        ObjectHelper.ColorUtils(function, "sourceSupplier is null");
        ObjectHelper.ColorUtils(consumer, "disposer is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeUsing(callable, function, consumer, z));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T> Maybe<T> wrap(MaybeSource<T> maybeSource) {
        if (maybeSource instanceof Maybe) {
            return RxJavaPlugins.IsEnabledMessageCompanion((Maybe) maybeSource);
        }
        ObjectHelper.ColorUtils(maybeSource, "onSubscribe is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeUnsafeCreate(maybeSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T, R> Maybe<R> zip(Iterable<? extends MaybeSource<? extends T>> iterable, Function<? super Object[], ? extends R> function) {
        ObjectHelper.ColorUtils(function, "zipper is null");
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeZipIterable(iterable, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, R> Maybe<R> zip(MaybeSource<? extends T1> maybeSource, MaybeSource<? extends T2> maybeSource2, BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        return zipArray(Functions.FlutterError(biFunction), maybeSource, maybeSource2);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, R> Maybe<R> zip(MaybeSource<? extends T1> maybeSource, MaybeSource<? extends T2> maybeSource2, MaybeSource<? extends T3> maybeSource3, Function3<? super T1, ? super T2, ? super T3, ? extends R> function3) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        return zipArray(Functions.FlutterError(function3), maybeSource, maybeSource2, maybeSource3);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, R> Maybe<R> zip(MaybeSource<? extends T1> maybeSource, MaybeSource<? extends T2> maybeSource2, MaybeSource<? extends T3> maybeSource3, MaybeSource<? extends T4> maybeSource4, Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> function4) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        ObjectHelper.ColorUtils(maybeSource4, "source4 is null");
        return zipArray(Functions.ColorUtils((Function4) function4), maybeSource, maybeSource2, maybeSource3, maybeSource4);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, R> Maybe<R> zip(MaybeSource<? extends T1> maybeSource, MaybeSource<? extends T2> maybeSource2, MaybeSource<? extends T3> maybeSource3, MaybeSource<? extends T4> maybeSource4, MaybeSource<? extends T5> maybeSource5, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> function5) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        ObjectHelper.ColorUtils(maybeSource4, "source4 is null");
        ObjectHelper.ColorUtils(maybeSource5, "source5 is null");
        return zipArray(Functions.IsEnabledMessageCompanion(function5), maybeSource, maybeSource2, maybeSource3, maybeSource4, maybeSource5);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, R> Maybe<R> zip(MaybeSource<? extends T1> maybeSource, MaybeSource<? extends T2> maybeSource2, MaybeSource<? extends T3> maybeSource3, MaybeSource<? extends T4> maybeSource4, MaybeSource<? extends T5> maybeSource5, MaybeSource<? extends T6> maybeSource6, Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> function6) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        ObjectHelper.ColorUtils(maybeSource4, "source4 is null");
        ObjectHelper.ColorUtils(maybeSource5, "source5 is null");
        ObjectHelper.ColorUtils(maybeSource6, "source6 is null");
        return zipArray(Functions.IsEnabledMessage((Function6) function6), maybeSource, maybeSource2, maybeSource3, maybeSource4, maybeSource5, maybeSource6);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, R> Maybe<R> zip(MaybeSource<? extends T1> maybeSource, MaybeSource<? extends T2> maybeSource2, MaybeSource<? extends T3> maybeSource3, MaybeSource<? extends T4> maybeSource4, MaybeSource<? extends T5> maybeSource5, MaybeSource<? extends T6> maybeSource6, MaybeSource<? extends T7> maybeSource7, Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> function7) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        ObjectHelper.ColorUtils(maybeSource4, "source4 is null");
        ObjectHelper.ColorUtils(maybeSource5, "source5 is null");
        ObjectHelper.ColorUtils(maybeSource6, "source6 is null");
        ObjectHelper.ColorUtils(maybeSource7, "source7 is null");
        return zipArray(Functions.FlutterError(function7), maybeSource, maybeSource2, maybeSource3, maybeSource4, maybeSource5, maybeSource6, maybeSource7);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Maybe<R> zip(MaybeSource<? extends T1> maybeSource, MaybeSource<? extends T2> maybeSource2, MaybeSource<? extends T3> maybeSource3, MaybeSource<? extends T4> maybeSource4, MaybeSource<? extends T5> maybeSource5, MaybeSource<? extends T6> maybeSource6, MaybeSource<? extends T7> maybeSource7, MaybeSource<? extends T8> maybeSource8, Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> function8) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        ObjectHelper.ColorUtils(maybeSource4, "source4 is null");
        ObjectHelper.ColorUtils(maybeSource5, "source5 is null");
        ObjectHelper.ColorUtils(maybeSource6, "source6 is null");
        ObjectHelper.ColorUtils(maybeSource7, "source7 is null");
        ObjectHelper.ColorUtils(maybeSource8, "source8 is null");
        return zipArray(Functions.IsEnabledMessage((Function8) function8), maybeSource, maybeSource2, maybeSource3, maybeSource4, maybeSource5, maybeSource6, maybeSource7, maybeSource8);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Maybe<R> zip(MaybeSource<? extends T1> maybeSource, MaybeSource<? extends T2> maybeSource2, MaybeSource<? extends T3> maybeSource3, MaybeSource<? extends T4> maybeSource4, MaybeSource<? extends T5> maybeSource5, MaybeSource<? extends T6> maybeSource6, MaybeSource<? extends T7> maybeSource7, MaybeSource<? extends T8> maybeSource8, MaybeSource<? extends T9> maybeSource9, Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> function9) {
        ObjectHelper.ColorUtils(maybeSource, "source1 is null");
        ObjectHelper.ColorUtils(maybeSource2, "source2 is null");
        ObjectHelper.ColorUtils(maybeSource3, "source3 is null");
        ObjectHelper.ColorUtils(maybeSource4, "source4 is null");
        ObjectHelper.ColorUtils(maybeSource5, "source5 is null");
        ObjectHelper.ColorUtils(maybeSource6, "source6 is null");
        ObjectHelper.ColorUtils(maybeSource7, "source7 is null");
        ObjectHelper.ColorUtils(maybeSource8, "source8 is null");
        ObjectHelper.ColorUtils(maybeSource9, "source9 is null");
        return zipArray(Functions.IsEnabledMessageCompanion(function9), maybeSource, maybeSource2, maybeSource3, maybeSource4, maybeSource5, maybeSource6, maybeSource7, maybeSource8, maybeSource9);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static <T, R> Maybe<R> zipArray(Function<? super Object[], ? extends R> function, MaybeSource<? extends T>... maybeSourceArr) {
        ObjectHelper.ColorUtils(maybeSourceArr, "sources is null");
        if (maybeSourceArr.length == 0) {
            return empty();
        }
        ObjectHelper.ColorUtils(function, "zipper is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeZipArray(maybeSourceArr, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> ambWith(MaybeSource<? extends T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "other is null");
        return ambArray(this, maybeSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> R as(MaybeConverter<T, ? extends R> maybeConverter) {
        return (R) ((MaybeConverter) ObjectHelper.ColorUtils(maybeConverter, "converter is null")).apply(this);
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
    public final T blockingGet(T t) {
        ObjectHelper.ColorUtils((Object) t, "defaultValue is null");
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        return (T) blockingMultiObserver.IsEnabledMessage(t);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> cache() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeCache(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U> Maybe<U> cast(Class<? extends U> cls) {
        ObjectHelper.ColorUtils(cls, "clazz is null");
        return (Maybe<U>) map(Functions.ColorUtils((Class) cls));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Maybe<R> compose(MaybeTransformer<? super T, ? extends R> maybeTransformer) {
        return wrap(((MaybeTransformer) ObjectHelper.ColorUtils(maybeTransformer, "transformer is null")).apply(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Maybe<R> concatMap(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFlatten(this, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> concatWith(MaybeSource<? extends T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "other is null");
        return concat(this, maybeSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<Boolean> contains(Object obj) {
        ObjectHelper.ColorUtils(obj, "item is null");
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeContains(this, obj));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<Long> count() {
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeCount(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> defaultIfEmpty(T t) {
        ObjectHelper.ColorUtils((Object) t, "defaultItem is null");
        return switchIfEmpty(just(t));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> delay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeDelay(this, Math.max(0L, j), timeUnit, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, V> Maybe<T> delay(Publisher<U> publisher) {
        ObjectHelper.ColorUtils(publisher, "delayIndicator is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeDelayOtherPublisher(this, publisher));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Maybe<T> delaySubscription(Publisher<U> publisher) {
        ObjectHelper.ColorUtils(publisher, "subscriptionIndicator is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeDelaySubscriptionOtherPublisher(this, publisher));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> delaySubscription(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delaySubscription(Flowable.timer(j, timeUnit, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> doAfterSuccess(Consumer<? super T> consumer) {
        ObjectHelper.ColorUtils(consumer, "onAfterSuccess is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeDoAfterSuccess(this, consumer));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> doAfterTerminate(Action action) {
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybePeek(this, Functions.IsEnabledMessageCompanion(), Functions.IsEnabledMessageCompanion(), Functions.IsEnabledMessageCompanion(), Functions.ColorUtilsCompanion, (Action) ObjectHelper.ColorUtils(action, "onAfterTerminate is null"), Functions.ColorUtilsCompanion));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> doFinally(Action action) {
        ObjectHelper.ColorUtils(action, "onFinally is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeDoFinally(this, action));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> doOnDispose(Action action) {
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybePeek(this, Functions.IsEnabledMessageCompanion(), Functions.IsEnabledMessageCompanion(), Functions.IsEnabledMessageCompanion(), Functions.ColorUtilsCompanion, Functions.ColorUtilsCompanion, (Action) ObjectHelper.ColorUtils(action, "onDispose is null")));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> doOnComplete(Action action) {
        Consumer consumerIsEnabledMessageCompanion = Functions.IsEnabledMessageCompanion();
        Consumer consumerIsEnabledMessageCompanion2 = Functions.IsEnabledMessageCompanion();
        Consumer consumerIsEnabledMessageCompanion3 = Functions.IsEnabledMessageCompanion();
        Action action2 = (Action) ObjectHelper.ColorUtils(action, "onComplete is null");
        Action action3 = Functions.ColorUtilsCompanion;
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybePeek(this, consumerIsEnabledMessageCompanion, consumerIsEnabledMessageCompanion2, consumerIsEnabledMessageCompanion3, action2, action3, action3));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> doOnError(Consumer<? super Throwable> consumer) {
        Consumer consumerIsEnabledMessageCompanion = Functions.IsEnabledMessageCompanion();
        Consumer consumerIsEnabledMessageCompanion2 = Functions.IsEnabledMessageCompanion();
        Consumer consumer2 = (Consumer) ObjectHelper.ColorUtils(consumer, "onError is null");
        Action action = Functions.ColorUtilsCompanion;
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybePeek(this, consumerIsEnabledMessageCompanion, consumerIsEnabledMessageCompanion2, consumer2, action, action, Functions.ColorUtilsCompanion));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> doOnEvent(BiConsumer<? super T, ? super Throwable> biConsumer) {
        ObjectHelper.ColorUtils(biConsumer, "onEvent is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeDoOnEvent(this, biConsumer));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> doOnSubscribe(Consumer<? super Disposable> consumer) {
        Consumer consumer2 = (Consumer) ObjectHelper.ColorUtils(consumer, "onSubscribe is null");
        Consumer consumerIsEnabledMessageCompanion = Functions.IsEnabledMessageCompanion();
        Consumer consumerIsEnabledMessageCompanion2 = Functions.IsEnabledMessageCompanion();
        Action action = Functions.ColorUtilsCompanion;
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybePeek(this, consumer2, consumerIsEnabledMessageCompanion, consumerIsEnabledMessageCompanion2, action, action, Functions.ColorUtilsCompanion));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> doOnTerminate(Action action) {
        ObjectHelper.ColorUtils(action, "onTerminate is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeDoOnTerminate(this, action));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> doOnSuccess(Consumer<? super T> consumer) {
        Consumer consumerIsEnabledMessageCompanion = Functions.IsEnabledMessageCompanion();
        Consumer consumer2 = (Consumer) ObjectHelper.ColorUtils(consumer, "onSuccess is null");
        Consumer consumerIsEnabledMessageCompanion2 = Functions.IsEnabledMessageCompanion();
        Action action = Functions.ColorUtilsCompanion;
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybePeek(this, consumerIsEnabledMessageCompanion, consumer2, consumerIsEnabledMessageCompanion2, action, action, Functions.ColorUtilsCompanion));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> filter(Predicate<? super T> predicate) {
        ObjectHelper.ColorUtils(predicate, "predicate is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFilter(this, predicate));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Maybe<R> flatMap(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFlatten(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Maybe<R> flatMap(Function<? super T, ? extends MaybeSource<? extends R>> function, Function<? super Throwable, ? extends MaybeSource<? extends R>> function2, Callable<? extends MaybeSource<? extends R>> callable) {
        ObjectHelper.ColorUtils(function, "onSuccessMapper is null");
        ObjectHelper.ColorUtils(function2, "onErrorMapper is null");
        ObjectHelper.ColorUtils(callable, "onCompleteSupplier is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFlatMapNotification(this, function, function2, callable));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U, R> Maybe<R> flatMap(Function<? super T, ? extends MaybeSource<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.ColorUtils(biFunction, "resultSelector is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFlatMapBiSelector(this, function, biFunction));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<U> flattenAsFlowable(Function<? super T, ? extends Iterable<? extends U>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeFlatMapIterableFlowable(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U> Observable<U> flattenAsObservable(Function<? super T, ? extends Iterable<? extends U>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtils(new MaybeFlatMapIterableObservable(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Observable<R> flatMapObservable(Function<? super T, ? extends ObservableSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtils(new MaybeFlatMapObservable(this, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMapPublisher(Function<? super T, ? extends Publisher<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeFlatMapPublisher(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Single<R> flatMapSingle(Function<? super T, ? extends SingleSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeFlatMapSingle(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Maybe<R> flatMapSingleElement(Function<? super T, ? extends SingleSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFlatMapSingleElement(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable flatMapCompletable(Function<? super T, ? extends CompletableSource> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeFlatMapCompletable(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> hide() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeHide(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Completable ignoreElement() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeIgnoreElementCompletable(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<Boolean> isEmpty() {
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeIsEmptySingle(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Maybe<R> lift(MaybeOperator<? extends R, ? super T> maybeOperator) {
        ObjectHelper.ColorUtils(maybeOperator, "lift is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeLift(this, maybeOperator));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> Maybe<R> map(Function<? super T, ? extends R> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeMap(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<Notification<T>> materialize() {
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeMaterialize(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> mergeWith(MaybeSource<? extends T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "other is null");
        return merge(this, maybeSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> observeOn(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeObserveOn(this, scheduler));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @CheckReturnValue
    public final <U> Maybe<U> ofType(Class<U> cls) {
        ObjectHelper.ColorUtils(cls, "clazz is null");
        return filter(Functions.FlutterError(cls)).cast(cls);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <R> R to(Function<? super Maybe<T>, R> function) {
        try {
            return (R) ((Function) ObjectHelper.ColorUtils(function, "convert is null")).apply(this);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> toFlowable() {
        if (this instanceof FuseToFlowable) {
            return ((FuseToFlowable) this).ColorUtilsCompanion();
        }
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeToFlowable(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @CheckReturnValue
    public final Observable<T> toObservable() {
        if (this instanceof FuseToObservable) {
            return ((FuseToObservable) this).FlutterError();
        }
        return RxJavaPlugins.ColorUtils(new MaybeToObservable(this));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> toSingle(T t) {
        ObjectHelper.ColorUtils((Object) t, "defaultValue is null");
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeToSingle(this, t));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> toSingle() {
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeToSingle(this, null));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> onErrorComplete() {
        return onErrorComplete(Functions.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> onErrorComplete(Predicate<? super Throwable> predicate) {
        ObjectHelper.ColorUtils(predicate, "predicate is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeOnErrorComplete(this, predicate));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> onErrorResumeNext(MaybeSource<? extends T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "next is null");
        return onErrorResumeNext(Functions.ColorUtilsCompanion(maybeSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> onErrorResumeNext(Function<? super Throwable, ? extends MaybeSource<? extends T>> function) {
        ObjectHelper.ColorUtils(function, "resumeFunction is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeOnErrorNext(this, function, true));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> onErrorReturn(Function<? super Throwable, ? extends T> function) {
        ObjectHelper.ColorUtils(function, "valueSupplier is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeOnErrorReturn(this, function));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> onErrorReturnItem(T t) {
        ObjectHelper.ColorUtils((Object) t, "item is null");
        return onErrorReturn(Functions.ColorUtilsCompanion(t));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> onExceptionResumeNext(MaybeSource<? extends T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "next is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeOnErrorNext(this, Functions.ColorUtilsCompanion(maybeSource), false));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> onTerminateDetach() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeDetach(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> repeat() {
        return repeat(Long.MAX_VALUE);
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
    public final Flowable<T> repeatUntil(BooleanSupplier booleanSupplier) {
        return toFlowable().repeatUntil(booleanSupplier);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> repeatWhen(Function<? super Flowable<Object>, ? extends Publisher<?>> function) {
        return toFlowable().repeatWhen(function);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> retry() {
        return retry(Long.MAX_VALUE, Functions.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> retry(BiPredicate<? super Integer, ? super Throwable> biPredicate) {
        return toFlowable().retry(biPredicate).singleElement();
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> retry(long j) {
        return retry(j, Functions.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> retry(long j, Predicate<? super Throwable> predicate) {
        return toFlowable().retry(j, predicate).singleElement();
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> retry(Predicate<? super Throwable> predicate) {
        return retry(Long.MAX_VALUE, predicate);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> retryUntil(BooleanSupplier booleanSupplier) {
        ObjectHelper.ColorUtils(booleanSupplier, "stop is null");
        return retry(Long.MAX_VALUE, Functions.ColorUtilsCompanion(booleanSupplier));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> retryWhen(Function<? super Flowable<Throwable>, ? extends Publisher<?>> function) {
        return toFlowable().retryWhen(function).singleElement();
    }

    @SchedulerSupport
    public final Disposable subscribe() {
        return subscribe(Functions.IsEnabledMessageCompanion(), Functions.WakelockPlusApiCompanioncodec2, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer) {
        return subscribe(consumer, Functions.WakelockPlusApiCompanioncodec2, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        return subscribe(consumer, consumer2, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action) {
        ObjectHelper.ColorUtils(consumer, "onSuccess is null");
        ObjectHelper.ColorUtils(consumer2, "onError is null");
        ObjectHelper.ColorUtils(action, "onComplete is null");
        return (Disposable) subscribeWith(new MaybeCallbackObserver(consumer, consumer2, action));
    }

    @Override // io.reactivex.MaybeSource
    @SchedulerSupport
    public final void subscribe(MaybeObserver<? super T> maybeObserver) {
        ObjectHelper.ColorUtils(maybeObserver, "observer is null");
        MaybeObserver<? super T> maybeObserverColorUtils = RxJavaPlugins.ColorUtils(this, maybeObserver);
        ObjectHelper.ColorUtils(maybeObserverColorUtils, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            subscribeActual(maybeObserverColorUtils);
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
    public final Maybe<T> subscribeOn(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeSubscribeOn(this, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <E extends MaybeObserver<? super T>> E subscribeWith(E e) {
        subscribe(e);
        return e;
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> switchIfEmpty(MaybeSource<? extends T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "other is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeSwitchIfEmpty(this, maybeSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Single<T> switchIfEmpty(SingleSource<? extends T> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new MaybeSwitchIfEmptySingle(this, singleSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U> Maybe<T> takeUntil(MaybeSource<U> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "other is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeTakeUntilMaybe(this, maybeSource));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Maybe<T> takeUntil(Publisher<U> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeTakeUntilPublisher(this, publisher));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> timeout(long j, TimeUnit timeUnit) {
        return timeout(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> timeout(long j, TimeUnit timeUnit, MaybeSource<? extends T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "fallback is null");
        return timeout(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), maybeSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler, MaybeSource<? extends T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "fallback is null");
        return timeout(timer(j, timeUnit, scheduler), maybeSource);
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return timeout(timer(j, timeUnit, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U> Maybe<T> timeout(MaybeSource<U> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "timeoutIndicator is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeTimeoutMaybe(this, maybeSource, null));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U> Maybe<T> timeout(MaybeSource<U> maybeSource, MaybeSource<? extends T> maybeSource2) {
        ObjectHelper.ColorUtils(maybeSource, "timeoutIndicator is null");
        ObjectHelper.ColorUtils(maybeSource2, "fallback is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeTimeoutMaybe(this, maybeSource, maybeSource2));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Maybe<T> timeout(Publisher<U> publisher) {
        ObjectHelper.ColorUtils(publisher, "timeoutIndicator is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeTimeoutPublisher(this, publisher, null));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Maybe<T> timeout(Publisher<U> publisher, MaybeSource<? extends T> maybeSource) {
        ObjectHelper.ColorUtils(publisher, "timeoutIndicator is null");
        ObjectHelper.ColorUtils(maybeSource, "fallback is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeTimeoutPublisher(this, publisher, maybeSource));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final Maybe<T> unsubscribeOn(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeUnsubscribeOn(this, scheduler));
    }

    @SchedulerSupport
    @CheckReturnValue
    public final <U, R> Maybe<R> zipWith(MaybeSource<? extends U> maybeSource, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(maybeSource, "other is null");
        return zip(this, maybeSource, biFunction);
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
}
