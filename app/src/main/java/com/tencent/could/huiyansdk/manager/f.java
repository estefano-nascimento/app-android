package com.tencent.could.huiyansdk.manager;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.text.TextUtils;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.samsung.android.sdk.samsungpay.v2.WatchManager;
import com.tencent.could.component.common.ai.log.AiLog;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.entity.HuiYanSdkConfig;
import com.tencent.could.huiyansdk.manager.b;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.utils.CommonUtils;
import com.tencent.could.huiyansdk.utils.a;
import com.tencent.could.huiyansdk.utils.b;
import com.tencent.could.huiyansdk.utils.e;
import com.tencent.could.huiyansdk.utils.i;
import com.tencent.could.huiyansdk.utils.j;
import io.flutter.plugin.platform.PlatformPlugin;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    public volatile int b;
    public volatile int c;
    public MediaCodec d;
    public MediaMuxer e;
    public String g;
    public String h;
    public Object i;
    public long m;
    public ArrayBlockingQueue<byte[]> a = new ArrayBlockingQueue<>(10);
    public int f = -1;
    public volatile boolean j = false;
    public volatile boolean k = false;
    public int l = 0;
    public volatile boolean n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f236o = -1;
    public boolean p = false;
    public boolean q = true;
    public boolean r = false;
    public boolean s = true;
    public boolean t = false;
    public int u = 0;
    public int v = 0;
    public final CountDownLatch w = new CountDownLatch(1);

    public f() {
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        String string;
        Context contextA = HuiYanBaseApi.a.a.a();
        if (contextA == null) {
            e.a.a.a(2, "VideoRecorderManager", "Context is null");
            return;
        }
        if (HuiYanBaseApi.a.a.d) {
            StringBuilder sb = new StringBuilder();
            sb.append(contextA.getExternalFilesDir(null));
            sb.append(File.separator);
            sb.append("cloud-huiyan");
            sb.append(File.separator);
            sb.append(MimeTypes.BASE_TYPE_VIDEO);
            string = sb.toString();
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(contextA.getFilesDir());
            sb2.append(File.separator);
            sb2.append("cloud-huiyan");
            sb2.append(File.separator);
            sb2.append(MimeTypes.BASE_TYPE_VIDEO);
            string = sb2.toString();
        }
        File file = new File(string);
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() throws Throwable {
        Object obj;
        i<byte[]> iVar;
        i<byte[]> iVar2;
        byte[] bArrA;
        byte[] bArrC;
        i<byte[]> iVar3;
        try {
            this.w.await();
        } catch (InterruptedException e) {
            e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("countDownLatch.wait(): ");
            sb.append(e.getLocalizedMessage());
            eVar.a(2, "VideoRecorderManager", sb.toString());
        }
        while (!this.j) {
            long j = this.m;
            if (this.a.size() > 0) {
                byte[] bArrPoll = this.a.poll();
                try {
                    try {
                        bArrA = a(bArrPoll);
                        b.a.a.a(bArrPoll);
                        try {
                            if (this.b == 640) {
                                this.c = 448;
                            } else if (this.b == 1280) {
                                this.c = 704;
                            }
                            if (this.s) {
                                b(bArrA, this.b, this.c);
                            }
                            bArrC = this.t ? c(bArrA, this.b, this.c) : bArrA;
                        } catch (Exception e2) {
                            e = e2;
                        } catch (Throwable th) {
                            th = th;
                            bArrPoll = bArrA;
                            if (0 != 0 && (iVar = a.C0261a.a.a) != null) {
                                iVar.release(null);
                            }
                            b(bArrPoll);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
                try {
                    byte[] bArrA2 = a(bArrC, this.b, this.c);
                    if (bArrA2 == null) {
                        b(bArrC);
                        if (bArrA2 != null && (iVar3 = a.C0261a.a.a) != null) {
                            iVar3.release(bArrA2);
                        }
                        b(bArrC);
                    } else {
                        a(bArrA2, j);
                        i<byte[]> iVar4 = a.C0261a.a.a;
                        if (iVar4 != null) {
                            iVar4.release(bArrA2);
                        }
                        b(bArrC);
                    }
                } catch (Exception e4) {
                    bArrA = bArrC;
                    e = e4;
                    e = e;
                    bArrPoll = bArrA;
                    e eVar2 = e.a.a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("record video has some error! ");
                    sb2.append(e.getLocalizedMessage());
                    eVar2.a(2, "VideoRecorderManager", sb2.toString());
                    this.j = true;
                    if (0 != 0 && (iVar2 = a.C0261a.a.a) != null) {
                        iVar2.release(null);
                    }
                    b(bArrPoll);
                }
            }
        }
        synchronized (this.i) {
            try {
                try {
                    MediaMuxer mediaMuxer = this.e;
                    if (mediaMuxer != null) {
                        try {
                            mediaMuxer.stop();
                        } catch (IllegalStateException e5) {
                            e eVar3 = e.a.a;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("mediaMuxer.stop(): ");
                            sb3.append(e5.getLocalizedMessage());
                            eVar3.a(2, "VideoRecorderManager", sb3.toString());
                        }
                        this.e.release();
                        this.e = null;
                    }
                    MediaCodec mediaCodec = this.d;
                    if (mediaCodec != null) {
                        mediaCodec.stop();
                        this.d.release();
                        this.d = null;
                    }
                    obj = this.i;
                } catch (RuntimeException e6) {
                    e eVar4 = e.a.a;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("release media state error! e: ");
                    sb4.append(e6.getLocalizedMessage());
                    eVar4.a(2, "VideoRecorderManager", sb4.toString());
                    obj = this.i;
                }
                obj.notifyAll();
                if (this.k) {
                    a();
                }
            } catch (Throwable th3) {
                this.i.notifyAll();
                throw th3;
            }
        }
    }

    public final String a(String str) {
        String string;
        Context contextA = HuiYanBaseApi.a.a.a();
        if (contextA == null) {
            e.a.a.a(2, "VideoRecorderManager", "Context is null");
            return null;
        }
        StringBuilder sb = new StringBuilder("cloud-huiyan");
        sb.append(File.separator);
        sb.append(MimeTypes.BASE_TYPE_VIDEO);
        sb.append(File.separator);
        sb.append(str);
        String string2 = sb.toString();
        if (HuiYanBaseApi.a.a.d) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(contextA.getExternalFilesDir(null));
            sb2.append(File.separator);
            sb2.append(string2);
            string = sb2.toString();
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(contextA.getFilesDir());
            sb3.append(File.separator);
            sb3.append(string2);
            string = sb3.toString();
        }
        File file = new File(string);
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            e.a.a.a(2, "VideoRecorderManager", "Create parent dir error!");
        }
        if (file.exists() && !file.delete()) {
            e.a.a.a(2, "VideoRecorderManager", "delete last video error!");
        }
        return string;
    }

    public final void b(byte[] bArr) {
        i<byte[]> iVar = a.C0261a.a.a;
        if (iVar != null) {
            iVar.release(bArr);
        }
    }

    public final byte[] c(byte[] bArr, int i, int i2) {
        byte[] bArrA = a.C0261a.a.a();
        if (bArrA == null) {
            bArrA = new byte[((i * i2) * 3) / 2];
        }
        int i3 = i * i2;
        int i4 = 0;
        for (int i5 = i3 - 1; i5 >= 0; i5--) {
            bArrA[i4] = bArr[i5];
            i4++;
        }
        int i6 = ((i3 * 3) / 2) - 1;
        while (i6 >= i3) {
            bArrA[i4] = bArr[i6 - 1];
            bArrA[i4 + 1] = bArr[i6];
            i6 -= 2;
            i4 += 2;
        }
        b(bArr);
        return bArrA;
    }

    public void h() {
        e.a.a.a(1, "VideoRecorderManager", "start thread encoder video!");
        b.C0259b.a.s = true;
        if (d()) {
            e.a.a.a(2, "VideoRecorderManager", "start thread not need video!");
        } else {
            this.m = System.nanoTime();
            j.a.a.a(new Runnable() { // from class: com.tencent.could.huiyansdk.manager.f$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.g();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065 A[EDGE_INSN: B:44:0x0065->B:29:0x0065 BREAK  A[LOOP:0: B:6:0x001a->B:23:0x0048]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f() {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.manager.f.f():void");
    }

    public final void b() {
        HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
        if (huiYanSdkConfigB == null) {
            return;
        }
        this.q = huiYanSdkConfigB.isRecordVideo();
        if (huiYanSdkConfigB.isDeleteVideoCache()) {
            j.a.a.a(new Runnable() { // from class: com.tencent.could.huiyansdk.manager.f$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.e();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.tencent.could.huiyansdk.callback.e eVar) {
        synchronized (this.i) {
            try {
                this.j = true;
                this.i.wait();
            } catch (InterruptedException unused) {
                e.a.a.a(2, "VideoRecorderManager", "wait thread is interrupted!");
            }
            String strA = a(eVar);
            if (!TextUtils.isEmpty(strA) && this.g.equals(strA) && CommonUtils.copyFile(this.g, this.h)) {
                strA = this.h;
            }
            if (eVar != null) {
                eVar.a(true, strA);
            }
            a();
        }
    }

    public final int c() {
        HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
        return (huiYanSdkConfigB != null && huiYanSdkConfigB.isLandMode()) ? 0 : 90;
    }

    public final boolean a(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public void a(int i, int i2, int i3) {
        int i4;
        this.r = false;
        this.b = i;
        this.c = i2;
        if (j.a.a.d()) {
            this.r = true;
            i4 = 704;
        } else {
            i4 = 448;
        }
        this.c = i4;
        if (5 == i3) {
            this.t = true;
        }
        HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
        if (huiYanSdkConfigB != null && huiYanSdkConfigB.isUseBackCamera()) {
            this.s = false;
        }
        this.u = i;
        this.v = i2;
        j.a.a.a(new Runnable() { // from class: com.tencent.could.huiyansdk.manager.f$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f();
            }
        });
    }

    public void c(final com.tencent.could.huiyansdk.callback.e eVar) {
        if (d()) {
            if (eVar != null) {
                eVar.a(false, "");
            }
        } else if (!this.j) {
            j.a.a.a(new Runnable() { // from class: com.tencent.could.huiyansdk.manager.f$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(eVar);
                }
            });
        } else if (eVar != null) {
            eVar.a(false, "");
        }
    }

    public final void b(byte[] bArr, int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = i4 * i;
            i4++;
            for (int i6 = (i4 * i) - 1; i5 < i6; i6--) {
                byte b = bArr[i5];
                bArr[i5] = bArr[i6];
                bArr[i6] = b;
                i5++;
            }
        }
        int i7 = i * i2;
        while (i3 < i2 / 2) {
            int i8 = i3 * i;
            i3++;
            for (int i9 = (i3 * i) - 2; i8 < i9; i9 -= 2) {
                int i10 = i8 + i7;
                byte b2 = bArr[i10];
                int i11 = i9 + i7;
                bArr[i10] = bArr[i11];
                bArr[i11] = b2;
                int i12 = i10 + 1;
                byte b3 = bArr[i12];
                int i13 = i11 + 1;
                bArr[i12] = bArr[i13];
                bArr[i13] = b3;
                i8 += 2;
            }
        }
    }

    public final String a(com.tencent.could.huiyansdk.callback.e eVar) {
        if (d()) {
            e.a.a.a(2, "VideoRecorderManager", "cutVideoTheVideo do not need video");
            return "";
        }
        HuiYanSdkConfig huiYanSdkConfig = j.a.a.b;
        if (huiYanSdkConfig != null && !huiYanSdkConfig.isCutRecordVideo()) {
            return this.g;
        }
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            mediaExtractor.setDataSource(this.g);
            int i = 0;
            while (true) {
                if (i >= mediaExtractor.getTrackCount()) {
                    i = 0;
                    break;
                }
                if (!mediaExtractor.getTrackFormat(i).getString("mime").startsWith("video/")) {
                    i++;
                }
            }
            try {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                mediaExtractor.selectTrack(i);
                long j = trackFormat.getLong("durationUs");
                HuiYanSdkConfig huiYanSdkConfig2 = j.a.a.b;
                long cutVideoDuration = j - ((huiYanSdkConfig2 == null ? ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS : huiYanSdkConfig2.getCutVideoDuration()) * 1000);
                if (cutVideoDuration < 0) {
                    mediaExtractor.release();
                    e.a.a.a(2, "VideoRecorderManager", "use order video!");
                    return this.g;
                }
                mediaExtractor.seekTo(cutVideoDuration, 0);
                if (!trackFormat.containsKey("max-input-size")) {
                    int integer = trackFormat.getInteger("height");
                    if (trackFormat.containsKey("max-height")) {
                        integer = Math.max(integer, trackFormat.getInteger("max-height"));
                    }
                    int integer2 = trackFormat.getInteger("width");
                    if (trackFormat.containsKey("max-width")) {
                        integer2 = Math.max(integer, trackFormat.getInteger("max-width"));
                    }
                    trackFormat.setInteger("max-input-size", ((((integer2 + 15) / 16) * ((integer + 15) / 16)) * 768) / 4);
                }
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(trackFormat.getInteger("max-input-size"));
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                MediaMuxer mediaMuxer = new MediaMuxer(this.h, 0);
                int iAddTrack = mediaMuxer.addTrack(trackFormat);
                mediaMuxer.setOrientationHint(c());
                mediaMuxer.start();
                while (true) {
                    int sampleData = mediaExtractor.readSampleData(byteBufferAllocate, 0);
                    if (sampleData < 0) {
                        break;
                    }
                    int sampleFlags = mediaExtractor.getSampleFlags();
                    bufferInfo.offset = 0;
                    bufferInfo.size = sampleData;
                    bufferInfo.flags = sampleFlags;
                    bufferInfo.presentationTimeUs = mediaExtractor.getSampleTime();
                    mediaMuxer.writeSampleData(iAddTrack, byteBufferAllocate, bufferInfo);
                    mediaExtractor.advance();
                }
                mediaExtractor.unselectTrack(i);
                try {
                    mediaMuxer.stop();
                    mediaMuxer.release();
                } catch (IllegalStateException e) {
                    e eVar2 = e.a.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("cutMediaMuxer.stop(): ");
                    sb.append(e.getLocalizedMessage());
                    eVar2.a(2, "VideoRecorderManager", sb.toString());
                }
                mediaExtractor.release();
                return this.h;
            } catch (IllegalArgumentException unused) {
                mediaExtractor.release();
                if (e.a.a.a) {
                    AiLog.error("VideoRecorderManager", "mediaExtractor.getTrackFormat(sourceVideoTrack) IllegalArgumentException ");
                }
                return this.g;
            }
        } catch (IOException unused2) {
            e.a.a.a(2, "VideoRecorderManager", "Open Video Fail!");
            if (eVar != null) {
                eVar.a(true, "");
            }
            a();
            return null;
        }
    }

    public final void a(byte[] bArr, long j) {
        ByteBuffer[] inputBuffers = this.d.getInputBuffers();
        ByteBuffer[] outputBuffers = this.d.getOutputBuffers();
        int iDequeueInputBuffer = this.d.dequeueInputBuffer(0L);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
            byteBuffer.clear();
            byteBuffer.put(bArr);
            this.d.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, (System.nanoTime() - j) / 1000, 0);
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueOutputBuffer = this.d.dequeueOutputBuffer(bufferInfo, 0L);
        if (iDequeueOutputBuffer == -2) {
            int iAddTrack = this.e.addTrack(this.d.getOutputFormat());
            this.f = iAddTrack;
            if (iAddTrack >= 0) {
                this.e.start();
            }
        }
        while (iDequeueOutputBuffer > 0) {
            ByteBuffer byteBuffer2 = outputBuffers[iDequeueOutputBuffer];
            int i = this.f;
            if (i >= 0) {
                this.e.writeSampleData(i, byteBuffer2, bufferInfo);
            }
            this.d.releaseOutputBuffer(iDequeueOutputBuffer, false);
            iDequeueOutputBuffer = this.d.dequeueOutputBuffer(bufferInfo, 0L);
        }
    }

    public final byte[] a(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr == null) {
            return null;
        }
        int i4 = this.f236o;
        if (i4 == 19) {
            byte[] bArrA = a.C0261a.a.a();
            if (bArrA == null) {
                bArrA = new byte[((i * i2) * 3) / 2];
            }
            int i5 = i * i2;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrA, 0, i5);
            int i6 = i5 / 4;
            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArrA, i5, i6);
            ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(bArrA, i5 + i6, i6);
            byteBufferWrap.put(bArr, 0, i5);
            while (i5 < bArr.length) {
                byteBufferWrap3.put(bArr[i5]);
                byteBufferWrap2.put(bArr[i5 + 1]);
                i5 += 2;
            }
            return bArrA;
        }
        if (i4 != 21) {
            return null;
        }
        byte[] bArrA2 = a.C0261a.a.a();
        if (bArrA2 == null) {
            bArrA2 = new byte[((i * i2) * 3) / 2];
        }
        int i7 = i * i2;
        for (int i8 = 0; i8 < i7; i8++) {
            bArrA2[i8] = bArr[i8];
        }
        int i9 = 0;
        while (true) {
            i3 = i7 / 2;
            if (i9 >= i3) {
                break;
            }
            int i10 = i7 + i9;
            bArrA2[i10 - 1] = bArr[i10];
            i9 += 2;
        }
        for (int i11 = 0; i11 < i3; i11 += 2) {
            int i12 = i7 + i11;
            bArrA2[i12] = bArr[i12 - 1];
        }
        return bArrA2;
    }

    public final byte[] a(byte[] bArr) {
        if (this.r) {
            int i = this.u;
            int i2 = this.v;
            return CommonUtils.clipNV21(bArr, i, i2, (i - 1280) / 2, (i2 + WatchManager.ERROR_SPAY_WATCH_PAY_PROGRESS) / 2, PlatformPlugin.DEFAULT_SYSTEM_UI, 704);
        }
        int i3 = this.u;
        int i4 = this.v;
        return CommonUtils.clipNV21(bArr, i3, i4, (i3 - 640) / 2, (i4 - 448) / 2, 640, 448);
    }

    public final void a() {
        File file = new File(this.g);
        if (file.exists()) {
            file.delete();
        }
    }

    public final boolean d() {
        return (this.q && this.n && !this.p) ? false : true;
    }
}
