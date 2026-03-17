package com.tencent.turingcam;

import android.content.Context;
import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class QjsR0 {
    public static final HashMap<String, ShGzN> a = new HashMap<>();
    public static final Object b;

    public static final class ShGzN {
        public final long a;
        public final String b;

        public ShGzN(long j, String str) {
            this.a = j;
            this.b = str;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append(Global.COLON);
            sb.append(this.b);
            return sb.toString();
        }
    }

    public class spXPg implements Runnable {
        public final /* synthetic */ ShGzN a;

        public spXPg(ShGzN shGzN) {
            this.a = shGzN;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context;
            FileChannel channel;
            RandomAccessFile randomAccessFile;
            String string = this.a.toString();
            synchronized (arWPM.class) {
                context = arWPM.a;
            }
            File file = new File(context.getDir("turingfd_pri", 0), Ckq8l.f);
            int length = string.length();
            synchronized (QjsR0.b) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                FileLock fileLockLock = null;
                try {
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        channel = randomAccessFile.getChannel();
                    } catch (Throwable unused) {
                        channel = null;
                    }
                } catch (Throwable unused2) {
                    channel = null;
                    randomAccessFile = null;
                }
                try {
                    fileLockLock = channel.lock();
                    if (randomAccessFile.length() != 0) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1024);
                        while (true) {
                            int i = channel.read(byteBufferAllocate);
                            if (i <= 0) {
                                break;
                            }
                            byteArrayOutputStream.write(byteBufferAllocate.array(), 0, i);
                            byteBufferAllocate.clear();
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(byteArrayOutputStream);
                        sb.append(",");
                        sb.append(string);
                        string = sb.toString();
                        if (string.length() > (length + 1) * 50) {
                            string = string.substring(string.indexOf(",") + 1);
                        }
                    }
                    channel.position(0L);
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(string.getBytes());
                    while (byteBufferWrap.hasRemaining()) {
                        channel.write(byteBufferWrap);
                    }
                    channel.truncate(byteBufferWrap.position());
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused3) {
                        }
                    }
                    fenkF.a(channel);
                } catch (Throwable unused4) {
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused5) {
                        }
                    }
                    fenkF.a(channel);
                }
                fenkF.a(randomAccessFile);
            }
        }
    }

    static {
        new AtomicBoolean(false);
        b = new Object();
        new AtomicReference();
    }

    public static void a(long j, String str) {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ShGzN shGzN = new ShGzN(j, str);
        byte[] bytes = str.getBytes();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        int length = bytes.length;
        long j10 = ((long) length) * (-4132994306676758123L);
        int i = 0;
        while (i < (length >> 3)) {
            int i2 = i << 3;
            ShGzN shGzN2 = shGzN;
            long j11 = j10;
            long j12 = ((((long) byteBufferWrap.get(i2)) & 255) + ((((long) byteBufferWrap.get(i2 + 1)) & 255) << 8) + ((((long) byteBufferWrap.get(i2 + 2)) & 255) << 16) + ((((long) byteBufferWrap.get(i2 + 3)) & 255) << 24) + ((((long) byteBufferWrap.get(i2 + 4)) & 255) << 32) + ((((long) byteBufferWrap.get(i2 + 5)) & 255) << 40) + ((((long) byteBufferWrap.get(i2 + 6)) & 255) << 48) + ((((long) byteBufferWrap.get(i2 + 7)) & 255) << 56)) * (-4132994306676758123L);
            j10 = (j11 ^ (((j12 >>> 47) ^ j12) * (-4132994306676758123L))) * (-4132994306676758123L);
            i++;
            shGzN = shGzN2;
            length = length;
        }
        ShGzN shGzN3 = shGzN;
        int i3 = length;
        long j13 = j10;
        int i4 = i3 & 7;
        switch (i4) {
            case 1:
                j2 = j13;
                long j14 = ((long) byteBufferWrap.get(i3 - i4)) ^ j2;
                j8 = -4132994306676758123L;
                j9 = j14 * (-4132994306676758123L);
                break;
            case 2:
                j3 = j13;
                j2 = j3 ^ (((long) byteBufferWrap.get((i3 - i4) + 1)) << 8);
                long j142 = ((long) byteBufferWrap.get(i3 - i4)) ^ j2;
                j8 = -4132994306676758123L;
                j9 = j142 * (-4132994306676758123L);
                break;
            case 3:
                j4 = j13;
                j3 = j4 ^ (((long) byteBufferWrap.get((i3 - i4) + 2)) << 16);
                j2 = j3 ^ (((long) byteBufferWrap.get((i3 - i4) + 1)) << 8);
                long j1422 = ((long) byteBufferWrap.get(i3 - i4)) ^ j2;
                j8 = -4132994306676758123L;
                j9 = j1422 * (-4132994306676758123L);
                break;
            case 4:
                j5 = j13;
                j4 = j5 ^ (((long) byteBufferWrap.get((i3 - i4) + 3)) << 24);
                j3 = j4 ^ (((long) byteBufferWrap.get((i3 - i4) + 2)) << 16);
                j2 = j3 ^ (((long) byteBufferWrap.get((i3 - i4) + 1)) << 8);
                long j14222 = ((long) byteBufferWrap.get(i3 - i4)) ^ j2;
                j8 = -4132994306676758123L;
                j9 = j14222 * (-4132994306676758123L);
                break;
            case 5:
                j6 = j13;
                j5 = j6 ^ (((long) byteBufferWrap.get((i3 - i4) + 4)) << 32);
                j4 = j5 ^ (((long) byteBufferWrap.get((i3 - i4) + 3)) << 24);
                j3 = j4 ^ (((long) byteBufferWrap.get((i3 - i4) + 2)) << 16);
                j2 = j3 ^ (((long) byteBufferWrap.get((i3 - i4) + 1)) << 8);
                long j142222 = ((long) byteBufferWrap.get(i3 - i4)) ^ j2;
                j8 = -4132994306676758123L;
                j9 = j142222 * (-4132994306676758123L);
                break;
            case 6:
                j7 = j13;
                j6 = j7 ^ (((long) byteBufferWrap.get((i3 - i4) + 5)) << 40);
                j5 = j6 ^ (((long) byteBufferWrap.get((i3 - i4) + 4)) << 32);
                j4 = j5 ^ (((long) byteBufferWrap.get((i3 - i4) + 3)) << 24);
                j3 = j4 ^ (((long) byteBufferWrap.get((i3 - i4) + 2)) << 16);
                j2 = j3 ^ (((long) byteBufferWrap.get((i3 - i4) + 1)) << 8);
                long j1422222 = ((long) byteBufferWrap.get(i3 - i4)) ^ j2;
                j8 = -4132994306676758123L;
                j9 = j1422222 * (-4132994306676758123L);
                break;
            case 7:
                j7 = j13 ^ (((long) byteBufferWrap.get((i3 - i4) + 6)) << 48);
                j6 = j7 ^ (((long) byteBufferWrap.get((i3 - i4) + 5)) << 40);
                j5 = j6 ^ (((long) byteBufferWrap.get((i3 - i4) + 4)) << 32);
                j4 = j5 ^ (((long) byteBufferWrap.get((i3 - i4) + 3)) << 24);
                j3 = j4 ^ (((long) byteBufferWrap.get((i3 - i4) + 2)) << 16);
                j2 = j3 ^ (((long) byteBufferWrap.get((i3 - i4) + 1)) << 8);
                long j14222222 = ((long) byteBufferWrap.get(i3 - i4)) ^ j2;
                j8 = -4132994306676758123L;
                j9 = j14222222 * (-4132994306676758123L);
                break;
            default:
                j8 = -4132994306676758123L;
                j9 = j13;
                break;
        }
        long j15 = (j9 ^ (j9 >>> 47)) * j8;
        HashMap<String, ShGzN> map = a;
        synchronized (map) {
            map.put(String.valueOf(j15 ^ (j15 >>> 47)), shGzN3);
        }
        CTNYx.a.submit(new spXPg(shGzN3));
    }
}
