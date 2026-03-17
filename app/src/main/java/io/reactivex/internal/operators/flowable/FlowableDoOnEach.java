package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableDoOnEach<T> extends AbstractFlowableWithUpstream<T, T> {
    final Consumer<? super Throwable> ColorUtils;
    final Consumer<? super T> ColorUtilsCompanion;
    final Action FlutterError;
    final Action IsEnabledMessage;

    public FlowableDoOnEach(Flowable<T> flowable, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2) {
        super(flowable);
        this.ColorUtilsCompanion = consumer;
        this.ColorUtils = consumer2;
        this.FlutterError = action;
        this.IsEnabledMessage = action2;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DoOnEachConditionalSubscriber((ConditionalSubscriber) subscriber, this.ColorUtilsCompanion, this.ColorUtils, this.FlutterError, this.IsEnabledMessage));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DoOnEachSubscriber(subscriber, this.ColorUtilsCompanion, this.ColorUtils, this.FlutterError, this.IsEnabledMessage));
        }
    }

    static final class DoOnEachSubscriber<T> extends BasicFuseableSubscriber<T, T> {
        final Consumer<? super Throwable> ColorUtils;
        final Consumer<? super T> FlutterError;
        final Action IsEnabledMessage;
        final Action IsEnabledMessageCompanion;

        DoOnEachSubscriber(Subscriber<? super T> subscriber, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2) {
            super(subscriber);
            this.FlutterError = consumer;
            this.ColorUtils = consumer2;
            this.IsEnabledMessage = action;
            this.IsEnabledMessageCompanion = action2;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.WakelockPlusApi) {
                return;
            }
            if (this.WakelockPlusApiCompanion != 0) {
                this.ToggleMessage.onNext(null);
                return;
            }
            try {
                this.FlutterError.accept(t);
                this.ToggleMessage.onNext((Object) t);
            } catch (Throwable th) {
                IsEnabledMessage(th);
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.WakelockPlusApi) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.WakelockPlusApi = true;
            try {
                this.ColorUtils.accept(th);
                this.ToggleMessage.onError(th);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.ToggleMessage.onError(new CompositeException(th, th2));
            }
            try {
                this.IsEnabledMessageCompanion.run();
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                RxJavaPlugins.IsEnabledMessageCompanion(th3);
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.WakelockPlusApi) {
                return;
            }
            try {
                this.IsEnabledMessage.run();
                this.WakelockPlusApi = true;
                this.ToggleMessage.onComplete();
                try {
                    this.IsEnabledMessageCompanion.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            } catch (Throwable th2) {
                IsEnabledMessage(th2);
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return IsEnabledMessageCompanion(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            try {
                T tPoll = this.ToggleMessageCompanion.poll();
                if (tPoll != null) {
                    try {
                        this.FlutterError.accept(tPoll);
                    } catch (Throwable th) {
                        try {
                            Exceptions.ColorUtils(th);
                            try {
                                this.ColorUtils.accept(th);
                                throw ExceptionHelper.IsEnabledMessageCompanion(th);
                            } catch (Throwable th2) {
                                throw new CompositeException(th, th2);
                            }
                        } finally {
                            this.IsEnabledMessageCompanion.run();
                        }
                    }
                } else if (this.WakelockPlusApiCompanion == 1) {
                    this.IsEnabledMessage.run();
                }
                return tPoll;
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                try {
                    this.ColorUtils.accept(th3);
                    throw ExceptionHelper.IsEnabledMessageCompanion(th3);
                } catch (Throwable th4) {
                    throw new CompositeException(th3, th4);
                }
            }
        }
    }

    static final class DoOnEachConditionalSubscriber<T> extends BasicFuseableConditionalSubscriber<T, T> {
        final Consumer<? super T> ColorUtilsCompanion;
        final Consumer<? super Throwable> FlutterError;
        final Action IsEnabledMessage;
        final Action IsEnabledMessageCompanion;

        DoOnEachConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2) {
            super(conditionalSubscriber);
            this.ColorUtilsCompanion = consumer;
            this.FlutterError = consumer2;
            this.IsEnabledMessageCompanion = action;
            this.IsEnabledMessage = action2;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            if (this.WakelockPlusApiCompanion != 0) {
                this.Messages_gKt.onNext(null);
                return;
            }
            try {
                this.ColorUtilsCompanion.accept(t);
                this.Messages_gKt.onNext((Object) t);
            } catch (Throwable th) {
                FlutterError(th);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            if (this.ColorUtils) {
                return false;
            }
            try {
                this.ColorUtilsCompanion.accept(t);
                return this.Messages_gKt.IsEnabledMessageCompanion((Object) t);
            } catch (Throwable th) {
                FlutterError(th);
                return false;
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber, org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtils = true;
            try {
                this.FlutterError.accept(th);
                this.Messages_gKt.onError(th);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.Messages_gKt.onError(new CompositeException(th, th2));
            }
            try {
                this.IsEnabledMessage.run();
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                RxJavaPlugins.IsEnabledMessageCompanion(th3);
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber, org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            try {
                this.IsEnabledMessageCompanion.run();
                this.ColorUtils = true;
                this.Messages_gKt.onComplete();
                try {
                    this.IsEnabledMessage.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            } catch (Throwable th2) {
                FlutterError(th2);
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return IsEnabledMessage(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            try {
                T tPoll = this.WakelockPlusApi.poll();
                if (tPoll != null) {
                    try {
                        this.ColorUtilsCompanion.accept(tPoll);
                    } catch (Throwable th) {
                        try {
                            Exceptions.ColorUtils(th);
                            try {
                                this.FlutterError.accept(th);
                                throw ExceptionHelper.IsEnabledMessageCompanion(th);
                            } catch (Throwable th2) {
                                throw new CompositeException(th, th2);
                            }
                        } finally {
                            this.IsEnabledMessage.run();
                        }
                    }
                } else if (this.WakelockPlusApiCompanion == 1) {
                    this.IsEnabledMessageCompanion.run();
                }
                return tPoll;
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                try {
                    this.FlutterError.accept(th3);
                    throw ExceptionHelper.IsEnabledMessageCompanion(th3);
                } catch (Throwable th4) {
                    throw new CompositeException(th3, th4);
                }
            }
        }
    }
}
