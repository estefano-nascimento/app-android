package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
final class PageTransformerAdapter extends ViewPager2.OnPageChangeCallback {
    ViewPager2.PageTransformer IsEnabledMessage;
    private final LinearLayoutManager IsEnabledMessageCompanion;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
    }

    PageTransformerAdapter(LinearLayoutManager linearLayoutManager) {
        this.IsEnabledMessageCompanion = linearLayoutManager;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        if (this.IsEnabledMessage == null) {
            return;
        }
        float f2 = -f;
        for (int i3 = 0; i3 < this.IsEnabledMessageCompanion.getChildCount(); i3++) {
            View childAt = this.IsEnabledMessageCompanion.getChildAt(i3);
            if (childAt == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.IsEnabledMessageCompanion.getChildCount())));
            }
            this.IsEnabledMessage.ColorUtils(childAt, (this.IsEnabledMessageCompanion.getPosition(childAt) - i) + f2);
        }
    }
}
