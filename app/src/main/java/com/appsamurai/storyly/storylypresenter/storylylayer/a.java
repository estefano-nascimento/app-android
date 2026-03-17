package com.appsamurai.storyly.storylypresenter.storylylayer;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public interface a {

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylylayer.a$a, reason: collision with other inner class name */
    public static final class C0196a {
        public static /* synthetic */ void a(a aVar, com.appsamurai.storyly.data.q0 q0Var, String str, List list, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            aVar.a(q0Var, str, null);
        }

        public static void a(a aVar, com.appsamurai.storyly.data.q0 q0Var, String str, List<STRProductItem> list) {
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(q0Var, "");
            Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> onUserActionClicked = aVar.getOnUserActionClicked();
            if (str == null) {
                com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
                str = p0Var instanceof com.appsamurai.storyly.data.c0 ? ((com.appsamurai.storyly.data.c0) p0Var).i : p0Var instanceof com.appsamurai.storyly.data.k0 ? ((com.appsamurai.storyly.data.k0) p0Var).h : p0Var instanceof com.appsamurai.storyly.data.t0 ? ((com.appsamurai.storyly.data.t0) p0Var).u : p0Var instanceof com.appsamurai.storyly.data.x0 ? ((com.appsamurai.storyly.data.x0) p0Var).c : p0Var instanceof com.appsamurai.storyly.data.c1 ? ((com.appsamurai.storyly.data.c1) p0Var).e : null;
            }
            if (list == null) {
                com.appsamurai.storyly.data.v0 v0Var = q0Var.k;
                list = v0Var == null ? null : v0Var.a();
            }
            onUserActionClicked.invoke(q0Var, str, list);
        }
    }

    void a(com.appsamurai.storyly.data.q0 q0Var, String str, List<STRProductItem> list);

    Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> getOnUserActionClicked();
}
