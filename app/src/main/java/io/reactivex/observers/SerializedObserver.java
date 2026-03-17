package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class SerializedObserver<T> implements Observer<T>, Disposable {
    AppendOnlyLinkedArrayList<Object> ColorUtils;
    volatile boolean ColorUtilsCompanion;
    final boolean FlutterError;
    final Observer<? super T> IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    Disposable ToggleMessageCompanion;

    public SerializedObserver(Observer<? super T> observer) {
        this(observer, (byte) 0);
    }

    private SerializedObserver(Observer<? super T> observer, byte b) {
        this.IsEnabledMessage = observer;
        this.FlutterError = false;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.FlutterError(this.ToggleMessageCompanion, disposable)) {
            this.ToggleMessageCompanion = disposable;
            this.IsEnabledMessage.onSubscribe(this);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.ToggleMessageCompanion.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.ToggleMessageCompanion.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        if (this.ColorUtilsCompanion) {
            return;
        }
        if (t == null) {
            this.ToggleMessageCompanion.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            if (this.IsEnabledMessageCompanion) {
                AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtils;
                if (appendOnlyLinkedArrayList == null) {
                    appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                    this.ColorUtils = appendOnlyLinkedArrayList;
                }
                appendOnlyLinkedArrayList.FlutterError(NotificationLite.IsEnabledMessageCompanion(t));
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.IsEnabledMessage.onNext(t);
            while (true) {
                synchronized (this) {
                    AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList2 = this.ColorUtils;
                    if (appendOnlyLinkedArrayList2 == null) {
                        this.IsEnabledMessageCompanion = false;
                        return;
                    }
                    this.ColorUtils = null;
                    Observer<? super T> observer = this.IsEnabledMessage;
                    int i = appendOnlyLinkedArrayList2.ColorUtilsCompanion;
                    for (Object[] objArr = appendOnlyLinkedArrayList2.IsEnabledMessageCompanion; objArr != null; objArr = objArr[i]) {
                        for (int i2 = 0; i2 < i; i2++) {
                            Object[] objArr2 = objArr[i2];
                            if (objArr2 == null) {
                                break;
                            } else {
                                if (NotificationLite.ColorUtils(objArr2, observer)) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.ColorUtilsCompanion) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.ColorUtilsCompanion) {
                if (this.IsEnabledMessageCompanion) {
                    this.ColorUtilsCompanion = true;
                    AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtils;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                        this.ColorUtils = appendOnlyLinkedArrayList;
                    }
                    Object objIsEnabledMessageCompanion = NotificationLite.IsEnabledMessageCompanion(th);
                    if (this.FlutterError) {
                        appendOnlyLinkedArrayList.FlutterError(objIsEnabledMessageCompanion);
                    } else {
                        appendOnlyLinkedArrayList.IsEnabledMessageCompanion[0] = objIsEnabledMessageCompanion;
                    }
                    return;
                }
                this.ColorUtilsCompanion = true;
                this.IsEnabledMessageCompanion = true;
                z = false;
            }
            if (z) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessage.onError(th);
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.ColorUtilsCompanion) {
            return;
        }
        synchronized (this) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            if (this.IsEnabledMessageCompanion) {
                AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtils;
                if (appendOnlyLinkedArrayList == null) {
                    appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                    this.ColorUtils = appendOnlyLinkedArrayList;
                }
                appendOnlyLinkedArrayList.FlutterError(NotificationLite.ColorUtils());
                return;
            }
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessageCompanion = true;
            this.IsEnabledMessage.onComplete();
        }
    }
}
