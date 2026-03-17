package com.evrencoskun.tableview.sort;

import com.evrencoskun.tableview.layoutmanager.ColumnHeaderLayoutManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ColumnSortHelper {
    public static Directive IsEnabledMessage = new Directive(SortState.UNSORTED);
    public List<Directive> FlutterError = new ArrayList();
    private ColumnHeaderLayoutManager IsEnabledMessageCompanion;

    public ColumnSortHelper(ColumnHeaderLayoutManager columnHeaderLayoutManager) {
        this.IsEnabledMessageCompanion = columnHeaderLayoutManager;
    }

    public static class Directive {
        private int ColorUtils = -1;
        private SortState ColorUtilsCompanion;

        Directive(SortState sortState) {
            this.ColorUtilsCompanion = sortState;
        }
    }
}
