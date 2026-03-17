package com.appsamurai.storyly.storylylist;

import androidx.recyclerview.widget.DiffUtil;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.storylylist.StorylyListRecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends DiffUtil.Callback {
    public final /* synthetic */ List<i0> a;
    public final /* synthetic */ List<i0> b;
    public final /* synthetic */ StorylyListRecyclerView.d c;

    public w(List<i0> list, List<i0> list2, StorylyListRecyclerView.d dVar) {
        this.a = list;
        this.b = list2;
        this.c = dVar;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return ((StorylyListRecyclerView.c) this.c).a(this.a.get(i), this.b.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        i0 i0Var = this.a.get(i);
        String str = i0Var == null ? null : i0Var.a;
        i0 i0Var2 = this.b.get(i2);
        return Intrinsics.areEqual(str, i0Var2 != null ? i0Var2.a : null);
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
