package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
interface ViewTypeStorage {

    public interface ViewTypeLookup {
        int FlutterError(int i);

        int IsEnabledMessage(int i);
    }

    ViewTypeLookup ColorUtilsCompanion(NestedAdapterWrapper nestedAdapterWrapper);

    NestedAdapterWrapper IsEnabledMessageCompanion(int i);

    public static class SharedIdRangeViewTypeStorage implements ViewTypeStorage {
        SparseArray<List<NestedAdapterWrapper>> IsEnabledMessage = new SparseArray<>();

        @Override // androidx.recyclerview.widget.ViewTypeStorage
        public final NestedAdapterWrapper IsEnabledMessageCompanion(int i) {
            List<NestedAdapterWrapper> list = this.IsEnabledMessage.get(i);
            if (list == null || list.isEmpty()) {
                StringBuilder sb = new StringBuilder("Cannot find the wrapper for global view type ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            }
            return list.get(0);
        }

        @Override // androidx.recyclerview.widget.ViewTypeStorage
        public final ViewTypeLookup ColorUtilsCompanion(NestedAdapterWrapper nestedAdapterWrapper) {
            return new WrapperViewTypeLookup(nestedAdapterWrapper);
        }

        class WrapperViewTypeLookup implements ViewTypeLookup {
            final NestedAdapterWrapper ColorUtilsCompanion;

            @Override // androidx.recyclerview.widget.ViewTypeStorage.ViewTypeLookup
            public final int IsEnabledMessage(int i) {
                return i;
            }

            WrapperViewTypeLookup(NestedAdapterWrapper nestedAdapterWrapper) {
                this.ColorUtilsCompanion = nestedAdapterWrapper;
            }

            @Override // androidx.recyclerview.widget.ViewTypeStorage.ViewTypeLookup
            public final int FlutterError(int i) {
                List<NestedAdapterWrapper> arrayList = SharedIdRangeViewTypeStorage.this.IsEnabledMessage.get(i);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    SharedIdRangeViewTypeStorage.this.IsEnabledMessage.put(i, arrayList);
                }
                if (!arrayList.contains(this.ColorUtilsCompanion)) {
                    arrayList.add(this.ColorUtilsCompanion);
                }
                return i;
            }
        }
    }

    public static class IsolatedViewTypeStorage implements ViewTypeStorage {
        SparseArray<NestedAdapterWrapper> ColorUtils = new SparseArray<>();
        int IsEnabledMessage = 0;

        @Override // androidx.recyclerview.widget.ViewTypeStorage
        public final NestedAdapterWrapper IsEnabledMessageCompanion(int i) {
            NestedAdapterWrapper nestedAdapterWrapper = this.ColorUtils.get(i);
            if (nestedAdapterWrapper != null) {
                return nestedAdapterWrapper;
            }
            StringBuilder sb = new StringBuilder("Cannot find the wrapper for global view type ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }

        @Override // androidx.recyclerview.widget.ViewTypeStorage
        public final ViewTypeLookup ColorUtilsCompanion(NestedAdapterWrapper nestedAdapterWrapper) {
            return new WrapperViewTypeLookup(nestedAdapterWrapper);
        }

        class WrapperViewTypeLookup implements ViewTypeLookup {
            private SparseIntArray ColorUtils = new SparseIntArray(1);
            private SparseIntArray ColorUtilsCompanion = new SparseIntArray(1);
            final NestedAdapterWrapper IsEnabledMessage;

            WrapperViewTypeLookup(NestedAdapterWrapper nestedAdapterWrapper) {
                this.IsEnabledMessage = nestedAdapterWrapper;
            }

            @Override // androidx.recyclerview.widget.ViewTypeStorage.ViewTypeLookup
            public final int FlutterError(int i) {
                int iIndexOfKey = this.ColorUtils.indexOfKey(i);
                if (iIndexOfKey >= 0) {
                    return this.ColorUtils.valueAt(iIndexOfKey);
                }
                IsolatedViewTypeStorage isolatedViewTypeStorage = IsolatedViewTypeStorage.this;
                NestedAdapterWrapper nestedAdapterWrapper = this.IsEnabledMessage;
                int i2 = isolatedViewTypeStorage.IsEnabledMessage;
                isolatedViewTypeStorage.IsEnabledMessage = i2 + 1;
                isolatedViewTypeStorage.ColorUtils.put(i2, nestedAdapterWrapper);
                this.ColorUtils.put(i, i2);
                this.ColorUtilsCompanion.put(i2, i);
                return i2;
            }

            @Override // androidx.recyclerview.widget.ViewTypeStorage.ViewTypeLookup
            public final int IsEnabledMessage(int i) {
                int iIndexOfKey = this.ColorUtilsCompanion.indexOfKey(i);
                if (iIndexOfKey < 0) {
                    StringBuilder sb = new StringBuilder("requested global type ");
                    sb.append(i);
                    sb.append(" does not belong to the adapter:");
                    sb.append(this.IsEnabledMessage.ColorUtils);
                    throw new IllegalStateException(sb.toString());
                }
                return this.ColorUtilsCompanion.valueAt(iIndexOfKey);
            }
        }
    }
}
