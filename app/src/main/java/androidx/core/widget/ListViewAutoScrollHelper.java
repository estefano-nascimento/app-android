package androidx.core.widget;

import android.widget.ListView;

/* JADX INFO: loaded from: classes2.dex */
public class ListViewAutoScrollHelper extends AutoScrollHelper {
    private final ListView ToggleMessageCompanion;

    public ListViewAutoScrollHelper(ListView listView) {
        super(listView);
        this.ToggleMessageCompanion = listView;
    }

    @Override // androidx.core.widget.AutoScrollHelper
    public final void IsEnabledMessage(int i) {
        this.ToggleMessageCompanion.scrollListBy(i);
    }

    @Override // androidx.core.widget.AutoScrollHelper
    public final boolean ColorUtils(int i) {
        ListView listView = this.ToggleMessageCompanion;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        if (i > 0) {
            if (firstVisiblePosition + childCount >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }
}
