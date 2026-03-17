package com.qualtrics.digital;

import android.os.Process;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class ViewCounter {
    public static int IsEnabledMessage;
    public static int IsEnabledMessageCompanion;
    private static ViewCounter b;
    private HashMap a = new HashMap();

    ViewCounter() {
    }

    void a(String str) {
        this.a.put(str, Integer.valueOf((this.a.containsKey(str) ? ((Integer) this.a.get(str)).intValue() : 0) + 1));
    }

    public int getTotalViewsVisited() {
        Iterator it = this.a.values().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        return iIntValue;
    }

    public int getUniqueViewsVisited() {
        return this.a.keySet().size();
    }

    public static ViewCounter instance() {
        if (b == null) {
            b = new ViewCounter();
        }
        return b;
    }

    void a() {
        this.a = new HashMap();
    }

    public static int IsEnabledMessageCompanion() {
        int i = IsEnabledMessage;
        int i2 = i % 7093017;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int iMyPid = Process.myPid();
        IsEnabledMessageCompanion = iMyPid;
        return iMyPid;
    }
}
