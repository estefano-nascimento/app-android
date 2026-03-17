package androidx.camera.core.impl.utils;

import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class ExifOutputStream extends FilterOutputStream {
    private static final byte[] IsEnabledMessage = "Exif\u0000\u0000".getBytes(ExifAttribute.IsEnabledMessage);
    private int ColorUtils;
    private final ByteBuffer ColorUtilsCompanion;
    private int FlutterError;
    private final ExifData IsEnabledMessageCompanion;
    private final byte[] Messages_gKt;
    private int ToggleMessage;

    public ExifOutputStream(OutputStream outputStream, ExifData exifData) {
        super(new BufferedOutputStream(outputStream, C.DEFAULT_BUFFER_SEGMENT_SIZE));
        this.Messages_gKt = new byte[1];
        this.ColorUtilsCompanion = ByteBuffer.allocate(4);
        this.ToggleMessage = 0;
        this.IsEnabledMessageCompanion = exifData;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x03b8, code lost:
    
        if (r3 <= 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x03ba, code lost:
    
        r16.out.write(r17, r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x03bf, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:?, code lost:
    
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void write(byte[] r17, int r18, int r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 960
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.ExifOutputStream.write(byte[], int, int):void");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        byte[] bArr = this.Messages_gKt;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    static final class JpegHeader {
        public static boolean IsEnabledMessage(short s) {
            return (s < -64 || s > -49 || s == -60 || s == -56 || s == -52) ? false : true;
        }

        private JpegHeader() {
        }
    }
}
