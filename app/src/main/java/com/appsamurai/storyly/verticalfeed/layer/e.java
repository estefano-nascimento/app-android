package com.appsamurai.storyly.verticalfeed.layer;

import androidx.recyclerview.widget.DiffUtil;
import com.appsamurai.storyly.verticalfeed.layer.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends DiffUtil.Callback {
    public final /* synthetic */ List<com.appsamurai.storyly.data.m0> a;
    public final /* synthetic */ List<com.appsamurai.storyly.data.m0> b;
    public final /* synthetic */ c.b c;

    public e(List<com.appsamurai.storyly.data.m0> list, List<com.appsamurai.storyly.data.m0> list2, c.b bVar) {
        this.a = list;
        this.b = list2;
        this.c = bVar;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        com.appsamurai.storyly.data.m0 m0Var = this.a.get(i);
        com.appsamurai.storyly.data.m0 m0Var2 = this.b.get(i2);
        Intrinsics.checkNotNullParameter((c.a) this.c, "");
        return Intrinsics.areEqual(m0Var == null ? null : m0Var.a, m0Var2 != null ? m0Var2.a : null);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        com.appsamurai.storyly.data.m0 m0Var = this.a.get(i);
        String str = m0Var == null ? null : m0Var.a;
        com.appsamurai.storyly.data.m0 m0Var2 = this.b.get(i2);
        return Intrinsics.areEqual(str, m0Var2 != null ? m0Var2.a : null);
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
