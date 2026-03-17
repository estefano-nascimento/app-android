package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class AdapterListUpdateCallback implements ListUpdateCallback {
    private final RecyclerView.Adapter ColorUtilsCompanion;

    public AdapterListUpdateCallback(RecyclerView.Adapter adapter) {
        this.ColorUtilsCompanion = adapter;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void FlutterError(int i, int i2) {
        this.ColorUtilsCompanion.notifyItemRangeInserted(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void ColorUtilsCompanion(int i, int i2) {
        this.ColorUtilsCompanion.notifyItemRangeRemoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void IsEnabledMessageCompanion(int i, int i2) {
        this.ColorUtilsCompanion.notifyItemMoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void IsEnabledMessage(int i, int i2, Object obj) {
        this.ColorUtilsCompanion.notifyItemRangeChanged(i, i2, obj);
    }
}
