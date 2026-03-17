package com.tencent.turingcam;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public abstract class SWw7W implements A0PGF {

    public class ShGzN extends Thread {
        public final /* synthetic */ AtomicReference a;
        public final /* synthetic */ AtomicReference b;
        public final /* synthetic */ AtomicReference c;
        public final /* synthetic */ Context d;
        public final /* synthetic */ AtomicReference e;
        public final /* synthetic */ Object f;

        public ShGzN(AtomicReference atomicReference, AtomicReference atomicReference2, AtomicReference atomicReference3, Context context, AtomicReference atomicReference4, Object obj) {
            this.a = atomicReference;
            this.b = atomicReference2;
            this.c = atomicReference3;
            this.d = context;
            this.e = atomicReference4;
            this.f = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String strA = "";
            try {
                strA = SWw7W.this.a((IBinder) this.a.get());
            } catch (Throwable unused) {
                this.b.set(-102);
            }
            this.c.set(strA);
            try {
                this.d.unbindService((ServiceConnection) this.e.get());
            } catch (Throwable unused2) {
                this.b.set(Integer.valueOf(SpaySdk.ERROR_INITIATION_FAIL));
            }
            synchronized (this.f) {
                try {
                    this.f.notifyAll();
                } catch (Throwable unused3) {
                }
            }
        }
    }

    public class spXPg implements ServiceConnection {
        public final /* synthetic */ AtomicReference a;
        public final /* synthetic */ AtomicReference b;
        public final /* synthetic */ Object c;

        public spXPg(AtomicReference atomicReference, AtomicReference atomicReference2, Object obj) {
            this.a = atomicReference;
            this.b = atomicReference2;
            this.c = obj;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.a.set(iBinder);
            this.b.set(this);
            synchronized (this.c) {
                try {
                    this.c.notifyAll();
                } catch (Throwable unused) {
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    @Override // com.tencent.turingcam.A0PGF
    public XStYH a(Context context) {
        AtomicReference<String> atomicReference = new AtomicReference<>();
        atomicReference.set("");
        try {
            AtomicReference<IBinder> atomicReference2 = new AtomicReference<>();
            AtomicReference<ServiceConnection> atomicReference3 = new AtomicReference<>();
            if (a(context, atomicReference2, atomicReference3) == 0) {
                a(context, atomicReference2, atomicReference3, atomicReference);
            }
        } catch (Throwable unused) {
        }
        return new XStYH(atomicReference.get());
    }

    public abstract String a(IBinder iBinder);

    public final int a(Context context, AtomicReference<IBinder> atomicReference, AtomicReference<ServiceConnection> atomicReference2) {
        Object obj = new Object();
        Intent intent = new Intent(IJMwu.a(IJMwu.k));
        intent.setComponent(new ComponentName(IJMwu.a(IJMwu.g), IJMwu.a(IJMwu.h)));
        if (!context.bindService(intent, new spXPg(atomicReference, atomicReference2, obj), 1)) {
            return -100;
        }
        if (atomicReference.get() == null) {
            synchronized (obj) {
                try {
                    obj.wait(1000L);
                } catch (Throwable unused) {
                }
            }
        }
        if (atomicReference.get() == null) {
            return SpaySdk.ERROR_DUPLICATED_SDK_API_CALLED;
        }
        return 0;
    }

    public final int a(Context context, AtomicReference<IBinder> atomicReference, AtomicReference<ServiceConnection> atomicReference2, AtomicReference<String> atomicReference3) {
        Object obj = new Object();
        AtomicReference atomicReference4 = new AtomicReference(0);
        new ShGzN(atomicReference, atomicReference4, atomicReference3, context, atomicReference2, obj).start();
        synchronized (obj) {
            try {
                obj.wait(1000L);
            } catch (Throwable unused) {
            }
        }
        return ((Integer) atomicReference4.get()).intValue();
    }
}
