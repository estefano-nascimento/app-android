package com.appsamurai.storyly.storylypresenter;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class j1 extends Lambda implements Function3<com.appsamurai.storyly.data.q0, String, List<? extends STRProductItem>, Unit> {
    public final /* synthetic */ m a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Unit invoke(com.appsamurai.storyly.data.q0 r4, java.lang.String r5, java.util.List<? extends com.appsamurai.storyly.data.managers.product.STRProductItem> r6) {
        /*
            r3 = this;
            com.appsamurai.storyly.data.q0 r4 = (com.appsamurai.storyly.data.q0) r4
            java.lang.String r5 = (java.lang.String) r5
            java.util.List r6 = (java.util.List) r6
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.appsamurai.storyly.data.v0 r0 = r4.k
            if (r0 != 0) goto L11
            r0 = 0
            goto L13
        L11:
            com.appsamurai.storyly.data.e r0 = r0.b
        L13:
            r1 = -1
            if (r0 != 0) goto L18
            r0 = r1
            goto L20
        L18:
            int[] r2 = com.appsamurai.storyly.storylypresenter.j1.a.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r2[r0]
        L20:
            if (r0 == r1) goto L31
            r1 = 1
            if (r0 == r1) goto L29
            r1 = 2
            if (r0 == r1) goto L31
            goto L38
        L29:
            com.appsamurai.storyly.storylypresenter.m r5 = r3.a
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.appsamurai.storyly.storylypresenter.m.I
            r5.a(r4, r6)
            goto L38
        L31:
            com.appsamurai.storyly.storylypresenter.m r0 = r3.a
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.appsamurai.storyly.storylypresenter.m.I
            r0.a(r4, r5, r6)
        L38:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.j1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.appsamurai.storyly.data.e.values().length];
            com.appsamurai.storyly.data.e eVar = com.appsamurai.storyly.data.e.Sheet;
            iArr[1] = 1;
            com.appsamurai.storyly.data.e eVar2 = com.appsamurai.storyly.data.e.CTA;
            iArr[0] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(m mVar) {
        super(3);
        this.a = mVar;
    }
}
