package com.tencent.turingcam;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
public class z5VDt {
    public final Map<String, spXPg> a = new ConcurrentHashMap();
    public HandlerThread b;

    public class spXPg extends Handler {
        public final YaDRx a;

        public spXPg(z5VDt z5vdt, HandlerThread handlerThread, YaDRx yaDRx) {
            super(handlerThread.getLooper());
            this.a = yaDRx;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                this.a.a(message);
            } catch (Throwable th) {
                this.a.a(th);
            }
        }
    }

    public z5VDt() {
        HandlerThread handlerThread = new HandlerThread("MFA-ASYNC-WORKER");
        this.b = handlerThread;
        handlerThread.setPriority(10);
        this.b.start();
        new Handler(this.b.getLooper());
    }

    public void a(String str, int i, long j) {
        spXPg spxpg = this.a.get(str);
        if (spxpg != null) {
            spxpg.sendEmptyMessageDelayed(i, j);
        }
    }

    public void a(String str, Message message) {
        spXPg spxpg = this.a.get(str);
        if (spxpg != null) {
            spxpg.sendMessageDelayed(message, 0L);
        }
    }

    public void a(String str, int i) {
        spXPg spxpg = this.a.get(str);
        if (spxpg != null) {
            spxpg.removeMessages(i);
        }
    }

    public String a(YaDRx yaDRx) {
        String string = UUID.randomUUID().toString();
        StringBuilder sb = new StringBuilder("MFA-ASYNC-WORKER-");
        sb.append(string);
        HandlerThread handlerThread = new HandlerThread(sb.toString());
        handlerThread.start();
        this.a.put(string, new spXPg(this, handlerThread, yaDRx));
        return string;
    }
}
