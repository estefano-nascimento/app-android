package androidx.recyclerview.widget;

import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.NestedAdapterWrapper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StableIdStorage;
import androidx.recyclerview.widget.ViewTypeStorage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ConcatAdapterController implements NestedAdapterWrapper.Callback {
    final ConcatAdapter ColorUtils;
    final ConcatAdapter.Config.StableIdMode IsEnabledMessageCompanion;
    final ViewTypeStorage Messages_gKt;
    final StableIdStorage WakelockPlusApiCompanion;
    List<WeakReference<RecyclerView>> FlutterError = new ArrayList();
    final IdentityHashMap<RecyclerView.ViewHolder, NestedAdapterWrapper> IsEnabledMessage = new IdentityHashMap<>();
    List<NestedAdapterWrapper> ToggleMessage = new ArrayList();
    WrapperAndLocalPosition ColorUtilsCompanion = new WrapperAndLocalPosition();

    ConcatAdapterController(ConcatAdapter concatAdapter, ConcatAdapter.Config config) {
        this.ColorUtils = concatAdapter;
        if (config.ColorUtils) {
            this.Messages_gKt = new ViewTypeStorage.IsolatedViewTypeStorage();
        } else {
            this.Messages_gKt = new ViewTypeStorage.SharedIdRangeViewTypeStorage();
        }
        this.IsEnabledMessageCompanion = config.ColorUtilsCompanion;
        if (config.ColorUtilsCompanion == ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS) {
            this.WakelockPlusApiCompanion = new StableIdStorage.NoStableIdStorage();
        } else if (config.ColorUtilsCompanion == ConcatAdapter.Config.StableIdMode.ISOLATED_STABLE_IDS) {
            this.WakelockPlusApiCompanion = new StableIdStorage.IsolatedStableIdStorage();
        } else {
            if (config.ColorUtilsCompanion == ConcatAdapter.Config.StableIdMode.SHARED_STABLE_IDS) {
                this.WakelockPlusApiCompanion = new StableIdStorage.SharedPoolStableIdStorage();
                return;
            }
            throw new IllegalArgumentException("unknown stable id mode");
        }
    }

    final int IsEnabledMessageCompanion(NestedAdapterWrapper nestedAdapterWrapper) {
        NestedAdapterWrapper next;
        Iterator<NestedAdapterWrapper> it = this.ToggleMessage.iterator();
        int i = 0;
        while (it.hasNext() && (next = it.next()) != nestedAdapterWrapper) {
            i += next.IsEnabledMessageCompanion;
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    public final void FlutterError() {
        this.ColorUtils.notifyDataSetChanged();
        RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicyIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (stateRestorationPolicyIsEnabledMessageCompanion != this.ColorUtils.getStateRestorationPolicy()) {
            this.ColorUtils.IsEnabledMessage(stateRestorationPolicyIsEnabledMessageCompanion);
        }
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    public final void IsEnabledMessage(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2, Object obj) {
        this.ColorUtils.notifyItemRangeChanged(i + IsEnabledMessageCompanion(nestedAdapterWrapper), i2, obj);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    public final void IsEnabledMessage(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2) {
        this.ColorUtils.notifyItemRangeInserted(i + IsEnabledMessageCompanion(nestedAdapterWrapper), i2);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    public final void ColorUtilsCompanion(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2) {
        this.ColorUtils.notifyItemRangeRemoved(i + IsEnabledMessageCompanion(nestedAdapterWrapper), i2);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    public final void IsEnabledMessageCompanion(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2) {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(nestedAdapterWrapper);
        this.ColorUtils.notifyItemMoved(i + iIsEnabledMessageCompanion, i2 + iIsEnabledMessageCompanion);
    }

    final RecyclerView.Adapter.StateRestorationPolicy IsEnabledMessageCompanion() {
        for (NestedAdapterWrapper nestedAdapterWrapper : this.ToggleMessage) {
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy = nestedAdapterWrapper.ColorUtils.getStateRestorationPolicy();
            if (stateRestorationPolicy == RecyclerView.Adapter.StateRestorationPolicy.PREVENT) {
                return RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
            }
            if (stateRestorationPolicy == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY && nestedAdapterWrapper.IsEnabledMessageCompanion == 0) {
                return RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
            }
        }
        return RecyclerView.Adapter.StateRestorationPolicy.ALLOW;
    }

    final WrapperAndLocalPosition ColorUtilsCompanion(int i) {
        WrapperAndLocalPosition wrapperAndLocalPosition;
        if (this.ColorUtilsCompanion.IsEnabledMessage) {
            wrapperAndLocalPosition = new WrapperAndLocalPosition();
        } else {
            this.ColorUtilsCompanion.IsEnabledMessage = true;
            wrapperAndLocalPosition = this.ColorUtilsCompanion;
        }
        Iterator<NestedAdapterWrapper> it = this.ToggleMessage.iterator();
        int i2 = i;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            NestedAdapterWrapper next = it.next();
            if (next.IsEnabledMessageCompanion > i2) {
                wrapperAndLocalPosition.IsEnabledMessageCompanion = next;
                wrapperAndLocalPosition.FlutterError = i2;
                break;
            }
            i2 -= next.IsEnabledMessageCompanion;
        }
        if (wrapperAndLocalPosition.IsEnabledMessageCompanion != null) {
            return wrapperAndLocalPosition;
        }
        StringBuilder sb = new StringBuilder("Cannot find wrapper for ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    final NestedAdapterWrapper IsEnabledMessageCompanion(RecyclerView.ViewHolder viewHolder) {
        NestedAdapterWrapper nestedAdapterWrapper = this.IsEnabledMessage.get(viewHolder);
        if (nestedAdapterWrapper != null) {
            return nestedAdapterWrapper;
        }
        StringBuilder sb = new StringBuilder("Cannot find wrapper for ");
        sb.append(viewHolder);
        sb.append(", seems like it is not bound by this adapter: ");
        sb.append(this);
        throw new IllegalStateException(sb.toString());
    }

    static class WrapperAndLocalPosition {
        int FlutterError;
        boolean IsEnabledMessage;
        NestedAdapterWrapper IsEnabledMessageCompanion;

        WrapperAndLocalPosition() {
        }
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    public final void ColorUtils() {
        RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicyIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (stateRestorationPolicyIsEnabledMessageCompanion != this.ColorUtils.getStateRestorationPolicy()) {
            this.ColorUtils.IsEnabledMessage(stateRestorationPolicyIsEnabledMessageCompanion);
        }
    }
}
