package com.facetec.sdk;

import android.content.Context;
import android.os.Looper;
import android.os.Process;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.facetec.sdk.bw;
import com.facetec.sdk.ms;
import com.facetec.sdk.mx;
import com.facetec.sdk.t;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class m {
    private static /* synthetic */ boolean b = true;
    private static ms c;
    private final Context a;
    private final Semaphore e = new Semaphore(1);

    m(Context context) {
        this.a = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Context context, ao aoVar) {
        Process.setThreadPriority(19);
        t.b(context, aoVar, true, bw.c.FRONT, cn.b);
        this.e.release();
    }

    final void c(FaceTecSessionResult faceTecSessionResult, String str) {
        synchronized (this) {
            if (bj.c()) {
                ay.a();
                ep epVar = new ep();
                epVar.a("faceScan", faceTecSessionResult.getFaceScanBase64());
                epVar.a("auditTrailImage", faceTecSessionResult.getAuditTrailCompressedBase64()[0]);
                epVar.a("lowQualityAuditTrailImage", faceTecSessionResult.getLowQualityAuditTrailCompressedBase64()[0]);
                if (t.a()) {
                    e().d(new mx.a().e("https://api.facetec.com/api/v3.1/biometrics/liveness-3d").b("Content-Type", "application/json").b("X-Device-Key", str).b(HttpHeaders.USER_AGENT, FaceTecSDK.createFaceTecAPIUserAgentString(faceTecSessionResult.getSessionId())).b("X-User-Agent", FaceTecSDK.createFaceTecAPIUserAgentString(faceTecSessionResult.getSessionId())).b("x-on-device-retry", "true").a(my.c(mr.d("application/json; charset=utf-8"), epVar.toString())).c()).a(new mg() { // from class: com.facetec.sdk.m.5
                        @Override // com.facetec.sdk.mg
                        public final void c(IOException iOException) {
                        }

                        @Override // com.facetec.sdk.mg
                        public final void d(mw mwVar) {
                        }
                    });
                }
            }
        }
    }

    private static ArrayList<String> a(t.b bVar, boolean z) throws Throwable {
        boolean zL = cq.l();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(as.a);
        cm cmVarJ = cm.ZOOM_FAR;
        if (z) {
            cmVarJ = cq.j();
        }
        if (cmVarJ == cm.PROCESSING_COMPLETE_SUCCESS) {
            arrayList.add(as.b);
        } else if (cmVarJ == cm.PROCESSING_COMPLETE_RETRY) {
            arrayList.add(as.c);
        } else if (bVar == t.b.USER_CANCELLED) {
            arrayList.add(as.e);
            arrayList.add(t.e);
        } else if (bVar == t.b.SESSION_CONTEXT_SWITCH) {
            arrayList.add(as.i);
            arrayList.add(t.e);
        } else if (bVar == t.b.PRE_SESSION_PHASE_1_TIMEOUT) {
            arrayList.add(as.s);
            arrayList.add(t.e);
        } else if (bVar == t.b.PRE_SESSION_PHASE_2_TIMEOUT) {
            arrayList.add(as.p);
            arrayList.add(t.e);
        } else if (bVar == t.b.SESSION_TIMEOUT) {
            arrayList.add(as.h);
            arrayList.add(t.e);
        } else if (bVar == t.b.USER_WAS_SUCCESSFUL) {
            arrayList.add(as.b);
        } else {
            arrayList.add(as.c);
        }
        if (zL) {
            arrayList.add(as.g);
        } else {
            arrayList.add(as.f);
        }
        return arrayList;
    }

    final void d(final String str, final t.b bVar) {
        final ao aoVarH;
        synchronized (this) {
            if (bj.c()) {
                ay.a();
                final ArrayList<String> arrayListA = a(bVar, true);
                if (bVar != t.b.USER_WAS_SUCCESSFUL) {
                    Iterator<String> it = arrayListA.iterator();
                    while (it.hasNext()) {
                        cq.G(it.next());
                    }
                }
                if (t.a()) {
                    t.a(this.a, bVar);
                    try {
                        this.e.acquire();
                        dk.b(new Runnable() { // from class: com.facetec.sdk.m$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                this.f$0.b(bVar, arrayListA, str);
                            }
                        });
                    } catch (InterruptedException e) {
                        n.b(e);
                    }
                    final Context context = this.a;
                    ay.a();
                    if (!bj.c() || bVar == t.b.WAYPOINT_UPLOAD) {
                        return;
                    }
                    try {
                        try {
                            if (ai.a(context).booleanValue()) {
                                aoVarH = ai.e;
                            } else {
                                aoVarH = ai.h();
                            }
                            this.e.acquire();
                            dk.b(new Runnable() { // from class: com.facetec.sdk.m$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.d(context, aoVarH);
                                }
                            });
                        } catch (ak e2) {
                            e2.printStackTrace();
                        }
                    } catch (InterruptedException e3) {
                        n.b(e3);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(t.b bVar, ArrayList arrayList, String str) throws Throwable {
        if (bVar != t.b.USER_CANCELLED) {
            Process.setThreadPriority(19);
        }
        t.d(this.a, arrayList, "", p.FACE_SCAN, str, "", false);
        this.e.release();
    }

    final void a(final t.b bVar, final String str, final String str2, boolean z, final boolean z2) {
        synchronized (this) {
            if (bj.c()) {
                ay.a();
                final p pVar = z ? p.ID_SCAN_ONLY : p.ID_SCAN_MATCH;
                final ArrayList<String> arrayListA = a(bVar, false);
                if (bVar != t.b.USER_WAS_SUCCESSFUL) {
                    Iterator<String> it = arrayListA.iterator();
                    while (it.hasNext()) {
                        cq.G(it.next());
                    }
                }
                if (t.a()) {
                    t.a(this.a, bVar);
                    try {
                        this.e.acquire();
                        dk.b(new Runnable() { // from class: com.facetec.sdk.m$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                this.f$0.c(bVar, arrayListA, pVar, str, str2, z2);
                            }
                        });
                    } catch (InterruptedException e) {
                        n.b(e);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(t.b bVar, ArrayList arrayList, p pVar, String str, String str2, boolean z) throws Throwable {
        if (bVar != t.b.USER_CANCELLED) {
            Process.setThreadPriority(19);
        }
        t.d(this.a, arrayList, "", pVar, str, str2, z);
        this.e.release();
    }

    final void c() {
        if (!b && Thread.currentThread().equals(Looper.getMainLooper().getThread())) {
            throw new AssertionError();
        }
        Semaphore semaphore = this.e;
        if (semaphore != null) {
            try {
                if (semaphore.tryAcquire(5L, TimeUnit.SECONDS)) {
                    this.e.release();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private static ms e() {
        ms msVar;
        synchronized (m.class) {
            if (c == null) {
                ms.a aVar = new ms.a();
                aVar.u = nh.c(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, 60L, TimeUnit.SECONDS);
                aVar.C = nh.c(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, 60L, TimeUnit.SECONDS);
                aVar.A = nh.c(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, 60L, TimeUnit.SECONDS);
                c = aVar.b();
            }
            msVar = c;
        }
        return msVar;
    }
}
