package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableMerge extends Completable {
    final Publisher<? extends CompletableSource> ColorUtils;
    final boolean ColorUtilsCompanion;
    final int IsEnabledMessageCompanion;

    public CompletableMerge(Publisher<? extends CompletableSource> publisher, int i, boolean z) {
        this.ColorUtils = publisher;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtilsCompanion = z;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.ColorUtils.subscribe(new CompletableMergeSubscriber(completableObserver, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion));
    }

    static final class CompletableMergeSubscriber extends AtomicInteger implements FlowableSubscriber<CompletableSource>, Disposable {
        final int ColorUtilsCompanion;
        final CompletableObserver FlutterError;
        final boolean IsEnabledMessage;
        Subscription Messages_gKt;
        final CompositeDisposable IsEnabledMessageCompanion = new CompositeDisposable();
        final AtomicThrowable ColorUtils = new AtomicThrowable();

        @Override // org.reactivestreams.Subscriber
        public final /* synthetic */ void onNext(Object obj) {
            getAndIncrement();
            MergeInnerObserver mergeInnerObserver = new MergeInnerObserver();
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(mergeInnerObserver);
            ((CompletableSource) obj).subscribe(mergeInnerObserver);
        }

        CompletableMergeSubscriber(CompletableObserver completableObserver, int i, boolean z) {
            this.FlutterError = completableObserver;
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessage = z;
            lazySet(1);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.Messages_gKt.cancel();
            this.IsEnabledMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.isDisposed();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.Messages_gKt, subscription)) {
                this.Messages_gKt = subscription;
                this.FlutterError.onSubscribe(this);
                int i = this.ColorUtilsCompanion;
                if (i == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (!this.IsEnabledMessage) {
                this.IsEnabledMessageCompanion.dispose();
                if (ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtils, th)) {
                    if (getAndSet(0) > 0) {
                        this.FlutterError.onError(ExceptionHelper.ColorUtils(this.ColorUtils));
                        return;
                    }
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtils, th)) {
                if (decrementAndGet() == 0) {
                    this.FlutterError.onError(ExceptionHelper.ColorUtils(this.ColorUtils));
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (decrementAndGet() == 0) {
                if (this.ColorUtils.get() != null) {
                    this.FlutterError.onError(ExceptionHelper.ColorUtils(this.ColorUtils));
                } else {
                    this.FlutterError.onComplete();
                }
            }
        }

        final class MergeInnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            MergeInnerObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                CompletableMergeSubscriber completableMergeSubscriber = CompletableMergeSubscriber.this;
                completableMergeSubscriber.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this);
                if (!completableMergeSubscriber.IsEnabledMessage) {
                    completableMergeSubscriber.Messages_gKt.cancel();
                    completableMergeSubscriber.IsEnabledMessageCompanion.dispose();
                    if (ExceptionHelper.IsEnabledMessageCompanion(completableMergeSubscriber.ColorUtils, th)) {
                        if (completableMergeSubscriber.getAndSet(0) > 0) {
                            completableMergeSubscriber.FlutterError.onError(ExceptionHelper.ColorUtils(completableMergeSubscriber.ColorUtils));
                            return;
                        }
                        return;
                    }
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                    return;
                }
                if (ExceptionHelper.IsEnabledMessageCompanion(completableMergeSubscriber.ColorUtils, th)) {
                    if (completableMergeSubscriber.decrementAndGet() == 0) {
                        completableMergeSubscriber.FlutterError.onError(ExceptionHelper.ColorUtils(completableMergeSubscriber.ColorUtils));
                        return;
                    } else {
                        if (completableMergeSubscriber.ColorUtilsCompanion != Integer.MAX_VALUE) {
                            completableMergeSubscriber.Messages_gKt.request(1L);
                            return;
                        }
                        return;
                    }
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                CompletableMergeSubscriber completableMergeSubscriber = CompletableMergeSubscriber.this;
                completableMergeSubscriber.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this);
                if (completableMergeSubscriber.decrementAndGet() != 0) {
                    if (completableMergeSubscriber.ColorUtilsCompanion != Integer.MAX_VALUE) {
                        completableMergeSubscriber.Messages_gKt.request(1L);
                    }
                } else {
                    Throwable th = completableMergeSubscriber.ColorUtils.get();
                    if (th != null) {
                        completableMergeSubscriber.FlutterError.onError(th);
                    } else {
                        completableMergeSubscriber.FlutterError.onComplete();
                    }
                }
            }

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return DisposableHelper.FlutterError(get());
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                DisposableHelper.IsEnabledMessage(this);
            }
        }
    }
}
