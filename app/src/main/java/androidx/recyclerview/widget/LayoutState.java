package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
class LayoutState {
    int ColorUtils;
    int ColorUtilsCompanion;
    boolean FlutterError;
    int IsEnabledMessageCompanion;
    int Messages_gKt;
    boolean WakelockPlusApiCompanion;
    boolean ToggleMessage = true;
    int ToggleMessageCompanion = 0;
    int IsEnabledMessage = 0;

    LayoutState() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LayoutState{mAvailable=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", mCurrentPosition=");
        sb.append(this.ColorUtils);
        sb.append(", mItemDirection=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", mLayoutDirection=");
        sb.append(this.Messages_gKt);
        sb.append(", mStartLine=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", mEndLine=");
        sb.append(this.IsEnabledMessage);
        sb.append('}');
        return sb.toString();
    }

    final boolean ColorUtils(RecyclerView.State state) {
        int i = this.ColorUtils;
        if (i >= 0) {
            if (i < (state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion)) {
                return true;
            }
        }
        return false;
    }
}
