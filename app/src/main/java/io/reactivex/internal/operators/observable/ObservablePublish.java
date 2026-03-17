package io.reactivex.internal.operators.observable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservablePublish<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>, ObservablePublishClassic<T> {
    final AtomicReference<PublishObserver<T>> ColorUtilsCompanion;
    final ObservableSource<T> FlutterError;
    final ObservableSource<T> IsEnabledMessageCompanion;

    public static <T> ConnectableObservable<T> IsEnabledMessageCompanion(ObservableSource<T> observableSource) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.ColorUtils((ConnectableObservable) new ObservablePublish(new PublishSource(atomicReference), observableSource, atomicReference));
    }

    private ObservablePublish(ObservableSource<T> observableSource, ObservableSource<T> observableSource2, AtomicReference<PublishObserver<T>> atomicReference) {
        this.FlutterError = observableSource;
        this.IsEnabledMessageCompanion = observableSource2;
        this.ColorUtilsCompanion = atomicReference;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(observer);
    }

    @Override // io.reactivex.observables.ConnectableObservable
    public final void IsEnabledMessage(Consumer<? super Disposable> consumer) {
        PublishObserver<T> publishObserver;
        while (true) {
            publishObserver = this.ColorUtilsCompanion.get();
            if (publishObserver != null && !publishObserver.isDisposed()) {
                break;
            }
            PublishObserver<T> publishObserver2 = new PublishObserver<>(this.ColorUtilsCompanion);
            if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtilsCompanion, publishObserver, publishObserver2)) {
                publishObserver = publishObserver2;
                break;
            }
        }
        boolean z = false;
        if (!publishObserver.IsEnabledMessage.get() && publishObserver.IsEnabledMessage.compareAndSet(false, true)) {
            z = true;
        }
        try {
            consumer.accept(publishObserver);
            if (z) {
                this.IsEnabledMessageCompanion.subscribe(publishObserver);
            }
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    static final class PublishObserver<T> implements Observer<T>, Disposable {
        static final InnerDisposable[] FlutterError = new InnerDisposable[0];
        static final InnerDisposable[] IsEnabledMessageCompanion = new InnerDisposable[0];
        final AtomicReference<PublishObserver<T>> ColorUtilsCompanion;
        final AtomicReference<Disposable> ToggleMessageCompanion = new AtomicReference<>();
        final AtomicReference<InnerDisposable<T>[]> ColorUtils = new AtomicReference<>(FlutterError);
        final AtomicBoolean IsEnabledMessage = new AtomicBoolean();

        PublishObserver(AtomicReference<PublishObserver<T>> atomicReference) {
            this.ColorUtilsCompanion = atomicReference;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            AtomicReference<InnerDisposable<T>[]> atomicReference = this.ColorUtils;
            InnerDisposable<T>[] innerDisposableArr = IsEnabledMessageCompanion;
            if (atomicReference.getAndSet(innerDisposableArr) != innerDisposableArr) {
                PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtilsCompanion, this, null);
                DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.get() == IsEnabledMessageCompanion;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            for (InnerDisposable<T> innerDisposable : this.ColorUtils.get()) {
                innerDisposable.FlutterError.onNext(t);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtilsCompanion, this, null);
            InnerDisposable<T>[] andSet = this.ColorUtils.getAndSet(IsEnabledMessageCompanion);
            if (andSet.length != 0) {
                for (InnerDisposable<T> innerDisposable : andSet) {
                    innerDisposable.FlutterError.onError(th);
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtilsCompanion, this, null);
            for (InnerDisposable<T> innerDisposable : this.ColorUtils.getAndSet(IsEnabledMessageCompanion)) {
                innerDisposable.FlutterError.onComplete();
            }
        }

        final void IsEnabledMessageCompanion(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.ColorUtils.get();
                int length = innerDisposableArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (innerDisposableArr[i].equals(innerDisposable)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerDisposableArr2 = FlutterError;
                } else {
                    InnerDisposable[] innerDisposableArr3 = new InnerDisposable[length - 1];
                    System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i);
                    System.arraycopy(innerDisposableArr, i + 1, innerDisposableArr3, i, (length - i) - 1);
                    innerDisposableArr2 = innerDisposableArr3;
                }
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, innerDisposableArr, innerDisposableArr2));
        }
    }

    static final class InnerDisposable<T> extends AtomicReference<Object> implements Disposable {
        final Observer<? super T> FlutterError;

        InnerDisposable(Observer<? super T> observer) {
            this.FlutterError = observer;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == this;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            Object andSet = getAndSet(this);
            if (andSet == null || andSet == this) {
                return;
            }
            ((PublishObserver) andSet).IsEnabledMessageCompanion(this);
        }
    }

    static final class PublishSource<T> implements ObservableSource<T> {
        private final AtomicReference<PublishObserver<T>> FlutterError;

        PublishSource(AtomicReference<PublishObserver<T>> atomicReference) {
            this.FlutterError = atomicReference;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0008, code lost:
        
            continue;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
        @Override // io.reactivex.ObservableSource
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void subscribe(io.reactivex.Observer<? super T> r6) {
            /*
                r5 = this;
                io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable r0 = new io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable
                r0.<init>(r6)
                r6.onSubscribe(r0)
            L8:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservablePublish$PublishObserver<T>> r6 = r5.FlutterError
                java.lang.Object r6 = r6.get()
                io.reactivex.internal.operators.observable.ObservablePublish$PublishObserver r6 = (io.reactivex.internal.operators.observable.ObservablePublish.PublishObserver) r6
                if (r6 == 0) goto L18
                boolean r1 = r6.isDisposed()
                if (r1 == 0) goto L28
            L18:
                io.reactivex.internal.operators.observable.ObservablePublish$PublishObserver r1 = new io.reactivex.internal.operators.observable.ObservablePublish$PublishObserver
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservablePublish$PublishObserver<T>> r2 = r5.FlutterError
                r1.<init>(r2)
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservablePublish$PublishObserver<T>> r2 = r5.FlutterError
                boolean r6 = androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r2, r6, r1)
                if (r6 == 0) goto L8
                r6 = r1
            L28:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable<T>[]> r1 = r6.ColorUtils
                java.lang.Object r1 = r1.get()
                io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable[] r1 = (io.reactivex.internal.operators.observable.ObservablePublish.InnerDisposable[]) r1
                io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable[] r2 = io.reactivex.internal.operators.observable.ObservablePublish.PublishObserver.IsEnabledMessageCompanion
                if (r1 != r2) goto L35
                goto L8
            L35:
                int r2 = r1.length
                int r3 = r2 + 1
                io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable[] r3 = new io.reactivex.internal.operators.observable.ObservablePublish.InnerDisposable[r3]
                r4 = 0
                java.lang.System.arraycopy(r1, r4, r3, r4, r2)
                r3[r2] = r0
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable<T>[]> r2 = r6.ColorUtils
                boolean r1 = androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r2, r1, r3)
                if (r1 == 0) goto L28
                r1 = 0
                boolean r1 = r0.compareAndSet(r1, r6)
                if (r1 != 0) goto L52
                r6.IsEnabledMessageCompanion(r0)
            L52:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservablePublish.PublishSource.subscribe(io.reactivex.Observer):void");
        }
    }

    @Override // io.reactivex.internal.operators.observable.ObservablePublishClassic
    public final ObservableSource<T> IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
