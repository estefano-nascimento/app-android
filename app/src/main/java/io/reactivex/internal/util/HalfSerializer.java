package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class HalfSerializer {
    private HalfSerializer() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void ColorUtilsCompanion(Subscriber<? super T> subscriber, T t, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            subscriber.onNext(t);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
                if (thColorUtils != null) {
                    subscriber.onError(thColorUtils);
                } else {
                    subscriber.onComplete();
                }
            }
        }
    }

    public static void ColorUtils(Subscriber<?> subscriber, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
            if (thColorUtils != null) {
                subscriber.onError(thColorUtils);
            } else {
                subscriber.onComplete();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void ColorUtilsCompanion(Observer<? super T> observer, T t, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            observer.onNext(t);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
                if (thColorUtils != null) {
                    observer.onError(thColorUtils);
                } else {
                    observer.onComplete();
                }
            }
        }
    }

    public static void ColorUtilsCompanion(Observer<?> observer, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
            if (thColorUtils != null) {
                observer.onError(thColorUtils);
            } else {
                observer.onComplete();
            }
        }
    }

    public static void IsEnabledMessageCompanion(Observer<?> observer, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (ExceptionHelper.IsEnabledMessageCompanion(atomicThrowable, th)) {
            if (atomicInteger.getAndIncrement() == 0) {
                observer.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                return;
            }
            return;
        }
        RxJavaPlugins.IsEnabledMessageCompanion(th);
    }

    public static void ColorUtilsCompanion(Subscriber<?> subscriber, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (ExceptionHelper.IsEnabledMessageCompanion(atomicThrowable, th)) {
            if (atomicInteger.getAndIncrement() == 0) {
                subscriber.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                return;
            }
            return;
        }
        RxJavaPlugins.IsEnabledMessageCompanion(th);
    }
}
