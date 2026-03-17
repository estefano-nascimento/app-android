package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.observables.GroupedObservable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableGroupBy<T, K, V> extends AbstractObservableWithUpstream<T, GroupedObservable<K, V>> {
    final boolean ColorUtils;
    final Function<? super T, ? extends K> ColorUtilsCompanion;
    final Function<? super T, ? extends V> IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public ObservableGroupBy(ObservableSource<T> observableSource, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i, boolean z) {
        super(observableSource);
        this.ColorUtilsCompanion = function;
        this.IsEnabledMessage = function2;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super GroupedObservable<K, V>> observer) {
        this.FlutterError.subscribe(new GroupByObserver(observer, this.ColorUtilsCompanion, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtils));
    }

    public static final class GroupByObserver<T, K, V> extends AtomicInteger implements Observer<T>, Disposable {
        static final Object ColorUtilsCompanion = new Object();
        final Observer<? super GroupedObservable<K, V>> ColorUtils;
        final int FlutterError;
        final boolean IsEnabledMessage;
        final Function<? super T, ? extends K> Messages_gKt;
        Disposable ToggleMessage;
        final Function<? super T, ? extends V> ToggleMessageCompanion;
        final AtomicBoolean IsEnabledMessageCompanion = new AtomicBoolean();
        final Map<Object, GroupedUnicast<K, V>> WakelockPlusApi = new ConcurrentHashMap();

        public GroupByObserver(Observer<? super GroupedObservable<K, V>> observer, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i, boolean z) {
            this.ColorUtils = observer;
            this.Messages_gKt = function;
            this.ToggleMessageCompanion = function2;
            this.FlutterError = i;
            this.IsEnabledMessage = z;
            lazySet(1);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ToggleMessage, disposable)) {
                this.ToggleMessage = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            try {
                K kApply = this.Messages_gKt.apply(t);
                Object obj = kApply != null ? kApply : ColorUtilsCompanion;
                GroupedUnicast<K, V> groupedUnicastColorUtilsCompanion = this.WakelockPlusApi.get(obj);
                if (groupedUnicastColorUtilsCompanion == null) {
                    if (this.IsEnabledMessageCompanion.get()) {
                        return;
                    }
                    groupedUnicastColorUtilsCompanion = GroupedUnicast.ColorUtilsCompanion(kApply, this.FlutterError, this, this.IsEnabledMessage);
                    this.WakelockPlusApi.put(obj, groupedUnicastColorUtilsCompanion);
                    getAndIncrement();
                    this.ColorUtils.onNext(groupedUnicastColorUtilsCompanion);
                }
                try {
                    Object objColorUtils = ObjectHelper.ColorUtils(this.ToggleMessageCompanion.apply(t), "The value supplied is null");
                    State<V, K> state = groupedUnicastColorUtilsCompanion.ColorUtils;
                    state.WakelockPlusApi.offer((T) objColorUtils);
                    state.IsEnabledMessageCompanion();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.ToggleMessage.dispose();
                    onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.ToggleMessage.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            ArrayList arrayList = new ArrayList(this.WakelockPlusApi.values());
            this.WakelockPlusApi.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                State<T, K> state = ((GroupedUnicast) it.next()).ColorUtils;
                state.ColorUtils = th;
                state.ColorUtilsCompanion = true;
                state.IsEnabledMessageCompanion();
            }
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            ArrayList arrayList = new ArrayList(this.WakelockPlusApi.values());
            this.WakelockPlusApi.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                State<T, K> state = ((GroupedUnicast) it.next()).ColorUtils;
                state.ColorUtilsCompanion = true;
                state.IsEnabledMessageCompanion();
            }
            this.ColorUtils.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.IsEnabledMessageCompanion.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.ToggleMessage.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.get();
        }

        public final void IsEnabledMessageCompanion(K k) {
            if (k == null) {
                k = (K) ColorUtilsCompanion;
            }
            this.WakelockPlusApi.remove(k);
            if (decrementAndGet() == 0) {
                this.ToggleMessage.dispose();
            }
        }
    }

    static final class GroupedUnicast<K, T> extends GroupedObservable<K, T> {
        final State<T, K> ColorUtils;

        public static <T, K> GroupedUnicast<K, T> ColorUtilsCompanion(K k, int i, GroupByObserver<?, K, T> groupByObserver, boolean z) {
            return new GroupedUnicast<>(k, new State(i, groupByObserver, k, z));
        }

        private GroupedUnicast(K k, State<T, K> state) {
            super(k);
            this.ColorUtils = state;
        }

        @Override // io.reactivex.Observable
        public final void subscribeActual(Observer<? super T> observer) {
            this.ColorUtils.subscribe(observer);
        }
    }

    static final class State<T, K> extends AtomicInteger implements Disposable, ObservableSource<T> {
        Throwable ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final boolean IsEnabledMessage;
        final GroupByObserver<?, K, T> ToggleMessage;
        final K ToggleMessageCompanion;
        final SpscLinkedArrayQueue<T> WakelockPlusApi;
        final AtomicBoolean FlutterError = new AtomicBoolean();
        final AtomicBoolean WakelockPlusApiCompanion = new AtomicBoolean();
        final AtomicReference<Observer<? super T>> IsEnabledMessageCompanion = new AtomicReference<>();

        State(int i, GroupByObserver<?, K, T> groupByObserver, K k, boolean z) {
            this.WakelockPlusApi = new SpscLinkedArrayQueue<>(i);
            this.ToggleMessage = groupByObserver;
            this.ToggleMessageCompanion = k;
            this.IsEnabledMessage = z;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.FlutterError.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.IsEnabledMessageCompanion.lazySet(null);
                this.ToggleMessage.IsEnabledMessageCompanion(this.ToggleMessageCompanion);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError.get();
        }

        @Override // io.reactivex.ObservableSource
        public final void subscribe(Observer<? super T> observer) {
            if (this.WakelockPlusApiCompanion.compareAndSet(false, true)) {
                observer.onSubscribe(this);
                this.IsEnabledMessageCompanion.lazySet(observer);
                if (this.FlutterError.get()) {
                    this.IsEnabledMessageCompanion.lazySet(null);
                    return;
                } else {
                    IsEnabledMessageCompanion();
                    return;
                }
            }
            EmptyDisposable.ColorUtilsCompanion(new IllegalStateException("Only one Observer allowed!"), observer);
        }

        final void IsEnabledMessageCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.WakelockPlusApi;
            boolean z = this.IsEnabledMessage;
            Observer<? super T> observer = this.IsEnabledMessageCompanion.get();
            int iAddAndGet = 1;
            while (true) {
                if (observer != null) {
                    while (true) {
                        boolean z2 = this.ColorUtilsCompanion;
                        T tPoll = spscLinkedArrayQueue.poll();
                        boolean z3 = tPoll == null;
                        if (!ColorUtils(z2, z3, observer, z)) {
                            if (z3) {
                                break;
                            } else {
                                observer.onNext(tPoll);
                            }
                        } else {
                            return;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (observer == null) {
                    observer = this.IsEnabledMessageCompanion.get();
                }
            }
        }

        private boolean ColorUtils(boolean z, boolean z2, Observer<? super T> observer, boolean z3) {
            if (this.FlutterError.get()) {
                this.WakelockPlusApi.clear();
                this.ToggleMessage.IsEnabledMessageCompanion(this.ToggleMessageCompanion);
                this.IsEnabledMessageCompanion.lazySet(null);
                return true;
            }
            if (!z) {
                return false;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.ColorUtils;
                this.IsEnabledMessageCompanion.lazySet(null);
                if (th != null) {
                    observer.onError(th);
                } else {
                    observer.onComplete();
                }
                return true;
            }
            Throwable th2 = this.ColorUtils;
            if (th2 != null) {
                this.WakelockPlusApi.clear();
                this.IsEnabledMessageCompanion.lazySet(null);
                observer.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            this.IsEnabledMessageCompanion.lazySet(null);
            observer.onComplete();
            return true;
        }
    }
}
