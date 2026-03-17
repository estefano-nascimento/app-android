package com.tencent.turingcam;

import com.dynatrace.android.agent.Global;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes10.dex */
public class F26wG {
    public final Object a;
    public final Object b;
    public Process c;
    public DataOutputStream d;
    public spXPg e;
    public spXPg f;
    public ByteArrayOutputStream g;
    public ByteArrayOutputStream h;

    public static class ShGzN {
        public final String a;
        public final String b;

        public ShGzN(String str, String str2, long j) {
            this.a = str;
            this.b = str2;
        }
    }

    public static class SkEpO {
        public final String a;
        public final String b;

        public SkEpO(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public class spXPg extends Thread {
        public InputStream a;
        public ByteArrayOutputStream b;

        public spXPg(String str, InputStream inputStream, ByteArrayOutputStream byteArrayOutputStream) {
            super(str);
            this.a = inputStream;
            this.b = byteArrayOutputStream;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            byte[] bArr;
            try {
                bArr = new byte[1024];
            } catch (Exception unused) {
                return;
            }
            while (true) {
                int i = this.a.read(bArr);
                if (i < 0) {
                    synchronized (F26wG.this.b) {
                        this.b.write(":RET=EOF".getBytes());
                        this.b.flush();
                    }
                    synchronized (F26wG.this.a) {
                        F26wG.this.a.notifyAll();
                    }
                    return;
                }
                if (i > 0) {
                    synchronized (F26wG.this.b) {
                        this.b.write(bArr, 0, i);
                        this.b.flush();
                    }
                    synchronized (F26wG.this.a) {
                        F26wG.this.a.notifyAll();
                    }
                }
                return;
            }
        }
    }

    public F26wG(String str) throws IOException {
        Object obj = new Object();
        this.a = obj;
        this.b = new Object();
        this.g = new ByteArrayOutputStream();
        this.h = new ByteArrayOutputStream();
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException();
        }
        if (str.startsWith("/") && !new File(str).exists()) {
            throw new FileNotFoundException();
        }
        this.c = Runtime.getRuntime().exec(str);
        synchronized (obj) {
            obj.wait(10L);
        }
        try {
            this.c.exitValue();
            throw new IOException();
        } catch (Exception unused) {
            this.d = new DataOutputStream(this.c.getOutputStream());
            this.e = new spXPg("s", this.c.getInputStream(), this.g);
            this.f = new spXPg("e", this.c.getErrorStream(), this.h);
            synchronized (this.a) {
                this.a.wait(10L);
                this.e.start();
                this.f.start();
            }
        }
    }

    public final SkEpO a(ShGzN shGzN, long j) {
        boolean z;
        synchronized (this.a) {
            synchronized (this.b) {
                z = new String(this.g.toByteArray()).lastIndexOf(":RET=") == -1;
            }
            if (z) {
                this.a.wait(j);
            }
        }
        synchronized (this.b) {
            byte[] byteArray = this.g.toByteArray();
            byte[] byteArray2 = this.h.toByteArray();
            String str = new String(byteArray);
            String str2 = new String(byteArray2);
            if (str.lastIndexOf(":RET=") == -1) {
                return null;
            }
            this.g.reset();
            this.h.reset();
            if (str.lastIndexOf(":RET=0") != -1) {
                return new SkEpO(str.substring(0, str.lastIndexOf(":RET=")), str2);
            }
            return new SkEpO(str.substring(0, str.lastIndexOf(":RET=")), str2);
        }
    }

    public void finalize() throws Throwable {
        try {
            a();
        } catch (Throwable unused) {
        }
        super.finalize();
    }

    public final void a() {
        try {
            this.d.write("exit\n".getBytes());
            this.d.flush();
            this.c.wait(100L);
        } catch (Exception unused) {
        }
        spXPg spxpg = this.e;
        if (spxpg != null) {
            spxpg.interrupt();
            this.e = null;
        }
        spXPg spxpg2 = this.f;
        if (spxpg2 != null) {
            spxpg2.interrupt();
            this.f = null;
        }
        Process process = this.c;
        if (process != null) {
            try {
                process.destroy();
            } catch (Throwable unused2) {
            }
            this.c = null;
        }
    }

    public SkEpO a(ShGzN shGzN) {
        String str;
        SkEpO skEpOA;
        synchronized (this) {
            String str2 = shGzN.a;
            if (str2 != null && str2.length() > 0 && (str = shGzN.b) != null && str.length() > 0) {
                synchronized (this.b) {
                    this.g.reset();
                    this.h.reset();
                }
                StringBuilder sb = new StringBuilder();
                sb.append(shGzN.b);
                sb.append(Global.NEWLINE);
                this.d.write(sb.toString().getBytes());
                this.d.flush();
                synchronized (this.a) {
                    this.a.wait(10L);
                }
                this.d.writeBytes("echo :RET=$?\n");
                this.d.flush();
                long jNanoTime = System.nanoTime();
                do {
                    long jNanoTime2 = 5000 - ((System.nanoTime() - jNanoTime) / 1000000);
                    if (jNanoTime2 > 0) {
                        skEpOA = a(shGzN, jNanoTime2);
                    } else {
                        throw new TimeoutException("t");
                    }
                } while (skEpOA == null);
            } else {
                throw new IllegalArgumentException("v");
            }
        }
        return skEpOA;
    }
}
