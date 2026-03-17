package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableDistinctUntilChanged<T, K> extends AbstractObservableWithUpstream<T, T> {
    final Function<? super T, K> ColorUtilsCompanion;
    final BiPredicate<? super K, ? super K> IsEnabledMessageCompanion;

    public ObservableDistinctUntilChanged(ObservableSource<T> observableSource, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
        super(observableSource);
        this.ColorUtilsCompanion = function;
        this.IsEnabledMessageCompanion = biPredicate;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new DistinctUntilChangedObserver(observer, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion));
    }

    static final class DistinctUntilChangedObserver<T, K> extends BasicFuseableObserver<T, T> {
        final BiPredicate<? super K, ? super K> Messages_gKt;
        boolean ToggleMessage;
        final Function<? super T, K> WakelockPlusApi;
        K WakelockPlusApiCompanion;

        DistinctUntilChangedObserver(Observer<? super T> observer, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
            super(observer);
            this.WakelockPlusApi = function;
            this.Messages_gKt = biPredicate;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            if (this.ColorUtilsCompanion != 0) {
                this.ColorUtils.onNext((Object) t);
                return;
            }
            try {
                K kApply = this.WakelockPlusApi.apply(t);
                if (this.ToggleMessage) {
                    boolean zIsEnabledMessage = this.Messages_gKt.IsEnabledMessage(this.WakelockPlusApiCompanion, kApply);
                    this.WakelockPlusApiCompanion = kApply;
                    if (zIsEnabledMessage) {
                        return;
                    }
                } else {
                    this.ToggleMessage = true;
                    this.WakelockPlusApiCompanion = kApply;
                }
                this.ColorUtils.onNext((Object) t);
            } catch (Throwable th) {
                ColorUtilsCompanion(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return IsEnabledMessageCompanion(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            T tPoll;
            boolean zIsEnabledMessage;
            do {
                tPoll = this.FlutterError.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.WakelockPlusApi.apply(tPoll);
                if (!this.ToggleMessage) {
                    this.ToggleMessage = true;
                    this.WakelockPlusApiCompanion = kApply;
                    return tPoll;
                }
                zIsEnabledMessage = this.Messages_gKt.IsEnabledMessage(this.WakelockPlusApiCompanion, kApply);
                this.WakelockPlusApiCompanion = kApply;
            } while (zIsEnabledMessage);
            return tPoll;
        }
    }
}
