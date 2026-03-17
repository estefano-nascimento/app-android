package com.evrencoskun.tableview.sort;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class RowHeaderForCellSortComparator implements Comparator<List<ISortableModel>> {
    private List<List<ISortableModel>> ColorUtilsCompanion;
    private SortState FlutterError;
    private List<ISortableModel> IsEnabledMessage;
    private RowHeaderSortComparator IsEnabledMessageCompanion;

    @Override // java.util.Comparator
    public /* synthetic */ int compare(List<ISortableModel> list, List<ISortableModel> list2) {
        Object objIsEnabledMessage = this.IsEnabledMessage.get(this.ColorUtilsCompanion.indexOf(list)).IsEnabledMessage();
        Object objIsEnabledMessage2 = this.IsEnabledMessage.get(this.ColorUtilsCompanion.indexOf(list2)).IsEnabledMessage();
        if (this.FlutterError == SortState.DESCENDING) {
            return RowHeaderSortComparator.FlutterError(objIsEnabledMessage2, objIsEnabledMessage);
        }
        return RowHeaderSortComparator.FlutterError(objIsEnabledMessage, objIsEnabledMessage2);
    }
}
