package com.appsamurai.storyly.verticalfeed.group;

import androidx.recyclerview.widget.DiffUtil;
import com.appsamurai.storyly.verticalfeed.group.b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends DiffUtil.Callback {
    public final /* synthetic */ List<com.appsamurai.storyly.data.i0> a;
    public final /* synthetic */ List<com.appsamurai.storyly.data.i0> b;
    public final /* synthetic */ b.InterfaceC0210b c;

    public e(List<com.appsamurai.storyly.data.i0> list, List<com.appsamurai.storyly.data.i0> list2, b.InterfaceC0210b interfaceC0210b) {
        this.a = list;
        this.b = list2;
        this.c = interfaceC0210b;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        com.appsamurai.storyly.data.i0 i0Var = this.a.get(i);
        com.appsamurai.storyly.data.i0 i0Var2 = this.b.get(i2);
        Intrinsics.checkNotNullParameter((b.a) this.c, "");
        return Intrinsics.areEqual(i0Var == null ? null : i0Var.a, i0Var2 != null ? i0Var2.a : null);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        com.appsamurai.storyly.data.i0 i0Var = this.a.get(i);
        String strC = i0Var == null ? null : i0Var.c();
        com.appsamurai.storyly.data.i0 i0Var2 = this.b.get(i2);
        return Intrinsics.areEqual(strC, i0Var2 != null ? i0Var2.c() : null);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    /* JADX INFO: renamed from: getNewListSize */
    public final int getColorUtils() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    /* JADX INFO: renamed from: getOldListSize */
    public final int getFlutterError() {
        return this.a.size();
    }
}
