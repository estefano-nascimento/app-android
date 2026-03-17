package com.appsamurai.storyly.storylypresenter.storylylayer;

import com.appsamurai.storyly.storylypresenter.storylylayer.d0;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f0 extends FunctionReferenceImpl implements Function2<List<? extends com.appsamurai.storyly.data.q0>, List<? extends com.appsamurai.storyly.data.q0>, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(List<? extends com.appsamurai.storyly.data.q0> list, List<? extends com.appsamurai.storyly.data.q0> list2) {
        List<? extends com.appsamurai.storyly.data.q0> list3 = list;
        List<? extends com.appsamurai.storyly.data.q0> list4 = list2;
        Intrinsics.checkNotNullParameter(list3, "");
        Intrinsics.checkNotNullParameter(list4, "");
        d0 d0Var = (d0) this.receiver;
        int i = d0.E;
        for (com.appsamurai.storyly.data.q0 q0Var : list4) {
            d0.b bVar = d0Var.y;
            if (bVar != null) {
                bVar.b(new z2(q0Var, d0Var));
            }
        }
        if (d0Var.f84x) {
            d0Var.v = new AtomicInteger(list3.size());
            d0Var.w = new AtomicInteger(list3.size());
        }
        Iterator<? extends com.appsamurai.storyly.data.q0> it = list3.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.appsamurai.storyly.data.q0 next = it.next();
            if (d0Var.e == d0.a.LoadFailed) {
                d0.b bVar2 = d0Var.y;
                if (bVar2 != null) {
                    bVar2.b(a3.a);
                }
            } else {
                com.appsamurai.storyly.data.p0 p0Var = next.j;
                if (p0Var instanceof com.appsamurai.storyly.data.c1) {
                    o3 o3Var = new o3(d0Var.a, d0Var.b, d0Var.c);
                    d0Var.a(next, o3Var);
                    o3Var.setOnUserActionClicked(new i2(d0Var));
                    o3Var.setOnUserReaction$storyly_release(new j2(d0Var));
                    o3Var.setOnLayerLoad$storyly_release(new k2(d0Var, o3Var));
                    o3Var.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.c0) {
                    i iVar = new i(d0Var.a, d0Var.b);
                    d0Var.a(next, iVar);
                    iVar.setOnUserActionClicked(new k0(d0Var));
                    iVar.setOnUserReaction$storyly_release(new l0(d0Var));
                    iVar.setOnLayerLoad$storyly_release(new m0(d0Var, iVar));
                    iVar.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.d1) {
                    r3 r3Var = new r3(d0Var.a, d0Var.b, d0Var.d);
                    d0Var.a(next, r3Var);
                    r3Var.setOnLayerLoad$storyly_release(new l2(d0Var, r3Var));
                    r3Var.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.g0) {
                    q qVar = new q(d0Var.a, d0Var.b);
                    d0Var.a(next, qVar);
                    qVar.setOnLayerLoad$storyly_release(new u0(d0Var, qVar));
                    qVar.setOnLayerLoadFail$storyly_release(new v0(d0Var));
                    qVar.setOnUserReaction$storyly_release(new w0(d0Var));
                    qVar.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.k0) {
                    x xVar = new x(d0Var.a, d0Var.b, d0Var.d, d0Var.c);
                    d0Var.a(next, xVar);
                    xVar.setOnLayerLoad$storyly_release(new x0(d0Var, xVar));
                    xVar.setOnImageReady$storyly_release(new y0(d0Var, xVar));
                    xVar.setOnLayerLoadFail$storyly_release(new z0(d0Var));
                    xVar.setOnUserActionClicked(new a1(d0Var));
                    xVar.setOnUserReaction$storyly_release(new b1(d0Var));
                    xVar.setStorylyItem$storyly_release(d0Var.getStorylyItem$storyly_release());
                    xVar.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.s0) {
                    c3 c3Var = new c3(d0Var.a, d0Var.b, d0Var.c);
                    d0Var.a(next, c3Var);
                    c3Var.setOnUserReaction$storyly_release(new g1(d0Var));
                    c3Var.setOnLayerLoad$storyly_release(new h1(d0Var, c3Var));
                    c3Var.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.z0) {
                    m3 m3Var = new m3(d0Var.a, d0Var.b, d0Var.c);
                    d0Var.a(next, m3Var);
                    m3Var.setOnLayerLoad$storyly_release(new c2(d0Var, m3Var));
                    m3Var.setOnUserReaction$storyly_release(new d2(d0Var));
                    m3Var.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.e0) {
                    com.appsamurai.storyly.data.i0 i0Var = d0Var.d;
                    if (i0Var != null) {
                        n nVar = new n(d0Var.a, d0Var.getStorylyItem$storyly_release(), i0Var.a, d0Var.b, d0Var.c);
                        d0Var.a(next, nVar);
                        nVar.setOnLayerLoad$storyly_release(new s0(d0Var, nVar));
                        nVar.setOnUserReaction$storyly_release(new t0(d0Var));
                        nVar.a(next);
                    }
                } else if (p0Var instanceof com.appsamurai.storyly.data.a1) {
                    n3 n3Var = new n3(d0Var.a, d0Var.b, d0Var.c);
                    d0Var.a(next, n3Var);
                    n3Var.setOnLayerLoad$storyly_release(new e2(d0Var, n3Var));
                    n3Var.setOnUserReaction$storyly_release(new f2(d0Var));
                    n3Var.setOnUserInteractionStarted$storyly_release(new g2(d0Var));
                    n3Var.setOnUserInteractionEnded$storyly_release(new h2(d0Var));
                    n3Var.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.x0) {
                    f3 f3Var = new f3(d0Var.a, d0Var.b);
                    d0Var.a(next, f3Var);
                    f3Var.setOnLayerLoad$storyly_release(new u1(d0Var, f3Var));
                    f3Var.setOnUserReaction$storyly_release(new v1(d0Var));
                    f3Var.setOnUserInteractionStarted$storyly_release(new w1(d0Var));
                    f3Var.setOnUserInteractionEnded$storyly_release(new x1(d0Var));
                    f3Var.setOnUserTapPoint$storyly_release(new y1(d0Var));
                    f3Var.setOnUserActionClicked(new z1(d0Var));
                    f3Var.setStorylyItem$storyly_release(d0Var.getStorylyItem$storyly_release());
                    f3Var.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.t0) {
                    d3 d3Var = new d3(d0Var.a, d0Var.b);
                    d0Var.a(next, d3Var);
                    d3Var.setOnLayerLoadFail$storyly_release(new i1(d0Var));
                    d3Var.setOnImageReady$storyly_release(new j1(d0Var, d3Var));
                    d3Var.setOnUserReaction$storyly_release(new k1(d0Var));
                    d3Var.setOnUserActionClicked(new l1(d0Var));
                    d3Var.setOnLayerLoad$storyly_release(new m1(d0Var, d3Var));
                    d3Var.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.w0) {
                    com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.h hVar = new com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.h(d0Var.a, d0Var.b);
                    d0Var.a(next, hVar);
                    hVar.setOnLayerLoad$storyly_release(new n1(d0Var, hVar));
                    hVar.setOnLayerLoadFail$storyly_release(new o1(d0Var));
                    hVar.setOnUserReaction$storyly_release(new p1(d0Var));
                    hVar.setOnUserInteractionStarted$storyly_release(new q1(d0Var));
                    hVar.setOnUserInteractionEnded$storyly_release(new r1(d0Var));
                    hVar.setOnUserActionClicked(new s1(d0Var));
                    hVar.setOnWishlistUpdate$storyly_release(new t1(d0Var));
                    hVar.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.y0) {
                    l3 l3Var = new l3(d0Var.a, d0Var.b, d0Var.c);
                    d0Var.a(next, l3Var);
                    l3Var.setOnUserReaction$storyly_release(new a2(d0Var));
                    l3Var.setOnLayerLoad$storyly_release(new b2(d0Var, l3Var));
                    l3Var.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.d0) {
                    j jVar = new j(d0Var.a, d0Var.b);
                    d0Var.a(next, jVar);
                    jVar.setOnUserInteractionStarted$storyly_release(new n0(d0Var));
                    jVar.setOnUserInteractionEnded$storyly_release(new o0(d0Var));
                    jVar.setOnUserReaction$storyly_release(new p0(d0Var));
                    jVar.setOnLayerLoad$storyly_release(new q0(d0Var, jVar));
                    jVar.setOnExtractBackgroundBitmap$storyly_release(new r0(d0Var));
                    jVar.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.f1) {
                    com.appsamurai.storyly.data.i0 i0Var2 = d0Var.d;
                    if (i0Var2 != null) {
                        s sVar = new s(d0Var.a, d0Var.getStorylyItem$storyly_release(), i0Var2);
                        d0Var.a(next, sVar);
                        sVar.setOnLayerLoad$storyly_release(new m2(d0Var, sVar));
                        sVar.setOnLayerLoadFail$storyly_release(new n2(d0Var));
                        sVar.setOnVideoReady$storyly_release(new o2(d0Var, sVar));
                        sVar.setOnBufferEnd$storyly_release(new p2(d0Var));
                        sVar.setOnBufferStart$storyly_release(new q2(d0Var));
                        sVar.setOnSessionTimeUpdated$storyly_release(new r2(d0Var));
                        sVar.a(next);
                    }
                } else if (p0Var instanceof com.appsamurai.storyly.data.b0) {
                    h hVar2 = new h(d0Var.a);
                    d0Var.a(next, hVar2);
                    hVar2.setOnLayerLoad$storyly_release(new h0(d0Var, hVar2));
                    hVar2.setOnAdReady$storyly_release(new i0(d0Var, hVar2));
                    hVar2.setOnUserActionClicked(new j0(d0Var));
                    hVar2.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.l0) {
                    v vVar = new v(d0Var.a, d0Var.b, d0Var.c);
                    d0Var.a(next, vVar);
                    vVar.setOnLayerLoad$storyly_release(new c1(d0Var, vVar));
                    vVar.setOnImageReady$storyly_release(new d1(d0Var, vVar));
                    vVar.setOnUserReaction$storyly_release(new e1(d0Var));
                    vVar.setOnLayerLoadFail$storyly_release(new f1(d0Var));
                    vVar.a(next);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public f0(Object obj) {
        super(2, obj, d0.class, "updateLayers", "updateLayers(Ljava/util/List;Ljava/util/List;)V", 0);
    }
}
