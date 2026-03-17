package com.tencent.youtu.sdkkitframework.common;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class TimeoutCounter {
    public long a = 0;
    public long b = 0;
    public boolean c = false;
    public boolean d = true;
    public String e;

    public TimeoutCounter(String str) {
        this.e = str;
    }

    public void cancel() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append(" cancel");
        YtLogger.i("TimeoutCounter", sb.toString());
        this.c = false;
    }

    public void reset() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append(" reset");
        YtLogger.i("TimeoutCounter", sb.toString());
        this.c = true;
        if (this.b > 0 && this.d) {
            YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>() { // from class: com.tencent.youtu.sdkkitframework.common.TimeoutCounter.1
                {
                    put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.TIMEOUT_COUNTDOWN_BEGIN);
                    put(StateEvent.Name.COUNTDOWN_TIME, Long.valueOf(TimeoutCounter.this.b));
                }
            });
        }
        this.a = System.currentTimeMillis();
    }

    public void start() {
        reset();
    }

    public boolean checkTimeout() {
        return this.c && this.b > 0 && System.currentTimeMillis() - this.a > this.b;
    }

    public void init(long j, boolean z) {
        this.b = j;
        this.d = z;
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append(" init with ");
        sb.append(this.b);
        YtLogger.i("TimeoutCounter", sb.toString());
    }

    public boolean isRunning() {
        return this.c && this.b > 0;
    }
}
