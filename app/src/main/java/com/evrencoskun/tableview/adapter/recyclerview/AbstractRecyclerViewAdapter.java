package com.evrencoskun.tableview.adapter.recyclerview;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRecyclerViewAdapter<T> extends RecyclerView.Adapter<AbstractViewHolder> {
    protected List<T> IsEnabledMessage;
    protected Context IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 1;
    }

    public AbstractRecyclerViewAdapter(Context context, List<T> list) {
        this.IsEnabledMessageCompanion = context;
        if (list == null) {
            this.IsEnabledMessage = new ArrayList();
        } else {
            this.IsEnabledMessage = new ArrayList(list);
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.IsEnabledMessage.size();
    }

    public final void ColorUtils(List<T> list) {
        this.IsEnabledMessage = new ArrayList(list);
        notifyDataSetChanged();
    }

    public final void ColorUtilsCompanion(List<T> list) {
        this.IsEnabledMessage = new ArrayList(list);
        notifyDataSetChanged();
    }

    public final T FlutterError(int i) {
        if (this.IsEnabledMessage.isEmpty() || i < 0 || i >= this.IsEnabledMessage.size()) {
            return null;
        }
        return this.IsEnabledMessage.get(i);
    }
}
