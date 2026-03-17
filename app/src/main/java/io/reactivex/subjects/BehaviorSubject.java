package io.reactivex.subjects;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes5.dex */
public final class BehaviorSubject<T> extends Subject<T> {
    long ColorUtilsCompanion;
    final ReadWriteLock IsEnabledMessage;
    final Lock IsEnabledMessageCompanion;
    final AtomicReference<BehaviorDisposable<T>[]> Messages_gKt;
    final AtomicReference<Throwable> ToggleMessage;
    public final AtomicReference<Object> ToggleMessageCompanion;
    final Lock WakelockPlusApiCompanion;
    private static final Object[] WakelockPlusApi = new Object[0];
    static final BehaviorDisposable[] ColorUtils = new BehaviorDisposable[0];
    static final BehaviorDisposable[] FlutterError = new BehaviorDisposable[0];

    @CheckReturnValue
    public static <T> BehaviorSubject<T> FlutterError() {
        return new BehaviorSubject<>();
    }

    @CheckReturnValue
    public static <T> BehaviorSubject<T> ColorUtils(T t) {
        return new BehaviorSubject<>(t);
    }

    BehaviorSubject() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.IsEnabledMessage = reentrantReadWriteLock;
        this.IsEnabledMessageCompanion = reentrantReadWriteLock.readLock();
        this.WakelockPlusApiCompanion = reentrantReadWriteLock.writeLock();
        this.Messages_gKt = new AtomicReference<>(ColorUtils);
        this.ToggleMessageCompanion = new AtomicReference<>();
        this.ToggleMessage = new AtomicReference<>();
    }

    private BehaviorSubject(T t) {
        this();
        this.ToggleMessageCompanion.lazySet(ObjectHelper.ColorUtils((Object) t, "defaultValue is null"));
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        BehaviorDisposable<T>[] behaviorDisposableArr;
        BehaviorDisposable[] behaviorDisposableArr2;
        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList;
        BehaviorDisposable<T> behaviorDisposable = new BehaviorDisposable<>(observer, this);
        observer.onSubscribe(behaviorDisposable);
        do {
            behaviorDisposableArr = this.Messages_gKt.get();
            if (behaviorDisposableArr == FlutterError) {
                Throwable th = this.ToggleMessage.get();
                if (th == ExceptionHelper.IsEnabledMessage) {
                    observer.onComplete();
                    return;
                } else {
                    observer.onError(th);
                    return;
                }
            }
            int length = behaviorDisposableArr.length;
            behaviorDisposableArr2 = new BehaviorDisposable[length + 1];
            System.arraycopy(behaviorDisposableArr, 0, behaviorDisposableArr2, 0, length);
            behaviorDisposableArr2[length] = behaviorDisposable;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.Messages_gKt, behaviorDisposableArr, behaviorDisposableArr2));
        if (behaviorDisposable.ColorUtilsCompanion) {
            IsEnabledMessage(behaviorDisposable);
            return;
        }
        if (behaviorDisposable.ColorUtilsCompanion) {
            return;
        }
        synchronized (behaviorDisposable) {
            if (behaviorDisposable.ColorUtilsCompanion) {
                return;
            }
            if (behaviorDisposable.WakelockPlusApiCompanion) {
                return;
            }
            BehaviorSubject<T> behaviorSubject = behaviorDisposable.ToggleMessage;
            Lock lock = behaviorSubject.IsEnabledMessageCompanion;
            lock.lock();
            behaviorDisposable.FlutterError = behaviorSubject.ColorUtilsCompanion;
            Object obj = behaviorSubject.ToggleMessageCompanion.get();
            lock.unlock();
            behaviorDisposable.ColorUtils = obj != null;
            behaviorDisposable.WakelockPlusApiCompanion = true;
            if (obj == null || behaviorDisposable.test(obj)) {
                return;
            }
            while (!behaviorDisposable.ColorUtilsCompanion) {
                synchronized (behaviorDisposable) {
                    appendOnlyLinkedArrayList = behaviorDisposable.ToggleMessageCompanion;
                    if (appendOnlyLinkedArrayList == null) {
                        behaviorDisposable.ColorUtils = false;
                        return;
                    }
                    behaviorDisposable.ToggleMessageCompanion = null;
                }
                appendOnlyLinkedArrayList.IsEnabledMessageCompanion(behaviorDisposable);
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (this.ToggleMessage.get() != null) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        ObjectHelper.ColorUtils((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.ToggleMessage.get() != null) {
            return;
        }
        Object objIsEnabledMessageCompanion = NotificationLite.IsEnabledMessageCompanion(t);
        FlutterError(objIsEnabledMessageCompanion);
        for (BehaviorDisposable<T> behaviorDisposable : this.Messages_gKt.get()) {
            behaviorDisposable.FlutterError(objIsEnabledMessageCompanion, this.ColorUtilsCompanion);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ToggleMessage, null, th)) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        Object objIsEnabledMessageCompanion = NotificationLite.IsEnabledMessageCompanion(th);
        AtomicReference<BehaviorDisposable<T>[]> atomicReference = this.Messages_gKt;
        BehaviorDisposable<T>[] behaviorDisposableArr = FlutterError;
        BehaviorDisposable<T>[] andSet = atomicReference.getAndSet(behaviorDisposableArr);
        if (andSet != behaviorDisposableArr) {
            FlutterError(objIsEnabledMessageCompanion);
        }
        for (BehaviorDisposable<T> behaviorDisposable : andSet) {
            behaviorDisposable.FlutterError(objIsEnabledMessageCompanion, this.ColorUtilsCompanion);
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ToggleMessage, null, ExceptionHelper.IsEnabledMessage)) {
            Object objColorUtils = NotificationLite.ColorUtils();
            AtomicReference<BehaviorDisposable<T>[]> atomicReference = this.Messages_gKt;
            BehaviorDisposable<T>[] behaviorDisposableArr = FlutterError;
            BehaviorDisposable<T>[] andSet = atomicReference.getAndSet(behaviorDisposableArr);
            if (andSet != behaviorDisposableArr) {
                FlutterError(objColorUtils);
            }
            for (BehaviorDisposable<T> behaviorDisposable : andSet) {
                behaviorDisposable.FlutterError(objColorUtils, this.ColorUtilsCompanion);
            }
        }
    }

    final void IsEnabledMessage(BehaviorDisposable<T> behaviorDisposable) {
        BehaviorDisposable<T>[] behaviorDisposableArr;
        BehaviorDisposable[] behaviorDisposableArr2;
        do {
            behaviorDisposableArr = this.Messages_gKt.get();
            int length = behaviorDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (behaviorDisposableArr[i] == behaviorDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                behaviorDisposableArr2 = ColorUtils;
            } else {
                BehaviorDisposable[] behaviorDisposableArr3 = new BehaviorDisposable[length - 1];
                System.arraycopy(behaviorDisposableArr, 0, behaviorDisposableArr3, 0, i);
                System.arraycopy(behaviorDisposableArr, i + 1, behaviorDisposableArr3, i, (length - i) - 1);
                behaviorDisposableArr2 = behaviorDisposableArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.Messages_gKt, behaviorDisposableArr, behaviorDisposableArr2));
    }

    private void FlutterError(Object obj) {
        this.WakelockPlusApiCompanion.lock();
        this.ColorUtilsCompanion++;
        this.ToggleMessageCompanion.lazySet(obj);
        this.WakelockPlusApiCompanion.unlock();
    }

    static final class BehaviorDisposable<T> implements Disposable, AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {
        boolean ColorUtils;
        volatile boolean ColorUtilsCompanion;
        long FlutterError;
        boolean IsEnabledMessage;
        final Observer<? super T> IsEnabledMessageCompanion;
        final BehaviorSubject<T> ToggleMessage;
        AppendOnlyLinkedArrayList<Object> ToggleMessageCompanion;
        boolean WakelockPlusApiCompanion;

        BehaviorDisposable(Observer<? super T> observer, BehaviorSubject<T> behaviorSubject) {
            this.IsEnabledMessageCompanion = observer;
            this.ToggleMessage = behaviorSubject;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.ToggleMessage.IsEnabledMessage(this);
        }

        final void FlutterError(Object obj, long j) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            if (!this.IsEnabledMessage) {
                synchronized (this) {
                    if (this.ColorUtilsCompanion) {
                        return;
                    }
                    if (this.FlutterError == j) {
                        return;
                    }
                    if (this.ColorUtils) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ToggleMessageCompanion;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                            this.ToggleMessageCompanion = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.FlutterError(obj);
                        return;
                    }
                    this.WakelockPlusApiCompanion = true;
                    this.IsEnabledMessage = true;
                }
            }
            test(obj);
        }

        @Override // io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate, io.reactivex.functions.Predicate
        public final boolean test(Object obj) {
            return this.ColorUtilsCompanion || NotificationLite.IsEnabledMessageCompanion(obj, this.IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }
    }
}
