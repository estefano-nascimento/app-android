package com.tencent.could.huiyansdk.turingmodule;

import android.content.Context;
import android.hardware.Camera;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.samsung.android.sdk.samsungpay.v2.WatchManager;
import com.tencent.could.aicamare.CameraHolder;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.entity.TuringResultCacheEntity;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.turing.b;
import com.tencent.could.huiyansdk.turing.c;
import com.tencent.could.huiyansdk.turing.d;
import com.tencent.could.huiyansdk.turing.f;
import com.tencent.could.huiyansdk.view.CameraDateGatherView;
import com.tencent.turingcam.TuringCallback;
import com.tencent.turingcam.TuringFaceBuilder;
import com.tencent.turingcam.TuringFaceDefender;

/* JADX INFO: loaded from: classes10.dex */
public class TuringSdkImp extends b {
    public volatile boolean b = false;
    public volatile boolean c = false;
    public String d = "";

    public class a implements TuringCallback {
        public a() {
        }

        @Override // com.tencent.turingcam.TuringCallback
        public void onException(Throwable th) {
            e.a.a.a(1, "OverSeas_TuringSdkImp", "onException");
            c cVar = TuringSdkImp.this.a;
            if (cVar != null) {
                d dVar = (d) cVar;
                String localizedMessage = th != null ? th.getLocalizedMessage() : "onException throwable is null!";
                TuringResultCacheEntity turingResultCacheEntity = dVar.a.f;
                if (turingResultCacheEntity != null) {
                    turingResultCacheEntity.setTuringEnvErrorStr(localizedMessage);
                }
                if (dVar.a.l) {
                    return;
                }
                dVar.a.d();
                f.a(dVar.a, localizedMessage);
                e eVar = e.a.a;
                StringBuilder sb = new StringBuilder("turing face throwable: ");
                sb.append(localizedMessage);
                eVar.a(2, "TuringSdkHelper", sb.toString());
                f.a(dVar.a);
            }
        }

        @Override // com.tencent.turingcam.TuringCallback
        public void onFinish(long j, byte[] bArr) {
            e.a.a.a(1, "OverSeas_TuringSdkImp", "onFinish");
            c cVar = TuringSdkImp.this.a;
            if (cVar != null) {
                ((d) cVar).a(j, bArr);
            }
        }

        @Override // com.tencent.turingcam.TuringCallback
        public void onFinishFrameCheck(long j, byte[] bArr) {
            com.tencent.could.huiyansdk.api.b bVar;
            e.a.a.a(1, "OverSeas_TuringSdkImp", "onFinishFrameCheck");
            c cVar = TuringSdkImp.this.a;
            if (cVar != null) {
                d dVar = (d) cVar;
                dVar.a.e = true;
                TuringResultCacheEntity turingResultCacheEntity = dVar.a.f;
                com.tencent.could.huiyansdk.api.b bVar2 = j.a.a.g;
                if (bVar2 != null) {
                    bVar2.onBuriedPointCallBack("AuthCheckStage", "GetTuringFrameCheckOnFinish", "");
                }
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                TuringResultCacheEntity turingResultCacheEntity2 = dVar.a.f;
                if (turingResultCacheEntity2 != null) {
                    turingResultCacheEntity2.setTuringFrameResult(strEncodeToString);
                }
                if (TextUtils.isEmpty(strEncodeToString) || (bVar = j.a.a.g) == null) {
                    return;
                }
                bVar.onStreamRiskDataSuccess(strEncodeToString);
            }
        }

        @Override // com.tencent.turingcam.TuringCallback
        public void onPreviewAvailable() {
            com.tencent.could.huiyansdk.turing.a aVarB;
            c cVar = TuringSdkImp.this.a;
            if (cVar == null || (aVarB = f.b(((d) cVar).a)) == null) {
                return;
            }
            aVarB.b();
        }

        @Override // com.tencent.turingcam.TuringCallback
        public void onPreviewDestroyed() {
            c cVar = TuringSdkImp.this.a;
            if (cVar != null) {
                d dVar = (d) cVar;
                dVar.a.c = true;
                com.tencent.could.huiyansdk.turing.a aVarB = f.b(dVar.a);
                if (aVarB != null) {
                    aVarB.a();
                }
            }
        }
    }

    @Override // com.tencent.could.huiyansdk.turing.b
    public void a(Context context) {
    }

    @Override // com.tencent.could.huiyansdk.turing.b
    public String b() {
        return TuringFaceDefender.getSDKVersion();
    }

    @Override // com.tencent.could.huiyansdk.turing.b
    public void c() {
        TuringFaceDefender.setCallback(null);
        this.c = false;
    }

    @Override // com.tencent.could.huiyansdk.turing.b
    public void a(byte[] bArr) {
        if (this.b) {
            TuringFaceDefender.processFrame(bArr);
        }
    }

    @Override // com.tencent.could.huiyansdk.turing.b
    public int a(View view, CameraHolder cameraHolder, String str) {
        if (view == null) {
            e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("holder or camera view is null: false,");
            sb.append(view == null);
            eVar.a(2, "OverSeas_TuringSdkImp", sb.toString());
            return WatchManager.SPAY_WATCH_TAKING_LOG_FOR_REPORT;
        }
        TuringFaceDefender.setCallback(new a());
        Camera currentCamera = cameraHolder.getCurrentCamera();
        if (view instanceof CameraDateGatherView) {
            TuringFaceDefender.setPreviewDisplay(currentCamera, (CameraDateGatherView) view);
        }
        if (HuiYanBaseApi.a.a.c()) {
            if (TextUtils.isEmpty(str)) {
                TuringFaceDefender.start(currentCamera, "");
            } else {
                TuringFaceDefender.start(currentCamera, str);
            }
        }
        return 0;
    }

    @Override // com.tencent.could.huiyansdk.turing.b
    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b = true;
        TuringFaceDefender.startFrameCheck(str);
    }

    @Override // com.tencent.could.huiyansdk.turing.b
    public void a(Context context, String str) {
        if (this.c) {
            return;
        }
        try {
            int iInit = TuringFaceDefender.init(TuringFaceBuilder.build().setLicenseFile(str).setIsHardwareAcceleration(true).setChannel(400044).setHostUrl("https://sg.turingfraud.net:30013").setContext(context));
            if (iInit == 0) {
                this.c = true;
                return;
            }
            this.c = false;
            StringBuilder sb = new StringBuilder("turing init error code: ");
            sb.append(iInit);
            this.d = sb.toString();
        } catch (RuntimeException e) {
            this.c = false;
            this.d = e.getLocalizedMessage();
            e eVar = e.a.a;
            StringBuilder sb2 = new StringBuilder("turing init error e: ");
            sb2.append(this.d);
            eVar.a(1, "OverSeas_TuringSdkImp", sb2.toString());
        }
    }

    @Override // com.tencent.could.huiyansdk.turing.b
    public String a() {
        return this.c ? "" : this.d;
    }
}
