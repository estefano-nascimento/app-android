package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Cancellable;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableCreate<T> extends Observable<T> {
    final ObservableOnSubscribe<T> FlutterError;

    public ObservableCreate(ObservableOnSubscribe<T> observableOnSubscribe) {
        this.FlutterError = observableOnSubscribe;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        CreateEmitter createEmitter = new CreateEmitter(observer);
        observer.onSubscribe(createEmitter);
        try {
            this.FlutterError.subscribe(createEmitter);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            createEmitter.onError(th);
        }
    }

    static final class CreateEmitter<T> extends AtomicReference<Disposable> implements ObservableEmitter<T>, Disposable {
        final Observer<? super T> FlutterError;

        CreateEmitter(Observer<? super T> observer) {
            this.FlutterError = observer;
        }

        @Override // io.reactivex.Emitter
        public final void onNext(T t) {
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                if (isDisposed()) {
                    return;
                }
                this.FlutterError.onNext(t);
            }
        }

        @Override // io.reactivex.Emitter
        public final void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.ObservableEmitter
        public final boolean tryOnError(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.FlutterError.onError(th);
                dispose();
                return true;
            } catch (Throwable th2) {
                dispose();
                throw th2;
            }
        }

        @Override // io.reactivex.Emitter
        public final void onComplete() {
            if (isDisposed()) {
                return;
            }
            try {
                this.FlutterError.onComplete();
            } finally {
                dispose();
            }
        }

        @Override // io.reactivex.ObservableEmitter
        public final void setDisposable(Disposable disposable) {
            DisposableHelper.ColorUtils(this, disposable);
        }

        @Override // io.reactivex.ObservableEmitter
        public final void setCancellable(Cancellable cancellable) {
            setDisposable(new CancellableDisposable(cancellable));
        }

        @Override // io.reactivex.ObservableEmitter
        public final ObservableEmitter<T> serialize() {
            return new SerializedEmitter(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.ObservableEmitter, io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SerializedEmitter<T> extends AtomicInteger implements ObservableEmitter<T> {
        final ObservableEmitter<T> ColorUtilsCompanion;
        volatile boolean FlutterError;
        final AtomicThrowable IsEnabledMessage = new AtomicThrowable();
        final SpscLinkedArrayQueue<T> ColorUtils = new SpscLinkedArrayQueue<>(16);

        @Override // io.reactivex.ObservableEmitter
        public final ObservableEmitter<T> serialize() {
            return this;
        }

        SerializedEmitter(ObservableEmitter<T> observableEmitter) {
            this.ColorUtilsCompanion = observableEmitter;
        }

        @Override // io.reactivex.Emitter
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion.isDisposed() || this.FlutterError) {
                return;
            }
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.ColorUtilsCompanion.onNext(t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.ColorUtils;
                synchronized (spscLinkedArrayQueue) {
                    spscLinkedArrayQueue.offer(t);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            IsEnabledMessage();
        }

        @Override // io.reactivex.Emitter
        public final void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.ObservableEmitter
        public final boolean tryOnError(Throwable th) {
            if (this.ColorUtilsCompanion.isDisposed() || this.FlutterError) {
                return false;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (!ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                return false;
            }
            this.FlutterError = true;
            if (getAndIncrement() == 0) {
                IsEnabledMessage();
            }
            return true;
        }

        @Override // io.reactivex.Emitter
        public final void onComplete() {
            if (this.ColorUtilsCompanion.isDisposed() || this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            if (getAndIncrement() == 0) {
                IsEnabledMessage();
            }
        }

        private void IsEnabledMessage() {
            ObservableEmitter<T> observableEmitter = this.ColorUtilsCompanion;
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.ColorUtils;
            AtomicThrowable atomicThrowable = this.IsEnabledMessage;
            int iAddAndGet = 1;
            while (!observableEmitter.isDisposed()) {
                if (atomicThrowable.get() != null) {
                    spscLinkedArrayQueue.clear();
                    observableEmitter.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                    return;
                }
                boolean z = this.FlutterError;
                T tPoll = spscLinkedArrayQueue.poll();
                boolean z2 = tPoll == null;
                if (z && z2) {
                    observableEmitter.onComplete();
                    return;
                } else if (!z2) {
                    observableEmitter.onNext(tPoll);
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            spscLinkedArrayQueue.clear();
        }

        @Override // io.reactivex.ObservableEmitter
        public final void setDisposable(Disposable disposable) {
            this.ColorUtilsCompanion.setDisposable(disposable);
        }

        @Override // io.reactivex.ObservableEmitter
        public final void setCancellable(Cancellable cancellable) {
            this.ColorUtilsCompanion.setCancellable(cancellable);
        }

        @Override // io.reactivex.ObservableEmitter, io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion.isDisposed();
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public final String toString() {
            return this.ColorUtilsCompanion.toString();
        }
    }
}
