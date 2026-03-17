package com.evrencoskun.tableview.sort;

import androidx.core.util.ObjectsCompat;
import androidx.recyclerview.widget.DiffUtil;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ColumnSortCallback extends DiffUtil.Callback {
    private int ColorUtils;
    private List<List<ISortableModel>> ColorUtilsCompanion;
    private List<List<ISortableModel>> IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.ColorUtilsCompanion.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.IsEnabledMessageCompanion.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int i, int i2) {
        if (this.ColorUtilsCompanion.size() <= i || this.IsEnabledMessageCompanion.size() <= i2 || this.ColorUtilsCompanion.get(i).size() <= this.ColorUtils || this.IsEnabledMessageCompanion.get(i2).size() <= this.ColorUtils) {
            return false;
        }
        return this.ColorUtilsCompanion.get(i).get(this.ColorUtils).FlutterError().equals(this.IsEnabledMessageCompanion.get(i2).get(this.ColorUtils).FlutterError());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int i, int i2) {
        if (this.ColorUtilsCompanion.size() <= i || this.IsEnabledMessageCompanion.size() <= i2 || this.ColorUtilsCompanion.get(i).size() <= this.ColorUtils || this.IsEnabledMessageCompanion.get(i2).size() <= this.ColorUtils) {
            return false;
        }
        return ObjectsCompat.IsEnabledMessageCompanion(this.ColorUtilsCompanion.get(i).get(this.ColorUtils).IsEnabledMessage(), this.IsEnabledMessageCompanion.get(i2).get(this.ColorUtils).IsEnabledMessage());
    }
}
