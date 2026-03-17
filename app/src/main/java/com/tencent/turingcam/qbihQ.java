package com.tencent.turingcam;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.turingcam.QmgHg;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Security;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class qbihQ {
    public static final String a = IJMwu.a(IJMwu.H0);

    public static class ShGzN {
        public int a;
        public CFgXs b;

        public ShGzN(int i, CFgXs cFgXs) {
            this.a = i;
            this.b = cFgXs;
        }
    }

    public class spXPg implements ServiceConnection {
        public final /* synthetic */ AtomicReference a;
        public final /* synthetic */ long b;
        public final /* synthetic */ Object c;

        /* JADX INFO: renamed from: com.tencent.turingcam.qbihQ$spXPg$spXPg, reason: collision with other inner class name */
        public class C0265spXPg extends Thread {
            public final /* synthetic */ IBinder a;

            public C0265spXPg(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                QmgHg c0264spXPg;
                int i;
                IBinder iBinder = this.a;
                String str = QmgHg.spXPg.a;
                if (iBinder == null) {
                    c0264spXPg = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(str);
                    c0264spXPg = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof QmgHg)) ? new QmgHg.spXPg.C0264spXPg(iBinder) : (QmgHg) iInterfaceQueryLocalInterface;
                }
                try {
                    if (c0264spXPg.c(2000)) {
                        i = 0;
                    } else {
                        c0264spXPg.d(2000);
                        i = 1;
                    }
                    try {
                        ShGzN shGzNA = qbihQ.a(c0264spXPg.b(2000).b);
                        int i2 = shGzNA.a;
                        if (i2 != 0) {
                            spXPg.this.a.set(tZ3Yi.a(i2, i));
                        } else {
                            spXPg.this.a.set(new tZ3Yi(0, 200, System.currentTimeMillis() - spXPg.this.b, shGzNA.b.c, c0264spXPg.a(), i));
                        }
                    } catch (Throwable unused) {
                        spXPg.this.a.set(tZ3Yi.a(-2003, i));
                    }
                } catch (Throwable unused2) {
                    i = -1;
                }
                synchronized (spXPg.this.c) {
                    spXPg.this.c.notify();
                }
                if (lkZFD.f.a("s_t_d_ask", false)) {
                    try {
                        c0264spXPg.a(2000);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public spXPg(AtomicReference atomicReference, long j, Object obj) {
            this.a = atomicReference;
            this.b = j;
            this.c = obj;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            new C0265spXPg(iBinder).start();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            this.a.set(tZ3Yi.a(-2004, -3));
            synchronized (this.c) {
                this.c.notify();
            }
        }
    }

    public static tZ3Yi a() {
        String name;
        StringBuilder sb;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Method method = Class.forName(IJMwu.a(IJMwu.I0)).getMethod(IJMwu.a(IJMwu.J0), new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
            Provider[] providers = Security.getProviders();
            if (providers == null) {
                return tZ3Yi.a(-1201);
            }
            int length = providers.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    name = providers[i].getName();
                    if (name != null && name.startsWith(a)) {
                        break;
                    }
                    i++;
                } else {
                    name = null;
                    break;
                }
            }
            if (TextUtils.isEmpty(name)) {
                return tZ3Yi.a(-1202);
            }
            boolean z = name.split("\\.").length > 1;
            try {
                KeyStore keyStore = KeyStore.getInstance(name);
                keyStore.load(null);
                int iMyUid = Process.myUid();
                try {
                    sb = new StringBuilder();
                    sb.append("dddd");
                    sb.append(iMyUid);
                } catch (Throwable unused) {
                }
                if (keyStore.getCertificate(sb.toString()) == null) {
                    try {
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", name);
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("dddd");
                            sb2.append(iMyUid);
                            sb2.append(IJMwu.a(IJMwu.K0));
                            try {
                                keyPairGenerator.initialize(tLlmS.a(sb2.toString(), z ? 16 : 4).a("SHA-256").b("PSS").a());
                                try {
                                    keyPairGenerator.generateKeyPair();
                                } catch (Throwable unused2) {
                                }
                            } catch (InvalidAlgorithmParameterException unused3) {
                                return tZ3Yi.a(-1701);
                            }
                        } catch (ClassNotFoundException unused4) {
                            return tZ3Yi.a(-1601);
                        } catch (IllegalAccessException unused5) {
                            return tZ3Yi.a(-1603);
                        } catch (InstantiationException unused6) {
                            return tZ3Yi.a(-1605);
                        } catch (NoSuchMethodException unused7) {
                            return tZ3Yi.a(-1602);
                        } catch (InvocationTargetException unused8) {
                            return tZ3Yi.a(-1604);
                        }
                    } catch (NoSuchAlgorithmException unused9) {
                        return tZ3Yi.a(-1501);
                    } catch (NoSuchProviderException unused10) {
                        return tZ3Yi.a(-1502);
                    }
                }
                if (z) {
                    try {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("dddd");
                        sb3.append(iMyUid);
                        return new tZ3Yi(0, 100, System.currentTimeMillis() - jCurrentTimeMillis, new CFgXs(keyStore.getCertificateChain(sb3.toString())).c, -1, -2);
                    } catch (KeyStoreException e) {
                        e.printStackTrace();
                    }
                } else {
                    try {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("dddd");
                        sb4.append(iMyUid);
                        Key key = keyStore.getKey(sb4.toString(), IJMwu.a(IJMwu.L0).toCharArray());
                        if (key != null) {
                            ShGzN shGzNA = a(key.getEncoded());
                            int i2 = shGzNA.a;
                            if (i2 != 0) {
                                return tZ3Yi.a(i2);
                            }
                            CFgXs cFgXs = shGzNA.b;
                            if (lkZFD.f.a("s_t_d_entry", false)) {
                                try {
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append("dddd");
                                    sb5.append(iMyUid);
                                    keyStore.deleteEntry(sb5.toString());
                                } catch (Throwable unused11) {
                                }
                            }
                            return new tZ3Yi(0, 100, System.currentTimeMillis() - jCurrentTimeMillis, cFgXs.c, -1, -2);
                        }
                    } catch (KeyStoreException unused12) {
                        return tZ3Yi.a(-1801);
                    } catch (NoSuchAlgorithmException unused13) {
                        return tZ3Yi.a(-1802);
                    } catch (UnrecoverableKeyException unused14) {
                        return tZ3Yi.a(-1803);
                    }
                }
                return tZ3Yi.a(-1901);
            } catch (IOException unused15) {
                return tZ3Yi.a(-1303);
            } catch (KeyStoreException unused16) {
                return tZ3Yi.a(-1301);
            } catch (NoSuchAlgorithmException unused17) {
                return tZ3Yi.a(-1304);
            } catch (CertificateException unused18) {
                return tZ3Yi.a(-1302);
            }
        } catch (ClassNotFoundException unused19) {
            return tZ3Yi.a(-1104);
        } catch (IllegalAccessException unused20) {
            return tZ3Yi.a(-1103);
        } catch (NoSuchMethodException unused21) {
            return tZ3Yi.a(-1102);
        } catch (InvocationTargetException unused22) {
            return tZ3Yi.a(-1101);
        }
    }

    public static tZ3Yi a(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intent intent = new Intent();
        intent.setAction(IJMwu.a(IJMwu.M0));
        intent.setPackage(IJMwu.a(IJMwu.N0));
        Object obj = new Object();
        AtomicReference atomicReference = new AtomicReference();
        atomicReference.set(tZ3Yi.a(-2001, -1));
        if (context.getApplicationContext().bindService(intent, new spXPg(atomicReference, jCurrentTimeMillis, obj), 1)) {
            synchronized (obj) {
                try {
                    obj.wait(5000L);
                } catch (InterruptedException unused) {
                }
            }
        } else {
            atomicReference.set(tZ3Yi.a(-2002, -1));
        }
        return (tZ3Yi) atomicReference.get();
    }

    public static ShGzN a(byte[] bArr) {
        if (bArr == null) {
            return new ShGzN(-3001, null);
        }
        if (bArr.length < 4) {
            return new ShGzN(-3001, null);
        }
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i += (bArr2[i2] & 255) << (i2 * 8);
        }
        if (i > 1048576) {
            return new ShGzN(-3003, null);
        }
        byte[] bArr3 = new byte[i];
        int i3 = i + 4;
        if (bArr.length < i3) {
            return new ShGzN(-3004, null);
        }
        System.arraycopy(bArr, 4, bArr3, 0, i);
        CFgXs cFgXs = new CFgXs(new String(bArr3), "");
        int length = bArr.length - i3;
        if (length != 0) {
            byte[] bArr4 = new byte[length];
            System.arraycopy(bArr, i3, bArr4, 0, length);
            Base64.encodeToString(bArr4, 2);
            return new ShGzN(0, cFgXs);
        }
        return new ShGzN(-3005, null);
    }
}
