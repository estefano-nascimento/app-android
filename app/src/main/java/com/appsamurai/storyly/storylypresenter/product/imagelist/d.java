package com.appsamurai.storyly.storylypresenter.product.imagelist;

import androidx.recyclerview.widget.DiffUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends DiffUtil.Callback {
    public final /* synthetic */ List<String> a;
    public final /* synthetic */ List<String> b;
    public final /* synthetic */ e c;

    public d(List<String> list, List<String> list2, e eVar) {
        this.a = list;
        this.b = list2;
        this.c = eVar;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        String str = this.a.get(i);
        String str2 = this.b.get(i2);
        Intrinsics.checkNotNullParameter((b) this.c, "");
        return Intrinsics.areEqual(str, str2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.a.get(i), this.b.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.size();
    }
}
