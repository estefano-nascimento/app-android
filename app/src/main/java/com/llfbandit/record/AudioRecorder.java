package com.llfbandit.record;

import android.media.AudioRecord;
import android.os.SystemClock;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class AudioRecorder implements RecorderBase {
    private String IsEnabledMessageCompanion;
    private final AtomicBoolean IsEnabledMessage = new AtomicBoolean(false);
    private final AtomicBoolean ColorUtilsCompanion = new AtomicBoolean(false);
    private final AtomicInteger FlutterError = new AtomicInteger(-160);
    private AudioRecord WakelockPlusApi = null;
    private RecordDataWriter WakelockPlusApiCompanion = null;
    private double ColorUtils = -100.0d;

    @Override // com.llfbandit.record.RecorderBase
    public final void ColorUtilsCompanion(String str, String str2, int i, int i2, int i3) throws Exception {
        ToggleMessage();
        this.IsEnabledMessageCompanion = str;
        Integer numIsEnabledMessage = IsEnabledMessage(str2);
        if (numIsEnabledMessage == null) {
            numIsEnabledMessage = 2;
        }
        int iMin = Math.min(2, Math.max(1, i3));
        int i4 = iMin == 1 ? 16 : 12;
        int minBufferSize = AudioRecord.getMinBufferSize(i2, i4, numIsEnabledMessage.intValue()) * 2;
        try {
            this.WakelockPlusApi = new AudioRecord(0, i2, i4, numIsEnabledMessage.intValue(), minBufferSize);
            this.IsEnabledMessage.set(true);
            this.WakelockPlusApiCompanion = new RecordDataWriter(str, str2, i2, minBufferSize, (short) iMin, numIsEnabledMessage.intValue() == 2 ? (short) 16 : (short) 8);
            new Thread(this.WakelockPlusApiCompanion).start();
            this.WakelockPlusApi.startRecording();
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new Exception(e);
        }
    }

    @Override // com.llfbandit.record.RecorderBase
    public final String ToggleMessageCompanion() {
        ToggleMessage();
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.llfbandit.record.RecorderBase
    public final void ColorUtilsCompanion() {
        this.ColorUtilsCompanion.set(true);
    }

    @Override // com.llfbandit.record.RecorderBase
    public final void WakelockPlusApi() {
        this.ColorUtilsCompanion.set(false);
    }

    @Override // com.llfbandit.record.RecorderBase
    public final boolean IsEnabledMessageCompanion() {
        return this.IsEnabledMessage.get();
    }

    @Override // com.llfbandit.record.RecorderBase
    public final boolean FlutterError() {
        return this.ColorUtilsCompanion.get();
    }

    @Override // com.llfbandit.record.RecorderBase
    public final Map<String, Object> IsEnabledMessage() {
        HashMap map = new HashMap();
        double d = this.FlutterError.get();
        if (d > this.ColorUtils) {
            this.ColorUtils = d;
        }
        map.put("current", Double.valueOf(d));
        map.put("max", Double.valueOf(this.ColorUtils));
        return map;
    }

    @Override // com.llfbandit.record.RecorderBase
    public final boolean ColorUtils(String str) {
        return IsEnabledMessage(str) != null;
    }

    @Override // com.llfbandit.record.RecorderBase
    public final void ColorUtils() {
        ToggleMessage();
    }

    private void ToggleMessage() {
        if (this.WakelockPlusApi != null) {
            try {
                if (this.IsEnabledMessage.get() || this.ColorUtilsCompanion.get()) {
                    this.IsEnabledMessage.set(false);
                    this.ColorUtilsCompanion.set(false);
                    Messages_gKt();
                    this.WakelockPlusApi.stop();
                }
            } catch (IllegalStateException unused) {
            } catch (Throwable th) {
                this.WakelockPlusApi.release();
                this.WakelockPlusApi = null;
                throw th;
            }
            this.WakelockPlusApi.release();
            this.WakelockPlusApi = null;
        }
        this.IsEnabledMessage.set(false);
        this.ColorUtilsCompanion.set(false);
        this.FlutterError.set(-100);
        this.ColorUtils = -100.0d;
        Messages_gKt();
    }

    private void Messages_gKt() {
        RecordDataWriter recordDataWriter = this.WakelockPlusApiCompanion;
        if (recordDataWriter != null) {
            try {
                try {
                    recordDataWriter.IsEnabledMessage.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } finally {
                this.WakelockPlusApiCompanion = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Integer IsEnabledMessage(java.lang.String r4) {
        /*
            r4.hashCode()
            int r0 = r4.hashCode()
            r1 = -1537650642(0xffffffffa459502e, float:-4.712229E-17)
            r2 = 1
            r3 = 2
            if (r0 == r1) goto L2d
            r1 = -742087249(0xffffffffd3c4a5af, float:-1.6891866E12)
            if (r0 == r1) goto L23
            r1 = 117484(0x1caec, float:1.6463E-40)
            if (r0 == r1) goto L19
            goto L37
        L19:
            java.lang.String r0 = "wav"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L37
            r4 = r3
            goto L38
        L23:
            java.lang.String r0 = "pcm8bit"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L37
            r4 = r2
            goto L38
        L2d:
            java.lang.String r0 = "pcm16bit"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L37
            r4 = 0
            goto L38
        L37:
            r4 = -1
        L38:
            if (r4 == 0) goto L46
            if (r4 == r2) goto L40
            if (r4 == r3) goto L46
            r4 = 0
            return r4
        L40:
            r4 = 3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L46:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.llfbandit.record.AudioRecorder.IsEnabledMessage(java.lang.String):java.lang.Integer");
    }

    class RecordDataWriter implements Runnable {
        final String ColorUtils;
        final int ColorUtilsCompanion;
        final short FlutterError;
        final short IsEnabledMessageCompanion;
        final String ToggleMessage;
        final int ToggleMessageCompanion;
        private int WakelockPlusApi = 0;
        CountDownLatch IsEnabledMessage = new CountDownLatch(1);

        RecordDataWriter(String str, String str2, int i, int i2, short s, short s2) {
            this.ToggleMessage = str;
            this.ColorUtils = str2;
            this.ToggleMessageCompanion = i;
            this.ColorUtilsCompanion = i2;
            this.FlutterError = s;
            this.IsEnabledMessageCompanion = s2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.ToggleMessage, "rw");
                    try {
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.ColorUtilsCompanion);
                        randomAccessFile.setLength(0L);
                        if (this.ColorUtils.equals("wav")) {
                            IsEnabledMessage(randomAccessFile);
                        }
                        while (AudioRecorder.this.IsEnabledMessage.get()) {
                            while (AudioRecorder.this.ColorUtilsCompanion.get()) {
                                SystemClock.sleep(100L);
                            }
                            if (AudioRecorder.this.IsEnabledMessage.get()) {
                                byteBufferAllocateDirect.clear();
                                int i = AudioRecorder.this.WakelockPlusApi.read(byteBufferAllocateDirect, this.ColorUtilsCompanion);
                                if (i < 0) {
                                    StringBuilder sb = new StringBuilder("Reading of audio buffer failed: ");
                                    if (i == -6) {
                                        sb.append("AudioRecord.ERROR_DEAD_OBJECT");
                                    } else if (i == -3) {
                                        sb.append("AudioRecord.ERROR_INVALID_OPERATION");
                                    } else if (i == -2) {
                                        sb.append("AudioRecord.ERROR_BAD_VALUE");
                                    } else if (i == -1) {
                                        sb.append("AudioRecord.ERROR");
                                    } else {
                                        sb.append("Unknown (");
                                        sb.append(i);
                                        sb.append(")");
                                    }
                                    throw new RuntimeException(sb.toString());
                                }
                                if (i > 0) {
                                    this.WakelockPlusApi += i;
                                    byte[] bArrArray = byteBufferAllocateDirect.array();
                                    int i2 = 0;
                                    for (int i3 = 0; i3 < i / 2; i3++) {
                                        int i4 = i3 * 2;
                                        int iAbs = Math.abs((bArrArray[i4 + 1] << 8) | bArrArray[i4]);
                                        if (iAbs > i2) {
                                            i2 = iAbs;
                                        }
                                    }
                                    AudioRecorder.this.FlutterError.set((int) (Math.log10(((double) i2) / 32768.0d) * 20.0d));
                                    randomAccessFile.write(bArrArray, 0, i);
                                }
                            }
                        }
                        if (this.ColorUtils.equals("wav")) {
                            IsEnabledMessage(randomAccessFile);
                        }
                        randomAccessFile.close();
                    } catch (Throwable th) {
                        try {
                            randomAccessFile.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    throw new RuntimeException("Writing of recorded audio failed", e);
                }
            } finally {
                this.IsEnabledMessage.countDown();
            }
        }

        private void IsEnabledMessage(RandomAccessFile randomAccessFile) throws IOException {
            randomAccessFile.seek(0L);
            randomAccessFile.writeBytes("RIFF");
            randomAccessFile.writeInt(Integer.reverseBytes(this.WakelockPlusApi + 36));
            randomAccessFile.writeBytes("WAVE");
            randomAccessFile.writeBytes("fmt ");
            randomAccessFile.writeInt(Integer.reverseBytes(16));
            randomAccessFile.writeShort(Short.reverseBytes((short) 1));
            randomAccessFile.writeShort(Short.reverseBytes(this.FlutterError));
            randomAccessFile.writeInt(Integer.reverseBytes(this.ToggleMessageCompanion));
            randomAccessFile.writeInt(Integer.reverseBytes(((this.ToggleMessageCompanion * this.FlutterError) * this.IsEnabledMessageCompanion) / 8));
            randomAccessFile.writeShort(Short.reverseBytes((short) ((this.FlutterError * this.IsEnabledMessageCompanion) / 8)));
            randomAccessFile.writeShort(Short.reverseBytes(this.IsEnabledMessageCompanion));
            randomAccessFile.writeBytes("data");
            randomAccessFile.writeInt(Integer.reverseBytes(this.WakelockPlusApi));
        }
    }
}
