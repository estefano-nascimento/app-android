package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
final class AnimateLayoutChangeDetector {
    static final ViewGroup.MarginLayoutParams IsEnabledMessage;
    LinearLayoutManager ColorUtilsCompanion;

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        IsEnabledMessage = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    AnimateLayoutChangeDetector(LinearLayoutManager linearLayoutManager) {
        this.ColorUtilsCompanion = linearLayoutManager;
    }

    static boolean ColorUtilsCompanion(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (ColorUtilsCompanion(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }
}
