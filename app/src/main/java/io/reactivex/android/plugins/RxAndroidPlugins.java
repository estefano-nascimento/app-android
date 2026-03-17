package io.reactivex.android.plugins;

import io.reactivex.Scheduler;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class RxAndroidPlugins {
    private static volatile Function<Scheduler, Scheduler> ColorUtilsCompanion;
    private static volatile Function<Callable<Scheduler>, Scheduler> FlutterError;

    public static Scheduler ColorUtils(Callable<Scheduler> callable) {
        Function<Callable<Scheduler>, Scheduler> function = FlutterError;
        if (function == null) {
            return FlutterError(callable);
        }
        Scheduler scheduler = (Scheduler) ColorUtils(function, callable);
        if (scheduler != null) {
            return scheduler;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    public static Scheduler ColorUtilsCompanion(Scheduler scheduler) {
        if (scheduler == null) {
            throw new NullPointerException("scheduler == null");
        }
        Function<Scheduler, Scheduler> function = ColorUtilsCompanion;
        return function == null ? scheduler : (Scheduler) ColorUtils(function, scheduler);
    }

    private static Scheduler FlutterError(Callable<Scheduler> callable) {
        try {
            Scheduler schedulerCall = callable.call();
            if (schedulerCall != null) {
                return schedulerCall;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw Exceptions.FlutterError(th);
        }
    }

    private static <T, R> R ColorUtils(Function<T, R> function, T t) {
        try {
            return function.apply(t);
        } catch (Throwable th) {
            throw Exceptions.FlutterError(th);
        }
    }

    private RxAndroidPlugins() {
        throw new AssertionError("No instances.");
    }
}
