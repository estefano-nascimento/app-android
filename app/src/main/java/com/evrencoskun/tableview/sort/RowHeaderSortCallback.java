package com.evrencoskun.tableview.sort;

import androidx.recyclerview.widget.DiffUtil;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class RowHeaderSortCallback extends DiffUtil.Callback {
    private List<ISortableModel> IsEnabledMessage;
    private List<ISortableModel> IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.IsEnabledMessage.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.IsEnabledMessageCompanion.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int i, int i2) {
        if (this.IsEnabledMessage.size() <= i || this.IsEnabledMessageCompanion.size() <= i2) {
            return false;
        }
        return this.IsEnabledMessage.get(i).FlutterError().equals(this.IsEnabledMessageCompanion.get(i2).FlutterError());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int i, int i2) {
        if (this.IsEnabledMessage.size() <= i || this.IsEnabledMessageCompanion.size() <= i2) {
            return false;
        }
        return this.IsEnabledMessage.get(i).IsEnabledMessage().equals(this.IsEnabledMessageCompanion.get(i2).IsEnabledMessage());
    }
}
