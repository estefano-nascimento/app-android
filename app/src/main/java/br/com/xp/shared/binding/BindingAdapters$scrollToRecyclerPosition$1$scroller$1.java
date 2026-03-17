package br.com.xp.shared.binding;

import androidx.recyclerview.widget.LinearSmoothScroller;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xp/shared/binding/BindingAdapters$scrollToRecyclerPosition$1$scroller$1;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", "", "getVerticalSnapPreference", "()I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters$scrollToRecyclerPosition$1$scroller$1 extends LinearSmoothScroller {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int getVerticalSnapPreference() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 38 / 0;
        }
        int i5 = i2 + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
        return -1;
    }
}
