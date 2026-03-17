package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableFilter<T> extends AbstractObservableWithUpstream<T, T> {
    final Predicate<? super T> IsEnabledMessage;

    public ObservableFilter(ObservableSource<T> observableSource, Predicate<? super T> predicate) {
        super(observableSource);
        this.IsEnabledMessage = predicate;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new FilterObserver(observer, this.IsEnabledMessage));
    }

    static final class FilterObserver<T> extends BasicFuseableObserver<T, T> {
        final Predicate<? super T> WakelockPlusApiCompanion;

        FilterObserver(Observer<? super T> observer, Predicate<? super T> predicate) {
            super(observer);
            this.WakelockPlusApiCompanion = predicate;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion == 0) {
                try {
                    if (this.WakelockPlusApiCompanion.test(t)) {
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
            } while (!this.WakelockPlusApiCompanion.test(tPoll));
            return tPoll;
        }
    }
}
