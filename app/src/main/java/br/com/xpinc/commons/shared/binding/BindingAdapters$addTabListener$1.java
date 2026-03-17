package br.com.xpinc.commons.shared.binding;

import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006"}, d2 = {"Lbr/com/xpinc/commons/shared/binding/BindingAdapters$addTabListener$1;", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "p0", "", "onTabReselected", "(Lcom/google/android/material/tabs/TabLayout$Tab;)V", "onTabUnselected", "onTabSelected"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters$addTabListener$1 implements TabLayout.OnTabSelectedListener {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ Function1<Object, Unit> IsEnabledMessage;

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (p0 != null) {
            int i4 = i2 + 77;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object tag = p0.getTag();
            if (tag != null) {
                int i6 = FlutterError + 37;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    this.IsEnabledMessage.invoke(tag);
                } else {
                    this.IsEnabledMessage.invoke(tag);
                    obj.hashCode();
                    throw null;
                }
            }
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }
}
