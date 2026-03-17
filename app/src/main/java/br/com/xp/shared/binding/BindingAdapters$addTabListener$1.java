package br.com.xp.shared.binding;

import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006"}, d2 = {"Lbr/com/xp/shared/binding/BindingAdapters$addTabListener$1;", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "p0", "", "onTabReselected", "(Lcom/google/android/material/tabs/TabLayout$Tab;)V", "onTabUnselected", "onTabSelected"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters$addTabListener$1 implements TabLayout.OnTabSelectedListener {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    final /* synthetic */ Function1<Object, Unit> IsEnabledMessage;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onTabSelected(com.google.android.material.tabs.TabLayout.Tab r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.binding.BindingAdapters$addTabListener$1.FlutterError
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xp.shared.binding.BindingAdapters$addTabListener$1.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L15
            r1 = 54
            int r1 = r1 / 0
            if (r4 == 0) goto L22
            goto L17
        L15:
            if (r4 == 0) goto L22
        L17:
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L22
            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r1 = r3.IsEnabledMessage
            r1.invoke(r4)
        L22:
            int r4 = br.com.xp.shared.binding.BindingAdapters$addTabListener$1.ColorUtilsCompanion
            int r4 = r4 + 51
            int r1 = r4 % 128
            br.com.xp.shared.binding.BindingAdapters$addTabListener$1.FlutterError = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.binding.BindingAdapters$addTabListener$1.onTabSelected(com.google.android.material.tabs.TabLayout$Tab):void");
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }
}
