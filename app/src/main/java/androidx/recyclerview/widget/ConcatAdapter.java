package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.core.util.Preconditions;
import androidx.recyclerview.widget.ConcatAdapterController;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ConcatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final ConcatAdapterController FlutterError;

    @SafeVarargs
    public ConcatAdapter(RecyclerView.Adapter<? extends RecyclerView.ViewHolder>... adapterArr) {
        this(Config.IsEnabledMessageCompanion, adapterArr);
    }

    @SafeVarargs
    private ConcatAdapter(Config config, RecyclerView.Adapter<? extends RecyclerView.ViewHolder>... adapterArr) {
        this(config, (List<? extends RecyclerView.Adapter<? extends RecyclerView.ViewHolder>>) Arrays.asList(adapterArr));
    }

    private ConcatAdapter(Config config, List<? extends RecyclerView.Adapter<? extends RecyclerView.ViewHolder>> list) {
        ConcatAdapterController concatAdapterController;
        int size;
        this.FlutterError = new ConcatAdapterController(this, config);
        Iterator<? extends RecyclerView.Adapter<? extends RecyclerView.ViewHolder>> it = list.iterator();
        while (true) {
            int i = 0;
            if (it.hasNext()) {
                RecyclerView.Adapter<? extends RecyclerView.ViewHolder> next = it.next();
                concatAdapterController = this.FlutterError;
                size = concatAdapterController.ToggleMessage.size();
                if (size < 0 || size > concatAdapterController.ToggleMessage.size()) {
                    break;
                }
                if (concatAdapterController.IsEnabledMessageCompanion != Config.StableIdMode.NO_STABLE_IDS) {
                    Preconditions.FlutterError(next.hasStableIds(), "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
                } else {
                    next.hasStableIds();
                }
                int size2 = concatAdapterController.ToggleMessage.size();
                while (true) {
                    if (i >= size2) {
                        i = -1;
                        break;
                    } else if (concatAdapterController.ToggleMessage.get(i).ColorUtils == next) {
                        break;
                    } else {
                        i++;
                    }
                }
                if ((i == -1 ? null : concatAdapterController.ToggleMessage.get(i)) == null) {
                    NestedAdapterWrapper nestedAdapterWrapper = new NestedAdapterWrapper(next, concatAdapterController, concatAdapterController.Messages_gKt, concatAdapterController.WakelockPlusApiCompanion.ColorUtils());
                    concatAdapterController.ToggleMessage.add(size, nestedAdapterWrapper);
                    Iterator<WeakReference<RecyclerView>> it2 = concatAdapterController.FlutterError.iterator();
                    while (it2.hasNext()) {
                        RecyclerView recyclerView = it2.next().get();
                        if (recyclerView != null) {
                            next.onAttachedToRecyclerView(recyclerView);
                        }
                    }
                    if (nestedAdapterWrapper.IsEnabledMessageCompanion > 0) {
                        concatAdapterController.ColorUtils.notifyItemRangeInserted(concatAdapterController.IsEnabledMessageCompanion(nestedAdapterWrapper), nestedAdapterWrapper.IsEnabledMessageCompanion);
                    }
                    RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicyIsEnabledMessageCompanion = concatAdapterController.IsEnabledMessageCompanion();
                    if (stateRestorationPolicyIsEnabledMessageCompanion != concatAdapterController.ColorUtils.getStateRestorationPolicy()) {
                        super.setStateRestorationPolicy(stateRestorationPolicyIsEnabledMessageCompanion);
                    }
                }
            } else {
                super.setHasStableIds(this.FlutterError.IsEnabledMessageCompanion != Config.StableIdMode.NO_STABLE_IDS);
                return;
            }
        }
        StringBuilder sb = new StringBuilder("Index must be between 0 and ");
        sb.append(concatAdapterController.ToggleMessage.size());
        sb.append(". Given:");
        sb.append(size);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        NestedAdapterWrapper nestedAdapterWrapperIsEnabledMessageCompanion = this.FlutterError.Messages_gKt.IsEnabledMessageCompanion(i);
        return nestedAdapterWrapperIsEnabledMessageCompanion.ColorUtils.onCreateViewHolder(viewGroup, nestedAdapterWrapperIsEnabledMessageCompanion.IsEnabledMessage.IsEnabledMessage(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Calling setHasStableIds is not allowed on the ConcatAdapter. Use the Config object passed in the constructor to control this behavior");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy) {
        throw new UnsupportedOperationException("Calling setStateRestorationPolicy is not allowed on the ConcatAdapter. This value is inferred from added adapters");
    }

    final void IsEnabledMessage(RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy) {
        super.setStateRestorationPolicy(stateRestorationPolicy);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        Iterator<NestedAdapterWrapper> it = this.FlutterError.ToggleMessage.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().IsEnabledMessageCompanion;
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        ConcatAdapterController concatAdapterController = this.FlutterError;
        NestedAdapterWrapper nestedAdapterWrapper = concatAdapterController.IsEnabledMessage.get(viewHolder);
        if (nestedAdapterWrapper == null) {
            StringBuilder sb = new StringBuilder("Cannot find wrapper for ");
            sb.append(viewHolder);
            sb.append(", seems like it is not bound by this adapter: ");
            sb.append(concatAdapterController);
            throw new IllegalStateException(sb.toString());
        }
        boolean zOnFailedToRecycleView = nestedAdapterWrapper.ColorUtils.onFailedToRecycleView(viewHolder);
        concatAdapterController.IsEnabledMessage.remove(viewHolder);
        return zOnFailedToRecycleView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        ConcatAdapterController concatAdapterController = this.FlutterError;
        NestedAdapterWrapper nestedAdapterWrapper = concatAdapterController.IsEnabledMessage.get(viewHolder);
        if (nestedAdapterWrapper == null) {
            StringBuilder sb = new StringBuilder("Cannot find wrapper for ");
            sb.append(viewHolder);
            sb.append(", seems like it is not bound by this adapter: ");
            sb.append(concatAdapterController);
            throw new IllegalStateException(sb.toString());
        }
        nestedAdapterWrapper.ColorUtils.onViewRecycled(viewHolder);
        concatAdapterController.IsEnabledMessage.remove(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        ConcatAdapterController concatAdapterController = this.FlutterError;
        int size = concatAdapterController.FlutterError.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            WeakReference<RecyclerView> weakReference = concatAdapterController.FlutterError.get(size);
            if (weakReference.get() == null) {
                concatAdapterController.FlutterError.remove(size);
            } else if (weakReference.get() == recyclerView) {
                concatAdapterController.FlutterError.remove(size);
                break;
            }
            size--;
        }
        Iterator<NestedAdapterWrapper> it = concatAdapterController.ToggleMessage.iterator();
        while (it.hasNext()) {
            it.next().ColorUtils.onDetachedFromRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int findRelativeAdapterPositionIn(RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter, RecyclerView.ViewHolder viewHolder, int i) {
        ConcatAdapterController concatAdapterController = this.FlutterError;
        NestedAdapterWrapper nestedAdapterWrapper = concatAdapterController.IsEnabledMessage.get(viewHolder);
        if (nestedAdapterWrapper == null) {
            return -1;
        }
        int iIsEnabledMessageCompanion = i - concatAdapterController.IsEnabledMessageCompanion(nestedAdapterWrapper);
        int itemCount = nestedAdapterWrapper.ColorUtils.getItemCount();
        if (iIsEnabledMessageCompanion < 0 || iIsEnabledMessageCompanion >= itemCount) {
            StringBuilder sb = new StringBuilder("Detected inconsistent adapter updates. The local position of the view holder maps to ");
            sb.append(iIsEnabledMessageCompanion);
            sb.append(" which is out of bounds for the adapter with size ");
            sb.append(itemCount);
            sb.append(".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:");
            sb.append(viewHolder);
            sb.append("adapter:");
            sb.append(adapter);
            throw new IllegalStateException(sb.toString());
        }
        return nestedAdapterWrapper.ColorUtils.findRelativeAdapterPositionIn(adapter, viewHolder, iIsEnabledMessageCompanion);
    }

    public static final class Config {
        public static final Config IsEnabledMessageCompanion = new Config(StableIdMode.NO_STABLE_IDS);
        public final boolean ColorUtils = true;
        public final StableIdMode ColorUtilsCompanion;

        /* JADX INFO: loaded from: classes6.dex */
        public static final class Builder {
            private boolean IsEnabledMessage = Config.IsEnabledMessageCompanion.ColorUtils;
            private StableIdMode IsEnabledMessageCompanion = Config.IsEnabledMessageCompanion.ColorUtilsCompanion;
        }

        public enum StableIdMode {
            NO_STABLE_IDS,
            ISOLATED_STABLE_IDS,
            SHARED_STABLE_IDS
        }

        private Config(StableIdMode stableIdMode) {
            this.ColorUtilsCompanion = stableIdMode;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        ConcatAdapterController concatAdapterController = this.FlutterError;
        ConcatAdapterController.WrapperAndLocalPosition wrapperAndLocalPositionColorUtilsCompanion = concatAdapterController.ColorUtilsCompanion(i);
        NestedAdapterWrapper nestedAdapterWrapper = wrapperAndLocalPositionColorUtilsCompanion.IsEnabledMessageCompanion;
        long jIsEnabledMessage = nestedAdapterWrapper.ColorUtilsCompanion.IsEnabledMessage(nestedAdapterWrapper.ColorUtils.getItemId(wrapperAndLocalPositionColorUtilsCompanion.FlutterError));
        wrapperAndLocalPositionColorUtilsCompanion.IsEnabledMessage = false;
        wrapperAndLocalPositionColorUtilsCompanion.IsEnabledMessageCompanion = null;
        wrapperAndLocalPositionColorUtilsCompanion.FlutterError = -1;
        concatAdapterController.ColorUtilsCompanion = wrapperAndLocalPositionColorUtilsCompanion;
        return jIsEnabledMessage;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        ConcatAdapterController concatAdapterController = this.FlutterError;
        ConcatAdapterController.WrapperAndLocalPosition wrapperAndLocalPositionColorUtilsCompanion = concatAdapterController.ColorUtilsCompanion(i);
        NestedAdapterWrapper nestedAdapterWrapper = wrapperAndLocalPositionColorUtilsCompanion.IsEnabledMessageCompanion;
        int iFlutterError = nestedAdapterWrapper.IsEnabledMessage.FlutterError(nestedAdapterWrapper.ColorUtils.getItemViewType(wrapperAndLocalPositionColorUtilsCompanion.FlutterError));
        wrapperAndLocalPositionColorUtilsCompanion.IsEnabledMessage = false;
        wrapperAndLocalPositionColorUtilsCompanion.IsEnabledMessageCompanion = null;
        wrapperAndLocalPositionColorUtilsCompanion.FlutterError = -1;
        concatAdapterController.ColorUtilsCompanion = wrapperAndLocalPositionColorUtilsCompanion;
        return iFlutterError;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        ConcatAdapterController concatAdapterController = this.FlutterError;
        Iterator<WeakReference<RecyclerView>> it = concatAdapterController.FlutterError.iterator();
        while (it.hasNext()) {
            if (it.next().get() == recyclerView) {
                return;
            }
        }
        concatAdapterController.FlutterError.add(new WeakReference<>(recyclerView));
        Iterator<NestedAdapterWrapper> it2 = concatAdapterController.ToggleMessage.iterator();
        while (it2.hasNext()) {
            it2.next().ColorUtils.onAttachedToRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ConcatAdapterController concatAdapterController = this.FlutterError;
        ConcatAdapterController.WrapperAndLocalPosition wrapperAndLocalPositionColorUtilsCompanion = concatAdapterController.ColorUtilsCompanion(i);
        concatAdapterController.IsEnabledMessage.put(viewHolder, wrapperAndLocalPositionColorUtilsCompanion.IsEnabledMessageCompanion);
        NestedAdapterWrapper nestedAdapterWrapper = wrapperAndLocalPositionColorUtilsCompanion.IsEnabledMessageCompanion;
        nestedAdapterWrapper.ColorUtils.bindViewHolder(viewHolder, wrapperAndLocalPositionColorUtilsCompanion.FlutterError);
        wrapperAndLocalPositionColorUtilsCompanion.IsEnabledMessage = false;
        wrapperAndLocalPositionColorUtilsCompanion.IsEnabledMessageCompanion = null;
        wrapperAndLocalPositionColorUtilsCompanion.FlutterError = -1;
        concatAdapterController.ColorUtilsCompanion = wrapperAndLocalPositionColorUtilsCompanion;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        this.FlutterError.IsEnabledMessageCompanion(viewHolder).ColorUtils.onViewAttachedToWindow(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        this.FlutterError.IsEnabledMessageCompanion(viewHolder).ColorUtils.onViewDetachedFromWindow(viewHolder);
    }
}
