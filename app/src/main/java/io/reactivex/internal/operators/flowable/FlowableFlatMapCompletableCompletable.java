package io.reactivex.internal.operators.flowable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableFlatMapCompletableCompletable<T> extends Completable implements FuseToFlowable<T> {
    final int ColorUtils;
    final Flowable<T> ColorUtilsCompanion;
    final Function<? super T, ? extends CompletableSource> FlutterError;
    final boolean IsEnabledMessage;

    public FlowableFlatMapCompletableCompletable(Flowable<T> flowable, Function<? super T, ? extends CompletableSource> function, boolean z, int i) {
        this.ColorUtilsCompanion = flowable;
        this.FlutterError = function;
        this.IsEnabledMessage = z;
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.ColorUtilsCompanion.subscribe((FlowableSubscriber) new FlatMapCompletableMainSubscriber(completableObserver, this.FlutterError, this.IsEnabledMessage, this.ColorUtils));
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<T> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableFlatMapCompletable(this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessage, this.ColorUtils));
    }

    static final class FlatMapCompletableMainSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {
        final Function<? super T, ? extends CompletableSource> ColorUtils;
        final boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        final CompletableObserver IsEnabledMessage;
        Subscription Messages_gKt;
        final int WakelockPlusApi;
        final AtomicThrowable IsEnabledMessageCompanion = new AtomicThrowable();
        final CompositeDisposable ToggleMessageCompanion = new CompositeDisposable();

        FlatMapCompletableMainSubscriber(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, boolean z, int i) {
            this.IsEnabledMessage = completableObserver;
            this.ColorUtils = function;
            this.ColorUtilsCompanion = z;
            this.WakelockPlusApi = i;
            lazySet(1);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.Messages_gKt, subscription)) {
                this.Messages_gKt = subscription;
                this.IsEnabledMessage.onSubscribe(this);
                int i = this.WakelockPlusApi;
                if (i == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.ColorUtils(this.ColorUtils.apply(t), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.FlutterError || !this.ToggleMessageCompanion.ColorUtilsCompanion(innerObserver)) {
                    return;
                }
                completableSource.subscribe(innerObserver);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.Messages_gKt.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (decrementAndGet() != 0) {
                if (this.WakelockPlusApi != Integer.MAX_VALUE) {
                    this.Messages_gKt.request(1L);
                }
            } else {
                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion);
                if (thColorUtils != null) {
                    this.IsEnabledMessage.onError(thColorUtils);
                } else {
                    this.IsEnabledMessage.onComplete();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError = true;
            this.Messages_gKt.cancel();
            this.ToggleMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ToggleMessageCompanion.isDisposed();
        }

        final class InnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                FlatMapCompletableMainSubscriber flatMapCompletableMainSubscriber = FlatMapCompletableMainSubscriber.this;
                flatMapCompletableMainSubscriber.ToggleMessageCompanion.IsEnabledMessageCompanion(this);
                flatMapCompletableMainSubscriber.onComplete();
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                FlatMapCompletableMainSubscriber flatMapCompletableMainSubscriber = FlatMapCompletableMainSubscriber.this;
                flatMapCompletableMainSubscriber.ToggleMessageCompanion.IsEnabledMessageCompanion(this);
                flatMapCompletableMainSubscriber.onError(th);
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                DisposableHelper.IsEnabledMessage(this);
            }

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return DisposableHelper.FlutterError(get());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, th)) {
                if (this.ColorUtilsCompanion) {
                    if (decrementAndGet() == 0) {
                        this.IsEnabledMessage.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion));
                        return;
                    } else {
                        if (this.WakelockPlusApi != Integer.MAX_VALUE) {
                            this.Messages_gKt.request(1L);
                            return;
                        }
                        return;
                    }
                }
                dispose();
                if (getAndSet(0) > 0) {
                    this.IsEnabledMessage.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion));
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
