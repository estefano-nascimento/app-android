package com.tencent.could.huiyansdk.turing;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.common.a;
import com.tencent.could.huiyansdk.entity.CompareResult;
import com.tencent.could.huiyansdk.entity.TuringResultCacheEntity;
import com.tencent.could.huiyansdk.enums.AuthState;
import com.tencent.could.huiyansdk.manager.b;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.utils.CommonUtils;

/* JADX INFO: loaded from: classes10.dex */
public class e extends Handler {
    public final /* synthetic */ f a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Looper looper) {
        super(looper);
        this.a = fVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.a.c) {
            e.a.a.a(2, "TuringSdkHelper", "isEndPreView is true do not need set camera data");
            return;
        }
        int i = message.what;
        if (i == 3) {
            CompareResult compareResult = new CompareResult();
            compareResult.setErrorCode(213);
            Context context = CommonUtils.getContext();
            compareResult.setErrorMsg(context == null ? context.getResources().getString(R.string.txy_check_get_frame_error) : "Failed to get data from camera, pleas back to the previous step and try again");
            e.a.a.a(2, "TuringSdkHelper", "event call for first frame time out!!!");
            b.C0259b.a.a(AuthState.AUTH_ERROR_DIALOG, compareResult);
            return;
        }
        if (i == 4) {
            e.a.a.a(1, "TuringSdkHelper", "wait frame image check is time out");
            f fVar = this.a;
            e.a.a.a(1, "TuringSdkHelper", "remove compare check all listener");
            com.tencent.could.huiyansdk.callback.d dVar = fVar.i;
            if (dVar == null) {
                e.a.a.a(1, "TuringSdkHelper", "do not need waiting turing!");
                return;
            }
            ((b.a) dVar).a();
            fVar.i = null;
            if (fVar.n != null) {
                fVar.n.removeMessages(4);
                return;
            }
            return;
        }
        if (i != 5) {
            e.a.a.a(2, "TuringSdkHelper", "error event");
            return;
        }
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("turing face timeout ");
        sb.append(this.a.a);
        eVar.a(1, "TuringSdkHelper", sb.toString());
        TuringResultCacheEntity turingResultCacheEntity = this.a.f;
        if (turingResultCacheEntity != null) {
            StringBuilder sb2 = new StringBuilder("EnvRiskData timeout with: ");
            sb2.append(this.a.a);
            sb2.append(" ms");
            turingResultCacheEntity.setTuringEnvErrorStr(sb2.toString());
        }
        this.a.l = true;
        if (a.C0257a.a.d) {
            com.tencent.could.huiyansdk.api.b bVar = j.a.a.g;
            if (bVar != null) {
                bVar.onTuringFaceDataSuccess("");
            }
            b.C0259b.a.a(AuthState.START_GET_LIVE_TYPE, (Object) null);
        }
        f.a(this.a);
        f.b(this.a, true);
    }
}
