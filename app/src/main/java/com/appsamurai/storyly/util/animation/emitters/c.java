package com.appsamurai.storyly.util.animation.emitters;

import com.appsamurai.storyly.util.animation.models.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final com.appsamurai.storyly.util.animation.modules.a a;
    public final com.appsamurai.storyly.util.animation.modules.b b;
    public final com.appsamurai.storyly.util.animation.models.c[] c;
    public final com.appsamurai.storyly.util.animation.models.b[] d;
    public final int[] e;
    public final com.appsamurai.storyly.util.animation.models.a f;
    public final b g;
    public boolean h;
    public final Random i;
    public d j;
    public final List<com.appsamurai.storyly.util.animation.a> k;

    public c(com.appsamurai.storyly.util.animation.modules.a aVar, com.appsamurai.storyly.util.animation.modules.b bVar, com.appsamurai.storyly.util.animation.models.c[] cVarArr, com.appsamurai.storyly.util.animation.models.b[] bVarArr, int[] iArr, com.appsamurai.storyly.util.animation.models.a aVar2, b bVar2) {
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(bVar, "");
        Intrinsics.checkNotNullParameter(cVarArr, "");
        Intrinsics.checkNotNullParameter(bVarArr, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        Intrinsics.checkNotNullParameter(aVar2, "");
        Intrinsics.checkNotNullParameter(bVar2, "");
        this.a = aVar;
        this.b = bVar;
        this.c = cVarArr;
        this.d = bVarArr;
        this.e = iArr;
        this.f = aVar2;
        this.g = bVar2;
        this.h = true;
        this.i = new Random();
        this.j = new d(0.0f, 0.01f);
        this.k = new ArrayList();
        bVar2.a(new a(this));
    }

    public final /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            float fFloatValue;
            long j;
            double dDoubleValue;
            c cVar = (c) this.receiver;
            List<com.appsamurai.storyly.util.animation.a> list = cVar.k;
            com.appsamurai.storyly.util.animation.modules.a aVar = cVar.a;
            d dVar = new d(aVar.a, aVar.b);
            com.appsamurai.storyly.util.animation.models.c[] cVarArr = cVar.c;
            com.appsamurai.storyly.util.animation.models.c cVar2 = cVarArr[cVar.i.nextInt(cVarArr.length)];
            com.appsamurai.storyly.util.animation.models.b[] bVarArr = cVar.d;
            com.appsamurai.storyly.util.animation.models.b bVar = bVarArr[cVar.i.nextInt(bVarArr.length)];
            int[] iArr = cVar.e;
            int i = iArr[cVar.i.nextInt(iArr.length)];
            com.appsamurai.storyly.util.animation.models.a aVar2 = cVar.f;
            long j2 = aVar2.b;
            boolean z = aVar2.a;
            com.appsamurai.storyly.util.animation.modules.b bVar2 = cVar.b;
            Float f = bVar2.e;
            if (f == null) {
                fFloatValue = bVar2.d;
            } else {
                Intrinsics.checkNotNull(f);
                fFloatValue = ((f.floatValue() - bVar2.d) * bVar2.a.nextFloat()) + bVar2.d;
            }
            Double d = bVar2.c;
            if (d == null) {
                dDoubleValue = bVar2.b;
                j = j2;
            } else {
                Intrinsics.checkNotNull(d);
                j = j2;
                dDoubleValue = ((d.doubleValue() - bVar2.b) * bVar2.a.nextDouble()) + bVar2.b;
            }
            d dVar2 = new d(((float) Math.cos(dDoubleValue)) * fFloatValue, fFloatValue * ((float) Math.sin(dDoubleValue)));
            com.appsamurai.storyly.util.animation.models.a aVar3 = cVar.f;
            boolean z2 = aVar3.c;
            float f2 = cVar.b.f;
            long j3 = j;
            list.add(new com.appsamurai.storyly.util.animation.a(dVar, i, cVar2, bVar, j3, z, new d(0.0f, 0.0f), dVar2, z2, aVar3.d, f2));
            return Unit.INSTANCE;
        }

        public a(Object obj) {
            super(0, obj, c.class, "addConfetti", "addConfetti()V", 0);
        }
    }
}
