package com.tencent.could.huiyansdk.turing;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.KeyEvent;
import android.view.View;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.common.a;
import com.tencent.could.huiyansdk.entity.TuringResultCacheEntity;
import com.tencent.could.huiyansdk.enums.AuthState;
import com.tencent.could.huiyansdk.manager.b;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.view.CameraDateBotGatherView;
import com.tencent.could.huiyansdk.view.CameraDateGatherView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    public TuringResultCacheEntity f;
    public volatile b g;
    public com.tencent.could.huiyansdk.manager.f h;
    public com.tencent.could.huiyansdk.callback.d i;
    public WeakReference<View> j;
    public HandlerThread m;
    public volatile Handler n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f237o;
    public long a = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    public volatile boolean b = false;
    public volatile boolean c = false;
    public boolean d = false;
    public boolean e = false;
    public boolean k = false;
    public volatile boolean l = false;

    public static final class a {
        public static final f a = new f();
    }

    public static void a(f fVar) {
        if (a.C0257a.a.d) {
            return;
        }
        b.C0259b.a.a(AuthState.START_GET_LIVE_TYPE, (Object) null);
    }

    public final void c() {
        this.g = (b) Class.forName("com.tencent.could.huiyansdk.turingmodule.TuringSdkImp").newInstance();
        this.k = true;
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("real init turing: ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.g == null);
        sb.append(", [turing version]: ");
        sb.append(a());
        eVar.a(1, "TuringSdkHelper", sb.toString());
    }

    public final void d() {
        e.a.a.a(2, "TuringSdkHelper", "get turing face result and remove time out event!");
        if (this.n != null) {
            this.n.removeMessages(5);
        }
    }

    public void b() {
        if (this.n == null) {
            return;
        }
        this.n.removeMessages(3);
        this.n.removeMessages(5);
        this.n.removeMessages(3);
        this.n.removeMessages(4);
        this.n = null;
        HandlerThread handlerThread = this.m;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        this.m.quitSafely();
    }

    public static void a(f fVar, String str) {
        com.tencent.could.huiyansdk.api.b bVar = j.a.a.g;
        if (bVar != null) {
            bVar.onBuriedPointCallBack("AuthCheckStage", "GetTuringTokenError", str);
        }
        com.tencent.could.huiyansdk.api.b bVar2 = j.a.a.g;
        if (bVar2 != null) {
            bVar2.updateOperateInfo("GetTuringTokenSuccess", 1, -1L, str);
        }
    }

    public static com.tencent.could.huiyansdk.turing.a b(f fVar) {
        WeakReference<View> weakReference = fVar.j;
        if (weakReference != null) {
            KeyEvent.Callback callback = (View) weakReference.get();
            if (callback instanceof CameraDateGatherView) {
                return (com.tencent.could.huiyansdk.turing.a) callback;
            }
            if (callback instanceof CameraDateBotGatherView) {
                return (com.tencent.could.huiyansdk.turing.a) callback;
            }
        }
        return null;
    }

    public String a() {
        if (this.k && this.g != null) {
            return this.g.b();
        }
        e.a.a.a(2, "TuringSdkHelper", "get version, turing is not create!");
        return "";
    }

    public static void b(f fVar, boolean z) {
        fVar.d();
        long jCurrentTimeMillis = System.currentTimeMillis() - fVar.f237o;
        if (z) {
            j jVar = j.a.a;
            StringBuilder sb = new StringBuilder("");
            sb.append(jCurrentTimeMillis);
            String string = sb.toString();
            com.tencent.could.huiyansdk.api.b bVar = jVar.g;
            if (bVar != null) {
                bVar.onBuriedPointCallBack("AuthCheckStage", "GetTuringTokenTimeOut", string);
            }
            j jVar2 = j.a.a;
            StringBuilder sb2 = new StringBuilder("TurTimeOut：");
            sb2.append(jCurrentTimeMillis);
            String string2 = sb2.toString();
            com.tencent.could.huiyansdk.api.b bVar2 = jVar2.g;
            if (bVar2 != null) {
                bVar2.updateOperateInfo("GetTuringTokenSuccess", 1, -1L, string2);
                return;
            }
            return;
        }
        j jVar3 = j.a.a;
        StringBuilder sb3 = new StringBuilder("");
        sb3.append(jCurrentTimeMillis);
        String string3 = sb3.toString();
        com.tencent.could.huiyansdk.api.b bVar3 = jVar3.g;
        if (bVar3 != null) {
            bVar3.onBuriedPointCallBack("AuthCheckStage", "GetTuringTokenSuccess", string3);
        }
        com.tencent.could.huiyansdk.api.b bVar4 = j.a.a.g;
        if (bVar4 != null) {
            bVar4.updateOperateInfo("GetTuringTokenSuccess", 1, 1L, "");
        }
    }

    public void a(Context context, String str) {
        if (this.g != null && this.k) {
            this.c = false;
            this.g.a(context, str);
        } else {
            e.a.a.a(2, "TuringSdkHelper", "init turing module with auth not get instance");
        }
    }
}
