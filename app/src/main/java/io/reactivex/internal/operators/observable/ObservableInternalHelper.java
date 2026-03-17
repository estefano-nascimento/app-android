package io.reactivex.internal.operators.observable;

import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observables.ConnectableObservable;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableInternalHelper {
    private ObservableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }

    static final class SimpleGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {
        final Consumer<Emitter<T>> ColorUtils;

        @Override // io.reactivex.functions.BiFunction
        public final /* synthetic */ Object apply(Object obj, Object obj2) throws Exception {
            this.ColorUtils.accept((Emitter) obj2);
            return obj;
        }

        SimpleGenerator(Consumer<Emitter<T>> consumer) {
            this.ColorUtils = consumer;
        }
    }

    public static <T, S> BiFunction<S, Emitter<T>, S> FlutterError(Consumer<Emitter<T>> consumer) {
        return new SimpleGenerator(consumer);
    }

    static final class SimpleBiGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {
        final BiConsumer<S, Emitter<T>> ColorUtilsCompanion;

        @Override // io.reactivex.functions.BiFunction
        public final /* synthetic */ Object apply(Object obj, Object obj2) throws Exception {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(obj, (Emitter) obj2);
            return obj;
        }

        SimpleBiGenerator(BiConsumer<S, Emitter<T>> biConsumer) {
            this.ColorUtilsCompanion = biConsumer;
        }
    }

    public static <T, S> BiFunction<S, Emitter<T>, S> IsEnabledMessage(BiConsumer<S, Emitter<T>> biConsumer) {
        return new SimpleBiGenerator(biConsumer);
    }

    static final class ItemDelayFunction<T, U> implements Function<T, ObservableSource<T>> {
        final Function<? super T, ? extends ObservableSource<U>> IsEnabledMessage;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            return new ObservableTake((ObservableSource) ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(obj), "The itemDelay returned a null ObservableSource"), 1L).map(Functions.ColorUtilsCompanion(obj)).defaultIfEmpty(obj);
        }

        ItemDelayFunction(Function<? super T, ? extends ObservableSource<U>> function) {
            this.IsEnabledMessage = function;
        }
    }

    public static <T, U> Function<T, ObservableSource<T>> IsEnabledMessage(Function<? super T, ? extends ObservableSource<U>> function) {
        return new ItemDelayFunction(function);
    }

    static final class ObserverOnNext<T> implements Consumer<T> {
        final Observer<T> IsEnabledMessage;

        ObserverOnNext(Observer<T> observer) {
            this.IsEnabledMessage = observer;
        }

        @Override // io.reactivex.functions.Consumer
        public final void accept(T t) throws Exception {
            this.IsEnabledMessage.onNext(t);
        }
    }

    static final class ObserverOnError<T> implements Consumer<Throwable> {
        final Observer<T> IsEnabledMessage;

        @Override // io.reactivex.functions.Consumer
        public final /* synthetic */ void accept(Throwable th) throws Exception {
            this.IsEnabledMessage.onError(th);
        }

        ObserverOnError(Observer<T> observer) {
            this.IsEnabledMessage = observer;
        }
    }

    static final class ObserverOnComplete<T> implements Action {
        final Observer<T> FlutterError;

        ObserverOnComplete(Observer<T> observer) {
            this.FlutterError = observer;
        }

        @Override // io.reactivex.functions.Action
        public final void run() throws Exception {
            this.FlutterError.onComplete();
        }
    }

    public static <T> Consumer<T> FlutterError(Observer<T> observer) {
        return new ObserverOnNext(observer);
    }

    public static <T> Consumer<Throwable> ColorUtilsCompanion(Observer<T> observer) {
        return new ObserverOnError(observer);
    }

    public static <T> Action IsEnabledMessageCompanion(Observer<T> observer) {
        return new ObserverOnComplete(observer);
    }

    static final class FlatMapWithCombinerInner<U, R, T> implements Function<U, R> {
        private final BiFunction<? super T, ? super U, ? extends R> ColorUtilsCompanion;
        private final T FlutterError;

        FlatMapWithCombinerInner(BiFunction<? super T, ? super U, ? extends R> biFunction, T t) {
            this.ColorUtilsCompanion = biFunction;
            this.FlutterError = t;
        }

        @Override // io.reactivex.functions.Function
        public final R apply(U u) throws Exception {
            return this.ColorUtilsCompanion.apply(this.FlutterError, u);
        }
    }

    static final class FlatMapWithCombinerOuter<T, R, U> implements Function<T, ObservableSource<R>> {
        private final BiFunction<? super T, ? super U, ? extends R> ColorUtilsCompanion;
        private final Function<? super T, ? extends ObservableSource<? extends U>> IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            return new ObservableMap((ObservableSource) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(obj), "The mapper returned a null ObservableSource"), new FlatMapWithCombinerInner(this.ColorUtilsCompanion, obj));
        }

        FlatMapWithCombinerOuter(BiFunction<? super T, ? super U, ? extends R> biFunction, Function<? super T, ? extends ObservableSource<? extends U>> function) {
            this.ColorUtilsCompanion = biFunction;
            this.IsEnabledMessageCompanion = function;
        }
    }

    public static <T, U, R> Function<T, ObservableSource<R>> IsEnabledMessageCompanion(Function<? super T, ? extends ObservableSource<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        return new FlatMapWithCombinerOuter(biFunction, function);
    }

    static final class FlatMapIntoIterable<T, U> implements Function<T, ObservableSource<U>> {
        private final Function<? super T, ? extends Iterable<? extends U>> ColorUtilsCompanion;

        FlatMapIntoIterable(Function<? super T, ? extends Iterable<? extends U>> function) {
            this.ColorUtilsCompanion = function;
        }

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            return new ObservableFromIterable((Iterable) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(obj), "The mapper returned a null Iterable"));
        }
    }

    public static <T, U> Function<T, ObservableSource<U>> FlutterError(Function<? super T, ? extends Iterable<? extends U>> function) {
        return new FlatMapIntoIterable(function);
    }

    enum MapToInt implements Function<Object, Object> {
        INSTANCE;

        @Override // io.reactivex.functions.Function
        public final Object apply(Object obj) throws Exception {
            return 0;
        }
    }

    public static <T> Callable<ConnectableObservable<T>> IsEnabledMessage(Observable<T> observable) {
        return new ReplayCallable(observable);
    }

    public static <T> Callable<ConnectableObservable<T>> IsEnabledMessage(Observable<T> observable, int i) {
        return new BufferedReplayCallable(observable, i);
    }

    public static <T> Callable<ConnectableObservable<T>> ColorUtils(Observable<T> observable, int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return new BufferedTimedReplayCallable(observable, i, j, timeUnit, scheduler);
    }

    public static <T> Callable<ConnectableObservable<T>> IsEnabledMessageCompanion(Observable<T> observable, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return new TimedReplayCallable(observable, j, timeUnit, scheduler);
    }

    public static <T, R> Function<Observable<T>, ObservableSource<R>> ColorUtilsCompanion(Function<? super Observable<T>, ? extends ObservableSource<R>> function, Scheduler scheduler) {
        return new ReplayFunction(function, scheduler);
    }

    static final class ZipIterableFunction<T, R> implements Function<List<ObservableSource<? extends T>>, ObservableSource<? extends R>> {
        private final Function<? super Object[], ? extends R> FlutterError;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            return Observable.zipIterable((List) obj, this.FlutterError, false, Observable.bufferSize());
        }

        ZipIterableFunction(Function<? super Object[], ? extends R> function) {
            this.FlutterError = function;
        }
    }

    public static <T, R> Function<List<ObservableSource<? extends T>>, ObservableSource<? extends R>> ColorUtilsCompanion(Function<? super Object[], ? extends R> function) {
        return new ZipIterableFunction(function);
    }

    static final class ReplayCallable<T> implements Callable<ConnectableObservable<T>> {
        private final Observable<T> IsEnabledMessageCompanion;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() throws Exception {
            return this.IsEnabledMessageCompanion.replay();
        }

        ReplayCallable(Observable<T> observable) {
            this.IsEnabledMessageCompanion = observable;
        }
    }

    static final class BufferedReplayCallable<T> implements Callable<ConnectableObservable<T>> {
        private final Observable<T> ColorUtils;
        private final int ColorUtilsCompanion;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() throws Exception {
            return this.ColorUtils.replay(this.ColorUtilsCompanion);
        }

        BufferedReplayCallable(Observable<T> observable, int i) {
            this.ColorUtils = observable;
            this.ColorUtilsCompanion = i;
        }
    }

    static final class BufferedTimedReplayCallable<T> implements Callable<ConnectableObservable<T>> {
        private final long ColorUtils;
        private final Scheduler ColorUtilsCompanion;
        private final int FlutterError;
        private final TimeUnit IsEnabledMessage;
        private final Observable<T> IsEnabledMessageCompanion;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() throws Exception {
            return this.IsEnabledMessageCompanion.replay(this.FlutterError, this.ColorUtils, this.IsEnabledMessage, this.ColorUtilsCompanion);
        }

        BufferedTimedReplayCallable(Observable<T> observable, int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.IsEnabledMessageCompanion = observable;
            this.FlutterError = i;
            this.ColorUtils = j;
            this.IsEnabledMessage = timeUnit;
            this.ColorUtilsCompanion = scheduler;
        }
    }

    static final class TimedReplayCallable<T> implements Callable<ConnectableObservable<T>> {
        private final TimeUnit ColorUtilsCompanion;
        private final Observable<T> FlutterError;
        private final Scheduler IsEnabledMessage;
        private final long IsEnabledMessageCompanion;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() throws Exception {
            return this.FlutterError.replay(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage);
        }

        TimedReplayCallable(Observable<T> observable, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.FlutterError = observable;
            this.IsEnabledMessageCompanion = j;
            this.ColorUtilsCompanion = timeUnit;
            this.IsEnabledMessage = scheduler;
        }
    }

    static final class ReplayFunction<T, R> implements Function<Observable<T>, ObservableSource<R>> {
        private final Function<? super Observable<T>, ? extends ObservableSource<R>> ColorUtils;
        private final Scheduler IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            return Observable.wrap((ObservableSource) ObjectHelper.ColorUtils(this.ColorUtils.apply((Observable) obj), "The selector returned a null ObservableSource")).observeOn(this.IsEnabledMessageCompanion);
        }

        ReplayFunction(Function<? super Observable<T>, ? extends ObservableSource<R>> function, Scheduler scheduler) {
            this.ColorUtils = function;
            this.IsEnabledMessageCompanion = scheduler;
        }
    }
}
