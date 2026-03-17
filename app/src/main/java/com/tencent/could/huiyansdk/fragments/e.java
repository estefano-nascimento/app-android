package com.tencent.could.huiyansdk.fragments;

import android.hardware.Camera;
import android.os.Message;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.could.aicamare.callback.CameraEventListener;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.common.a;
import com.tencent.could.huiyansdk.entity.AuthUiConfig;
import com.tencent.could.huiyansdk.entity.CompareResult;
import com.tencent.could.huiyansdk.entity.HuiYanSdkConfig;
import com.tencent.could.huiyansdk.helper.b;
import com.tencent.could.huiyansdk.manager.b;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.turing.f;
import com.tencent.could.huiyansdk.utils.CommonUtils;
import com.tencent.could.huiyansdk.utils.b;
import com.tencent.could.huiyansdk.view.CameraDateBotGatherView;
import com.tencent.could.huiyansdk.view.HudView;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class e implements CameraEventListener {
    public final /* synthetic */ AuthingFragment a;

    public class a implements com.tencent.could.huiyansdk.api.d {
        public a() {
        }

        public void a(String str) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("do prepare get config error: ");
            sb.append(str);
            eVar.a(2, "AuthingFragment", sb.toString());
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AuthingFragment authingFragment = e.this.a;
            if (authingFragment.b != null) {
                authingFragment.c();
            }
            e.this.a.k();
            e.this.a.b(false);
            if (e.this.a.i == null) {
                return;
            }
            AuthUiConfig authUiConfig = j.a.a.c;
            if (authUiConfig == null || !authUiConfig.isHideFrontCircleViewOnCheck()) {
                e.this.a.i.setVisibility(0);
            } else {
                e.this.a.i.setVisibility(8);
            }
        }
    }

    public e(AuthingFragment authingFragment) {
        this.a = authingFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        String strA;
        e.a.a.a(1, "AuthingFragment", "on get camera succeed!");
        com.tencent.could.huiyansdk.turing.f fVar = f.a.a;
        if (!fVar.k || fVar.g == null) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("get auth error info, turing is not create! ");
            sb.append(fVar.k);
            sb.append(", ");
            sb.append(fVar.g == null);
            eVar.a(2, "TuringSdkHelper", sb.toString());
            strA = "init error";
        } else {
            strA = fVar.g.a();
        }
        if (!TextUtils.isEmpty(strA) && HuiYanBaseApi.a.a.c()) {
            e.a.a.a(2, "AuthingFragment", "turing auth error!");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.a.getString(R.string.txy_turing_auth_lic_error));
            sb2.append(" error: ");
            sb2.append(strA);
            CommonUtils.sendErrorAndExitAuth(231, sb2.toString());
            return;
        }
        if (!a.C0257a.a.e) {
            e.a.a.a(2, "AuthingFragment", "not get config first.");
            AuthingFragment.a(this.a);
            return;
        }
        e.a.a.a(2, "AuthingFragment", "get config first.");
        j jVar = j.a.a;
        a aVar = new a();
        com.tencent.could.huiyansdk.api.b bVar = jVar.g;
        if (bVar != null) {
            bVar.onPrepare(aVar);
        }
    }

    @Override // com.tencent.could.aicamare.callback.CameraEventListener
    public void onAutoFocusSucceed() {
    }

    @Override // com.tencent.could.aicamare.callback.CameraEventListener
    public void onCameraClosed() {
    }

    @Override // com.tencent.could.aicamare.callback.CameraEventListener
    public void onCameraSucceed() {
        this.a.runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.e$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a();
            }
        });
    }

    @Override // com.tencent.could.aicamare.callback.CameraEventListener
    public void onDataFrameCallBack(byte[] bArr) {
        byte[] bArrAcquire;
        byte[] bArrPoll;
        if (bArr == null) {
            return;
        }
        HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
        if (huiYanSdkConfigB != null && huiYanSdkConfigB.isShowDebugView()) {
            AuthingFragment authingFragment = this.a;
            if (authingFragment.g != null) {
                authingFragment.runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.e$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b();
                    }
                });
            }
        }
        if (huiYanSdkConfigB == null || huiYanSdkConfigB.isJustCheckRawCamera()) {
            return;
        }
        com.tencent.could.huiyansdk.turing.f fVar = f.a.a;
        if (fVar.k && fVar.g != null) {
            if (fVar.n == null) {
                e.a.a.a(2, "TuringSdkHelper", "cancelWaitFirstFrameTimeOut handler == null!");
            } else if (!fVar.d) {
                fVar.d = true;
                e.a.a.a(1, "TuringSdkHelper", "remove first frame time out event!");
                fVar.n.removeMessages(3);
                com.tencent.could.huiyansdk.manager.f fVar2 = fVar.h;
                if (fVar2 != null) {
                    fVar2.h();
                }
            }
            com.tencent.could.huiyansdk.utils.b bVar = b.a.a;
            synchronized (com.tencent.could.huiyansdk.utils.b.class) {
                bArrAcquire = bVar.a == null ? null : bVar.a.acquire();
            }
            if (bArrAcquire == null) {
                bArrAcquire = (byte[]) bArr.clone();
            } else {
                for (int i = 0; i < bArr.length; i++) {
                    bArrAcquire[i] = bArr[i];
                }
            }
            if (fVar.b) {
                if (fVar.g != null) {
                    fVar.g.a(bArrAcquire);
                }
                com.tencent.could.huiyansdk.manager.f fVar3 = fVar.h;
                if (fVar3 != null) {
                    if (fVar3.d() || fVar3.j) {
                        b.a.a.a(bArrAcquire);
                    } else {
                        int i2 = fVar3.l;
                        if (i2 < 5) {
                            fVar3.l = i2 + 1;
                            b.a.a.a(bArrAcquire);
                        } else {
                            if (fVar3.a.size() >= 10 && (bArrPoll = fVar3.a.poll()) != null) {
                                b.a.a.a(bArrPoll);
                            }
                            fVar3.a.add(bArrAcquire);
                        }
                    }
                }
            }
        }
        HuiYanBaseApi huiYanBaseApi = HuiYanBaseApi.a.a;
        Camera.Size cameraSize = this.a.q.getCameraSize();
        com.tencent.could.huiyansdk.helper.b bVar2 = b.a.a;
        if (cameraSize != null) {
            YtSDKKitFramework.getInstance().updateWithFrameData(bArr, cameraSize.width, cameraSize.height, 1);
        }
        if (j.a.a.c()) {
            com.tencent.could.huiyansdk.turing.a aVar = this.a.a;
            if (aVar instanceof CameraDateBotGatherView) {
                ((CameraDateBotGatherView) aVar).b(bArr);
            }
        }
    }

    @Override // com.tencent.could.aicamare.callback.CameraEventListener
    public void onEventError(int i, String str) {
        int i2;
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("onEventError: ");
        sb.append(i);
        sb.append(" msg: ");
        sb.append(str);
        eVar.a(1, "AuthingFragment", sb.toString());
        if (i == 4 || i == 5) {
            e.a.a.a(2, "AuthingFragment", str);
            return;
        }
        int i3 = i == 3 ? 214 : 215;
        int i4 = R.string.txy_inner_error;
        if (i == 7) {
            i2 = R.string.txy_set_display_orientation_error;
            i3 = 230;
        } else {
            i2 = 0;
        }
        if (i3 == 214) {
            i2 = R.string.txy_do_not_change_app_in_auth;
        }
        if (i3 == 215) {
            i2 = R.string.txy_get_or_init_camera_error;
        }
        if (this.a.getContext() == null) {
            com.tencent.could.huiyansdk.manager.e eVar2 = e.a.a;
            StringBuilder sb2 = new StringBuilder("camera on error context is null! code ");
            sb2.append(i3);
            eVar2.a(2, "AuthingFragment", sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.a.getResString(R.string.txy_inner_error));
            sb3.append(" camera error code: ");
            sb3.append(i3);
            CommonUtils.sendErrorAndExitAuth(213, sb3.toString());
            return;
        }
        String resString = this.a.getResString(i2);
        CompareResult compareResult = new CompareResult();
        compareResult.setErrorMsg(resString);
        compareResult.setErrorCode(i3);
        this.a.b((Object) compareResult);
        com.tencent.could.huiyansdk.api.b bVar = j.a.a.g;
        if (bVar != null) {
            bVar.onBuriedPointCallBack("AuthCheckStage", "OpenCameraError", resString);
        }
        com.tencent.could.huiyansdk.api.b bVar2 = j.a.a.g;
        if (bVar2 != null) {
            bVar2.updateOperateInfo("StartCamera", 1, 0L, resString);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        HudView hudView = this.a.g;
        hudView.c++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - hudView.b;
        if (j >= 1000) {
            int i = (hudView.c * 1000) / ((int) j);
            hudView.c = 0;
            hudView.b = jCurrentTimeMillis;
            TextView textView = hudView.a;
            if (textView != null) {
                StringBuilder sb = new StringBuilder("current fps: ");
                sb.append(i);
                textView.setText(sb.toString());
                hudView.invalidate();
            }
        }
    }

    @Override // com.tencent.could.aicamare.callback.CameraEventListener
    public void onPreviewSucceed() {
        new WeakReference(this.a.q.getCurrentCamera());
        e.a.a.a(1, "AuthingFragment", "on preview succeed!");
        com.tencent.could.huiyansdk.api.b bVar = j.a.a.g;
        if (bVar != null) {
            bVar.onBuriedPointCallBack("AuthCheckStage", "OpenCameraSuccess", "");
        }
        com.tencent.could.huiyansdk.api.b bVar2 = j.a.a.g;
        if (bVar2 != null) {
            bVar2.updateOperateInfo("StartCamera", 1, 1L, "");
        }
        com.tencent.could.huiyansdk.turing.f fVar = f.a.a;
        if (fVar.n == null) {
            e.a.a.a(2, "TuringSdkHelper", "startTimeOutForWaitFirstFrame handler == null!");
        } else {
            e.a.a.a(1, "TuringSdkHelper", "start set event first frame time out!");
            Message messageObtainMessage = fVar.n.obtainMessage();
            messageObtainMessage.what = 3;
            fVar.n.sendMessageDelayed(messageObtainMessage, 5000L);
        }
        b.C0259b.a.l = f.a.a.h;
        e.a.a.a(1, "AuthingFragment", "start PrepareFaceTimeOutMs");
        this.a.b(j.a.a.b().getPrepareFaceTimeOutMs(), j.a.a.b().isShowPrepareTimeout());
        this.a.runOnUiThread(new b());
    }
}
