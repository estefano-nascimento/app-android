package androidx.recyclerview.widget;

import androidx.collection.LongSparseArray;

/* JADX INFO: loaded from: classes2.dex */
interface StableIdStorage {

    public interface StableIdLookup {
        long IsEnabledMessage(long j);
    }

    StableIdLookup ColorUtils();

    public static class IsolatedStableIdStorage implements StableIdStorage {
        long ColorUtilsCompanion = 0;

        @Override // androidx.recyclerview.widget.StableIdStorage
        public final StableIdLookup ColorUtils() {
            return new WrapperStableIdLookup();
        }

        class WrapperStableIdLookup implements StableIdLookup {
            private final LongSparseArray<Long> ColorUtils = new LongSparseArray<>();

            WrapperStableIdLookup() {
            }

            @Override // androidx.recyclerview.widget.StableIdStorage.StableIdLookup
            public final long IsEnabledMessage(long j) {
                Long lFlutterError = this.ColorUtils.FlutterError(j);
                if (lFlutterError == null) {
                    IsolatedStableIdStorage isolatedStableIdStorage = IsolatedStableIdStorage.this;
                    long j2 = isolatedStableIdStorage.ColorUtilsCompanion;
                    isolatedStableIdStorage.ColorUtilsCompanion = 1 + j2;
                    lFlutterError = Long.valueOf(j2);
                    this.ColorUtils.FlutterError(j, lFlutterError);
                }
                return lFlutterError.longValue();
            }
        }
    }

    public static class NoStableIdStorage implements StableIdStorage {
        private final StableIdLookup IsEnabledMessageCompanion = new StableIdLookup() { // from class: androidx.recyclerview.widget.StableIdStorage.NoStableIdStorage.1
            @Override // androidx.recyclerview.widget.StableIdStorage.StableIdLookup
            public final long IsEnabledMessage(long j) {
                return -1L;
            }
        };

        @Override // androidx.recyclerview.widget.StableIdStorage
        public final StableIdLookup ColorUtils() {
            return this.IsEnabledMessageCompanion;
        }
    }

    public static class SharedPoolStableIdStorage implements StableIdStorage {
        private final StableIdLookup FlutterError = new StableIdLookup() { // from class: androidx.recyclerview.widget.StableIdStorage.SharedPoolStableIdStorage.1
            @Override // androidx.recyclerview.widget.StableIdStorage.StableIdLookup
            public final long IsEnabledMessage(long j) {
                return j;
            }
        };

        @Override // androidx.recyclerview.widget.StableIdStorage
        public final StableIdLookup ColorUtils() {
            return this.FlutterError;
        }
    }
}
