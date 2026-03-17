package com.tencent.could.huiyansdk.manager;

import android.os.Handler;
import android.os.Message;
import com.tencent.could.component.common.ai.log.AiLog;
import com.tencent.could.huiyansdk.callback.LoggerInfoCallBack;
import com.tencent.could.huiyansdk.utils.e;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    public Map<String, Integer> a = new HashMap();
    public Object b = new Object();
    public LoggerInfoCallBack c;
    public volatile Handler d;

    public static final class a {
        public static final e a = new e();
    }

    public final void a(int i, String str, String str2) {
        if (i == 1) {
            if (e.a.a.a) {
                AiLog.debug(str, str2);
            }
        } else if (i == 2) {
            if (e.a.a.a) {
                AiLog.error(str, str2);
            }
        } else if (e.a.a.a) {
            AiLog.debug(str, str2);
        }
        if (this.c == null || this.d == null) {
            return;
        }
        Message messageObtainMessage = this.d.obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = str2;
        this.d.sendMessage(messageObtainMessage);
    }

    public void a() {
        if (this.c == null || this.d == null) {
            return;
        }
        Message messageObtainMessage = this.d.obtainMessage();
        messageObtainMessage.what = 2;
        this.d.sendMessage(messageObtainMessage);
    }
}
