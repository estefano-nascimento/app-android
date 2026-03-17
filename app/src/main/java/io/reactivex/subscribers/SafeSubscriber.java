package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class SafeSubscriber<T> implements FlowableSubscriber<T>, Subscription {
    boolean FlutterError;
    final Subscriber<? super T> IsEnabledMessage;
    Subscription IsEnabledMessageCompanion;

    public SafeSubscriber(Subscriber<? super T> subscriber) {
        this.IsEnabledMessage = subscriber;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.ColorUtils(this.IsEnabledMessageCompanion, subscription)) {
            this.IsEnabledMessageCompanion = subscription;
            try {
                this.IsEnabledMessage.onSubscribe(this);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError = true;
                try {
                    subscription.cancel();
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th2));
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        if (this.FlutterError) {
            return;
        }
        if (this.IsEnabledMessageCompanion == null) {
            this.FlutterError = true;
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.IsEnabledMessage.onSubscribe(EmptySubscription.INSTANCE);
                try {
                    this.IsEnabledMessage.onError(nullPointerException);
                    return;
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(nullPointerException, th));
                    return;
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(nullPointerException, th2));
                return;
            }
        }
        if (t == null) {
            NullPointerException nullPointerException2 = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.IsEnabledMessageCompanion.cancel();
                onError(nullPointerException2);
                return;
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                onError(new CompositeException(nullPointerException2, th3));
                return;
            }
        }
        try {
            this.IsEnabledMessage.onNext(t);
        } catch (Throwable th4) {
            Exceptions.ColorUtils(th4);
            try {
                this.IsEnabledMessageCompanion.cancel();
                onError(th4);
            } catch (Throwable th5) {
                Exceptions.ColorUtils(th5);
                onError(new CompositeException(th4, th5));
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        if (this.FlutterError) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        this.FlutterError = true;
        if (this.IsEnabledMessageCompanion == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.IsEnabledMessage.onSubscribe(EmptySubscription.INSTANCE);
                try {
                    this.IsEnabledMessage.onError(new CompositeException(th, nullPointerException));
                    return;
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, nullPointerException, th2));
                    return;
                }
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, nullPointerException, th3));
                return;
            }
        }
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        try {
            this.IsEnabledMessage.onError(th);
        } catch (Throwable th4) {
            Exceptions.ColorUtils(th4);
            RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th4));
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        try {
            this.IsEnabledMessageCompanion.request(j);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            try {
                this.IsEnabledMessageCompanion.cancel();
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th2));
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        try {
            this.IsEnabledMessageCompanion.cancel();
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        if (this.FlutterError) {
            return;
        }
        this.FlutterError = true;
        if (this.IsEnabledMessageCompanion != null) {
            try {
                this.IsEnabledMessage.onComplete();
                return;
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.IsEnabledMessage.onSubscribe(EmptySubscription.INSTANCE);
            try {
                this.IsEnabledMessage.onError(nullPointerException);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            Exceptions.ColorUtils(th3);
            RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(nullPointerException, th3));
        }
    }
}
