package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableObserveOn<T> extends AbstractObservableWithUpstream<T, T> {
    final int ColorUtils;
    final boolean ColorUtilsCompanion;
    final Scheduler IsEnabledMessageCompanion;

    public ObservableObserveOn(ObservableSource<T> observableSource, Scheduler scheduler, boolean z, int i) {
        super(observableSource);
        this.IsEnabledMessageCompanion = scheduler;
        this.ColorUtilsCompanion = z;
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        Scheduler scheduler = this.IsEnabledMessageCompanion;
        if (scheduler instanceof TrampolineScheduler) {
            this.FlutterError.subscribe(observer);
        } else {
            this.FlutterError.subscribe(new ObserveOnObserver(observer, scheduler.createWorker(), this.ColorUtilsCompanion, this.ColorUtils));
        }
    }

    static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T>, Runnable {
        final Scheduler.Worker ArtificialStackFrames;
        final int ColorUtils;
        final boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        final Observer<? super T> IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        Throwable Messages_gKt;
        Disposable ToggleMessage;
        SimpleQueue<T> ToggleMessageCompanion;
        boolean WakelockPlusApi;
        int WakelockPlusApiCompanion;

        ObserveOnObserver(Observer<? super T> observer, Scheduler.Worker worker, boolean z, int i) {
            this.IsEnabledMessage = observer;
            this.ArtificialStackFrames = worker;
            this.ColorUtilsCompanion = z;
            this.ColorUtils = i;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ToggleMessage, disposable)) {
                this.ToggleMessage = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iColorUtilsCompanion = queueDisposable.ColorUtilsCompanion(7);
                    if (iColorUtilsCompanion == 1) {
                        this.WakelockPlusApiCompanion = iColorUtilsCompanion;
                        this.ToggleMessageCompanion = queueDisposable;
                        this.IsEnabledMessageCompanion = true;
                        this.IsEnabledMessage.onSubscribe(this);
                        if (getAndIncrement() == 0) {
                            this.ArtificialStackFrames.schedule(this);
                            return;
                        }
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.WakelockPlusApiCompanion = iColorUtilsCompanion;
                        this.ToggleMessageCompanion = queueDisposable;
                        this.IsEnabledMessage.onSubscribe(this);
                        return;
                    }
                }
                this.ToggleMessageCompanion = new SpscLinkedArrayQueue(this.ColorUtils);
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            if (this.WakelockPlusApiCompanion != 2) {
                this.ToggleMessageCompanion.offer(t);
            }
            if (getAndIncrement() == 0) {
                this.ArtificialStackFrames.schedule(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.Messages_gKt = th;
            this.IsEnabledMessageCompanion = true;
            if (getAndIncrement() == 0) {
                this.ArtificialStackFrames.schedule(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.ToggleMessage.dispose();
            this.ArtificialStackFrames.dispose();
            if (getAndIncrement() == 0) {
                this.ToggleMessageCompanion.clear();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
        
            if (r3 != 0) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0077, code lost:
        
            return;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                r7 = this;
                boolean r0 = r7.WakelockPlusApi
                r1 = 1
                if (r0 == 0) goto L4c
                r0 = r1
            L6:
                boolean r2 = r7.FlutterError
                if (r2 != 0) goto L4b
                boolean r2 = r7.IsEnabledMessageCompanion
                java.lang.Throwable r3 = r7.Messages_gKt
                boolean r4 = r7.ColorUtilsCompanion
                if (r4 != 0) goto L25
                if (r2 == 0) goto L25
                if (r3 == 0) goto L25
                r7.FlutterError = r1
                io.reactivex.Observer<? super T> r0 = r7.IsEnabledMessage
                java.lang.Throwable r1 = r7.Messages_gKt
                r0.onError(r1)
                io.reactivex.Scheduler$Worker r0 = r7.ArtificialStackFrames
                r0.dispose()
                return
            L25:
                io.reactivex.Observer<? super T> r3 = r7.IsEnabledMessage
                r4 = 0
                r3.onNext(r4)
                if (r2 == 0) goto L44
                r7.FlutterError = r1
                java.lang.Throwable r0 = r7.Messages_gKt
                if (r0 == 0) goto L39
                io.reactivex.Observer<? super T> r1 = r7.IsEnabledMessage
                r1.onError(r0)
                goto L3e
            L39:
                io.reactivex.Observer<? super T> r0 = r7.IsEnabledMessage
                r0.onComplete()
            L3e:
                io.reactivex.Scheduler$Worker r0 = r7.ArtificialStackFrames
                r0.dispose()
                return
            L44:
                int r0 = -r0
                int r0 = r7.addAndGet(r0)
                if (r0 != 0) goto L6
            L4b:
                return
            L4c:
                io.reactivex.internal.fuseable.SimpleQueue<T> r0 = r7.ToggleMessageCompanion
                io.reactivex.Observer<? super T> r2 = r7.IsEnabledMessage
                r3 = r1
            L51:
                boolean r4 = r7.IsEnabledMessageCompanion
                boolean r5 = r0.isEmpty()
                boolean r4 = r7.ColorUtilsCompanion(r4, r5, r2)
                if (r4 != 0) goto L92
            L5d:
                boolean r4 = r7.IsEnabledMessageCompanion
                java.lang.Object r5 = r0.poll()     // Catch: java.lang.Throwable -> L7c
                if (r5 != 0) goto L67
                r6 = r1
                goto L68
            L67:
                r6 = 0
            L68:
                boolean r4 = r7.ColorUtilsCompanion(r4, r6, r2)
                if (r4 != 0) goto L92
                if (r6 == 0) goto L78
                int r3 = -r3
                int r3 = r7.addAndGet(r3)
                if (r3 != 0) goto L51
                return
            L78:
                r2.onNext(r5)
                goto L5d
            L7c:
                r3 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r3)
                r7.FlutterError = r1
                io.reactivex.disposables.Disposable r1 = r7.ToggleMessage
                r1.dispose()
                r0.clear()
                r2.onError(r3)
                io.reactivex.Scheduler$Worker r0 = r7.ArtificialStackFrames
                r0.dispose()
            L92:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableObserveOn.ObserveOnObserver.run():void");
        }

        private boolean ColorUtilsCompanion(boolean z, boolean z2, Observer<? super T> observer) {
            if (this.FlutterError) {
                this.ToggleMessageCompanion.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.Messages_gKt;
            if (this.ColorUtilsCompanion) {
                if (!z2) {
                    return false;
                }
                this.FlutterError = true;
                if (th != null) {
                    observer.onError(th);
                } else {
                    observer.onComplete();
                }
                this.ArtificialStackFrames.dispose();
                return true;
            }
            if (th != null) {
                this.FlutterError = true;
                this.ToggleMessageCompanion.clear();
                observer.onError(th);
                this.ArtificialStackFrames.dispose();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.FlutterError = true;
            observer.onComplete();
            this.ArtificialStackFrames.dispose();
            return true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            return this.ToggleMessageCompanion.poll();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ToggleMessageCompanion.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.ToggleMessageCompanion.isEmpty();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            if (getAndIncrement() == 0) {
                this.ArtificialStackFrames.schedule(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.WakelockPlusApi = true;
            return 2;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError;
        }
    }
}
