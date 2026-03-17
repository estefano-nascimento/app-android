package com.tencent.could.huiyansdk.utils;

import android.os.CountDownTimer;
import android.text.TextUtils;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.common.a;
import com.tencent.could.huiyansdk.entity.CompareResult;
import com.tencent.could.huiyansdk.manager.e;

/* JADX INFO: loaded from: classes10.dex */
public class k {
    public CountDownTimer a;
    public com.tencent.could.huiyansdk.callback.c b;
    public boolean c = false;
    public long d;

    public class a extends CountDownTimer {
        public a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("on tick: ");
            sb.append(j);
            eVar.a(1, "TimeOutHelper", sb.toString());
            int i = (int) ((j + 1000) / 1000);
            k kVar = k.this;
            com.tencent.could.huiyansdk.callback.c cVar = kVar.b;
            if (cVar == null || kVar.c) {
                return;
            }
            ((com.tencent.could.huiyansdk.fragments.c) cVar).a(i);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            k kVar = k.this;
            com.tencent.could.huiyansdk.callback.c cVar = kVar.b;
            if (cVar == null || kVar.c) {
                return;
            }
            com.tencent.could.huiyansdk.fragments.c cVar2 = (com.tencent.could.huiyansdk.fragments.c) cVar;
            CompareResult compareResult = new CompareResult();
            if (!j.a.a.b().isOpenLongCheck() || !cVar2.a.f233o || cVar2.a.n) {
                if (cVar2.a.m) {
                    compareResult.setErrorCode(222);
                    compareResult.setErrorMsg(cVar2.a.getResString(R.string.txy_local_check_out_time));
                    e.a.a.a(2, "AuthingFragment", "action time out!");
                } else {
                    compareResult.setErrorCode(223);
                    compareResult.setErrorMsg(cVar2.a.getResString(R.string.txy_prepare_out_time));
                    e.a.a.a(2, "AuthingFragment", "prepare time out!");
                }
                com.tencent.could.huiyansdk.api.j jVar = j.a.a;
                StringBuilder sb = new StringBuilder("timeOut code: ");
                sb.append(compareResult.getErrorCode());
                String string = sb.toString();
                com.tencent.could.huiyansdk.api.b bVar = jVar.g;
                if (bVar != null) {
                    bVar.onBuriedPointCallBack("AuthCheckStage", "AuthLocalFail", string);
                }
                cVar2.a.a((Object) compareResult);
                return;
            }
            compareResult.setErrorCode(287);
            String str = a.C0257a.a.b;
            if (TextUtils.isEmpty(str)) {
                compareResult.setErrorMsg(cVar2.a.getResString(R.string.txy_bot_out_time));
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cVar2.a.getResString(R.string.txy_bot_out_time));
                sb2.append(cVar2.a.getResString(R.string.txy_comma));
                sb2.append(str);
                compareResult.setErrorMsg(sb2.toString());
            }
            e.a.a.a(2, "AuthingFragment", "long check time out!");
            com.tencent.could.huiyansdk.api.j jVar2 = j.a.a;
            StringBuilder sb3 = new StringBuilder("timeout code: ");
            sb3.append(compareResult.getErrorCode());
            String string2 = sb3.toString();
            com.tencent.could.huiyansdk.api.b bVar2 = jVar2.g;
            if (bVar2 != null) {
                bVar2.onBuriedPointCallBack("BOTCheckStage", "AuthLocalFail", string2);
            }
            cVar2.a.a((Object) compareResult);
        }
    }

    public static final class b {
        public static final k a = new k();
    }

    public void a(long j) {
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("start count down: ");
        sb.append(j);
        eVar.a(1, "TimeOutHelper", sb.toString());
        CountDownTimer countDownTimer = this.a;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.d = j;
        this.c = false;
        if (j > 0) {
            j--;
        }
        a aVar = new a(j, 1000L);
        this.a = aVar;
        aVar.start();
    }
}
