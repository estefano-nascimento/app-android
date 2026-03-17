package io.reactivex.internal.operators.flowable;

import io.reactivex.Emitter;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableInternalHelper {
    private FlowableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SimpleGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {
        final Consumer<Emitter<T>> IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.BiFunction
        public final /* synthetic */ Object apply(Object obj, Object obj2) throws Exception {
            this.IsEnabledMessageCompanion.accept((Emitter) obj2);
            return obj;
        }

        SimpleGenerator(Consumer<Emitter<T>> consumer) {
            this.IsEnabledMessageCompanion = consumer;
        }
    }

    public static <T, S> BiFunction<S, Emitter<T>, S> FlutterError(Consumer<Emitter<T>> consumer) {
        return new SimpleGenerator(consumer);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SimpleBiGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {
        final BiConsumer<S, Emitter<T>> IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.BiFunction
        public final /* synthetic */ Object apply(Object obj, Object obj2) throws Exception {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(obj, (Emitter) obj2);
            return obj;
        }

        SimpleBiGenerator(BiConsumer<S, Emitter<T>> biConsumer) {
            this.IsEnabledMessageCompanion = biConsumer;
        }
    }

    public static <T, S> BiFunction<S, Emitter<T>, S> ColorUtilsCompanion(BiConsumer<S, Emitter<T>> biConsumer) {
        return new SimpleBiGenerator(biConsumer);
    }

    static final class ItemDelayFunction<T, U> implements Function<T, Publisher<T>> {
        final Function<? super T, ? extends Publisher<U>> IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            return new FlowableTakePublisher((Publisher) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(obj), "The itemDelay returned a null Publisher")).map(Functions.ColorUtilsCompanion(obj)).defaultIfEmpty(obj);
        }

        ItemDelayFunction(Function<? super T, ? extends Publisher<U>> function) {
            this.IsEnabledMessageCompanion = function;
        }
    }

    public static <T, U> Function<T, Publisher<T>> ColorUtilsCompanion(Function<? super T, ? extends Publisher<U>> function) {
        return new ItemDelayFunction(function);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SubscriberOnNext<T> implements Consumer<T> {
        final Subscriber<T> FlutterError;

        SubscriberOnNext(Subscriber<T> subscriber) {
            this.FlutterError = subscriber;
        }

        @Override // io.reactivex.functions.Consumer
        public final void accept(T t) throws Exception {
            this.FlutterError.onNext(t);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SubscriberOnError<T> implements Consumer<Throwable> {
        final Subscriber<T> IsEnabledMessage;

        @Override // io.reactivex.functions.Consumer
        public final /* synthetic */ void accept(Throwable th) throws Exception {
            this.IsEnabledMessage.onError(th);
        }

        SubscriberOnError(Subscriber<T> subscriber) {
            this.IsEnabledMessage = subscriber;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SubscriberOnComplete<T> implements Action {
        final Subscriber<T> ColorUtils;

        SubscriberOnComplete(Subscriber<T> subscriber) {
            this.ColorUtils = subscriber;
        }

        @Override // io.reactivex.functions.Action
        public final void run() throws Exception {
            this.ColorUtils.onComplete();
        }
    }

    public static <T> Consumer<T> ColorUtils(Subscriber<T> subscriber) {
        return new SubscriberOnNext(subscriber);
    }

    public static <T> Consumer<Throwable> IsEnabledMessage(Subscriber<T> subscriber) {
        return new SubscriberOnError(subscriber);
    }

    public static <T> Action FlutterError(Subscriber<T> subscriber) {
        return new SubscriberOnComplete(subscriber);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class FlatMapWithCombinerInner<U, R, T> implements Function<U, R> {
        private final T ColorUtilsCompanion;
        private final BiFunction<? super T, ? super U, ? extends R> FlutterError;

        FlatMapWithCombinerInner(BiFunction<? super T, ? super U, ? extends R> biFunction, T t) {
            this.FlutterError = biFunction;
            this.ColorUtilsCompanion = t;
        }

        @Override // io.reactivex.functions.Function
        public final R apply(U u) throws Exception {
            return this.FlutterError.apply(this.ColorUtilsCompanion, u);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class FlatMapWithCombinerOuter<T, R, U> implements Function<T, Publisher<R>> {
        private final BiFunction<? super T, ? super U, ? extends R> ColorUtils;
        private final Function<? super T, ? extends Publisher<? extends U>> FlutterError;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            return new FlowableMapPublisher((Publisher) ObjectHelper.ColorUtils(this.FlutterError.apply(obj), "The mapper returned a null Publisher"), new FlatMapWithCombinerInner(this.ColorUtils, obj));
        }

        FlatMapWithCombinerOuter(BiFunction<? super T, ? super U, ? extends R> biFunction, Function<? super T, ? extends Publisher<? extends U>> function) {
            this.ColorUtils = biFunction;
            this.FlutterError = function;
        }
    }

    public static <T, U, R> Function<T, Publisher<R>> IsEnabledMessageCompanion(Function<? super T, ? extends Publisher<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        return new FlatMapWithCombinerOuter(biFunction, function);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class FlatMapIntoIterable<T, U> implements Function<T, Publisher<U>> {
        private final Function<? super T, ? extends Iterable<? extends U>> IsEnabledMessage;

        FlatMapIntoIterable(Function<? super T, ? extends Iterable<? extends U>> function) {
            this.IsEnabledMessage = function;
        }

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            return new FlowableFromIterable((Iterable) ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(obj), "The mapper returned a null Iterable"));
        }
    }

    public static <T, U> Function<T, Publisher<U>> FlutterError(Function<? super T, ? extends Iterable<? extends U>> function) {
        return new FlatMapIntoIterable(function);
    }

    public static <T> Callable<ConnectableFlowable<T>> ColorUtils(Flowable<T> flowable) {
        return new ReplayCallable(flowable);
    }

    public static <T> Callable<ConnectableFlowable<T>> IsEnabledMessage(Flowable<T> flowable, int i) {
        return new BufferedReplayCallable(flowable, i);
    }

    public static <T> Callable<ConnectableFlowable<T>> IsEnabledMessage(Flowable<T> flowable, int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return new BufferedTimedReplay(flowable, i, j, timeUnit, scheduler);
    }

    public static <T> Callable<ConnectableFlowable<T>> ColorUtils(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return new TimedReplay(flowable, j, timeUnit, scheduler);
    }

    public static <T, R> Function<Flowable<T>, Publisher<R>> IsEnabledMessageCompanion(Function<? super Flowable<T>, ? extends Publisher<R>> function, Scheduler scheduler) {
        return new ReplayFunction(function, scheduler);
    }

    public enum RequestMax implements Consumer<Subscription> {
        INSTANCE;

        @Override // io.reactivex.functions.Consumer
        public final /* synthetic */ void accept(Subscription subscription) throws Exception {
            subscription.request(Long.MAX_VALUE);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ZipIterableFunction<T, R> implements Function<List<Publisher<? extends T>>, Publisher<? extends R>> {
        private final Function<? super Object[], ? extends R> ColorUtilsCompanion;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            return Flowable.zipIterable((List) obj, this.ColorUtilsCompanion, false, Flowable.bufferSize());
        }

        ZipIterableFunction(Function<? super Object[], ? extends R> function) {
            this.ColorUtilsCompanion = function;
        }
    }

    public static <T, R> Function<List<Publisher<? extends T>>, Publisher<? extends R>> IsEnabledMessage(Function<? super Object[], ? extends R> function) {
        return new ZipIterableFunction(function);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ReplayCallable<T> implements Callable<ConnectableFlowable<T>> {
        private final Flowable<T> IsEnabledMessage;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() throws Exception {
            return this.IsEnabledMessage.replay();
        }

        ReplayCallable(Flowable<T> flowable) {
            this.IsEnabledMessage = flowable;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class BufferedReplayCallable<T> implements Callable<ConnectableFlowable<T>> {
        private final int ColorUtilsCompanion;
        private final Flowable<T> IsEnabledMessage;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() throws Exception {
            return this.IsEnabledMessage.replay(this.ColorUtilsCompanion);
        }

        BufferedReplayCallable(Flowable<T> flowable, int i) {
            this.IsEnabledMessage = flowable;
            this.ColorUtilsCompanion = i;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class BufferedTimedReplay<T> implements Callable<ConnectableFlowable<T>> {
        private final Flowable<T> ColorUtils;
        private final int ColorUtilsCompanion;
        private final Scheduler FlutterError;
        private final TimeUnit IsEnabledMessage;
        private final long IsEnabledMessageCompanion;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() throws Exception {
            return this.ColorUtils.replay(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError);
        }

        BufferedTimedReplay(Flowable<T> flowable, int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.ColorUtils = flowable;
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessageCompanion = j;
            this.IsEnabledMessage = timeUnit;
            this.FlutterError = scheduler;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class TimedReplay<T> implements Callable<ConnectableFlowable<T>> {
        private final Scheduler ColorUtils;
        private final long ColorUtilsCompanion;
        private final TimeUnit FlutterError;
        private final Flowable<T> IsEnabledMessage;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() throws Exception {
            return this.IsEnabledMessage.replay(this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils);
        }

        TimedReplay(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.IsEnabledMessage = flowable;
            this.ColorUtilsCompanion = j;
            this.FlutterError = timeUnit;
            this.ColorUtils = scheduler;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ReplayFunction<T, R> implements Function<Flowable<T>, Publisher<R>> {
        private final Function<? super Flowable<T>, ? extends Publisher<R>> ColorUtils;
        private final Scheduler IsEnabledMessage;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            return Flowable.fromPublisher((Publisher) ObjectHelper.ColorUtils(this.ColorUtils.apply((Flowable) obj), "The selector returned a null Publisher")).observeOn(this.IsEnabledMessage);
        }

        ReplayFunction(Function<? super Flowable<T>, ? extends Publisher<R>> function, Scheduler scheduler) {
            this.ColorUtils = function;
            this.IsEnabledMessage = scheduler;
        }
    }
}
