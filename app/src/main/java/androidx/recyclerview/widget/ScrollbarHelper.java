package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
class ScrollbarHelper {
    static int IsEnabledMessageCompanion(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z, boolean z2) {
        int iMax;
        if (layoutManager.getChildCount() != 0) {
            if ((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) != 0 && view != null && view2 != null) {
                int iMin = Math.min(layoutManager.getPosition(view), layoutManager.getPosition(view2));
                int iMax2 = Math.max(layoutManager.getPosition(view), layoutManager.getPosition(view2));
                if (z2) {
                    iMax = Math.max(0, ((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) - iMax2) - 1);
                } else {
                    iMax = Math.max(0, iMin);
                }
                if (z) {
                    return Math.round((iMax * (Math.abs(orientationHelper.ColorUtils(view2) - orientationHelper.ColorUtilsCompanion(view)) / (Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1))) + (orientationHelper.ToggleMessage() - orientationHelper.ColorUtilsCompanion(view)));
                }
                return iMax;
            }
        }
        return 0;
    }

    static int ColorUtils(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.getChildCount() == 0) {
            return 0;
        }
        if ((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1;
        }
        return Math.min(orientationHelper.Messages_gKt(), orientationHelper.ColorUtils(view2) - orientationHelper.ColorUtilsCompanion(view));
    }

    static int IsEnabledMessageCompanion(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.getChildCount() == 0) {
            return 0;
        }
        if ((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) == 0 || view == null || view2 == null) {
            return 0;
        }
        if (z) {
            return (int) (((orientationHelper.ColorUtils(view2) - orientationHelper.ColorUtilsCompanion(view)) / (Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1)) * (state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion));
        }
        return state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion;
    }

    private ScrollbarHelper() {
    }
}
