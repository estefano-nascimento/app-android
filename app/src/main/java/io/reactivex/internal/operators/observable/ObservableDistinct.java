package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicFuseableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableDistinct<T, K> extends AbstractObservableWithUpstream<T, T> {
    final Callable<? extends Collection<? super K>> ColorUtils;
    final Function<? super T, K> ColorUtilsCompanion;

    public ObservableDistinct(ObservableSource<T> observableSource, Function<? super T, K> function, Callable<? extends Collection<? super K>> callable) {
        super(observableSource);
        this.ColorUtilsCompanion = function;
        this.ColorUtils = callable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        try {
            this.FlutterError.subscribe(new DistinctObserver(observer, this.ColorUtilsCompanion, (Collection) ObjectHelper.ColorUtils(this.ColorUtils.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.ColorUtilsCompanion(th, observer);
        }
    }

    static final class DistinctObserver<T, K> extends BasicFuseableObserver<T, T> {
        final Function<? super T, K> Messages_gKt;
        final Collection<? super K> ToggleMessageCompanion;

        DistinctObserver(Observer<? super T> observer, Function<? super T, K> function, Collection<? super K> collection) {
            super(observer);
            this.Messages_gKt = function;
            this.ToggleMessageCompanion = collection;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            if (this.ColorUtilsCompanion == 0) {
                try {
                    if (this.ToggleMessageCompanion.add(ObjectHelper.ColorUtils(this.Messages_gKt.apply(t), "The keySelector returned a null key"))) {
                        this.ColorUtils.onNext((Object) t);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ColorUtilsCompanion(th);
                    return;
                }
            }
            this.ColorUtils.onNext(null);
        }

        @Override // io.reactivex.internal.observers.BasicFuseableObserver, io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.IsEnabledMessage = true;
            this.ToggleMessageCompanion.clear();
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.internal.observers.BasicFuseableObserver, io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.ToggleMessageCompanion.clear();
            this.ColorUtils.onComplete();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return IsEnabledMessageCompanion(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            T tPoll;
            do {
                tPoll = this.FlutterError.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.ToggleMessageCompanion.add((Object) ObjectHelper.ColorUtils(this.Messages_gKt.apply(tPoll), "The keySelector returned a null key")));
            return tPoll;
        }

        @Override // io.reactivex.internal.observers.BasicFuseableObserver, io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ToggleMessageCompanion.clear();
            super.clear();
        }
    }
}
