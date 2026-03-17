package androidx.recyclerview.widget;

import androidx.core.util.Preconditions;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StableIdStorage;
import androidx.recyclerview.widget.ViewTypeStorage;

/* JADX INFO: loaded from: classes2.dex */
class NestedAdapterWrapper {
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> ColorUtils;
    final StableIdStorage.StableIdLookup ColorUtilsCompanion;
    final Callback FlutterError;
    final ViewTypeStorage.ViewTypeLookup IsEnabledMessage;
    int IsEnabledMessageCompanion;
    private RecyclerView.AdapterDataObserver WakelockPlusApiCompanion = new RecyclerView.AdapterDataObserver() { // from class: androidx.recyclerview.widget.NestedAdapterWrapper.1
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            NestedAdapterWrapper nestedAdapterWrapper = NestedAdapterWrapper.this;
            nestedAdapterWrapper.IsEnabledMessageCompanion = nestedAdapterWrapper.ColorUtils.getItemCount();
            NestedAdapterWrapper.this.FlutterError.FlutterError();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2) {
            NestedAdapterWrapper.this.FlutterError.IsEnabledMessage(NestedAdapterWrapper.this, i, i2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2, Object obj) {
            NestedAdapterWrapper.this.FlutterError.IsEnabledMessage(NestedAdapterWrapper.this, i, i2, obj);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            NestedAdapterWrapper.this.IsEnabledMessageCompanion += i2;
            NestedAdapterWrapper.this.FlutterError.IsEnabledMessage(NestedAdapterWrapper.this, i, i2);
            if (NestedAdapterWrapper.this.IsEnabledMessageCompanion <= 0 || NestedAdapterWrapper.this.ColorUtils.getStateRestorationPolicy() != RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                return;
            }
            NestedAdapterWrapper.this.FlutterError.ColorUtils();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            NestedAdapterWrapper.this.IsEnabledMessageCompanion -= i2;
            NestedAdapterWrapper.this.FlutterError.ColorUtilsCompanion(NestedAdapterWrapper.this, i, i2);
            if (NestedAdapterWrapper.this.IsEnabledMessageCompanion > 0 || NestedAdapterWrapper.this.ColorUtils.getStateRestorationPolicy() != RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                return;
            }
            NestedAdapterWrapper.this.FlutterError.ColorUtils();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            Preconditions.FlutterError(i3 == 1, "moving more than 1 item is not supported in RecyclerView");
            NestedAdapterWrapper.this.FlutterError.IsEnabledMessageCompanion(NestedAdapterWrapper.this, i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onStateRestorationPolicyChanged() {
            NestedAdapterWrapper.this.FlutterError.ColorUtils();
        }
    };

    interface Callback {
        void ColorUtils();

        void ColorUtilsCompanion(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2);

        void FlutterError();

        void IsEnabledMessage(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2);

        void IsEnabledMessage(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2, Object obj);

        void IsEnabledMessageCompanion(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2);
    }

    NestedAdapterWrapper(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter, Callback callback, ViewTypeStorage viewTypeStorage, StableIdStorage.StableIdLookup stableIdLookup) {
        this.ColorUtils = adapter;
        this.FlutterError = callback;
        this.IsEnabledMessage = viewTypeStorage.ColorUtilsCompanion(this);
        this.ColorUtilsCompanion = stableIdLookup;
        this.IsEnabledMessageCompanion = adapter.getItemCount();
        adapter.registerAdapterDataObserver(this.WakelockPlusApiCompanion);
    }
}
