package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.io.Serializable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public enum NotificationLite {
    COMPLETE;

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T ColorUtilsCompanion(Object obj) {
        return obj;
    }

    public static <T> Object IsEnabledMessageCompanion(T t) {
        return t;
    }

    static final class ErrorNotification implements Serializable {
        final Throwable IsEnabledMessageCompanion;

        ErrorNotification(Throwable th) {
            this.IsEnabledMessageCompanion = th;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("NotificationLite.Error[");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append("]");
            return sb.toString();
        }

        public final int hashCode() {
            return this.IsEnabledMessageCompanion.hashCode();
        }

        public final boolean equals(Object obj) {
            if (obj instanceof ErrorNotification) {
                return ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion, ((ErrorNotification) obj).IsEnabledMessageCompanion);
            }
            return false;
        }
    }

    static final class SubscriptionNotification implements Serializable {
        final Subscription IsEnabledMessageCompanion;

        SubscriptionNotification(Subscription subscription) {
            this.IsEnabledMessageCompanion = subscription;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("NotificationLite.Subscription[");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append("]");
            return sb.toString();
        }
    }

    static final class DisposableNotification implements Serializable {
        final Disposable FlutterError;

        DisposableNotification(Disposable disposable) {
            this.FlutterError = disposable;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("NotificationLite.Disposable[");
            sb.append(this.FlutterError);
            sb.append("]");
            return sb.toString();
        }
    }

    public static Object IsEnabledMessageCompanion(Throwable th) {
        return new ErrorNotification(th);
    }

    public static Object IsEnabledMessageCompanion(Subscription subscription) {
        return new SubscriptionNotification(subscription);
    }

    public static Object IsEnabledMessage(Disposable disposable) {
        return new DisposableNotification(disposable);
    }

    public static boolean ColorUtils(Object obj) {
        return obj instanceof ErrorNotification;
    }

    public static Throwable IsEnabledMessage(Object obj) {
        return ((ErrorNotification) obj).IsEnabledMessageCompanion;
    }

    public static <T> boolean IsEnabledMessage(Object obj, Subscriber<? super T> subscriber) {
        if (obj == COMPLETE) {
            subscriber.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            subscriber.onError(((ErrorNotification) obj).IsEnabledMessageCompanion);
            return true;
        }
        subscriber.onNext(obj);
        return false;
    }

    public static <T> boolean IsEnabledMessageCompanion(Object obj, Observer<? super T> observer) {
        if (obj == COMPLETE) {
            observer.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            observer.onError(((ErrorNotification) obj).IsEnabledMessageCompanion);
            return true;
        }
        observer.onNext(obj);
        return false;
    }

    public static <T> boolean ColorUtils(Object obj, Subscriber<? super T> subscriber) {
        if (obj == COMPLETE) {
            subscriber.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            subscriber.onError(((ErrorNotification) obj).IsEnabledMessageCompanion);
            return true;
        }
        if (obj instanceof SubscriptionNotification) {
            subscriber.onSubscribe(((SubscriptionNotification) obj).IsEnabledMessageCompanion);
            return false;
        }
        subscriber.onNext(obj);
        return false;
    }

    public static <T> boolean ColorUtils(Object obj, Observer<? super T> observer) {
        if (obj == COMPLETE) {
            observer.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            observer.onError(((ErrorNotification) obj).IsEnabledMessageCompanion);
            return true;
        }
        if (obj instanceof DisposableNotification) {
            observer.onSubscribe(((DisposableNotification) obj).FlutterError);
            return false;
        }
        observer.onNext(obj);
        return false;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "NotificationLite.Complete";
    }

    public static boolean FlutterError(Object obj) {
        return obj == COMPLETE;
    }

    public static Object ColorUtils() {
        return COMPLETE;
    }
}
