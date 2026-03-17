package com.tencent.could.huiyansdk.api;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.entity.AuthUiConfig;
import com.tencent.could.huiyansdk.entity.HuiYanSdkConfig;
import com.tencent.could.huiyansdk.enums.AuthState;
import com.tencent.could.huiyansdk.enums.HuiYanAuthEvent;
import com.tencent.could.huiyansdk.enums.HuiYanAuthTipsEvent;
import com.tencent.could.huiyansdk.enums.VideoSize;
import com.tencent.could.huiyansdk.manager.b;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.utils.CommonUtils;
import com.tencent.could.huiyansdk.utils.k;
import com.tencent.could.huiyansdk.utils.l;
import com.tencent.could.huiyansdk.utils.m;
import com.tencent.could.huiyansdk.utils.n;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class j {
    public g a;
    public HuiYanSdkConfig b;
    public AuthUiConfig c;
    public boolean d = false;
    public volatile boolean e = false;
    public f f;
    public b g;
    public c h;
    public WeakReference<Context> i;
    public HuiYanAuthTipsEvent j;

    public static final class a {
        public static final j a = new j();
    }

    public boolean c() {
        HuiYanSdkConfig huiYanSdkConfig = this.b;
        return huiYanSdkConfig != null && huiYanSdkConfig.isOpenLongCheck() && this.b.isLongCheckUseBlurMode();
    }

    public boolean d() {
        AuthUiConfig authUiConfig = this.c;
        return authUiConfig != null && authUiConfig.getVideoSize() == VideoSize.SIZE_720P;
    }

    public void e() {
        a.a.a(HuiYanAuthEvent.START_AUTH, true);
        b.C0259b.a.a(AuthState.START_CAMERA_PREVIEW, (Object) null);
    }

    public void a(int i, String str) {
        synchronized (this) {
            this.e = true;
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("huiyan failed, code: ");
            sb.append(i);
            sb.append(" msg:");
            sb.append(str);
            eVar.a(2, "HuiYanSdkImp", sb.toString());
            if (this.f != null) {
                e.a.a.a();
                Context context = CommonUtils.getContext();
                if (context == null || TextUtils.isEmpty(str) || !str.contains("400103")) {
                    this.f.onFail(i, str);
                } else {
                    this.f.onFail(229, context.getString(R.string.txy_yt_face_ref_angle_detect_error));
                }
            }
            f();
        }
    }

    public HuiYanSdkConfig b() {
        if (this.b == null) {
            this.b = new HuiYanSdkConfig();
        }
        return this.b;
    }

    public void a(String str, String str2) {
        this.e = true;
        e.a.a.a();
        f fVar = this.f;
        if (fVar != null) {
            fVar.onCompareSuccess(str, str2);
        } else {
            e.a.a.a(2, "HuiYanSdkImp", "HuiYan onCompareSuccess code! ");
        }
    }

    public void a(HuiYanAuthTipsEvent huiYanAuthTipsEvent, boolean z) {
        if (huiYanAuthTipsEvent == null || huiYanAuthTipsEvent == HuiYanAuthTipsEvent.NONE) {
            return;
        }
        if (z) {
            if (this.j == huiYanAuthTipsEvent) {
                return;
            } else {
                this.j = huiYanAuthTipsEvent;
            }
        }
        g gVar = this.a;
        if (gVar != null) {
            gVar.onAuthTipsEvent(huiYanAuthTipsEvent);
        }
    }

    public void a(HuiYanAuthEvent huiYanAuthEvent, boolean z) {
        if (huiYanAuthEvent == HuiYanAuthEvent.NONE) {
            e.a.a.a(2, "HuiYanSdkImp", "Auth event is none");
            return;
        }
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("<auth event>: ");
        sb.append(huiYanAuthEvent);
        eVar.a(2, "HuiYanSdkImp", sb.toString());
        g gVar = this.a;
        if (gVar != null) {
            gVar.onAuthEvent(huiYanAuthEvent);
        }
        HuiYanSdkConfig huiYanSdkConfig = this.b;
        if (huiYanSdkConfig == null || !huiYanSdkConfig.isUseTransition()) {
            return;
        }
        n nVarA = n.a();
        if (z) {
            return;
        }
        g gVar2 = a.a.a;
        if (new m(nVarA).contains(huiYanAuthEvent)) {
            if (nVarA.a == null) {
                HandlerThread handlerThread = new HandlerThread("transition");
                nVarA.a = handlerThread;
                handlerThread.start();
                nVarA.b = new l(nVarA, nVarA.a.getLooper(), gVar2);
            }
            long transitionTime = a.a.b().getTransitionTime();
            if (nVarA.b != null) {
                com.tencent.could.huiyansdk.api.a.a();
                e.a.a.a(2, "a", "do pause");
                YtSDKKitFramework.getInstance().doPause();
                k.b.a.c = true;
                e.a.a.a(1, "TimeOutHelper", "timeout pause");
                g gVar3 = a.a.a;
                if (gVar3 != null) {
                    gVar3.onBeginTransition();
                }
                try {
                    Message messageObtainMessage = nVarA.b.obtainMessage();
                    messageObtainMessage.what = 1;
                    nVarA.b.sendMessageDelayed(messageObtainMessage, transitionTime);
                } catch (Exception e) {
                    com.tencent.could.huiyansdk.manager.e eVar2 = e.a.a;
                    StringBuilder sb2 = new StringBuilder("failed to send transition event");
                    sb2.append(e.getLocalizedMessage());
                    eVar2.a(2, "n", sb2.toString());
                }
            }
        }
    }

    public Context a() {
        WeakReference<Context> weakReference = this.i;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void f() {
        if (this.f != null) {
            this.f = null;
        }
        if (this.g != null) {
            this.g = null;
        }
        this.e = true;
    }
}
