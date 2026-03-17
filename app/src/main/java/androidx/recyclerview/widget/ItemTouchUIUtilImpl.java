package androidx.recyclerview.widget;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.R;

/* JADX INFO: loaded from: classes2.dex */
class ItemTouchUIUtilImpl implements ItemTouchUIUtil {
    static final ItemTouchUIUtil FlutterError = new ItemTouchUIUtilImpl();

    ItemTouchUIUtilImpl() {
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    public final void FlutterError(RecyclerView recyclerView, View view, float f, float f2, boolean z) {
        if (z && view.getTag(R.id.ColorUtilsCompanion) == null) {
            float fWakelockPlusApi = ViewCompat.WakelockPlusApi(view);
            int childCount = recyclerView.getChildCount();
            float f3 = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (childAt != view) {
                    float fWakelockPlusApi2 = ViewCompat.WakelockPlusApi(childAt);
                    if (fWakelockPlusApi2 > f3) {
                        f3 = fWakelockPlusApi2;
                    }
                }
            }
            ViewCompat.ColorUtils(view, f3 + 1.0f);
            view.setTag(R.id.ColorUtilsCompanion, Float.valueOf(fWakelockPlusApi));
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    public final void IsEnabledMessageCompanion(View view) {
        Object tag = view.getTag(R.id.ColorUtilsCompanion);
        if (tag instanceof Float) {
            ViewCompat.ColorUtils(view, ((Float) tag).floatValue());
        }
        view.setTag(R.id.ColorUtilsCompanion, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }
}
