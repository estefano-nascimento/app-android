package com.tencent.could.huiyansdk.turing;

import android.text.TextUtils;
import android.util.Base64;
import com.tencent.could.component.common.ai.utils.TwoTuple;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.base.HuiYanBaseCallBack;
import com.tencent.could.huiyansdk.common.a;
import com.tencent.could.huiyansdk.entity.TuringResultCacheEntity;
import com.tencent.could.huiyansdk.enums.AuthState;
import com.tencent.could.huiyansdk.manager.b;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.utils.CommonUtils;

/* JADX INFO: loaded from: classes10.dex */
public class d implements c {
    public final /* synthetic */ f a;

    public d(f fVar) {
        this.a = fVar;
    }

    public void a(long j, byte[] bArr) {
        if (bArr != null) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("return code: ");
            sb.append(j);
            sb.append(", bytes len: ");
            sb.append(bArr.length);
            eVar.a(1, "TuringSdkHelper", sb.toString());
        } else {
            com.tencent.could.huiyansdk.manager.e eVar2 = e.a.a;
            StringBuilder sb2 = new StringBuilder("return code: ");
            sb2.append(j);
            sb2.append(", bytes is null");
            eVar2.a(1, "TuringSdkHelper", sb2.toString());
        }
        this.a.d();
        f.b(this.a, false);
        TuringResultCacheEntity turingResultCacheEntity = this.a.f;
        if (j != 0) {
            TwoTuple twoTupleCalculateTuringErrorCode = CommonUtils.calculateTuringErrorCode(j);
            StringBuilder sb3 = new StringBuilder("Turing retCode: ");
            sb3.append(j);
            sb3.append(" stage:");
            sb3.append(twoTupleCalculateTuringErrorCode.getFirst());
            sb3.append(" errCode:");
            sb3.append(twoTupleCalculateTuringErrorCode.getSecond());
            String string = sb3.toString();
            f.a(this.a, string);
            HuiYanBaseCallBack huiYanBaseCallBack = HuiYanBaseApi.a.a.b;
            if (huiYanBaseCallBack != null) {
                huiYanBaseCallBack.onOperateTimeEvent("GetTuringTokenUseTime", 2, true, string);
            }
            e.a.a.a(2, "TuringSdkHelper", string);
            TuringResultCacheEntity turingResultCacheEntity2 = this.a.f;
            if (turingResultCacheEntity2 != null) {
                turingResultCacheEntity2.setTuringEnvErrorStr(string);
            }
            f.a(this.a);
            return;
        }
        HuiYanBaseCallBack huiYanBaseCallBack2 = HuiYanBaseApi.a.a.b;
        if (huiYanBaseCallBack2 != null) {
            huiYanBaseCallBack2.onOperateTimeEvent("GetTuringTokenUseTime", 2, false, "");
        }
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        TuringResultCacheEntity turingResultCacheEntity3 = this.a.f;
        if (turingResultCacheEntity3 != null) {
            turingResultCacheEntity3.setTuringResultDate(strEncodeToString);
            e.a.a.a(1, "TuringSdkHelper", "turing result cache is not null");
            com.tencent.could.huiyansdk.manager.e eVar3 = e.a.a;
            StringBuilder sb4 = new StringBuilder("turing result data: ");
            sb4.append(TextUtils.isEmpty(strEncodeToString));
            eVar3.a(1, "TuringSdkHelper", sb4.toString());
        } else {
            e.a.a.a(2, "TuringSdkHelper", "turing result cache is null");
        }
        if (this.a.l) {
            e.a.a.a(2, "TuringSdkHelper", "on get device token has timeout!");
            return;
        }
        if (a.C0257a.a.d && !TextUtils.isEmpty(strEncodeToString)) {
            com.tencent.could.huiyansdk.api.b bVar = j.a.a.g;
            if (bVar != null) {
                bVar.onTuringFaceDataSuccess(strEncodeToString);
            }
            b.C0259b.a.a(AuthState.START_GET_LIVE_TYPE, (Object) null);
        }
        f.a(this.a);
    }
}
