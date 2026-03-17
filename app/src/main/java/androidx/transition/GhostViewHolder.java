package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
class GhostViewHolder extends FrameLayout {
    boolean ColorUtils;
    ViewGroup IsEnabledMessage;

    GhostViewHolder(ViewGroup viewGroup) {
        super(viewGroup.getContext());
        setClipChildren(false);
        this.IsEnabledMessage = viewGroup;
        viewGroup.setTag(R.id.IsEnabledMessageCompanion, this);
        ViewGroupUtils.ColorUtilsCompanion(this.IsEnabledMessage).ColorUtils(this);
        this.ColorUtils = true;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (!this.ColorUtils) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((getChildCount() == 1 && getChildAt(0) == view) || getChildCount() == 0) {
            this.IsEnabledMessage.setTag(R.id.IsEnabledMessageCompanion, null);
            ViewGroupUtils.ColorUtilsCompanion(this.IsEnabledMessage).FlutterError(this);
            this.ColorUtils = false;
        }
    }

    static GhostViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        return (GhostViewHolder) viewGroup.getTag(R.id.IsEnabledMessageCompanion);
    }

    static void ColorUtilsCompanion(View view, ArrayList<View> arrayList) {
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ColorUtilsCompanion((View) parent, arrayList);
        }
        arrayList.add(view);
    }
}
