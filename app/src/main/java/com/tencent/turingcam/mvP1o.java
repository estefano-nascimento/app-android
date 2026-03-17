package com.tencent.turingcam;

import com.tencent.turingface.sdk.mfa_pri.ITuringDeviceInfoProvider;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class mvP1o extends Thread {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ITuringDeviceInfoProvider c;
    public final /* synthetic */ Object d;

    public mvP1o(AtomicBoolean atomicBoolean, HashMap map, ITuringDeviceInfoProvider iTuringDeviceInfoProvider, Object obj) {
        this.a = atomicBoolean;
        this.b = map;
        this.c = iTuringDeviceInfoProvider;
        this.d = obj;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        if (this.a.get()) {
            return;
        }
        try {
            HashMap map = this.b;
            String imei = this.c.getImei();
            if (imei == null) {
                imei = "";
            }
            map.put("274", imei);
            HashMap map2 = this.b;
            String imsi = this.c.getImsi();
            if (imsi == null) {
                imsi = "";
            }
            map2.put("276", imsi);
            HashMap map3 = this.b;
            String androidId = this.c.getAndroidId();
            if (androidId == null) {
                androidId = "";
            }
            map3.put("275", androidId);
        } catch (Throwable unused) {
        }
        synchronized (this.d) {
            this.d.notify();
        }
    }
}
