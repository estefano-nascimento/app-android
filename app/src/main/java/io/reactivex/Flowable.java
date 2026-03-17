package io.reactivex;

import io.ktor.http.LinkHeader;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.flowables.GroupedFlowable;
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
import io.reactivex.functions.LongConsumer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ScalarCallable;
import io.reactivex.internal.operators.flowable.BlockingFlowableIterable;
import io.reactivex.internal.operators.flowable.BlockingFlowableLatest;
import io.reactivex.internal.operators.flowable.BlockingFlowableMostRecent;
import io.reactivex.internal.operators.flowable.BlockingFlowableNext;
import io.reactivex.internal.operators.flowable.FlowableAllSingle;
import io.reactivex.internal.operators.flowable.FlowableAmb;
import io.reactivex.internal.operators.flowable.FlowableAnySingle;
import io.reactivex.internal.operators.flowable.FlowableBlockingSubscribe;
import io.reactivex.internal.operators.flowable.FlowableBuffer;
import io.reactivex.internal.operators.flowable.FlowableBufferBoundary;
import io.reactivex.internal.operators.flowable.FlowableBufferBoundarySupplier;
import io.reactivex.internal.operators.flowable.FlowableBufferExactBoundary;
import io.reactivex.internal.operators.flowable.FlowableBufferTimed;
import io.reactivex.internal.operators.flowable.FlowableCache;
import io.reactivex.internal.operators.flowable.FlowableCollectSingle;
import io.reactivex.internal.operators.flowable.FlowableCombineLatest;
import io.reactivex.internal.operators.flowable.FlowableConcatArray;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEagerPublisher;
import io.reactivex.internal.operators.flowable.FlowableConcatWithCompletable;
import io.reactivex.internal.operators.flowable.FlowableConcatWithMaybe;
import io.reactivex.internal.operators.flowable.FlowableConcatWithSingle;
import io.reactivex.internal.operators.flowable.FlowableCountSingle;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import io.reactivex.internal.operators.flowable.FlowableDebounce;
import io.reactivex.internal.operators.flowable.FlowableDebounceTimed;
import io.reactivex.internal.operators.flowable.FlowableDefer;
import io.reactivex.internal.operators.flowable.FlowableDelay;
import io.reactivex.internal.operators.flowable.FlowableDelaySubscriptionOther;
import io.reactivex.internal.operators.flowable.FlowableDematerialize;
import io.reactivex.internal.operators.flowable.FlowableDetach;
import io.reactivex.internal.operators.flowable.FlowableDistinct;
import io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged;
import io.reactivex.internal.operators.flowable.FlowableDoAfterNext;
import io.reactivex.internal.operators.flowable.FlowableDoFinally;
import io.reactivex.internal.operators.flowable.FlowableDoOnEach;
import io.reactivex.internal.operators.flowable.FlowableDoOnLifecycle;
import io.reactivex.internal.operators.flowable.FlowableElementAtMaybe;
import io.reactivex.internal.operators.flowable.FlowableElementAtSingle;
import io.reactivex.internal.operators.flowable.FlowableEmpty;
import io.reactivex.internal.operators.flowable.FlowableError;
import io.reactivex.internal.operators.flowable.FlowableFilter;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.internal.operators.flowable.FlowableFlatMapCompletableCompletable;
import io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe;
import io.reactivex.internal.operators.flowable.FlowableFlatMapSingle;
import io.reactivex.internal.operators.flowable.FlowableFlattenIterable;
import io.reactivex.internal.operators.flowable.FlowableFromArray;
import io.reactivex.internal.operators.flowable.FlowableFromCallable;
import io.reactivex.internal.operators.flowable.FlowableFromFuture;
import io.reactivex.internal.operators.flowable.FlowableFromIterable;
import io.reactivex.internal.operators.flowable.FlowableFromPublisher;
import io.reactivex.internal.operators.flowable.FlowableGenerate;
import io.reactivex.internal.operators.flowable.FlowableGroupBy;
import io.reactivex.internal.operators.flowable.FlowableGroupJoin;
import io.reactivex.internal.operators.flowable.FlowableHide;
import io.reactivex.internal.operators.flowable.FlowableIgnoreElements;
import io.reactivex.internal.operators.flowable.FlowableIgnoreElementsCompletable;
import io.reactivex.internal.operators.flowable.FlowableInternalHelper;
import io.reactivex.internal.operators.flowable.FlowableInterval;
import io.reactivex.internal.operators.flowable.FlowableIntervalRange;
import io.reactivex.internal.operators.flowable.FlowableJoin;
import io.reactivex.internal.operators.flowable.FlowableJust;
import io.reactivex.internal.operators.flowable.FlowableLastMaybe;
import io.reactivex.internal.operators.flowable.FlowableLastSingle;
import io.reactivex.internal.operators.flowable.FlowableLift;
import io.reactivex.internal.operators.flowable.FlowableLimit;
import io.reactivex.internal.operators.flowable.FlowableMap;
import io.reactivex.internal.operators.flowable.FlowableMapNotification;
import io.reactivex.internal.operators.flowable.FlowableMaterialize;
import io.reactivex.internal.operators.flowable.FlowableMergeWithCompletable;
import io.reactivex.internal.operators.flowable.FlowableMergeWithMaybe;
import io.reactivex.internal.operators.flowable.FlowableMergeWithSingle;
import io.reactivex.internal.operators.flowable.FlowableNever;
import io.reactivex.internal.operators.flowable.FlowableObserveOn;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.internal.operators.flowable.FlowableOnErrorNext;
import io.reactivex.internal.operators.flowable.FlowableOnErrorReturn;
import io.reactivex.internal.operators.flowable.FlowablePublish;
import io.reactivex.internal.operators.flowable.FlowablePublishAlt;
import io.reactivex.internal.operators.flowable.FlowablePublishClassic;
import io.reactivex.internal.operators.flowable.FlowablePublishMulticast;
import io.reactivex.internal.operators.flowable.FlowableRange;
import io.reactivex.internal.operators.flowable.FlowableRangeLong;
import io.reactivex.internal.operators.flowable.FlowableReduceMaybe;
import io.reactivex.internal.operators.flowable.FlowableReduceSeedSingle;
import io.reactivex.internal.operators.flowable.FlowableReduceWithSingle;
import io.reactivex.internal.operators.flowable.FlowableRefCount;
import io.reactivex.internal.operators.flowable.FlowableRepeat;
import io.reactivex.internal.operators.flowable.FlowableRepeatUntil;
import io.reactivex.internal.operators.flowable.FlowableRepeatWhen;
import io.reactivex.internal.operators.flowable.FlowableReplay;
import io.reactivex.internal.operators.flowable.FlowableRetryBiPredicate;
import io.reactivex.internal.operators.flowable.FlowableRetryPredicate;
import io.reactivex.internal.operators.flowable.FlowableRetryWhen;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import io.reactivex.internal.operators.flowable.FlowableSampleTimed;
import io.reactivex.internal.operators.flowable.FlowableScalarXMap;
import io.reactivex.internal.operators.flowable.FlowableScan;
import io.reactivex.internal.operators.flowable.FlowableScanSeed;
import io.reactivex.internal.operators.flowable.FlowableSequenceEqualSingle;
import io.reactivex.internal.operators.flowable.FlowableSerialized;
import io.reactivex.internal.operators.flowable.FlowableSingleMaybe;
import io.reactivex.internal.operators.flowable.FlowableSingleSingle;
import io.reactivex.internal.operators.flowable.FlowableSkip;
import io.reactivex.internal.operators.flowable.FlowableSkipLast;
import io.reactivex.internal.operators.flowable.FlowableSkipLastTimed;
import io.reactivex.internal.operators.flowable.FlowableSkipUntil;
import io.reactivex.internal.operators.flowable.FlowableSkipWhile;
import io.reactivex.internal.operators.flowable.FlowableSubscribeOn;
import io.reactivex.internal.operators.flowable.FlowableSwitchIfEmpty;
import io.reactivex.internal.operators.flowable.FlowableSwitchMap;
import io.reactivex.internal.operators.flowable.FlowableTake;
import io.reactivex.internal.operators.flowable.FlowableTakeLast;
import io.reactivex.internal.operators.flowable.FlowableTakeLastOne;
import io.reactivex.internal.operators.flowable.FlowableTakeLastTimed;
import io.reactivex.internal.operators.flowable.FlowableTakeUntil;
import io.reactivex.internal.operators.flowable.FlowableTakeUntilPredicate;
import io.reactivex.internal.operators.flowable.FlowableTakeWhile;
import io.reactivex.internal.operators.flowable.FlowableThrottleFirstTimed;
import io.reactivex.internal.operators.flowable.FlowableThrottleLatest;
import io.reactivex.internal.operators.flowable.FlowableTimeInterval;
import io.reactivex.internal.operators.flowable.FlowableTimeout;
import io.reactivex.internal.operators.flowable.FlowableTimeoutTimed;
import io.reactivex.internal.operators.flowable.FlowableTimer;
import io.reactivex.internal.operators.flowable.FlowableToListSingle;
import io.reactivex.internal.operators.flowable.FlowableUnsubscribeOn;
import io.reactivex.internal.operators.flowable.FlowableUsing;
import io.reactivex.internal.operators.flowable.FlowableWindow;
import io.reactivex.internal.operators.flowable.FlowableWindowBoundary;
import io.reactivex.internal.operators.flowable.FlowableWindowBoundarySelector;
import io.reactivex.internal.operators.flowable.FlowableWindowBoundarySupplier;
import io.reactivex.internal.operators.flowable.FlowableWindowTimed;
import io.reactivex.internal.operators.flowable.FlowableWithLatestFrom;
import io.reactivex.internal.operators.flowable.FlowableWithLatestFromMany;
import io.reactivex.internal.operators.flowable.FlowableZip;
import io.reactivex.internal.operators.flowable.FlowableZipIterable;
import io.reactivex.internal.operators.mixed.FlowableConcatMapCompletable;
import io.reactivex.internal.operators.mixed.FlowableConcatMapMaybe;
import io.reactivex.internal.operators.mixed.FlowableConcatMapSingle;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapCompletable;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapMaybe;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapSingle;
import io.reactivex.internal.operators.observable.ObservableFromPublisher;
import io.reactivex.internal.schedulers.ImmediateThinScheduler;
import io.reactivex.internal.subscribers.BlockingFirstSubscriber;
import io.reactivex.internal.subscribers.BlockingLastSubscriber;
import io.reactivex.internal.subscribers.ForEachWhileSubscriber;
import io.reactivex.internal.subscribers.FutureSubscriber;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscribers.StrictSubscriber;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.HashMapSupplier;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.schedulers.Timed;
import io.reactivex.subscribers.SafeSubscriber;
import io.reactivex.subscribers.TestSubscriber;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public abstract class Flowable<T> implements Publisher<T> {
    static final int BUFFER_SIZE = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    protected abstract void subscribeActual(Subscriber<? super T> subscriber);

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> amb(Iterable<? extends Publisher<? extends T>> iterable) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableAmb(null, iterable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> ambArray(Publisher<? extends T>... publisherArr) {
        ObjectHelper.ColorUtils(publisherArr, "sources is null");
        int length = publisherArr.length;
        if (length == 0) {
            return empty();
        }
        if (length == 1) {
            return fromPublisher(publisherArr[0]);
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableAmb(publisherArr, null));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> combineLatest(Publisher<? extends T>[] publisherArr, Function<? super Object[], ? extends R> function) {
        return combineLatest(publisherArr, function, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> combineLatest(Function<? super Object[], ? extends R> function, Publisher<? extends T>... publisherArr) {
        return combineLatest(publisherArr, function, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> combineLatest(Publisher<? extends T>[] publisherArr, Function<? super Object[], ? extends R> function, int i) {
        ObjectHelper.ColorUtils(publisherArr, "sources is null");
        if (publisherArr.length == 0) {
            return empty();
        }
        ObjectHelper.ColorUtils(function, "combiner is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableCombineLatest((Publisher[]) publisherArr, (Function) function, i, false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> combineLatest(Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function) {
        return combineLatest(iterable, function, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> combineLatest(Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        ObjectHelper.ColorUtils(function, "combiner is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableCombineLatest((Iterable) iterable, (Function) function, i, false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> combineLatestDelayError(Publisher<? extends T>[] publisherArr, Function<? super Object[], ? extends R> function) {
        return combineLatestDelayError(publisherArr, function, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> combineLatestDelayError(Function<? super Object[], ? extends R> function, Publisher<? extends T>... publisherArr) {
        return combineLatestDelayError(publisherArr, function, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> combineLatestDelayError(Function<? super Object[], ? extends R> function, int i, Publisher<? extends T>... publisherArr) {
        return combineLatestDelayError(publisherArr, function, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> combineLatestDelayError(Publisher<? extends T>[] publisherArr, Function<? super Object[], ? extends R> function, int i) {
        ObjectHelper.ColorUtils(publisherArr, "sources is null");
        ObjectHelper.ColorUtils(function, "combiner is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        if (publisherArr.length == 0) {
            return empty();
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableCombineLatest((Publisher[]) publisherArr, (Function) function, i, true));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> combineLatestDelayError(Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function) {
        return combineLatestDelayError(iterable, function, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> combineLatestDelayError(Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        ObjectHelper.ColorUtils(function, "combiner is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableCombineLatest((Iterable) iterable, (Function) function, i, true));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, R> Flowable<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        return combineLatest(Functions.FlutterError(biFunction), publisher, publisher2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, R> Flowable<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Function3<? super T1, ? super T2, ? super T3, ? extends R> function3) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        return combineLatest(Functions.FlutterError(function3), publisher, publisher2, publisher3);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, R> Flowable<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> function4) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        return combineLatest(Functions.ColorUtils((Function4) function4), publisher, publisher2, publisher3, publisher4);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, R> Flowable<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> function5) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        ObjectHelper.ColorUtils(publisher5, "source5 is null");
        return combineLatest(Functions.IsEnabledMessageCompanion(function5), publisher, publisher2, publisher3, publisher4, publisher5);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, R> Flowable<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> function6) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        ObjectHelper.ColorUtils(publisher5, "source5 is null");
        ObjectHelper.ColorUtils(publisher6, "source6 is null");
        return combineLatest(Functions.IsEnabledMessage((Function6) function6), publisher, publisher2, publisher3, publisher4, publisher5, publisher6);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, R> Flowable<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> function7) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        ObjectHelper.ColorUtils(publisher5, "source5 is null");
        ObjectHelper.ColorUtils(publisher6, "source6 is null");
        ObjectHelper.ColorUtils(publisher7, "source7 is null");
        return combineLatest(Functions.FlutterError(function7), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Flowable<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, Publisher<? extends T8> publisher8, Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> function8) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        ObjectHelper.ColorUtils(publisher5, "source5 is null");
        ObjectHelper.ColorUtils(publisher6, "source6 is null");
        ObjectHelper.ColorUtils(publisher7, "source7 is null");
        ObjectHelper.ColorUtils(publisher8, "source8 is null");
        return combineLatest(Functions.IsEnabledMessage((Function8) function8), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7, publisher8);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Flowable<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, Publisher<? extends T8> publisher8, Publisher<? extends T9> publisher9, Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> function9) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        ObjectHelper.ColorUtils(publisher5, "source5 is null");
        ObjectHelper.ColorUtils(publisher6, "source6 is null");
        ObjectHelper.ColorUtils(publisher7, "source7 is null");
        ObjectHelper.ColorUtils(publisher8, "source8 is null");
        ObjectHelper.ColorUtils(publisher9, "source9 is null");
        return combineLatest(Functions.IsEnabledMessageCompanion(function9), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7, publisher8, publisher9);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Iterable<? extends Publisher<? extends T>> iterable) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(Functions.ColorUtils(), 2, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Publisher<? extends Publisher<? extends T>> publisher) {
        return concat(publisher, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Publisher<? extends Publisher<? extends T>> publisher, int i) {
        return fromPublisher(publisher).concatMap(Functions.ColorUtils(), i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        return concatArray(publisher, publisher2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        return concatArray(publisher, publisher2, publisher3);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concat(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3, Publisher<? extends T> publisher4) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        return concatArray(publisher, publisher2, publisher3, publisher4);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatArray(Publisher<? extends T>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        if (publisherArr.length == 1) {
            return fromPublisher(publisherArr[0]);
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatArray(publisherArr, false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatArrayDelayError(Publisher<? extends T>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        if (publisherArr.length == 1) {
            return fromPublisher(publisherArr[0]);
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatArray(publisherArr, true));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatArrayEager(Publisher<? extends T>... publisherArr) {
        return concatArrayEager(bufferSize(), bufferSize(), publisherArr);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatArrayEager(int i, int i2, Publisher<? extends T>... publisherArr) {
        ObjectHelper.ColorUtils(publisherArr, "sources is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        ObjectHelper.IsEnabledMessageCompanion(i2, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMapEager(new FlowableFromArray(publisherArr), Functions.ColorUtils(), i, i2, ErrorMode.IMMEDIATE));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatArrayEagerDelayError(Publisher<? extends T>... publisherArr) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), publisherArr);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatArrayEagerDelayError(int i, int i2, Publisher<? extends T>... publisherArr) {
        return fromArray(publisherArr).concatMapEagerDelayError(Functions.ColorUtils(), i, i2, true);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatDelayError(Iterable<? extends Publisher<? extends T>> iterable) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(Functions.ColorUtils());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatDelayError(Publisher<? extends Publisher<? extends T>> publisher) {
        return concatDelayError(publisher, bufferSize(), true);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatDelayError(Publisher<? extends Publisher<? extends T>> publisher, int i, boolean z) {
        return fromPublisher(publisher).concatMapDelayError(Functions.ColorUtils(), i, z);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(Publisher<? extends Publisher<? extends T>> publisher) {
        return concatEager(publisher, bufferSize(), bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(Publisher<? extends Publisher<? extends T>> publisher, int i, int i2) {
        ObjectHelper.ColorUtils(publisher, "sources is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        ObjectHelper.IsEnabledMessageCompanion(i2, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMapEagerPublisher(publisher, Functions.ColorUtils(), i, i2, ErrorMode.IMMEDIATE));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(Iterable<? extends Publisher<? extends T>> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(Iterable<? extends Publisher<? extends T>> iterable, int i, int i2) {
        ObjectHelper.ColorUtils(iterable, "sources is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        ObjectHelper.IsEnabledMessageCompanion(i2, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMapEager(new FlowableFromIterable(iterable), Functions.ColorUtils(), i, i2, ErrorMode.IMMEDIATE));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> create(FlowableOnSubscribe<T> flowableOnSubscribe, BackpressureStrategy backpressureStrategy) {
        ObjectHelper.ColorUtils(flowableOnSubscribe, "source is null");
        ObjectHelper.ColorUtils(backpressureStrategy, "mode is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableCreate(flowableOnSubscribe, backpressureStrategy));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> defer(Callable<? extends Publisher<? extends T>> callable) {
        ObjectHelper.ColorUtils(callable, "supplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDefer(callable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> empty() {
        return RxJavaPlugins.ColorUtilsCompanion(FlowableEmpty.ColorUtils);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> error(Callable<? extends Throwable> callable) {
        ObjectHelper.ColorUtils(callable, "supplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableError(callable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> error(Throwable th) {
        ObjectHelper.ColorUtils(th, "throwable is null");
        return error((Callable<? extends Throwable>) Functions.IsEnabledMessage(th));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> fromArray(T... tArr) {
        ObjectHelper.ColorUtils(tArr, "items is null");
        if (tArr.length == 0) {
            return empty();
        }
        if (tArr.length == 1) {
            return just(tArr[0]);
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFromArray(tArr));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> fromCallable(Callable<? extends T> callable) {
        ObjectHelper.ColorUtils(callable, "supplier is null");
        return RxJavaPlugins.ColorUtilsCompanion((Flowable) new FlowableFromCallable(callable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> fromFuture(Future<? extends T> future) {
        ObjectHelper.ColorUtils(future, "future is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFromFuture(future, 0L, null));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        ObjectHelper.ColorUtils(future, "future is null");
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFromFuture(future, j, timeUnit));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return fromFuture(future, j, timeUnit).subscribeOn(scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> fromFuture(Future<? extends T> future, Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return fromFuture(future).subscribeOn(scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> fromIterable(Iterable<? extends T> iterable) {
        ObjectHelper.ColorUtils(iterable, "source is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFromIterable(iterable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> fromPublisher(Publisher<? extends T> publisher) {
        if (publisher instanceof Flowable) {
            return RxJavaPlugins.ColorUtilsCompanion((Flowable) publisher);
        }
        ObjectHelper.ColorUtils(publisher, "source is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFromPublisher(publisher));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> generate(Consumer<Emitter<T>> consumer) {
        ObjectHelper.ColorUtils(consumer, "generator is null");
        return generate(Functions.WakelockPlusApi(), FlowableInternalHelper.FlutterError(consumer), Functions.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, S> Flowable<T> generate(Callable<S> callable, BiConsumer<S, Emitter<T>> biConsumer) {
        ObjectHelper.ColorUtils(biConsumer, "generator is null");
        return generate(callable, FlowableInternalHelper.ColorUtilsCompanion(biConsumer), Functions.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, S> Flowable<T> generate(Callable<S> callable, BiConsumer<S, Emitter<T>> biConsumer, Consumer<? super S> consumer) {
        ObjectHelper.ColorUtils(biConsumer, "generator is null");
        return generate(callable, FlowableInternalHelper.ColorUtilsCompanion(biConsumer), consumer);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, S> Flowable<T> generate(Callable<S> callable, BiFunction<S, Emitter<T>, S> biFunction) {
        return generate(callable, biFunction, Functions.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, S> Flowable<T> generate(Callable<S> callable, BiFunction<S, Emitter<T>, S> biFunction, Consumer<? super S> consumer) {
        ObjectHelper.ColorUtils(callable, "initialState is null");
        ObjectHelper.ColorUtils(biFunction, "generator is null");
        ObjectHelper.ColorUtils(consumer, "disposeState is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableGenerate(callable, biFunction, consumer));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Flowable<Long> interval(long j, long j2, TimeUnit timeUnit) {
        return interval(j, j2, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Flowable<Long> interval(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Flowable<Long> interval(long j, TimeUnit timeUnit) {
        return interval(j, j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Flowable<Long> interval(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return interval(j, j, timeUnit, scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Flowable<Long> intervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit) {
        return intervalRange(j, j2, j3, j4, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Flowable<Long> intervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, Scheduler scheduler) {
        if (j2 < 0) {
            StringBuilder sb = new StringBuilder("count >= 0 required but it was ");
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (j2 == 0) {
            return empty().delay(j3, timeUnit, scheduler);
        }
        long j5 = j + (j2 - 1);
        if (j > 0 && j5 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableIntervalRange(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> just(T t) {
        ObjectHelper.ColorUtils((Object) t, "item is null");
        return RxJavaPlugins.ColorUtilsCompanion((Flowable) new FlowableJust(t));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> just(T t, T t2) {
        ObjectHelper.ColorUtils((Object) t, "item1 is null");
        ObjectHelper.ColorUtils((Object) t2, "item2 is null");
        return fromArray(t, t2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> just(T t, T t2, T t3) {
        ObjectHelper.ColorUtils((Object) t, "item1 is null");
        ObjectHelper.ColorUtils((Object) t2, "item2 is null");
        ObjectHelper.ColorUtils((Object) t3, "item3 is null");
        return fromArray(t, t2, t3);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> just(T t, T t2, T t3, T t4) {
        ObjectHelper.ColorUtils((Object) t, "item1 is null");
        ObjectHelper.ColorUtils((Object) t2, "item2 is null");
        ObjectHelper.ColorUtils((Object) t3, "item3 is null");
        ObjectHelper.ColorUtils((Object) t4, "item4 is null");
        return fromArray(t, t2, t3, t4);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> just(T t, T t2, T t3, T t4, T t5) {
        ObjectHelper.ColorUtils((Object) t, "item1 is null");
        ObjectHelper.ColorUtils((Object) t2, "item2 is null");
        ObjectHelper.ColorUtils((Object) t3, "item3 is null");
        ObjectHelper.ColorUtils((Object) t4, "item4 is null");
        ObjectHelper.ColorUtils((Object) t5, "item5 is null");
        return fromArray(t, t2, t3, t4, t5);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> just(T t, T t2, T t3, T t4, T t5, T t6) {
        ObjectHelper.ColorUtils((Object) t, "item1 is null");
        ObjectHelper.ColorUtils((Object) t2, "item2 is null");
        ObjectHelper.ColorUtils((Object) t3, "item3 is null");
        ObjectHelper.ColorUtils((Object) t4, "item4 is null");
        ObjectHelper.ColorUtils((Object) t5, "item5 is null");
        ObjectHelper.ColorUtils((Object) t6, "item6 is null");
        return fromArray(t, t2, t3, t4, t5, t6);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7) {
        ObjectHelper.ColorUtils((Object) t, "item1 is null");
        ObjectHelper.ColorUtils((Object) t2, "item2 is null");
        ObjectHelper.ColorUtils((Object) t3, "item3 is null");
        ObjectHelper.ColorUtils((Object) t4, "item4 is null");
        ObjectHelper.ColorUtils((Object) t5, "item5 is null");
        ObjectHelper.ColorUtils((Object) t6, "item6 is null");
        ObjectHelper.ColorUtils((Object) t7, "item7 is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8) {
        ObjectHelper.ColorUtils((Object) t, "item1 is null");
        ObjectHelper.ColorUtils((Object) t2, "item2 is null");
        ObjectHelper.ColorUtils((Object) t3, "item3 is null");
        ObjectHelper.ColorUtils((Object) t4, "item4 is null");
        ObjectHelper.ColorUtils((Object) t5, "item5 is null");
        ObjectHelper.ColorUtils((Object) t6, "item6 is null");
        ObjectHelper.ColorUtils((Object) t7, "item7 is null");
        ObjectHelper.ColorUtils((Object) t8, "item8 is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7, t8);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9) {
        ObjectHelper.ColorUtils((Object) t, "item1 is null");
        ObjectHelper.ColorUtils((Object) t2, "item2 is null");
        ObjectHelper.ColorUtils((Object) t3, "item3 is null");
        ObjectHelper.ColorUtils((Object) t4, "item4 is null");
        ObjectHelper.ColorUtils((Object) t5, "item5 is null");
        ObjectHelper.ColorUtils((Object) t6, "item6 is null");
        ObjectHelper.ColorUtils((Object) t7, "item7 is null");
        ObjectHelper.ColorUtils((Object) t8, "item8 is null");
        ObjectHelper.ColorUtils((Object) t9, "item9 is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7, t8, t9);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9, T t10) {
        ObjectHelper.ColorUtils((Object) t, "item1 is null");
        ObjectHelper.ColorUtils((Object) t2, "item2 is null");
        ObjectHelper.ColorUtils((Object) t3, "item3 is null");
        ObjectHelper.ColorUtils((Object) t4, "item4 is null");
        ObjectHelper.ColorUtils((Object) t5, "item5 is null");
        ObjectHelper.ColorUtils((Object) t6, "item6 is null");
        ObjectHelper.ColorUtils((Object) t7, "item7 is null");
        ObjectHelper.ColorUtils((Object) t8, "item8 is null");
        ObjectHelper.ColorUtils((Object) t9, "item9 is null");
        ObjectHelper.ColorUtils((Object) t10, "item10 is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7, t8, t9, t10);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Iterable<? extends Publisher<? extends T>> iterable, int i, int i2) {
        return fromIterable(iterable).flatMap(Functions.ColorUtils(), false, i, i2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeArray(int i, int i2, Publisher<? extends T>... publisherArr) {
        return fromArray(publisherArr).flatMap(Functions.ColorUtils(), false, i, i2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Iterable<? extends Publisher<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.ColorUtils());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Iterable<? extends Publisher<? extends T>> iterable, int i) {
        return fromIterable(iterable).flatMap(Functions.ColorUtils(), i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Publisher<? extends Publisher<? extends T>> publisher) {
        return merge(publisher, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Publisher<? extends Publisher<? extends T>> publisher, int i) {
        return fromPublisher(publisher).flatMap(Functions.ColorUtils(), i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeArray(Publisher<? extends T>... publisherArr) {
        return fromArray(publisherArr).flatMap(Functions.ColorUtils(), publisherArr.length);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        return fromArray(publisher, publisher2).flatMap(Functions.ColorUtils(), false, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        return fromArray(publisher, publisher2, publisher3).flatMap(Functions.ColorUtils(), false, 3);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> merge(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3, Publisher<? extends T> publisher4) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        return fromArray(publisher, publisher2, publisher3, publisher4).flatMap(Functions.ColorUtils(), false, 4);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Iterable<? extends Publisher<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.ColorUtils(), true);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Iterable<? extends Publisher<? extends T>> iterable, int i, int i2) {
        return fromIterable(iterable).flatMap(Functions.ColorUtils(), true, i, i2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeArrayDelayError(int i, int i2, Publisher<? extends T>... publisherArr) {
        return fromArray(publisherArr).flatMap(Functions.ColorUtils(), true, i, i2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Iterable<? extends Publisher<? extends T>> iterable, int i) {
        return fromIterable(iterable).flatMap(Functions.ColorUtils(), true, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Publisher<? extends Publisher<? extends T>> publisher) {
        return mergeDelayError(publisher, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Publisher<? extends Publisher<? extends T>> publisher, int i) {
        return fromPublisher(publisher).flatMap(Functions.ColorUtils(), true, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeArrayDelayError(Publisher<? extends T>... publisherArr) {
        return fromArray(publisherArr).flatMap(Functions.ColorUtils(), true, publisherArr.length);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        return fromArray(publisher, publisher2).flatMap(Functions.ColorUtils(), true, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        return fromArray(publisher, publisher2, publisher3).flatMap(Functions.ColorUtils(), true, 3);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3, Publisher<? extends T> publisher4) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        return fromArray(publisher, publisher2, publisher3, publisher4).flatMap(Functions.ColorUtils(), true, 4);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> never() {
        return RxJavaPlugins.ColorUtilsCompanion(FlowableNever.FlutterError);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Flowable<Integer> range(int i, int i2) {
        if (i2 < 0) {
            StringBuilder sb = new StringBuilder("count >= 0 required but it was ");
            sb.append(i2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i2 == 0) {
            return empty();
        }
        if (i2 == 1) {
            return just(Integer.valueOf(i));
        }
        if (((long) i) + ((long) (i2 - 1)) > 2147483647L) {
            throw new IllegalArgumentException("Integer overflow");
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableRange(i, i2));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Flowable<Long> rangeLong(long j, long j2) {
        if (j2 < 0) {
            StringBuilder sb = new StringBuilder("count >= 0 required but it was ");
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (j2 == 0) {
            return empty();
        }
        if (j2 == 1) {
            return just(Long.valueOf(j));
        }
        if (j > 0 && (j2 - 1) + j < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableRangeLong(j, j2));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Single<Boolean> sequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
        return sequenceEqual(publisher, publisher2, ObjectHelper.IsEnabledMessageCompanion(), bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Single<Boolean> sequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, BiPredicate<? super T, ? super T> biPredicate) {
        return sequenceEqual(publisher, publisher2, biPredicate, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Single<Boolean> sequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, BiPredicate<? super T, ? super T> biPredicate, int i) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(biPredicate, "isEqual is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSequenceEqualSingle(publisher, publisher2, biPredicate, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Single<Boolean> sequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, int i) {
        return sequenceEqual(publisher, publisher2, ObjectHelper.IsEnabledMessageCompanion(), i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> switchOnNext(Publisher<? extends Publisher<? extends T>> publisher, int i) {
        return fromPublisher(publisher).switchMap(Functions.ColorUtils(), i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> switchOnNext(Publisher<? extends Publisher<? extends T>> publisher) {
        return fromPublisher(publisher).switchMap(Functions.ColorUtils());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> switchOnNextDelayError(Publisher<? extends Publisher<? extends T>> publisher) {
        return switchOnNextDelayError(publisher, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> switchOnNextDelayError(Publisher<? extends Publisher<? extends T>> publisher, int i) {
        return fromPublisher(publisher).switchMapDelayError(Functions.ColorUtils(), i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Flowable<Long> timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static Flowable<Long> timer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableTimer(Math.max(0L, j), timeUnit, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T> Flowable<T> unsafeCreate(Publisher<T> publisher) {
        ObjectHelper.ColorUtils(publisher, "onSubscribe is null");
        if (publisher instanceof Flowable) {
            throw new IllegalArgumentException("unsafeCreate(Flowable) should be upgraded");
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFromPublisher(publisher));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, D> Flowable<T> using(Callable<? extends D> callable, Function<? super D, ? extends Publisher<? extends T>> function, Consumer<? super D> consumer) {
        return using(callable, function, consumer, true);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, D> Flowable<T> using(Callable<? extends D> callable, Function<? super D, ? extends Publisher<? extends T>> function, Consumer<? super D> consumer, boolean z) {
        ObjectHelper.ColorUtils(callable, "resourceSupplier is null");
        ObjectHelper.ColorUtils(function, "sourceSupplier is null");
        ObjectHelper.ColorUtils(consumer, "resourceDisposer is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableUsing(callable, function, consumer, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> zip(Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function) {
        ObjectHelper.ColorUtils(function, "zipper is null");
        ObjectHelper.ColorUtils(iterable, "sources is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableZip(null, iterable, function, bufferSize(), false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> zip(Publisher<? extends Publisher<? extends T>> publisher, Function<? super Object[], ? extends R> function) {
        ObjectHelper.ColorUtils(function, "zipper is null");
        return fromPublisher(publisher).toList().flatMapPublisher(FlowableInternalHelper.IsEnabledMessage(function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, R> Flowable<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        return zipArray(Functions.FlutterError(biFunction), false, bufferSize(), publisher, publisher2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, R> Flowable<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, BiFunction<? super T1, ? super T2, ? extends R> biFunction, boolean z) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        return zipArray(Functions.FlutterError(biFunction), z, bufferSize(), publisher, publisher2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, R> Flowable<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, BiFunction<? super T1, ? super T2, ? extends R> biFunction, boolean z, int i) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        return zipArray(Functions.FlutterError(biFunction), z, i, publisher, publisher2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, R> Flowable<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Function3<? super T1, ? super T2, ? super T3, ? extends R> function3) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        return zipArray(Functions.FlutterError(function3), false, bufferSize(), publisher, publisher2, publisher3);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, R> Flowable<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> function4) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        return zipArray(Functions.ColorUtils((Function4) function4), false, bufferSize(), publisher, publisher2, publisher3, publisher4);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, R> Flowable<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> function5) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        ObjectHelper.ColorUtils(publisher5, "source5 is null");
        return zipArray(Functions.IsEnabledMessageCompanion(function5), false, bufferSize(), publisher, publisher2, publisher3, publisher4, publisher5);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, R> Flowable<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> function6) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        ObjectHelper.ColorUtils(publisher5, "source5 is null");
        ObjectHelper.ColorUtils(publisher6, "source6 is null");
        return zipArray(Functions.IsEnabledMessage((Function6) function6), false, bufferSize(), publisher, publisher2, publisher3, publisher4, publisher5, publisher6);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, R> Flowable<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> function7) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        ObjectHelper.ColorUtils(publisher5, "source5 is null");
        ObjectHelper.ColorUtils(publisher6, "source6 is null");
        ObjectHelper.ColorUtils(publisher7, "source7 is null");
        return zipArray(Functions.FlutterError(function7), false, bufferSize(), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Flowable<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, Publisher<? extends T8> publisher8, Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> function8) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        ObjectHelper.ColorUtils(publisher5, "source5 is null");
        ObjectHelper.ColorUtils(publisher6, "source6 is null");
        ObjectHelper.ColorUtils(publisher7, "source7 is null");
        ObjectHelper.ColorUtils(publisher8, "source8 is null");
        return zipArray(Functions.IsEnabledMessage((Function8) function8), false, bufferSize(), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7, publisher8);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Flowable<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, Publisher<? extends T8> publisher8, Publisher<? extends T9> publisher9, Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> function9) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        ObjectHelper.ColorUtils(publisher5, "source5 is null");
        ObjectHelper.ColorUtils(publisher6, "source6 is null");
        ObjectHelper.ColorUtils(publisher7, "source7 is null");
        ObjectHelper.ColorUtils(publisher8, "source8 is null");
        ObjectHelper.ColorUtils(publisher9, "source9 is null");
        return zipArray(Functions.IsEnabledMessageCompanion(function9), false, bufferSize(), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7, publisher8, publisher9);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> zipArray(Function<? super Object[], ? extends R> function, boolean z, int i, Publisher<? extends T>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        ObjectHelper.ColorUtils(function, "zipper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableZip(publisherArr, null, function, i, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static <T, R> Flowable<R> zipIterable(Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function, boolean z, int i) {
        ObjectHelper.ColorUtils(function, "zipper is null");
        ObjectHelper.ColorUtils(iterable, "sources is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableZip(null, iterable, function, i, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<Boolean> all(Predicate<? super T> predicate) {
        ObjectHelper.ColorUtils(predicate, "predicate is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableAllSingle(this, predicate));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> ambWith(Publisher<? extends T> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return ambArray(this, publisher);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<Boolean> any(Predicate<? super T> predicate) {
        ObjectHelper.ColorUtils(predicate, "predicate is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableAnySingle(this, predicate));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> R as(FlowableConverter<T, ? extends R> flowableConverter) {
        return (R) ((FlowableConverter) ObjectHelper.ColorUtils(flowableConverter, "converter is null")).apply(this);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final T blockingFirst() {
        BlockingFirstSubscriber blockingFirstSubscriber = new BlockingFirstSubscriber();
        subscribe((FlowableSubscriber) blockingFirstSubscriber);
        T tFlutterError = blockingFirstSubscriber.FlutterError();
        if (tFlutterError != null) {
            return tFlutterError;
        }
        throw new NoSuchElementException();
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final T blockingFirst(T t) {
        BlockingFirstSubscriber blockingFirstSubscriber = new BlockingFirstSubscriber();
        subscribe((FlowableSubscriber) blockingFirstSubscriber);
        T tFlutterError = blockingFirstSubscriber.FlutterError();
        return tFlutterError != null ? tFlutterError : t;
    }

    @SchedulerSupport
    @BackpressureSupport
    public final void blockingForEach(Consumer<? super T> consumer) {
        Iterator<T> it = blockingIterable().iterator();
        while (it.hasNext()) {
            try {
                consumer.accept(it.next());
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                ((Disposable) it).dispose();
                throw ExceptionHelper.ColorUtilsCompanion(th);
            }
        }
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Iterable<T> blockingIterable(int i) {
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return new BlockingFlowableIterable(this, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final T blockingLast() {
        BlockingLastSubscriber blockingLastSubscriber = new BlockingLastSubscriber();
        subscribe((FlowableSubscriber) blockingLastSubscriber);
        T tFlutterError = blockingLastSubscriber.FlutterError();
        if (tFlutterError != null) {
            return tFlutterError;
        }
        throw new NoSuchElementException();
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final T blockingLast(T t) {
        BlockingLastSubscriber blockingLastSubscriber = new BlockingLastSubscriber();
        subscribe((FlowableSubscriber) blockingLastSubscriber);
        T tFlutterError = blockingLastSubscriber.FlutterError();
        return tFlutterError != null ? tFlutterError : t;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Iterable<T> blockingLatest() {
        return new BlockingFlowableLatest(this);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Iterable<T> blockingMostRecent(T t) {
        return new BlockingFlowableMostRecent(this, t);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Iterable<T> blockingNext() {
        return new BlockingFlowableNext(this);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final T blockingSingle() {
        return singleOrError().blockingGet();
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final T blockingSingle(T t) {
        return single(t).blockingGet();
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new FutureSubscriber());
    }

    @SchedulerSupport
    @BackpressureSupport
    public final void blockingSubscribe() {
        FlowableBlockingSubscribe.ColorUtils(this);
    }

    @SchedulerSupport
    @BackpressureSupport
    public final void blockingSubscribe(Consumer<? super T> consumer) {
        FlowableBlockingSubscribe.ColorUtilsCompanion(this, consumer, Functions.WakelockPlusApiCompanioncodec2, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @BackpressureSupport
    public final void blockingSubscribe(Consumer<? super T> consumer, int i) {
        FlowableBlockingSubscribe.FlutterError(this, consumer, Functions.WakelockPlusApiCompanioncodec2, Functions.ColorUtilsCompanion, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    public final void blockingSubscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        FlowableBlockingSubscribe.ColorUtilsCompanion(this, consumer, consumer2, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @BackpressureSupport
    public final void blockingSubscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, int i) {
        FlowableBlockingSubscribe.FlutterError(this, consumer, consumer2, Functions.ColorUtilsCompanion, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    public final void blockingSubscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action) {
        FlowableBlockingSubscribe.ColorUtilsCompanion(this, consumer, consumer2, action);
    }

    @SchedulerSupport
    @BackpressureSupport
    public final void blockingSubscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, int i) {
        FlowableBlockingSubscribe.FlutterError(this, consumer, consumer2, action, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    public final void blockingSubscribe(Subscriber<? super T> subscriber) {
        FlowableBlockingSubscribe.FlutterError(this, subscriber);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<List<T>> buffer(int i) {
        return buffer(i, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<List<T>> buffer(int i, int i2) {
        return (Flowable<List<T>>) buffer(i, i2, ArrayListSupplier.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U extends Collection<? super T>> Flowable<U> buffer(int i, int i2, Callable<U> callable) {
        ObjectHelper.IsEnabledMessageCompanion(i, "count");
        ObjectHelper.IsEnabledMessageCompanion(i2, "skip");
        ObjectHelper.ColorUtils(callable, "bufferSupplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableBuffer(this, i, i2, callable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U extends Collection<? super T>> Flowable<U> buffer(int i, Callable<U> callable) {
        return buffer(i, i, callable);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<List<T>> buffer(long j, long j2, TimeUnit timeUnit) {
        return (Flowable<List<T>>) buffer(j, j2, timeUnit, Schedulers.IsEnabledMessageCompanion(), ArrayListSupplier.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<List<T>> buffer(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        return (Flowable<List<T>>) buffer(j, j2, timeUnit, scheduler, ArrayListSupplier.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U extends Collection<? super T>> Flowable<U> buffer(long j, long j2, TimeUnit timeUnit, Scheduler scheduler, Callable<U> callable) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        ObjectHelper.ColorUtils(callable, "bufferSupplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableBufferTimed(this, j, j2, timeUnit, scheduler, callable, Integer.MAX_VALUE, false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<List<T>> buffer(long j, TimeUnit timeUnit) {
        return buffer(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), Integer.MAX_VALUE);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<List<T>> buffer(long j, TimeUnit timeUnit, int i) {
        return buffer(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<List<T>> buffer(long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return (Flowable<List<T>>) buffer(j, timeUnit, scheduler, i, ArrayListSupplier.ColorUtilsCompanion(), false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U extends Collection<? super T>> Flowable<U> buffer(long j, TimeUnit timeUnit, Scheduler scheduler, int i, Callable<U> callable, boolean z) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        ObjectHelper.ColorUtils(callable, "bufferSupplier is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "count");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableBufferTimed(this, j, j, timeUnit, scheduler, callable, i, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<List<T>> buffer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return (Flowable<List<T>>) buffer(j, timeUnit, scheduler, Integer.MAX_VALUE, ArrayListSupplier.ColorUtilsCompanion(), false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <TOpening, TClosing> Flowable<List<T>> buffer(Flowable<? extends TOpening> flowable, Function<? super TOpening, ? extends Publisher<? extends TClosing>> function) {
        return (Flowable<List<T>>) buffer(flowable, function, ArrayListSupplier.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <TOpening, TClosing, U extends Collection<? super T>> Flowable<U> buffer(Flowable<? extends TOpening> flowable, Function<? super TOpening, ? extends Publisher<? extends TClosing>> function, Callable<U> callable) {
        ObjectHelper.ColorUtils(flowable, "openingIndicator is null");
        ObjectHelper.ColorUtils(function, "closingIndicator is null");
        ObjectHelper.ColorUtils(callable, "bufferSupplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableBufferBoundary(this, flowable, function, callable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <B> Flowable<List<T>> buffer(Publisher<B> publisher) {
        return (Flowable<List<T>>) buffer(publisher, ArrayListSupplier.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <B> Flowable<List<T>> buffer(Publisher<B> publisher, int i) {
        ObjectHelper.IsEnabledMessageCompanion(i, "initialCapacity");
        return (Flowable<List<T>>) buffer(publisher, Functions.ColorUtilsCompanion(i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <B, U extends Collection<? super T>> Flowable<U> buffer(Publisher<B> publisher, Callable<U> callable) {
        ObjectHelper.ColorUtils(publisher, "boundaryIndicator is null");
        ObjectHelper.ColorUtils(callable, "bufferSupplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableBufferExactBoundary(this, publisher, callable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <B> Flowable<List<T>> buffer(Callable<? extends Publisher<B>> callable) {
        return (Flowable<List<T>>) buffer(callable, ArrayListSupplier.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <B, U extends Collection<? super T>> Flowable<U> buffer(Callable<? extends Publisher<B>> callable, Callable<U> callable2) {
        ObjectHelper.ColorUtils(callable, "boundaryIndicatorSupplier is null");
        ObjectHelper.ColorUtils(callable2, "bufferSupplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableBufferBoundarySupplier(this, callable, callable2));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> cache() {
        return cacheWithInitialCapacity(16);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> cacheWithInitialCapacity(int i) {
        ObjectHelper.IsEnabledMessageCompanion(i, "initialCapacity");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableCache(this, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<U> cast(Class<U> cls) {
        ObjectHelper.ColorUtils(cls, "clazz is null");
        return (Flowable<U>) map(Functions.ColorUtils((Class) cls));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Single<U> collect(Callable<? extends U> callable, BiConsumer<? super U, ? super T> biConsumer) {
        ObjectHelper.ColorUtils(callable, "initialItemSupplier is null");
        ObjectHelper.ColorUtils(biConsumer, "collector is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableCollectSingle(this, callable, biConsumer));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Single<U> collectInto(U u, BiConsumer<? super U, ? super T> biConsumer) {
        ObjectHelper.ColorUtils(u, "initialItem is null");
        return collect(Functions.IsEnabledMessage(u), biConsumer);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> compose(FlowableTransformer<? super T, ? extends R> flowableTransformer) {
        return fromPublisher(((FlowableTransformer) ObjectHelper.ColorUtils(flowableTransformer, "composer is null")).apply(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMap(Function<? super T, ? extends Publisher<? extends R>> function) {
        return concatMap(function, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMap(Function<? super T, ? extends Publisher<? extends R>> function, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        if (this instanceof ScalarCallable) {
            Object objCall = ((ScalarCallable) this).call();
            if (objCall == null) {
                return empty();
            }
            return FlowableScalarXMap.ColorUtilsCompanion(objCall, function);
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMap(this, function, i, ErrorMode.IMMEDIATE));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Completable concatMapCompletable(Function<? super T, ? extends CompletableSource> function) {
        return concatMapCompletable(function, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Completable concatMapCompletable(Function<? super T, ? extends CompletableSource> function, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.IsEnabledMessageCompanion(new FlowableConcatMapCompletable(this, function, ErrorMode.IMMEDIATE, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Completable concatMapCompletableDelayError(Function<? super T, ? extends CompletableSource> function) {
        return concatMapCompletableDelayError(function, true, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Completable concatMapCompletableDelayError(Function<? super T, ? extends CompletableSource> function, boolean z) {
        return concatMapCompletableDelayError(function, z, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Completable concatMapCompletableDelayError(Function<? super T, ? extends CompletableSource> function, boolean z, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.IsEnabledMessageCompanion(new FlowableConcatMapCompletable(this, function, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapDelayError(Function<? super T, ? extends Publisher<? extends R>> function) {
        return concatMapDelayError(function, 2, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapDelayError(Function<? super T, ? extends Publisher<? extends R>> function, int i, boolean z) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        if (!(this instanceof ScalarCallable)) {
            return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMap(this, function, i, z ? ErrorMode.END : ErrorMode.BOUNDARY));
        }
        Object objCall = ((ScalarCallable) this).call();
        if (objCall == null) {
            return empty();
        }
        return FlowableScalarXMap.ColorUtilsCompanion(objCall, function);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapEager(Function<? super T, ? extends Publisher<? extends R>> function) {
        return concatMapEager(function, bufferSize(), bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapEager(Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        ObjectHelper.IsEnabledMessageCompanion(i2, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMapEager(this, function, i, i2, ErrorMode.IMMEDIATE));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapEagerDelayError(Function<? super T, ? extends Publisher<? extends R>> function, boolean z) {
        return concatMapEagerDelayError(function, bufferSize(), bufferSize(), z);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapEagerDelayError(Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, boolean z) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        ObjectHelper.IsEnabledMessageCompanion(i2, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMapEager(this, function, i, i2, z ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<U> concatMapIterable(Function<? super T, ? extends Iterable<? extends U>> function) {
        return concatMapIterable(function, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<U> concatMapIterable(Function<? super T, ? extends Iterable<? extends U>> function, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFlattenIterable(this, function, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        return concatMapMaybe(function, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMapMaybe(this, function, ErrorMode.IMMEDIATE, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapMaybeDelayError(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        return concatMapMaybeDelayError(function, true, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapMaybeDelayError(Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
        return concatMapMaybeDelayError(function, z, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapMaybeDelayError(Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMapMaybe(this, function, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapSingle(Function<? super T, ? extends SingleSource<? extends R>> function) {
        return concatMapSingle(function, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapSingle(Function<? super T, ? extends SingleSource<? extends R>> function, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMapSingle(this, function, ErrorMode.IMMEDIATE, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapSingleDelayError(Function<? super T, ? extends SingleSource<? extends R>> function) {
        return concatMapSingleDelayError(function, true, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapSingleDelayError(Function<? super T, ? extends SingleSource<? extends R>> function, boolean z) {
        return concatMapSingleDelayError(function, z, 2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> concatMapSingleDelayError(Function<? super T, ? extends SingleSource<? extends R>> function, boolean z, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatMapSingle(this, function, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> concatWith(Publisher<? extends T> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return concat(this, publisher);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> concatWith(SingleSource<? extends T> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatWithSingle(this, singleSource));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> concatWith(MaybeSource<? extends T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatWithMaybe(this, maybeSource));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> concatWith(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableConcatWithCompletable(this, completableSource));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<Boolean> contains(Object obj) {
        ObjectHelper.ColorUtils(obj, "item is null");
        return any(Functions.ColorUtils(obj));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<Long> count() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableCountSingle(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<T> debounce(Function<? super T, ? extends Publisher<U>> function) {
        ObjectHelper.ColorUtils(function, "debounceIndicator is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDebounce(this, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> debounce(long j, TimeUnit timeUnit) {
        return debounce(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> debounce(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDebounceTimed(this, j, timeUnit, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> defaultIfEmpty(T t) {
        ObjectHelper.ColorUtils((Object) t, "defaultItem is null");
        return switchIfEmpty(just(t));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<T> delay(Function<? super T, ? extends Publisher<U>> function) {
        ObjectHelper.ColorUtils(function, "itemDelayIndicator is null");
        return (Flowable<T>) flatMap(FlowableInternalHelper.ColorUtilsCompanion(function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> delay(long j, TimeUnit timeUnit, boolean z) {
        return delay(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), z);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> delay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delay(j, timeUnit, scheduler, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> delay(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDelay(this, Math.max(0L, j), timeUnit, scheduler, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, V> Flowable<T> delay(Publisher<U> publisher, Function<? super T, ? extends Publisher<V>> function) {
        return delaySubscription(publisher).delay(function);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<T> delaySubscription(Publisher<U> publisher) {
        ObjectHelper.ColorUtils(publisher, "subscriptionIndicator is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDelaySubscriptionOther(this, publisher));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> delaySubscription(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delaySubscription(timer(j, timeUnit, scheduler));
    }

    @Deprecated
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <T2> Flowable<T2> dematerialize() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDematerialize(this, Functions.ColorUtils()));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> dematerialize(Function<? super T, Notification<R>> function) {
        ObjectHelper.ColorUtils(function, "selector is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDematerialize(this, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> distinct() {
        return distinct(Functions.ColorUtils(), Functions.FlutterError());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K> Flowable<T> distinct(Function<? super T, K> function) {
        return distinct(function, Functions.FlutterError());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K> Flowable<T> distinct(Function<? super T, K> function, Callable<? extends Collection<? super K>> callable) {
        ObjectHelper.ColorUtils(function, "keySelector is null");
        ObjectHelper.ColorUtils(callable, "collectionSupplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDistinct(this, function, callable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> distinctUntilChanged() {
        return distinctUntilChanged(Functions.ColorUtils());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K> Flowable<T> distinctUntilChanged(Function<? super T, K> function) {
        ObjectHelper.ColorUtils(function, "keySelector is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDistinctUntilChanged(this, function, ObjectHelper.IsEnabledMessageCompanion()));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> distinctUntilChanged(BiPredicate<? super T, ? super T> biPredicate) {
        ObjectHelper.ColorUtils(biPredicate, "comparer is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDistinctUntilChanged(this, Functions.ColorUtils(), biPredicate));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doFinally(Action action) {
        ObjectHelper.ColorUtils(action, "onFinally is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDoFinally(this, action));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doAfterNext(Consumer<? super T> consumer) {
        ObjectHelper.ColorUtils(consumer, "onAfterNext is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDoAfterNext(this, consumer));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doAfterTerminate(Action action) {
        return doOnEach(Functions.IsEnabledMessageCompanion(), Functions.IsEnabledMessageCompanion(), Functions.ColorUtilsCompanion, action);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doOnCancel(Action action) {
        return doOnLifecycle(Functions.IsEnabledMessageCompanion(), Functions.IsEnabledMessageCompanion, action);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doOnComplete(Action action) {
        return doOnEach(Functions.IsEnabledMessageCompanion(), Functions.IsEnabledMessageCompanion(), action, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    private Flowable<T> doOnEach(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2) {
        ObjectHelper.ColorUtils(consumer, "onNext is null");
        ObjectHelper.ColorUtils(consumer2, "onError is null");
        ObjectHelper.ColorUtils(action, "onComplete is null");
        ObjectHelper.ColorUtils(action2, "onAfterTerminate is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDoOnEach(this, consumer, consumer2, action, action2));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doOnEach(Consumer<? super Notification<T>> consumer) {
        ObjectHelper.ColorUtils(consumer, "onNotification is null");
        return doOnEach(Functions.ColorUtilsCompanion((Consumer) consumer), Functions.ColorUtils((Consumer) consumer), Functions.IsEnabledMessageCompanion(consumer), Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doOnEach(Subscriber<? super T> subscriber) {
        ObjectHelper.ColorUtils(subscriber, "subscriber is null");
        return doOnEach(FlowableInternalHelper.ColorUtils(subscriber), FlowableInternalHelper.IsEnabledMessage(subscriber), FlowableInternalHelper.FlutterError(subscriber), Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doOnError(Consumer<? super Throwable> consumer) {
        Consumer<? super T> consumerIsEnabledMessageCompanion = Functions.IsEnabledMessageCompanion();
        Action action = Functions.ColorUtilsCompanion;
        return doOnEach(consumerIsEnabledMessageCompanion, consumer, action, action);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doOnLifecycle(Consumer<? super Subscription> consumer, LongConsumer longConsumer, Action action) {
        ObjectHelper.ColorUtils(consumer, "onSubscribe is null");
        ObjectHelper.ColorUtils(longConsumer, "onRequest is null");
        ObjectHelper.ColorUtils(action, "onCancel is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDoOnLifecycle(this, consumer, longConsumer, action));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doOnNext(Consumer<? super T> consumer) {
        Consumer<? super Throwable> consumerIsEnabledMessageCompanion = Functions.IsEnabledMessageCompanion();
        Action action = Functions.ColorUtilsCompanion;
        return doOnEach(consumer, consumerIsEnabledMessageCompanion, action, action);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doOnRequest(LongConsumer longConsumer) {
        return doOnLifecycle(Functions.IsEnabledMessageCompanion(), longConsumer, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doOnSubscribe(Consumer<? super Subscription> consumer) {
        return doOnLifecycle(consumer, Functions.IsEnabledMessageCompanion, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> doOnTerminate(Action action) {
        return doOnEach(Functions.IsEnabledMessageCompanion(), Functions.ColorUtils(action), action, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Maybe<T> elementAt(long j) {
        if (j < 0) {
            StringBuilder sb = new StringBuilder("index >= 0 required but it was ");
            sb.append(j);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        return RxJavaPlugins.IsEnabledMessageCompanion(new FlowableElementAtMaybe(this, j));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<T> elementAt(long j, T t) {
        if (j < 0) {
            StringBuilder sb = new StringBuilder("index >= 0 required but it was ");
            sb.append(j);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        ObjectHelper.ColorUtils((Object) t, "defaultItem is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableElementAtSingle(this, j, t));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<T> elementAtOrError(long j) {
        if (j < 0) {
            StringBuilder sb = new StringBuilder("index >= 0 required but it was ");
            sb.append(j);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableElementAtSingle(this, j, null));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> filter(Predicate<? super T> predicate) {
        ObjectHelper.ColorUtils(predicate, "predicate is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFilter(this, predicate));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Maybe<T> firstElement() {
        return elementAt(0L);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<T> first(T t) {
        return elementAt(0L, t);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<T> firstOrError() {
        return elementAtOrError(0L);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends R>> function) {
        return flatMap((Function) function, false, bufferSize(), bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends R>> function, boolean z) {
        return flatMap(function, z, bufferSize(), bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends R>> function, int i) {
        return flatMap((Function) function, false, i, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends R>> function, boolean z, int i) {
        return flatMap(function, z, i, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends R>> function, boolean z, int i, int i2) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        ObjectHelper.IsEnabledMessageCompanion(i2, "bufferSize");
        if (this instanceof ScalarCallable) {
            Object objCall = ((ScalarCallable) this).call();
            if (objCall == null) {
                return empty();
            }
            return FlowableScalarXMap.ColorUtilsCompanion(objCall, function);
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFlatMap(this, function, z, i, i2));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends R>> function, Function<? super Throwable, ? extends Publisher<? extends R>> function2, Callable<? extends Publisher<? extends R>> callable) {
        ObjectHelper.ColorUtils(function, "onNextMapper is null");
        ObjectHelper.ColorUtils(function2, "onErrorMapper is null");
        ObjectHelper.ColorUtils(callable, "onCompleteSupplier is null");
        return merge(new FlowableMapNotification(this, function, function2, callable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends R>> function, Function<Throwable, ? extends Publisher<? extends R>> function2, Callable<? extends Publisher<? extends R>> callable, int i) {
        ObjectHelper.ColorUtils(function, "onNextMapper is null");
        ObjectHelper.ColorUtils(function2, "onErrorMapper is null");
        ObjectHelper.ColorUtils(callable, "onCompleteSupplier is null");
        return merge(new FlowableMapNotification(this, function, function2, callable), i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        return flatMap(function, biFunction, false, bufferSize(), bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction, boolean z) {
        return flatMap(function, biFunction, z, bufferSize(), bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction, boolean z, int i) {
        return flatMap(function, biFunction, z, i, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction, boolean z, int i, int i2) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.ColorUtils(biFunction, "combiner is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        ObjectHelper.IsEnabledMessageCompanion(i2, "bufferSize");
        return flatMap(FlowableInternalHelper.IsEnabledMessageCompanion(function, biFunction), z, i, i2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, R> Flowable<R> flatMap(Function<? super T, ? extends Publisher<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction, int i) {
        return flatMap(function, biFunction, false, i, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Completable flatMapCompletable(Function<? super T, ? extends CompletableSource> function) {
        return flatMapCompletable(function, false, Integer.MAX_VALUE);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Completable flatMapCompletable(Function<? super T, ? extends CompletableSource> function, boolean z, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        return RxJavaPlugins.IsEnabledMessageCompanion(new FlowableFlatMapCompletableCompletable(this, function, z, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<U> flatMapIterable(Function<? super T, ? extends Iterable<? extends U>> function) {
        return flatMapIterable(function, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<U> flatMapIterable(Function<? super T, ? extends Iterable<? extends U>> function, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFlattenIterable(this, function, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, V> Flowable<V> flatMapIterable(Function<? super T, ? extends Iterable<? extends U>> function, BiFunction<? super T, ? super U, ? extends V> biFunction) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.ColorUtils(biFunction, "resultSelector is null");
        return (Flowable<V>) flatMap(FlowableInternalHelper.FlutterError(function), biFunction, false, bufferSize(), bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, V> Flowable<V> flatMapIterable(Function<? super T, ? extends Iterable<? extends U>> function, BiFunction<? super T, ? super U, ? extends V> biFunction, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.ColorUtils(biFunction, "resultSelector is null");
        return (Flowable<V>) flatMap(FlowableInternalHelper.FlutterError(function), biFunction, false, bufferSize(), i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        return flatMapMaybe(function, false, Integer.MAX_VALUE);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFlatMapMaybe(this, function, z, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMapSingle(Function<? super T, ? extends SingleSource<? extends R>> function) {
        return flatMapSingle(function, false, Integer.MAX_VALUE);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> flatMapSingle(Function<? super T, ? extends SingleSource<? extends R>> function, boolean z, int i) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "maxConcurrency");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFlatMapSingle(this, function, z, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Disposable forEach(Consumer<? super T> consumer) {
        return subscribe(consumer);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Disposable forEachWhile(Predicate<? super T> predicate) {
        return forEachWhile(predicate, Functions.WakelockPlusApiCompanioncodec2, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Disposable forEachWhile(Predicate<? super T> predicate, Consumer<? super Throwable> consumer) {
        return forEachWhile(predicate, consumer, Functions.ColorUtilsCompanion);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Disposable forEachWhile(Predicate<? super T> predicate, Consumer<? super Throwable> consumer, Action action) {
        ObjectHelper.ColorUtils(predicate, "onNext is null");
        ObjectHelper.ColorUtils(consumer, "onError is null");
        ObjectHelper.ColorUtils(action, "onComplete is null");
        ForEachWhileSubscriber forEachWhileSubscriber = new ForEachWhileSubscriber(predicate, consumer, action);
        subscribe((FlowableSubscriber) forEachWhileSubscriber);
        return forEachWhileSubscriber;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K> Flowable<GroupedFlowable<K, T>> groupBy(Function<? super T, ? extends K> function) {
        return (Flowable<GroupedFlowable<K, T>>) groupBy(function, Functions.ColorUtils(), false, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K> Flowable<GroupedFlowable<K, T>> groupBy(Function<? super T, ? extends K> function, boolean z) {
        return (Flowable<GroupedFlowable<K, T>>) groupBy(function, Functions.ColorUtils(), z, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K, V> Flowable<GroupedFlowable<K, V>> groupBy(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return groupBy(function, function2, false, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K, V> Flowable<GroupedFlowable<K, V>> groupBy(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, boolean z) {
        return groupBy(function, function2, z, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K, V> Flowable<GroupedFlowable<K, V>> groupBy(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, boolean z, int i) {
        ObjectHelper.ColorUtils(function, "keySelector is null");
        ObjectHelper.ColorUtils(function2, "valueSelector is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableGroupBy(this, function, function2, i, z, null));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K, V> Flowable<GroupedFlowable<K, V>> groupBy(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, boolean z, int i, Function<? super Consumer<Object>, ? extends Map<K, Object>> function3) {
        ObjectHelper.ColorUtils(function, "keySelector is null");
        ObjectHelper.ColorUtils(function2, "valueSelector is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        ObjectHelper.ColorUtils(function3, "evictingMapFactory is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableGroupBy(this, function, function2, i, z, function3));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <TRight, TLeftEnd, TRightEnd, R> Flowable<R> groupJoin(Publisher<? extends TRight> publisher, Function<? super T, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super T, ? super Flowable<TRight>, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        ObjectHelper.ColorUtils(function, "leftEnd is null");
        ObjectHelper.ColorUtils(function2, "rightEnd is null");
        ObjectHelper.ColorUtils(biFunction, "resultSelector is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableGroupJoin(this, publisher, function, function2, biFunction));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> hide() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableHide(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Completable ignoreElements() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new FlowableIgnoreElementsCompletable(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<Boolean> isEmpty() {
        return all(Functions.IsEnabledMessage());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <TRight, TLeftEnd, TRightEnd, R> Flowable<R> join(Publisher<? extends TRight> publisher, Function<? super T, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super T, ? super TRight, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        ObjectHelper.ColorUtils(function, "leftEnd is null");
        ObjectHelper.ColorUtils(function2, "rightEnd is null");
        ObjectHelper.ColorUtils(biFunction, "resultSelector is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableJoin(this, publisher, function, function2, biFunction));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Maybe<T> lastElement() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new FlowableLastMaybe(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<T> last(T t) {
        ObjectHelper.ColorUtils((Object) t, "defaultItem");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableLastSingle(this, t));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<T> lastOrError() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableLastSingle(this, null));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> lift(FlowableOperator<? extends R, ? super T> flowableOperator) {
        ObjectHelper.ColorUtils(flowableOperator, "lifter is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableLift(this, flowableOperator));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> limit(long j) {
        if (j < 0) {
            StringBuilder sb = new StringBuilder("count >= 0 required but it was ");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableLimit(this, j));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> map(Function<? super T, ? extends R> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableMap(this, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Notification<T>> materialize() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableMaterialize(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> mergeWith(Publisher<? extends T> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return merge(this, publisher);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> mergeWith(SingleSource<? extends T> singleSource) {
        ObjectHelper.ColorUtils(singleSource, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableMergeWithSingle(this, singleSource));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> mergeWith(MaybeSource<? extends T> maybeSource) {
        ObjectHelper.ColorUtils(maybeSource, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableMergeWithMaybe(this, maybeSource));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> mergeWith(CompletableSource completableSource) {
        ObjectHelper.ColorUtils(completableSource, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableMergeWithCompletable(this, completableSource));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> observeOn(Scheduler scheduler) {
        return observeOn(scheduler, false, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> observeOn(Scheduler scheduler, boolean z) {
        return observeOn(scheduler, z, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> observeOn(Scheduler scheduler, boolean z, int i) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableObserveOn(this, scheduler, z, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<U> ofType(Class<U> cls) {
        ObjectHelper.ColorUtils(cls, "clazz is null");
        return filter(Functions.FlutterError(cls)).cast(cls);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onBackpressureBuffer() {
        return onBackpressureBuffer(bufferSize(), false, true);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onBackpressureBuffer(boolean z) {
        return onBackpressureBuffer(bufferSize(), z, true);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onBackpressureBuffer(int i) {
        return onBackpressureBuffer(i, false, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onBackpressureBuffer(int i, boolean z) {
        return onBackpressureBuffer(i, z, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onBackpressureBuffer(int i, boolean z, boolean z2) {
        ObjectHelper.IsEnabledMessageCompanion(i, "capacity");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableOnBackpressureBuffer(this, i, z2, z, Functions.ColorUtilsCompanion));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onBackpressureBuffer(int i, boolean z, boolean z2, Action action) {
        ObjectHelper.ColorUtils(action, "onOverflow is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "capacity");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableOnBackpressureBuffer(this, i, z2, z, action));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onBackpressureBuffer(int i, Action action) {
        return onBackpressureBuffer(i, false, false, action);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onBackpressureBuffer(long j, Action action, BackpressureOverflowStrategy backpressureOverflowStrategy) {
        ObjectHelper.ColorUtils(backpressureOverflowStrategy, "overflowStrategy is null");
        ObjectHelper.IsEnabledMessageCompanion(j, "capacity");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableOnBackpressureBufferStrategy(this, j, action, backpressureOverflowStrategy));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onBackpressureDrop() {
        return RxJavaPlugins.ColorUtilsCompanion((Flowable) new FlowableOnBackpressureDrop(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onBackpressureDrop(Consumer<? super T> consumer) {
        ObjectHelper.ColorUtils(consumer, "onDrop is null");
        return RxJavaPlugins.ColorUtilsCompanion((Flowable) new FlowableOnBackpressureDrop(this, consumer));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onBackpressureLatest() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableOnBackpressureLatest(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onErrorResumeNext(Function<? super Throwable, ? extends Publisher<? extends T>> function) {
        ObjectHelper.ColorUtils(function, "resumeFunction is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableOnErrorNext(this, function, false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onErrorResumeNext(Publisher<? extends T> publisher) {
        ObjectHelper.ColorUtils(publisher, "next is null");
        return onErrorResumeNext(Functions.ColorUtilsCompanion(publisher));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onErrorReturn(Function<? super Throwable, ? extends T> function) {
        ObjectHelper.ColorUtils(function, "valueSupplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableOnErrorReturn(this, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onErrorReturnItem(T t) {
        ObjectHelper.ColorUtils((Object) t, "item is null");
        return onErrorReturn(Functions.ColorUtilsCompanion(t));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onExceptionResumeNext(Publisher<? extends T> publisher) {
        ObjectHelper.ColorUtils(publisher, "next is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableOnErrorNext(this, Functions.ColorUtilsCompanion(publisher), true));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> onTerminateDetach() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableDetach(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ParallelFlowable<T> parallel() {
        return ParallelFlowable.ColorUtilsCompanion(this);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ParallelFlowable<T> parallel(int i) {
        ObjectHelper.IsEnabledMessageCompanion(i, "parallelism");
        return ParallelFlowable.ColorUtilsCompanion(this, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ParallelFlowable<T> parallel(int i, int i2) {
        ObjectHelper.IsEnabledMessageCompanion(i, "parallelism");
        ObjectHelper.IsEnabledMessageCompanion(i2, LinkHeader.Rel.Prefetch);
        return ParallelFlowable.ColorUtilsCompanion(this, i, i2);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ConnectableFlowable<T> publish() {
        return publish(bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> publish(Function<? super Flowable<T>, ? extends Publisher<R>> function) {
        return publish(function, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> publish(Function<? super Flowable<T>, ? extends Publisher<? extends R>> function, int i) {
        ObjectHelper.ColorUtils(function, "selector is null");
        ObjectHelper.IsEnabledMessageCompanion(i, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.ColorUtilsCompanion(new FlowablePublishMulticast(this, function, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ConnectableFlowable<T> publish(int i) {
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return FlowablePublish.FlutterError(this, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> rebatchRequests(int i) {
        return observeOn(ImmediateThinScheduler.IsEnabledMessageCompanion, true, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Maybe<T> reduce(BiFunction<T, T, T> biFunction) {
        ObjectHelper.ColorUtils(biFunction, "reducer is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new FlowableReduceMaybe(this, biFunction));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Single<R> reduce(R r, BiFunction<R, ? super T, R> biFunction) {
        ObjectHelper.ColorUtils(r, "seed is null");
        ObjectHelper.ColorUtils(biFunction, "reducer is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableReduceSeedSingle(this, r, biFunction));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Single<R> reduceWith(Callable<R> callable, BiFunction<R, ? super T, R> biFunction) {
        ObjectHelper.ColorUtils(callable, "seedSupplier is null");
        ObjectHelper.ColorUtils(biFunction, "reducer is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableReduceWithSingle(this, callable, biFunction));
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
        if (j >= 0) {
            if (j == 0) {
                return empty();
            }
            return RxJavaPlugins.ColorUtilsCompanion(new FlowableRepeat(this, j));
        }
        StringBuilder sb = new StringBuilder("times >= 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(sb.toString());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> repeatUntil(BooleanSupplier booleanSupplier) {
        ObjectHelper.ColorUtils(booleanSupplier, "stop is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableRepeatUntil(this, booleanSupplier));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> repeatWhen(Function<? super Flowable<Object>, ? extends Publisher<?>> function) {
        ObjectHelper.ColorUtils(function, "handler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableRepeatWhen(this, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ConnectableFlowable<T> replay() {
        return FlowableReplay.IsEnabledMessageCompanion(this);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> replay(Function<? super Flowable<T>, ? extends Publisher<R>> function) {
        ObjectHelper.ColorUtils(function, "selector is null");
        return FlowableReplay.ColorUtils(FlowableInternalHelper.ColorUtils(this), function);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> replay(Function<? super Flowable<T>, ? extends Publisher<R>> function, int i) {
        ObjectHelper.ColorUtils(function, "selector is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return FlowableReplay.ColorUtils(FlowableInternalHelper.IsEnabledMessage(this, i), function);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> replay(Function<? super Flowable<T>, ? extends Publisher<R>> function, int i, long j, TimeUnit timeUnit) {
        return replay(function, i, j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> replay(Function<? super Flowable<T>, ? extends Publisher<R>> function, int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(function, "selector is null");
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return FlowableReplay.ColorUtils(FlowableInternalHelper.IsEnabledMessage(this, i, j, timeUnit, scheduler), function);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> replay(Function<? super Flowable<T>, ? extends Publisher<R>> function, int i, Scheduler scheduler) {
        ObjectHelper.ColorUtils(function, "selector is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return FlowableReplay.ColorUtils(FlowableInternalHelper.IsEnabledMessage(this, i), FlowableInternalHelper.IsEnabledMessageCompanion(function, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> replay(Function<? super Flowable<T>, ? extends Publisher<R>> function, long j, TimeUnit timeUnit) {
        return replay(function, j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> replay(Function<? super Flowable<T>, ? extends Publisher<R>> function, long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(function, "selector is null");
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return FlowableReplay.ColorUtils(FlowableInternalHelper.ColorUtils(this, j, timeUnit, scheduler), function);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> replay(Function<? super Flowable<T>, ? extends Publisher<R>> function, Scheduler scheduler) {
        ObjectHelper.ColorUtils(function, "selector is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return FlowableReplay.ColorUtils(FlowableInternalHelper.ColorUtils(this), FlowableInternalHelper.IsEnabledMessageCompanion(function, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ConnectableFlowable<T> replay(int i) {
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return FlowableReplay.IsEnabledMessageCompanion(this, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ConnectableFlowable<T> replay(int i, long j, TimeUnit timeUnit) {
        return replay(i, j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ConnectableFlowable<T> replay(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return FlowableReplay.ColorUtilsCompanion(this, j, timeUnit, scheduler, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ConnectableFlowable<T> replay(int i, Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return FlowableReplay.FlutterError(replay(i), scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ConnectableFlowable<T> replay(long j, TimeUnit timeUnit) {
        return replay(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ConnectableFlowable<T> replay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return FlowableReplay.IsEnabledMessageCompanion(this, j, timeUnit, scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final ConnectableFlowable<T> replay(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return FlowableReplay.FlutterError(replay(), scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> retry() {
        return retry(Long.MAX_VALUE, Functions.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> retry(BiPredicate<? super Integer, ? super Throwable> biPredicate) {
        ObjectHelper.ColorUtils(biPredicate, "predicate is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableRetryBiPredicate(this, biPredicate));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> retry(long j) {
        return retry(j, Functions.ColorUtilsCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> retry(long j, Predicate<? super Throwable> predicate) {
        if (j < 0) {
            StringBuilder sb = new StringBuilder("times >= 0 required but it was ");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
        ObjectHelper.ColorUtils(predicate, "predicate is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableRetryPredicate(this, j, predicate));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> retry(Predicate<? super Throwable> predicate) {
        return retry(Long.MAX_VALUE, predicate);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> retryUntil(BooleanSupplier booleanSupplier) {
        ObjectHelper.ColorUtils(booleanSupplier, "stop is null");
        return retry(Long.MAX_VALUE, Functions.ColorUtilsCompanion(booleanSupplier));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> retryWhen(Function<? super Flowable<Throwable>, ? extends Publisher<?>> function) {
        ObjectHelper.ColorUtils(function, "handler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableRetryWhen(this, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    public final void safeSubscribe(Subscriber<? super T> subscriber) {
        ObjectHelper.ColorUtils(subscriber, "s is null");
        if (subscriber instanceof SafeSubscriber) {
            subscribe((FlowableSubscriber) subscriber);
        } else {
            subscribe((FlowableSubscriber) new SafeSubscriber(subscriber));
        }
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> sample(long j, TimeUnit timeUnit) {
        return sample(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> sample(long j, TimeUnit timeUnit, boolean z) {
        return sample(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), z);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> sample(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSampleTimed(this, j, timeUnit, scheduler, false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> sample(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSampleTimed(this, j, timeUnit, scheduler, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<T> sample(Publisher<U> publisher) {
        ObjectHelper.ColorUtils(publisher, "sampler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSamplePublisher(this, publisher, false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<T> sample(Publisher<U> publisher, boolean z) {
        ObjectHelper.ColorUtils(publisher, "sampler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSamplePublisher(this, publisher, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> scan(BiFunction<T, T, T> biFunction) {
        ObjectHelper.ColorUtils(biFunction, "accumulator is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableScan(this, biFunction));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> scan(R r, BiFunction<R, ? super T, R> biFunction) {
        ObjectHelper.ColorUtils(r, "initialValue is null");
        return scanWith(Functions.IsEnabledMessage(r), biFunction);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> scanWith(Callable<R> callable, BiFunction<R, ? super T, R> biFunction) {
        ObjectHelper.ColorUtils(callable, "seedSupplier is null");
        ObjectHelper.ColorUtils(biFunction, "accumulator is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableScanSeed(this, callable, biFunction));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> serialize() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSerialized(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [io.reactivex.flowables.ConnectableFlowable] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> share() {
        ConnectableFlowable<T> connectableFlowablePublish = publish();
        boolean z = connectableFlowablePublish instanceof FlowablePublishClassic;
        ?? r0 = connectableFlowablePublish;
        if (z) {
            FlowablePublishClassic flowablePublishClassic = (FlowablePublishClassic) connectableFlowablePublish;
            r0 = (ConnectableFlowable<T>) RxJavaPlugins.IsEnabledMessage(new FlowablePublishAlt(flowablePublishClassic.ColorUtils(), flowablePublishClassic.IsEnabledMessage()));
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableRefCount(r0));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Maybe<T> singleElement() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new FlowableSingleMaybe(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<T> single(T t) {
        ObjectHelper.ColorUtils((Object) t, "defaultItem is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSingleSingle(this, t));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<T> singleOrError() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSingleSingle(this, null));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> skip(long j) {
        if (j <= 0) {
            return RxJavaPlugins.ColorUtilsCompanion(this);
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSkip(this, j));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> skip(long j, TimeUnit timeUnit) {
        return skipUntil(timer(j, timeUnit));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> skip(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return skipUntil(timer(j, timeUnit, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> skipLast(int i) {
        if (i >= 0) {
            if (i == 0) {
                return RxJavaPlugins.ColorUtilsCompanion(this);
            }
            return RxJavaPlugins.ColorUtilsCompanion(new FlowableSkipLast(this, i));
        }
        StringBuilder sb = new StringBuilder("count >= 0 required but it was ");
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> skipLast(long j, TimeUnit timeUnit) {
        return skipLast(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), false, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> skipLast(long j, TimeUnit timeUnit, boolean z) {
        return skipLast(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), z, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> skipLast(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return skipLast(j, timeUnit, scheduler, false, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> skipLast(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        return skipLast(j, timeUnit, scheduler, z, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> skipLast(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z, int i) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSkipLastTimed(this, j, timeUnit, scheduler, i << 1, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<T> skipUntil(Publisher<U> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSkipUntil(this, publisher));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> skipWhile(Predicate<? super T> predicate) {
        ObjectHelper.ColorUtils(predicate, "predicate is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSkipWhile(this, predicate));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> sorted() {
        return toList().toFlowable().map(Functions.ColorUtilsCompanion(Functions.ToggleMessage())).flatMapIterable(Functions.ColorUtils());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> sorted(Comparator<? super T> comparator) {
        ObjectHelper.ColorUtils(comparator, "sortFunction");
        return toList().toFlowable().map(Functions.ColorUtilsCompanion((Comparator) comparator)).flatMapIterable(Functions.ColorUtils());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> startWith(Iterable<? extends T> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> startWith(Publisher<? extends T> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return concatArray(publisher, this);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> startWith(T t) {
        ObjectHelper.ColorUtils((Object) t, "value is null");
        return concatArray(just(t), this);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> startWithArray(T... tArr) {
        Flowable flowableFromArray = fromArray(tArr);
        return flowableFromArray == empty() ? RxJavaPlugins.ColorUtilsCompanion(this) : concatArray(flowableFromArray, this);
    }

    @SchedulerSupport
    @BackpressureSupport
    public final Disposable subscribe() {
        return subscribe(Functions.IsEnabledMessageCompanion(), Functions.WakelockPlusApiCompanioncodec2, Functions.ColorUtilsCompanion, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer) {
        return subscribe(consumer, Functions.WakelockPlusApiCompanioncodec2, Functions.ColorUtilsCompanion, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        return subscribe(consumer, consumer2, Functions.ColorUtilsCompanion, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action) {
        return subscribe(consumer, consumer2, action, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Consumer<? super Subscription> consumer3) {
        ObjectHelper.ColorUtils(consumer, "onNext is null");
        ObjectHelper.ColorUtils(consumer2, "onError is null");
        ObjectHelper.ColorUtils(action, "onComplete is null");
        ObjectHelper.ColorUtils(consumer3, "onSubscribe is null");
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(consumer, consumer2, action, consumer3);
        subscribe((FlowableSubscriber) lambdaSubscriber);
        return lambdaSubscriber;
    }

    @Override // org.reactivestreams.Publisher
    @SchedulerSupport
    @BackpressureSupport
    public final void subscribe(Subscriber<? super T> subscriber) {
        if (subscriber instanceof FlowableSubscriber) {
            subscribe((FlowableSubscriber) subscriber);
        } else {
            ObjectHelper.ColorUtils(subscriber, "s is null");
            subscribe((FlowableSubscriber) new StrictSubscriber(subscriber));
        }
    }

    @SchedulerSupport
    @BackpressureSupport
    public final void subscribe(FlowableSubscriber<? super T> flowableSubscriber) {
        ObjectHelper.ColorUtils(flowableSubscriber, "s is null");
        try {
            Subscriber<? super T> subscriberColorUtils = RxJavaPlugins.ColorUtils(this, flowableSubscriber);
            ObjectHelper.ColorUtils(subscriberColorUtils, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(subscriberColorUtils);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <E extends Subscriber<? super T>> E subscribeWith(E e) {
        subscribe(e);
        return e;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> subscribeOn(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return subscribeOn(scheduler, !(this instanceof FlowableCreate));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> subscribeOn(Scheduler scheduler, boolean z) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSubscribeOn(this, scheduler, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> switchIfEmpty(Publisher<? extends T> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSwitchIfEmpty(this, publisher));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> switchMap(Function<? super T, ? extends Publisher<? extends R>> function) {
        return switchMap(function, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> switchMap(Function<? super T, ? extends Publisher<? extends R>> function, int i) {
        return switchMap0(function, i, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Completable switchMapCompletable(Function<? super T, ? extends CompletableSource> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new FlowableSwitchMapCompletable(this, function, false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Completable switchMapCompletableDelayError(Function<? super T, ? extends CompletableSource> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.IsEnabledMessageCompanion(new FlowableSwitchMapCompletable(this, function, true));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> switchMapDelayError(Function<? super T, ? extends Publisher<? extends R>> function) {
        return switchMapDelayError(function, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> switchMapDelayError(Function<? super T, ? extends Publisher<? extends R>> function, int i) {
        return switchMap0(function, i, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> Flowable<R> switchMap0(Function<? super T, ? extends Publisher<? extends R>> function, int i, boolean z) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        if (this instanceof ScalarCallable) {
            Object objCall = ((ScalarCallable) this).call();
            if (objCall == null) {
                return empty();
            }
            return FlowableScalarXMap.ColorUtilsCompanion(objCall, function);
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSwitchMap(this, function, i, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> switchMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSwitchMapMaybe(this, function, false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> switchMapMaybeDelayError(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSwitchMapMaybe(this, function, true));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> switchMapSingle(Function<? super T, ? extends SingleSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSwitchMapSingle(this, function, false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> switchMapSingleDelayError(Function<? super T, ? extends SingleSource<? extends R>> function) {
        ObjectHelper.ColorUtils(function, "mapper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSwitchMapSingle(this, function, true));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> take(long j) {
        if (j < 0) {
            StringBuilder sb = new StringBuilder("count >= 0 required but it was ");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableTake(this, j));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> take(long j, TimeUnit timeUnit) {
        return takeUntil(timer(j, timeUnit));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> take(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return takeUntil(timer(j, timeUnit, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> takeLast(int i) {
        if (i < 0) {
            StringBuilder sb = new StringBuilder("count >= 0 required but it was ");
            sb.append(i);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i == 0) {
            return RxJavaPlugins.ColorUtilsCompanion(new FlowableIgnoreElements(this));
        }
        if (i == 1) {
            return RxJavaPlugins.ColorUtilsCompanion(new FlowableTakeLastOne(this));
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableTakeLast(this, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> takeLast(long j, long j2, TimeUnit timeUnit) {
        return takeLast(j, j2, timeUnit, Schedulers.IsEnabledMessageCompanion(), false, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> takeLast(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        return takeLast(j, j2, timeUnit, scheduler, false, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> takeLast(long j, long j2, TimeUnit timeUnit, Scheduler scheduler, boolean z, int i) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        if (j < 0) {
            StringBuilder sb = new StringBuilder("count >= 0 required but it was ");
            sb.append(j);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableTakeLastTimed(this, j, j2, timeUnit, scheduler, i, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> takeLast(long j, TimeUnit timeUnit) {
        return takeLast(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), false, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> takeLast(long j, TimeUnit timeUnit, boolean z) {
        return takeLast(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), z, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> takeLast(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return takeLast(j, timeUnit, scheduler, false, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> takeLast(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        return takeLast(j, timeUnit, scheduler, z, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> takeLast(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z, int i) {
        return takeLast(Long.MAX_VALUE, j, timeUnit, scheduler, z, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> takeUntil(Predicate<? super T> predicate) {
        ObjectHelper.ColorUtils(predicate, "stopPredicate is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableTakeUntilPredicate(this, predicate));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U> Flowable<T> takeUntil(Publisher<U> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableTakeUntil(this, publisher));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> takeWhile(Predicate<? super T> predicate) {
        ObjectHelper.ColorUtils(predicate, "predicate is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableTakeWhile(this, predicate));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> throttleFirst(long j, TimeUnit timeUnit) {
        return throttleFirst(j, timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> throttleFirst(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableThrottleFirstTimed(this, j, timeUnit, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> throttleLast(long j, TimeUnit timeUnit) {
        return sample(j, timeUnit);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> throttleLast(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return sample(j, timeUnit, scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> throttleLatest(long j, TimeUnit timeUnit) {
        return throttleLatest(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> throttleLatest(long j, TimeUnit timeUnit, boolean z) {
        return throttleLatest(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), z);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> throttleLatest(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return throttleLatest(j, timeUnit, scheduler, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> throttleLatest(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableThrottleLatest(this, j, timeUnit, scheduler, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> throttleWithTimeout(long j, TimeUnit timeUnit) {
        return debounce(j, timeUnit);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> throttleWithTimeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return debounce(j, timeUnit, scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Timed<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Timed<T>> timeInterval(Scheduler scheduler) {
        return timeInterval(TimeUnit.MILLISECONDS, scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Timed<T>> timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Timed<T>> timeInterval(TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableTimeInterval(this, timeUnit, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <V> Flowable<T> timeout(Function<? super T, ? extends Publisher<V>> function) {
        return timeout0(null, function, null);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <V> Flowable<T> timeout(Function<? super T, ? extends Publisher<V>> function, Flowable<? extends T> flowable) {
        ObjectHelper.ColorUtils(flowable, "other is null");
        return timeout0(null, function, flowable);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> timeout(long j, TimeUnit timeUnit) {
        return timeout0(j, timeUnit, null, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> timeout(long j, TimeUnit timeUnit, Publisher<? extends T> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return timeout0(j, timeUnit, publisher, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler, Publisher<? extends T> publisher) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return timeout0(j, timeUnit, publisher, scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return timeout0(j, timeUnit, null, scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, V> Flowable<T> timeout(Publisher<U> publisher, Function<? super T, ? extends Publisher<V>> function) {
        ObjectHelper.ColorUtils(publisher, "firstTimeoutIndicator is null");
        return timeout0(publisher, function, null);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, V> Flowable<T> timeout(Publisher<U> publisher, Function<? super T, ? extends Publisher<V>> function, Publisher<? extends T> publisher2) {
        ObjectHelper.ColorUtils(publisher, "firstTimeoutSelector is null");
        ObjectHelper.ColorUtils(publisher2, "other is null");
        return timeout0(publisher, function, publisher2);
    }

    private Flowable<T> timeout0(long j, TimeUnit timeUnit, Publisher<? extends T> publisher, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "timeUnit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableTimeoutTimed(this, j, timeUnit, scheduler, publisher));
    }

    private <U, V> Flowable<T> timeout0(Publisher<U> publisher, Function<? super T, ? extends Publisher<V>> function, Publisher<? extends T> publisher2) {
        ObjectHelper.ColorUtils(function, "itemTimeoutIndicator is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableTimeout(this, publisher, function, publisher2));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Timed<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Timed<T>> timestamp(Scheduler scheduler) {
        return timestamp(TimeUnit.MILLISECONDS, scheduler);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Timed<T>> timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, Schedulers.IsEnabledMessageCompanion());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Timed<T>> timestamp(TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return (Flowable<Timed<T>>) map(Functions.IsEnabledMessageCompanion(timeUnit, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> R to(Function<? super Flowable<T>, R> function) {
        try {
            return (R) ((Function) ObjectHelper.ColorUtils(function, "converter is null")).apply(this);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<List<T>> toList() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableToListSingle(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<List<T>> toList(int i) {
        ObjectHelper.IsEnabledMessageCompanion(i, "capacityHint");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableToListSingle(this, Functions.ColorUtilsCompanion(i)));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U extends Collection<? super T>> Single<U> toList(Callable<U> callable) {
        ObjectHelper.ColorUtils(callable, "collectionSupplier is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableToListSingle(this, callable));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K> Single<Map<K, T>> toMap(Function<? super T, ? extends K> function) {
        ObjectHelper.ColorUtils(function, "keySelector is null");
        return (Single<Map<K, T>>) collect(HashMapSupplier.ColorUtils(), Functions.IsEnabledMessage((Function) function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K, V> Single<Map<K, V>> toMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        ObjectHelper.ColorUtils(function, "keySelector is null");
        ObjectHelper.ColorUtils(function2, "valueSelector is null");
        return (Single<Map<K, V>>) collect(HashMapSupplier.ColorUtils(), Functions.IsEnabledMessage(function, function2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K, V> Single<Map<K, V>> toMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, Callable<? extends Map<K, V>> callable) {
        ObjectHelper.ColorUtils(function, "keySelector is null");
        ObjectHelper.ColorUtils(function2, "valueSelector is null");
        return (Single<Map<K, V>>) collect(callable, Functions.IsEnabledMessage(function, function2));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K> Single<Map<K, Collection<T>>> toMultimap(Function<? super T, ? extends K> function) {
        return (Single<Map<K, Collection<T>>>) toMultimap(function, Functions.ColorUtils(), HashMapSupplier.ColorUtils(), ArrayListSupplier.IsEnabledMessage());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K, V> Single<Map<K, Collection<V>>> toMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return toMultimap(function, function2, HashMapSupplier.ColorUtils(), ArrayListSupplier.IsEnabledMessage());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K, V> Single<Map<K, Collection<V>>> toMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, Callable<? extends Map<K, Collection<V>>> callable, Function<? super K, ? extends Collection<? super V>> function3) {
        ObjectHelper.ColorUtils(function, "keySelector is null");
        ObjectHelper.ColorUtils(function2, "valueSelector is null");
        ObjectHelper.ColorUtils(callable, "mapSupplier is null");
        ObjectHelper.ColorUtils(function3, "collectionFactory is null");
        return (Single<Map<K, Collection<V>>>) collect(callable, Functions.IsEnabledMessage(function, function2, function3));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <K, V> Single<Map<K, Collection<V>>> toMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, Callable<Map<K, Collection<V>>> callable) {
        return toMultimap(function, function2, callable, ArrayListSupplier.IsEnabledMessage());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Observable<T> toObservable() {
        return RxJavaPlugins.ColorUtils(new ObservableFromPublisher(this));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<List<T>> toSortedList() {
        return toSortedList(Functions.ToggleMessage());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<List<T>> toSortedList(Comparator<? super T> comparator) {
        ObjectHelper.ColorUtils(comparator, "comparator is null");
        return (Single<List<T>>) toList().map(Functions.ColorUtilsCompanion((Comparator) comparator));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<List<T>> toSortedList(Comparator<? super T> comparator, int i) {
        ObjectHelper.ColorUtils(comparator, "comparator is null");
        return (Single<List<T>>) toList(i).map(Functions.ColorUtilsCompanion((Comparator) comparator));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Single<List<T>> toSortedList(int i) {
        return toSortedList(Functions.ToggleMessage(), i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<T> unsubscribeOn(Scheduler scheduler) {
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableUnsubscribeOn(this, scheduler));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j) {
        return window(j, j, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, long j2) {
        return window(j, j2, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, long j2, int i) {
        ObjectHelper.IsEnabledMessageCompanion(j2, "skip");
        ObjectHelper.IsEnabledMessageCompanion(j, "count");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableWindow(this, j, j2, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, long j2, TimeUnit timeUnit) {
        return window(j, j2, timeUnit, Schedulers.IsEnabledMessageCompanion(), bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        return window(j, j2, timeUnit, scheduler, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, long j2, TimeUnit timeUnit, Scheduler scheduler, int i) {
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        ObjectHelper.IsEnabledMessageCompanion(j, "timespan");
        ObjectHelper.IsEnabledMessageCompanion(j2, "timeskip");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableWindowTimed(this, j, j2, timeUnit, scheduler, Long.MAX_VALUE, i, false));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, TimeUnit timeUnit) {
        return window(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), Long.MAX_VALUE, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, TimeUnit timeUnit, long j2) {
        return window(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), j2, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, TimeUnit timeUnit, long j2, boolean z) {
        return window(j, timeUnit, Schedulers.IsEnabledMessageCompanion(), j2, z);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return window(j, timeUnit, scheduler, Long.MAX_VALUE, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, TimeUnit timeUnit, Scheduler scheduler, long j2) {
        return window(j, timeUnit, scheduler, j2, false);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, TimeUnit timeUnit, Scheduler scheduler, long j2, boolean z) {
        return window(j, timeUnit, scheduler, j2, z, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final Flowable<Flowable<T>> window(long j, TimeUnit timeUnit, Scheduler scheduler, long j2, boolean z, int i) {
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        ObjectHelper.ColorUtils(scheduler, "scheduler is null");
        ObjectHelper.ColorUtils(timeUnit, "unit is null");
        ObjectHelper.IsEnabledMessageCompanion(j2, "count");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableWindowTimed(this, j, j, timeUnit, scheduler, j2, i, z));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <B> Flowable<Flowable<T>> window(Publisher<B> publisher) {
        return window(publisher, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <B> Flowable<Flowable<T>> window(Publisher<B> publisher, int i) {
        ObjectHelper.ColorUtils(publisher, "boundaryIndicator is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableWindowBoundary(this, publisher, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, V> Flowable<Flowable<T>> window(Publisher<U> publisher, Function<? super U, ? extends Publisher<V>> function) {
        return window(publisher, function, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, V> Flowable<Flowable<T>> window(Publisher<U> publisher, Function<? super U, ? extends Publisher<V>> function, int i) {
        ObjectHelper.ColorUtils(publisher, "openingIndicator is null");
        ObjectHelper.ColorUtils(function, "closingIndicator is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableWindowBoundarySelector(this, publisher, function, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <B> Flowable<Flowable<T>> window(Callable<? extends Publisher<B>> callable) {
        return window(callable, bufferSize());
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <B> Flowable<Flowable<T>> window(Callable<? extends Publisher<B>> callable, int i) {
        ObjectHelper.ColorUtils(callable, "boundaryIndicatorSupplier is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "bufferSize");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableWindowBoundarySupplier(this, callable, i));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, R> Flowable<R> withLatestFrom(Publisher<? extends U> publisher, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        ObjectHelper.ColorUtils(biFunction, "combiner is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableWithLatestFrom(this, biFunction, publisher));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <T1, T2, R> Flowable<R> withLatestFrom(Publisher<T1> publisher, Publisher<T2> publisher2, Function3<? super T, ? super T1, ? super T2, R> function3) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        return withLatestFrom((Publisher<?>[]) new Publisher[]{publisher, publisher2}, Functions.FlutterError(function3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <T1, T2, T3, R> Flowable<R> withLatestFrom(Publisher<T1> publisher, Publisher<T2> publisher2, Publisher<T3> publisher3, Function4<? super T, ? super T1, ? super T2, ? super T3, R> function4) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        return withLatestFrom((Publisher<?>[]) new Publisher[]{publisher, publisher2, publisher3}, Functions.ColorUtils((Function4) function4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <T1, T2, T3, T4, R> Flowable<R> withLatestFrom(Publisher<T1> publisher, Publisher<T2> publisher2, Publisher<T3> publisher3, Publisher<T4> publisher4, Function5<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> function5) {
        ObjectHelper.ColorUtils(publisher, "source1 is null");
        ObjectHelper.ColorUtils(publisher2, "source2 is null");
        ObjectHelper.ColorUtils(publisher3, "source3 is null");
        ObjectHelper.ColorUtils(publisher4, "source4 is null");
        return withLatestFrom((Publisher<?>[]) new Publisher[]{publisher, publisher2, publisher3, publisher4}, Functions.IsEnabledMessageCompanion(function5));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> withLatestFrom(Publisher<?>[] publisherArr, Function<? super Object[], R> function) {
        ObjectHelper.ColorUtils(publisherArr, "others is null");
        ObjectHelper.ColorUtils(function, "combiner is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableWithLatestFromMany(this, publisherArr, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <R> Flowable<R> withLatestFrom(Iterable<? extends Publisher<?>> iterable, Function<? super Object[], R> function) {
        ObjectHelper.ColorUtils(iterable, "others is null");
        ObjectHelper.ColorUtils(function, "combiner is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableWithLatestFromMany(this, iterable, function));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, R> Flowable<R> zipWith(Iterable<U> iterable, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(iterable, "other is null");
        ObjectHelper.ColorUtils(biFunction, "zipper is null");
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableZipIterable(this, iterable, biFunction));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, R> Flowable<R> zipWith(Publisher<? extends U> publisher, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(publisher, "other is null");
        return zip(this, publisher, biFunction);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, R> Flowable<R> zipWith(Publisher<? extends U> publisher, BiFunction<? super T, ? super U, ? extends R> biFunction, boolean z) {
        return zip(this, publisher, biFunction, z);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final <U, R> Flowable<R> zipWith(Publisher<? extends U> publisher, BiFunction<? super T, ? super U, ? extends R> biFunction, boolean z, int i) {
        return zip(this, publisher, biFunction, z, i);
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final TestSubscriber<T> test() {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>();
        subscribe((FlowableSubscriber) testSubscriber);
        return testSubscriber;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final TestSubscriber<T> test(long j) {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>(j);
        subscribe((FlowableSubscriber) testSubscriber);
        return testSubscriber;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public final TestSubscriber<T> test(long j, boolean z) {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>(j);
        if (z) {
            testSubscriber.cancel();
        }
        subscribe((FlowableSubscriber) testSubscriber);
        return testSubscriber;
    }

    public static int bufferSize() {
        return BUFFER_SIZE;
    }
}
