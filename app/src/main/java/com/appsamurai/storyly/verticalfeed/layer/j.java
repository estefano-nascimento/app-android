package com.appsamurai.storyly.verticalfeed.layer;

import android.content.Context;
import com.appsamurai.storyly.storylypresenter.storylylayer.c3;
import com.appsamurai.storyly.storylypresenter.storylylayer.d3;
import com.appsamurai.storyly.storylypresenter.storylylayer.f3;
import com.appsamurai.storyly.storylypresenter.storylylayer.l3;
import com.appsamurai.storyly.storylypresenter.storylylayer.m3;
import com.appsamurai.storyly.storylypresenter.storylylayer.n3;
import com.appsamurai.storyly.storylypresenter.storylylayer.o3;
import com.appsamurai.storyly.storylypresenter.storylylayer.r3;
import com.appsamurai.storyly.verticalfeed.layer.h;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class j extends FunctionReferenceImpl implements Function2<List<? extends com.appsamurai.storyly.data.q0>, List<? extends com.appsamurai.storyly.data.q0>, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(List<? extends com.appsamurai.storyly.data.q0> list, List<? extends com.appsamurai.storyly.data.q0> list2) {
        com.appsamurai.storyly.data.m0 m0Var;
        List<? extends com.appsamurai.storyly.data.q0> list3 = list;
        List<? extends com.appsamurai.storyly.data.q0> list4 = list2;
        Intrinsics.checkNotNullParameter(list3, "");
        Intrinsics.checkNotNullParameter(list4, "");
        h hVar = (h) this.receiver;
        int i = h.F;
        for (com.appsamurai.storyly.data.q0 q0Var : list4) {
            h.b bVar = hVar.z;
            if (bVar != null) {
                bVar.b(new c2(q0Var, hVar));
            }
        }
        if (hVar.y) {
            hVar.w = new AtomicInteger(list3.size());
            hVar.f120x = new AtomicInteger(list3.size());
        }
        Iterator<? extends com.appsamurai.storyly.data.q0> it = list3.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.appsamurai.storyly.data.q0 next = it.next();
            if (hVar.e == h.a.LoadFailed) {
                h.b bVar2 = hVar.z;
                if (bVar2 != null) {
                    bVar2.b(d2.a);
                }
            } else {
                com.appsamurai.storyly.data.p0 p0Var = next.j;
                if (p0Var instanceof com.appsamurai.storyly.data.c1) {
                    o3 o3Var = new o3(hVar.a, hVar.b, hVar.c);
                    hVar.a(next, o3Var);
                    o3Var.setOnUserActionClicked(new m1(hVar));
                    o3Var.setOnUserReaction$storyly_release(new n1(hVar));
                    o3Var.setOnLayerLoad$storyly_release(new o1(hVar, o3Var));
                    o3Var.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.c0) {
                    b bVar3 = new b(hVar.a, hVar.b);
                    hVar.a(next, bVar3);
                    bVar3.setOnUserActionClicked(new o(hVar));
                    bVar3.setOnUserReaction$storyly_release(new p(hVar));
                    bVar3.setOnLayerLoad$storyly_release(new q(hVar, bVar3));
                    bVar3.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.d1) {
                    r3 r3Var = new r3(hVar.a, hVar.b, hVar.d);
                    hVar.a(next, r3Var);
                    r3Var.setOnLayerLoad$storyly_release(new p1(hVar, r3Var));
                    r3Var.a(next);
                } else if (p0Var instanceof com.appsamurai.storyly.data.g0) {
                    com.appsamurai.storyly.storylypresenter.storylylayer.q qVar = new com.appsamurai.storyly.storylypresenter.storylylayer.q(hVar.a, hVar.b);
                    hVar.a(next, qVar);
                    qVar.setOnLayerLoad$storyly_release(new y(hVar, qVar));
                    qVar.setOnLayerLoadFail$storyly_release(new z(hVar));
                    qVar.setOnUserReaction$storyly_release(new a0(hVar));
                    qVar.a(next);
                } else {
                    com.appsamurai.storyly.data.m0 m0Var2 = null;
                    if (p0Var instanceof com.appsamurai.storyly.data.k0) {
                        com.appsamurai.storyly.storylypresenter.storylylayer.x xVar = new com.appsamurai.storyly.storylypresenter.storylylayer.x(hVar.a, hVar.b, hVar.d, hVar.c);
                        hVar.a(next, xVar);
                        xVar.setOnLayerLoad$storyly_release(new b0(hVar, xVar));
                        xVar.setOnImageReady$storyly_release(new c0(hVar, xVar));
                        xVar.setOnLayerLoadFail$storyly_release(new d0(hVar));
                        xVar.setOnUserActionClicked(new e0(hVar));
                        xVar.setOnUserReaction$storyly_release(new f0(hVar));
                        com.appsamurai.storyly.data.m0 m0Var3 = hVar.D;
                        if (m0Var3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                        } else {
                            m0Var2 = m0Var3;
                        }
                        xVar.setStorylyItem$storyly_release(m0Var2);
                        xVar.a(next);
                    } else if (p0Var instanceof com.appsamurai.storyly.data.s0) {
                        c3 c3Var = new c3(hVar.a, hVar.b, hVar.c);
                        hVar.a(next, c3Var);
                        c3Var.setOnUserReaction$storyly_release(new k0(hVar));
                        c3Var.setOnLayerLoad$storyly_release(new l0(hVar, c3Var));
                        c3Var.a(next);
                    } else if (p0Var instanceof com.appsamurai.storyly.data.z0) {
                        m3 m3Var = new m3(hVar.a, hVar.b, hVar.c);
                        hVar.a(next, m3Var);
                        m3Var.setOnLayerLoad$storyly_release(new g1(hVar, m3Var));
                        m3Var.setOnUserReaction$storyly_release(new h1(hVar));
                        m3Var.a(next);
                    } else if (p0Var instanceof com.appsamurai.storyly.data.e0) {
                        com.appsamurai.storyly.data.i0 i0Var = hVar.d;
                        if (i0Var != null) {
                            Context context = hVar.a;
                            com.appsamurai.storyly.data.m0 m0Var4 = hVar.D;
                            if (m0Var4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                                m0Var = null;
                            } else {
                                m0Var = m0Var4;
                            }
                            com.appsamurai.storyly.storylypresenter.storylylayer.n nVar = new com.appsamurai.storyly.storylypresenter.storylylayer.n(context, m0Var, i0Var.a, hVar.b, hVar.c);
                            hVar.a(next, nVar);
                            nVar.setOnLayerLoad$storyly_release(new w(hVar, nVar));
                            nVar.setOnUserReaction$storyly_release(new x(hVar));
                            nVar.a(next);
                        }
                    } else if (p0Var instanceof com.appsamurai.storyly.data.a1) {
                        n3 n3Var = new n3(hVar.a, hVar.b, hVar.c);
                        hVar.a(next, n3Var);
                        n3Var.setOnLayerLoad$storyly_release(new i1(hVar, n3Var));
                        n3Var.setOnUserReaction$storyly_release(new j1(hVar));
                        n3Var.setOnUserInteractionStarted$storyly_release(new k1(hVar));
                        n3Var.setOnUserInteractionEnded$storyly_release(new l1(hVar));
                        n3Var.a(next);
                    } else if (p0Var instanceof com.appsamurai.storyly.data.x0) {
                        f3 f3Var = new f3(hVar.a, hVar.b);
                        hVar.a(next, f3Var);
                        f3Var.setOnLayerLoad$storyly_release(new y0(hVar, f3Var));
                        f3Var.setOnUserReaction$storyly_release(new z0(hVar));
                        f3Var.setOnUserInteractionStarted$storyly_release(new a1(hVar));
                        f3Var.setOnUserInteractionEnded$storyly_release(new b1(hVar));
                        f3Var.setOnUserTapPoint$storyly_release(new c1(hVar));
                        f3Var.setOnUserActionClicked(new d1(hVar));
                        com.appsamurai.storyly.data.m0 m0Var5 = hVar.D;
                        if (m0Var5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                        } else {
                            m0Var2 = m0Var5;
                        }
                        f3Var.setStorylyItem$storyly_release(m0Var2);
                        f3Var.a(next);
                    } else if (p0Var instanceof com.appsamurai.storyly.data.t0) {
                        d3 d3Var = new d3(hVar.a, hVar.b);
                        hVar.a(next, d3Var);
                        d3Var.setOnLayerLoadFail$storyly_release(new m0(hVar));
                        d3Var.setOnImageReady$storyly_release(new n0(hVar, d3Var));
                        d3Var.setOnUserReaction$storyly_release(new o0(hVar));
                        d3Var.setOnUserActionClicked(new p0(hVar));
                        d3Var.setOnLayerLoad$storyly_release(new q0(hVar, d3Var));
                        d3Var.a(next);
                    } else if (p0Var instanceof com.appsamurai.storyly.data.w0) {
                        com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.h hVar2 = new com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.h(hVar.a, hVar.b);
                        hVar2.setVerticalFeed$storyly_release(true);
                        hVar.a(next, hVar2);
                        hVar2.setOnLayerLoad$storyly_release(new r0(hVar, hVar2));
                        hVar2.setOnLayerLoadFail$storyly_release(new s0(hVar));
                        hVar2.setOnUserReaction$storyly_release(new t0(hVar));
                        hVar2.setOnUserInteractionStarted$storyly_release(new u0(hVar));
                        hVar2.setOnUserInteractionEnded$storyly_release(new v0(hVar));
                        hVar2.setOnUserActionClicked(new w0(hVar));
                        hVar2.setOnWishlistUpdate$storyly_release(new x0(hVar));
                        hVar2.a(next);
                    } else if (p0Var instanceof com.appsamurai.storyly.data.y0) {
                        l3 l3Var = new l3(hVar.a, hVar.b, hVar.c);
                        hVar.a(next, l3Var);
                        l3Var.setOnUserReaction$storyly_release(new e1(hVar));
                        l3Var.setOnLayerLoad$storyly_release(new f1(hVar, l3Var));
                        l3Var.a(next);
                    } else if (p0Var instanceof com.appsamurai.storyly.data.d0) {
                        com.appsamurai.storyly.storylypresenter.storylylayer.j jVar = new com.appsamurai.storyly.storylypresenter.storylylayer.j(hVar.a, hVar.b);
                        hVar.a(next, jVar);
                        jVar.setOnUserInteractionStarted$storyly_release(new r(hVar));
                        jVar.setOnUserInteractionEnded$storyly_release(new s(hVar));
                        jVar.setOnUserReaction$storyly_release(new t(hVar));
                        jVar.setOnLayerLoad$storyly_release(new u(hVar, jVar));
                        jVar.setOnExtractBackgroundBitmap$storyly_release(new v(hVar));
                        jVar.a(next);
                    } else if (p0Var instanceof com.appsamurai.storyly.data.f1) {
                        com.appsamurai.storyly.data.i0 i0Var2 = hVar.d;
                        if (i0Var2 != null) {
                            Context context2 = hVar.a;
                            com.appsamurai.storyly.data.m0 m0Var6 = hVar.D;
                            if (m0Var6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                            } else {
                                m0Var2 = m0Var6;
                            }
                            com.appsamurai.storyly.storylypresenter.storylylayer.s sVar = new com.appsamurai.storyly.storylypresenter.storylylayer.s(context2, m0Var2, i0Var2);
                            hVar.a(next, sVar);
                            sVar.setOnLayerLoad$storyly_release(new q1(hVar, sVar));
                            sVar.setOnLayerLoadFail$storyly_release(new r1(hVar));
                            sVar.setOnVideoReady$storyly_release(new s1(hVar, sVar));
                            sVar.setOnBufferEnd$storyly_release(new t1(hVar));
                            sVar.setOnBufferStart$storyly_release(new u1(hVar));
                            sVar.setOnSessionTimeUpdated$storyly_release(new v1(hVar));
                            sVar.a(next);
                        }
                    } else if (p0Var instanceof com.appsamurai.storyly.data.b0) {
                        com.appsamurai.storyly.storylypresenter.storylylayer.h hVar3 = new com.appsamurai.storyly.storylypresenter.storylylayer.h(hVar.a);
                        hVar.a(next, hVar3);
                        hVar3.setOnLayerLoad$storyly_release(new l(hVar, hVar3));
                        hVar3.setOnAdReady$storyly_release(new m(hVar, hVar3));
                        hVar3.setOnUserActionClicked(new n(hVar));
                        hVar3.a(next);
                    } else if (p0Var instanceof com.appsamurai.storyly.data.l0) {
                        com.appsamurai.storyly.storylypresenter.storylylayer.v vVar = new com.appsamurai.storyly.storylypresenter.storylylayer.v(hVar.a, hVar.b, hVar.c);
                        hVar.a(next, vVar);
                        vVar.setOnLayerLoad$storyly_release(new g0(hVar, vVar));
                        vVar.setOnImageReady$storyly_release(new h0(hVar, vVar));
                        vVar.setOnUserReaction$storyly_release(new i0(hVar));
                        vVar.setOnLayerLoadFail$storyly_release(new j0(hVar));
                        vVar.a(next);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public j(Object obj) {
        super(2, obj, h.class, "updateLayers", "updateLayers(Ljava/util/List;Ljava/util/List;)V", 0);
    }
}
