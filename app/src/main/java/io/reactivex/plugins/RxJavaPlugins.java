package io.reactivex.plugins;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class RxJavaPlugins {
    static volatile Function<? super Callable<Scheduler>, ? extends Scheduler> ArtificialStackFrames;
    static volatile Function<? super Completable, ? extends Completable> ColorUtils;
    static volatile BooleanSupplier ColorUtilsCompanion;
    static volatile Function<? super Scheduler, ? extends Scheduler> CoroutineDebuggingKt;
    static volatile boolean FlutterError;
    static volatile Function<? super Observable, ? extends Observable> ICustomTabsCallback;
    static volatile BiFunction<? super Maybe, ? super MaybeObserver, ? extends MaybeObserver> ICustomTabsCallbackDefault;
    static volatile BiFunction<? super Single, ? super SingleObserver, ? extends SingleObserver> ICustomTabsCallbackStub;
    static volatile Function<? super ParallelFlowable, ? extends ParallelFlowable> ICustomTabsCallbackStubProxy;
    static volatile Function<? super Single, ? extends Single> ICustomTabsCallback_Parcel;
    static volatile Function<? super Runnable, ? extends Runnable> ICustomTabsService;
    static volatile Function<? super Scheduler, ? extends Scheduler> ICustomTabsServiceDefault;
    static volatile Consumer<? super Throwable> IsEnabledMessage;
    static volatile boolean IsEnabledMessageCompanion;
    static volatile Function<? super ConnectableObservable, ? extends ConnectableObservable> Messages_gKt;
    static volatile Function<? super Flowable, ? extends Flowable> ToggleMessage;
    static volatile Function<? super Scheduler, ? extends Scheduler> ToggleMessageCompanion;
    static volatile BiFunction<? super Completable, ? super CompletableObserver, ? extends CompletableObserver> WakelockPlusApi;
    static volatile Function<? super Callable<Scheduler>, ? extends Scheduler> WakelockPlusApiCodec;
    static volatile Function<? super ConnectableFlowable, ? extends ConnectableFlowable> WakelockPlusApiCompanion;
    static volatile Function<? super Callable<Scheduler>, ? extends Scheduler> WakelockPlusApiCompanionExternalSyntheticLambda0;
    static volatile Function<? super Callable<Scheduler>, ? extends Scheduler> WakelockPlusApiCompanionExternalSyntheticLambda1;
    static volatile BiFunction<? super Flowable, ? super Subscriber, ? extends Subscriber> WakelockPlusApiCompanioncodec2;
    static volatile Function<? super Maybe, ? extends Maybe> _BOUNDARY;
    static volatile BiFunction<? super Observable, ? super Observer, ? extends Observer> _CREATION;

    public static Scheduler ColorUtils(Callable<Scheduler> callable) {
        ObjectHelper.ColorUtils(callable, "Scheduler Callable can't be null");
        Function<? super Callable<Scheduler>, ? extends Scheduler> function = WakelockPlusApiCodec;
        if (function == null) {
            return IsEnabledMessage(callable);
        }
        return (Scheduler) ObjectHelper.ColorUtils(IsEnabledMessage(function, callable), "Scheduler Callable result can't be null");
    }

    public static Scheduler FlutterError(Callable<Scheduler> callable) {
        ObjectHelper.ColorUtils(callable, "Scheduler Callable can't be null");
        Function<? super Callable<Scheduler>, ? extends Scheduler> function = WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (function == null) {
            return IsEnabledMessage(callable);
        }
        return (Scheduler) ObjectHelper.ColorUtils(IsEnabledMessage(function, callable), "Scheduler Callable result can't be null");
    }

    public static Scheduler ColorUtilsCompanion(Callable<Scheduler> callable) {
        ObjectHelper.ColorUtils(callable, "Scheduler Callable can't be null");
        Function<? super Callable<Scheduler>, ? extends Scheduler> function = WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (function == null) {
            return IsEnabledMessage(callable);
        }
        return (Scheduler) ObjectHelper.ColorUtils(IsEnabledMessage(function, callable), "Scheduler Callable result can't be null");
    }

    public static Scheduler IsEnabledMessageCompanion(Callable<Scheduler> callable) {
        ObjectHelper.ColorUtils(callable, "Scheduler Callable can't be null");
        Function<? super Callable<Scheduler>, ? extends Scheduler> function = ArtificialStackFrames;
        if (function == null) {
            return IsEnabledMessage(callable);
        }
        return (Scheduler) ObjectHelper.ColorUtils(IsEnabledMessage(function, callable), "Scheduler Callable result can't be null");
    }

    public static Scheduler ColorUtilsCompanion(Scheduler scheduler) {
        Function<? super Scheduler, ? extends Scheduler> function = ToggleMessageCompanion;
        return function == null ? scheduler : (Scheduler) IsEnabledMessage(function, scheduler);
    }

    public static void IsEnabledMessageCompanion(Throwable th) {
        Consumer<? super Throwable> consumer = IsEnabledMessage;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof OnErrorNotImplementedException) && !(th instanceof MissingBackpressureException) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof CompositeException)) {
            th = new UndeliverableException(th);
        }
        if (consumer != null) {
            try {
                consumer.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            }
        }
        th.printStackTrace();
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static Scheduler IsEnabledMessageCompanion(Scheduler scheduler) {
        Function<? super Scheduler, ? extends Scheduler> function = CoroutineDebuggingKt;
        return function == null ? scheduler : (Scheduler) IsEnabledMessage(function, scheduler);
    }

    public static Runnable ColorUtilsCompanion(Runnable runnable) {
        ObjectHelper.ColorUtils(runnable, "run is null");
        Function<? super Runnable, ? extends Runnable> function = ICustomTabsService;
        return function == null ? runnable : (Runnable) IsEnabledMessage(function, runnable);
    }

    public static Scheduler FlutterError(Scheduler scheduler) {
        Function<? super Scheduler, ? extends Scheduler> function = ICustomTabsServiceDefault;
        return function == null ? scheduler : (Scheduler) IsEnabledMessage(function, scheduler);
    }

    public static void ColorUtilsCompanion(Consumer<? super Throwable> consumer) {
        if (IsEnabledMessageCompanion) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        IsEnabledMessage = consumer;
    }

    public static <T> Subscriber<? super T> ColorUtils(Flowable<T> flowable, Subscriber<? super T> subscriber) {
        BiFunction<? super Flowable, ? super Subscriber, ? extends Subscriber> biFunction = WakelockPlusApiCompanioncodec2;
        return biFunction != null ? (Subscriber) ColorUtils(biFunction, flowable, subscriber) : subscriber;
    }

    public static <T> Observer<? super T> ColorUtils(Observable<T> observable, Observer<? super T> observer) {
        BiFunction<? super Observable, ? super Observer, ? extends Observer> biFunction = _CREATION;
        return biFunction != null ? (Observer) ColorUtils(biFunction, observable, observer) : observer;
    }

    public static <T> SingleObserver<? super T> ColorUtilsCompanion(Single<T> single, SingleObserver<? super T> singleObserver) {
        BiFunction<? super Single, ? super SingleObserver, ? extends SingleObserver> biFunction = ICustomTabsCallbackStub;
        return biFunction != null ? (SingleObserver) ColorUtils(biFunction, single, singleObserver) : singleObserver;
    }

    public static CompletableObserver ColorUtilsCompanion(Completable completable, CompletableObserver completableObserver) {
        BiFunction<? super Completable, ? super CompletableObserver, ? extends CompletableObserver> biFunction = WakelockPlusApi;
        return biFunction != null ? (CompletableObserver) ColorUtils(biFunction, completable, completableObserver) : completableObserver;
    }

    public static <T> MaybeObserver<? super T> ColorUtils(Maybe<T> maybe, MaybeObserver<? super T> maybeObserver) {
        BiFunction<? super Maybe, ? super MaybeObserver, ? extends MaybeObserver> biFunction = ICustomTabsCallbackDefault;
        return biFunction != null ? (MaybeObserver) ColorUtils(biFunction, maybe, maybeObserver) : maybeObserver;
    }

    public static <T> Maybe<T> IsEnabledMessageCompanion(Maybe<T> maybe) {
        Function<? super Maybe, ? extends Maybe> function = _BOUNDARY;
        return function != null ? (Maybe) IsEnabledMessage(function, maybe) : maybe;
    }

    public static <T> Flowable<T> ColorUtilsCompanion(Flowable<T> flowable) {
        Function<? super Flowable, ? extends Flowable> function = ToggleMessage;
        return function != null ? (Flowable) IsEnabledMessage(function, flowable) : flowable;
    }

    public static <T> ConnectableFlowable<T> IsEnabledMessage(ConnectableFlowable<T> connectableFlowable) {
        Function<? super ConnectableFlowable, ? extends ConnectableFlowable> function = WakelockPlusApiCompanion;
        return function != null ? (ConnectableFlowable) IsEnabledMessage(function, connectableFlowable) : connectableFlowable;
    }

    public static <T> Observable<T> ColorUtils(Observable<T> observable) {
        Function<? super Observable, ? extends Observable> function = ICustomTabsCallback;
        return function != null ? (Observable) IsEnabledMessage(function, observable) : observable;
    }

    public static <T> ConnectableObservable<T> ColorUtils(ConnectableObservable<T> connectableObservable) {
        Function<? super ConnectableObservable, ? extends ConnectableObservable> function = Messages_gKt;
        return function != null ? (ConnectableObservable) IsEnabledMessage(function, connectableObservable) : connectableObservable;
    }

    public static <T> Single<T> ColorUtilsCompanion(Single<T> single) {
        Function<? super Single, ? extends Single> function = ICustomTabsCallback_Parcel;
        return function != null ? (Single) IsEnabledMessage(function, single) : single;
    }

    public static Completable IsEnabledMessageCompanion(Completable completable) {
        Function<? super Completable, ? extends Completable> function = ColorUtils;
        return function != null ? (Completable) IsEnabledMessage(function, completable) : completable;
    }

    public static <T> ParallelFlowable<T> IsEnabledMessage(ParallelFlowable<T> parallelFlowable) {
        Function<? super ParallelFlowable, ? extends ParallelFlowable> function = ICustomTabsCallbackStubProxy;
        return function != null ? (ParallelFlowable) IsEnabledMessage(function, parallelFlowable) : parallelFlowable;
    }

    public static boolean IsEnabledMessage() {
        BooleanSupplier booleanSupplier = ColorUtilsCompanion;
        if (booleanSupplier == null) {
            return false;
        }
        try {
            return booleanSupplier.ColorUtils();
        } catch (Throwable th) {
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    private static <T, R> R IsEnabledMessage(Function<T, R> function, T t) {
        try {
            return function.apply(t);
        } catch (Throwable th) {
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    private static <T, U, R> R ColorUtils(BiFunction<T, U, R> biFunction, T t, U u) {
        try {
            return biFunction.apply(t, u);
        } catch (Throwable th) {
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    private static Scheduler IsEnabledMessage(Callable<Scheduler> callable) {
        try {
            return (Scheduler) ObjectHelper.ColorUtils(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    private RxJavaPlugins() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean ColorUtils() {
        return FlutterError;
    }
}
