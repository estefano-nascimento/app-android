package com.tencent.could.component.common.ai.log;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import com.dynatrace.android.agent.Global;
import com.tencent.could.component.common.ai.log.e;
import com.tencent.could.component.common.ai.utils.ThreadPoolUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    public AiLogConfig a;
    public int b = Process.myPid();
    public String c;
    public WeakReference<Context> d;
    public c e;
    public HandlerThread f;

    public b(Context context, AiLogConfig aiLogConfig) {
        this.a = aiLogConfig;
        this.c = context.getPackageName();
        this.d = new WeakReference<>(context);
        a(context);
    }

    public void a(Context context) {
        HandlerThread handlerThread = new HandlerThread("FileLogThread");
        this.f = handlerThread;
        handlerThread.start();
        this.e = new c(this.f.getLooper(), this.a, context);
        ThreadPoolUtil.getInstance().addWork(new a(this, this.a.getDirLog()));
    }

    public void a(int i, String str, String str2) {
        d dVarAcquire;
        if (this.a.isOpen() && i >= this.a.getMinLevel()) {
            if (this.a.isLogCat() && i == 7) {
                Log.wtf(str, str2);
            }
            e eVar = e.a.a;
            synchronized (e.class) {
                dVarAcquire = eVar.a.acquire();
            }
            if (dVarAcquire == null) {
                dVarAcquire = new d(i, str, str2);
            } else {
                dVarAcquire.b = System.currentTimeMillis();
                dVarAcquire.a = i;
                dVarAcquire.c = str;
                dVarAcquire.d = str2;
            }
            long id = Thread.currentThread().getId();
            int i2 = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append(i2);
            sb.append(Global.HYPHEN);
            sb.append(id);
            dVarAcquire.e = sb.toString();
            dVarAcquire.f = this.c;
            c cVar = this.e;
            if (cVar != null) {
                Message messageObtainMessage = cVar.obtainMessage();
                messageObtainMessage.what = 1;
                messageObtainMessage.obj = dVarAcquire;
                cVar.sendMessage(messageObtainMessage);
            }
        }
    }
}
