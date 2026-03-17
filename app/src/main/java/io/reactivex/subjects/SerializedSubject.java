package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class SerializedSubject<T> extends Subject<T> implements AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {
    volatile boolean ColorUtils;
    AppendOnlyLinkedArrayList<Object> ColorUtilsCompanion;
    final Subject<T> IsEnabledMessage;
    boolean IsEnabledMessageCompanion;

    public SerializedSubject(Subject<T> subject) {
        this.IsEnabledMessage = subject;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.IsEnabledMessage.subscribe(observer);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (!this.ColorUtils) {
            synchronized (this) {
                boolean z = true;
                if (!this.ColorUtils) {
                    if (this.IsEnabledMessageCompanion) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                            this.ColorUtilsCompanion = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.FlutterError(NotificationLite.IsEnabledMessage(disposable));
                        return;
                    }
                    this.IsEnabledMessageCompanion = true;
                    z = false;
                }
                if (!z) {
                    this.IsEnabledMessage.onSubscribe(disposable);
                    ColorUtils();
                    return;
                }
            }
        }
        disposable.dispose();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        if (this.ColorUtils) {
            return;
        }
        synchronized (this) {
            if (this.ColorUtils) {
                return;
            }
            if (this.IsEnabledMessageCompanion) {
                AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                if (appendOnlyLinkedArrayList == null) {
                    appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                    this.ColorUtilsCompanion = appendOnlyLinkedArrayList;
                }
                appendOnlyLinkedArrayList.FlutterError(NotificationLite.IsEnabledMessageCompanion(t));
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.IsEnabledMessage.onNext(t);
            ColorUtils();
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.ColorUtils) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.ColorUtils) {
                this.ColorUtils = true;
                if (this.IsEnabledMessageCompanion) {
                    AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                        this.ColorUtilsCompanion = appendOnlyLinkedArrayList;
                    }
                    appendOnlyLinkedArrayList.IsEnabledMessageCompanion[0] = NotificationLite.IsEnabledMessageCompanion(th);
                    return;
                }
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
        if (this.ColorUtils) {
            return;
        }
        synchronized (this) {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            if (this.IsEnabledMessageCompanion) {
                AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                if (appendOnlyLinkedArrayList == null) {
                    appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                    this.ColorUtilsCompanion = appendOnlyLinkedArrayList;
                }
                appendOnlyLinkedArrayList.FlutterError(NotificationLite.ColorUtils());
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.IsEnabledMessage.onComplete();
        }
    }

    private void ColorUtils() {
        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList;
        while (true) {
            synchronized (this) {
                appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                if (appendOnlyLinkedArrayList == null) {
                    this.IsEnabledMessageCompanion = false;
                    return;
                }
                this.ColorUtilsCompanion = null;
            }
            appendOnlyLinkedArrayList.IsEnabledMessageCompanion(this);
        }
    }

    @Override // io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate, io.reactivex.functions.Predicate
    public final boolean test(Object obj) {
        return NotificationLite.ColorUtils(obj, this.IsEnabledMessage);
    }
}
