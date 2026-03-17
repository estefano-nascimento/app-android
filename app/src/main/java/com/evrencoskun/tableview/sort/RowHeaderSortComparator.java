package com.evrencoskun.tableview.sort;

import java.util.Comparator;

/* JADX INFO: loaded from: classes9.dex */
public class RowHeaderSortComparator extends AbstractSortComparator implements Comparator<ISortableModel> {
    @Override // java.util.Comparator
    public /* synthetic */ int compare(ISortableModel iSortableModel, ISortableModel iSortableModel2) {
        ISortableModel iSortableModel3 = iSortableModel;
        ISortableModel iSortableModel4 = iSortableModel2;
        if (this.IsEnabledMessage == SortState.DESCENDING) {
            return FlutterError(iSortableModel4.IsEnabledMessage(), iSortableModel3.IsEnabledMessage());
        }
        return FlutterError(iSortableModel3.IsEnabledMessage(), iSortableModel4.IsEnabledMessage());
    }
}
