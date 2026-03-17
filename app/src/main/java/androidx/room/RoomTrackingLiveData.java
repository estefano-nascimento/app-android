package androidx.room;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.room.InvalidationTracker;
import androidx.view.LiveData;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
class RoomTrackingLiveData<T> extends LiveData<T> {
    final boolean ColorUtilsCompanion;
    final RoomDatabase FlutterError;
    final Callable<T> IsEnabledMessage;
    final InvalidationTracker.Observer Messages_gKt;
    private final InvalidationLiveDataContainer WakelockPlusApiCompanion;
    final AtomicBoolean IsEnabledMessageCompanion = new AtomicBoolean(true);
    final AtomicBoolean ColorUtils = new AtomicBoolean(false);
    final AtomicBoolean WakelockPlusApi = new AtomicBoolean(false);
    final Runnable ToggleMessageCompanion = new Runnable() { // from class: androidx.room.RoomTrackingLiveData.1
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RoomTrackingLiveData.this.WakelockPlusApi.compareAndSet(false, true)) {
                InvalidationTracker invalidationTracker = RoomTrackingLiveData.this.FlutterError.ColorUtilsCompanion;
                invalidationTracker.FlutterError(new InvalidationTracker.WeakObserver(invalidationTracker, RoomTrackingLiveData.this.Messages_gKt));
            }
            while (RoomTrackingLiveData.this.ColorUtils.compareAndSet(false, true)) {
                T tCall = null;
                boolean z = false;
                while (RoomTrackingLiveData.this.IsEnabledMessageCompanion.compareAndSet(true, false)) {
                    try {
                        try {
                            tCall = RoomTrackingLiveData.this.IsEnabledMessage.call();
                            z = true;
                        } catch (Exception e) {
                            throw new RuntimeException("Exception while computing database live data.", e);
                        }
                    } finally {
                        RoomTrackingLiveData.this.ColorUtils.set(false);
                    }
                }
                if (z) {
                    RoomTrackingLiveData.this.postValue(tCall);
                }
                if (!z || !RoomTrackingLiveData.this.IsEnabledMessageCompanion.get()) {
                    return;
                }
            }
        }
    };
    final Runnable ToggleMessage = new Runnable() { // from class: androidx.room.RoomTrackingLiveData.2
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executor;
            boolean zHasActiveObservers = RoomTrackingLiveData.this.hasActiveObservers();
            if (RoomTrackingLiveData.this.IsEnabledMessageCompanion.compareAndSet(false, true) && zHasActiveObservers) {
                RoomTrackingLiveData roomTrackingLiveData = RoomTrackingLiveData.this;
                if (roomTrackingLiveData.ColorUtilsCompanion) {
                    executor = roomTrackingLiveData.FlutterError.Messages_gKt;
                } else {
                    executor = roomTrackingLiveData.FlutterError.WakelockPlusApiCompanion;
                }
                executor.execute(RoomTrackingLiveData.this.ToggleMessageCompanion);
            }
        }
    };

    /* JADX INFO: renamed from: androidx.room.RoomTrackingLiveData$1 */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RoomTrackingLiveData.this.WakelockPlusApi.compareAndSet(false, true)) {
                InvalidationTracker invalidationTracker = RoomTrackingLiveData.this.FlutterError.ColorUtilsCompanion;
                invalidationTracker.FlutterError(new InvalidationTracker.WeakObserver(invalidationTracker, RoomTrackingLiveData.this.Messages_gKt));
            }
            while (RoomTrackingLiveData.this.ColorUtils.compareAndSet(false, true)) {
                T tCall = null;
                boolean z = false;
                while (RoomTrackingLiveData.this.IsEnabledMessageCompanion.compareAndSet(true, false)) {
                    try {
                        try {
                            tCall = RoomTrackingLiveData.this.IsEnabledMessage.call();
                            z = true;
                        } catch (Exception e) {
                            throw new RuntimeException("Exception while computing database live data.", e);
                        }
                    } finally {
                        RoomTrackingLiveData.this.ColorUtils.set(false);
                    }
                }
                if (z) {
                    RoomTrackingLiveData.this.postValue(tCall);
                }
                if (!z || !RoomTrackingLiveData.this.IsEnabledMessageCompanion.get()) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.RoomTrackingLiveData$2 */
    class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executor;
            boolean zHasActiveObservers = RoomTrackingLiveData.this.hasActiveObservers();
            if (RoomTrackingLiveData.this.IsEnabledMessageCompanion.compareAndSet(false, true) && zHasActiveObservers) {
                RoomTrackingLiveData roomTrackingLiveData = RoomTrackingLiveData.this;
                if (roomTrackingLiveData.ColorUtilsCompanion) {
                    executor = roomTrackingLiveData.FlutterError.Messages_gKt;
                } else {
                    executor = roomTrackingLiveData.FlutterError.WakelockPlusApiCompanion;
                }
                executor.execute(RoomTrackingLiveData.this.ToggleMessageCompanion);
            }
        }
    }

    RoomTrackingLiveData(RoomDatabase roomDatabase, InvalidationLiveDataContainer invalidationLiveDataContainer, boolean z, Callable<T> callable, String[] strArr) {
        this.FlutterError = roomDatabase;
        this.ColorUtilsCompanion = z;
        this.IsEnabledMessage = callable;
        this.WakelockPlusApiCompanion = invalidationLiveDataContainer;
        this.Messages_gKt = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.RoomTrackingLiveData.3
            AnonymousClass3(String[] strArr2) {
                super(strArr2);
            }

            @Override // androidx.room.InvalidationTracker.Observer
            public final void FlutterError(Set<String> set) {
                ArchTaskExecutor archTaskExecutorFlutterError = ArchTaskExecutor.FlutterError();
                Runnable runnable = RoomTrackingLiveData.this.ToggleMessage;
                if (archTaskExecutorFlutterError.IsEnabledMessage()) {
                    runnable.run();
                } else {
                    archTaskExecutorFlutterError.ColorUtilsCompanion(runnable);
                }
            }
        };
    }

    /* JADX INFO: renamed from: androidx.room.RoomTrackingLiveData$3 */
    class AnonymousClass3 extends InvalidationTracker.Observer {
        AnonymousClass3(String[] strArr2) {
            super(strArr2);
        }

        @Override // androidx.room.InvalidationTracker.Observer
        public final void FlutterError(Set<String> set) {
            ArchTaskExecutor archTaskExecutorFlutterError = ArchTaskExecutor.FlutterError();
            Runnable runnable = RoomTrackingLiveData.this.ToggleMessage;
            if (archTaskExecutorFlutterError.IsEnabledMessage()) {
                runnable.run();
            } else {
                archTaskExecutorFlutterError.ColorUtilsCompanion(runnable);
            }
        }
    }

    @Override // androidx.view.LiveData
    public void onActive() {
        Executor executor;
        super.onActive();
        this.WakelockPlusApiCompanion.FlutterError.add(this);
        if (this.ColorUtilsCompanion) {
            executor = this.FlutterError.Messages_gKt;
        } else {
            executor = this.FlutterError.WakelockPlusApiCompanion;
        }
        executor.execute(this.ToggleMessageCompanion);
    }

    @Override // androidx.view.LiveData
    public void onInactive() {
        super.onInactive();
        this.WakelockPlusApiCompanion.FlutterError.remove(this);
    }
}
