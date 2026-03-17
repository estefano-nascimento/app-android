package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicFuseableObserver;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableMap<T, U> extends AbstractObservableWithUpstream<T, U> {
    public static int ColorUtils;
    public static int ColorUtilsCompanion;
    final Function<? super T, ? extends U> IsEnabledMessage;

    public ObservableMap(ObservableSource<T> observableSource, Function<? super T, ? extends U> function) {
        super(observableSource);
        this.IsEnabledMessage = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        this.FlutterError.subscribe(new MapObserver(observer, this.IsEnabledMessage));
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class MapObserver<T, U> extends BasicFuseableObserver<T, U> {
        final Function<? super T, ? extends U> WakelockPlusApi;

        MapObserver(Observer<? super U> observer, Function<? super T, ? extends U> function) {
            super(observer);
            this.WakelockPlusApi = function;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            if (this.ColorUtilsCompanion != 0) {
                this.ColorUtils.onNext(null);
                return;
            }
            try {
                this.ColorUtils.onNext((Object) ObjectHelper.ColorUtils(this.WakelockPlusApi.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                ColorUtilsCompanion(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return IsEnabledMessageCompanion(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final U poll() throws Exception {
            T tPoll = this.FlutterError.poll();
            if (tPoll != null) {
                return (U) ObjectHelper.ColorUtils(this.WakelockPlusApi.apply(tPoll), "The mapper function returned a null value.");
            }
            return null;
        }
    }

    public static int ColorUtils() {
        int i = ColorUtilsCompanion;
        int i2 = i % 7138475;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iNextInt = new Random().nextInt(1029877085);
        ColorUtils = iNextInt;
        return iNextInt;
    }
}
