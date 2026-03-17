package com.tencent.youtu.sdkkitframework.common;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class YtSDKStats extends YtFSMBaseState {
    public static YtSDKStats g;
    public HashMap<String, Object> a = new HashMap<>();
    public String b;
    public String c;
    public String d;
    public String e;
    public long f;

    public static String getNowTimeStamp() {
        return String.valueOf(System.currentTimeMillis());
    }

    public final void a(String str, String str2, HashMap<String, Object> map, String str3, String str4) {
        HashMap<String, Object> map2 = new HashMap<>();
        HashMap map3 = new HashMap();
        map3.put("state_id", str);
        map3.put("state_action", str2);
        if (map != null) {
            map3.put("state_error", map);
        }
        if (str3 != null) {
            map3.put("state_cost", str3);
        }
        if (str4 != null) {
            map3.put("state_info", str4);
        }
        map2.put(StateEvent.Name.STATE_STATS, map3);
        YtFSM.getInstance().sendFSMEvent(map2);
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enterFirst() {
    }

    public void enterState(String str) {
        Object obj = this.a.get(str);
        if (obj == null) {
            return;
        }
        this.c = "enter";
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue == 0) {
            exitState();
            if (this.c != null) {
                this.f = System.currentTimeMillis();
                this.b = str;
                a(str, this.c, null, null, null);
            }
        }
        this.a.put(str, Integer.valueOf(iIntValue + 1));
    }

    public void registerStateName(String str) {
        this.a.put(str, 0);
    }

    public void reportError(int i, String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(StateEvent.Name.ERROR_CODE, Integer.valueOf(i));
        map.put("error_msg", str);
        a(this.b, this.c, map, null, null);
    }

    public void reportEvent(int i) {
        HashMap<String, Object> map = new HashMap<>();
        HashMap map2 = new HashMap();
        map2.put("action_type", Integer.valueOf(i));
        map.put(StateEvent.Name.STATE_STATS, map2);
        YtFSM.getInstance().sendFSMEvent(map);
    }

    public void reportInfo(String str) {
        String str2 = this.e;
        if (str2 == null || !str2.equals(str)) {
            this.e = str;
        }
        a(this.b, this.c, null, null, str);
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void reset() {
        Iterator<String> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            this.a.put(it.next(), 0);
        }
        this.b = null;
        this.d = null;
        this.e = null;
    }

    public static void clearInstance() {
        synchronized (YtSDKStats.class) {
            if (g != null) {
                g = null;
            }
        }
    }

    public static YtSDKStats getInstance() {
        synchronized (YtSDKStats.class) {
            YtSDKStats ytSDKStats = g;
            if (ytSDKStats != null) {
                return ytSDKStats;
            }
            YtSDKStats ytSDKStats2 = new YtSDKStats();
            g = ytSDKStats2;
            return ytSDKStats2;
        }
    }

    public void exitState() {
        if (this.b != null) {
            a(this.b, "exit", null, Long.toString(System.currentTimeMillis() - this.f), null);
        }
    }

    public void updateState(String str) {
        this.c = "update";
        String str2 = this.d;
        if (str2 == null || !str2.equals(this.b)) {
            String str3 = this.b;
            this.d = str3;
            a(str3, this.c, null, null, null);
        }
    }
}
