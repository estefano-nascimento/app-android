package androidx.camera.core.internal;

import android.graphics.Rect;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CaptureProcessor;
import androidx.camera.core.internal.compat.ImageWriterCompat;
import androidx.core.util.Preconditions;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class YuvToJpegProcessor implements CaptureProcessor {
    private static final Rect IsEnabledMessage = new Rect(0, 0, 0, 0);
    public ImageWriter IsEnabledMessageCompanion;
    private final int ToggleMessageCompanion;
    private final int WakelockPlusApi;
    public final Object FlutterError = new Object();
    public boolean ColorUtils = false;
    public int ColorUtilsCompanion = 0;
    private Rect WakelockPlusApiCompanion = IsEnabledMessage;

    public YuvToJpegProcessor(int i, int i2) {
        this.ToggleMessageCompanion = i;
        this.WakelockPlusApi = i2;
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public final void ColorUtils(Surface surface, int i) {
        Preconditions.IsEnabledMessage(i == 256, "YuvToJpegProcessor only supports JPEG output format.");
        synchronized (this.FlutterError) {
            if (this.ColorUtils) {
                Logger.IsEnabledMessageCompanion();
            } else {
                if (this.IsEnabledMessageCompanion != null) {
                    throw new IllegalStateException("Output surface already set.");
                }
                this.IsEnabledMessageCompanion = ImageWriterCompat.IsEnabledMessage(surface, this.WakelockPlusApi, i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018a  */
    @Override // androidx.camera.core.impl.CaptureProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(androidx.camera.core.impl.ImageProxyBundle r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.internal.YuvToJpegProcessor.IsEnabledMessage(androidx.camera.core.impl.ImageProxyBundle):void");
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public final void ColorUtils(Size size) {
        synchronized (this.FlutterError) {
            this.WakelockPlusApiCompanion = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
    }

    static final class ByteBufferOutputStream extends OutputStream {
        private final ByteBuffer IsEnabledMessageCompanion;

        ByteBufferOutputStream(ByteBuffer byteBuffer) {
            this.IsEnabledMessageCompanion = byteBuffer;
        }

        @Override // java.io.OutputStream
        public final void write(int i) throws IOException {
            if (!this.IsEnabledMessageCompanion.hasRemaining()) {
                throw new EOFException("Output ByteBuffer has no bytes remaining.");
            }
            this.IsEnabledMessageCompanion.put((byte) i);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) throws IOException {
            int i3;
            if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (i2 == 0) {
                return;
            }
            if (this.IsEnabledMessageCompanion.remaining() < i2) {
                throw new EOFException("Output ByteBuffer has insufficient bytes remaining.");
            }
            this.IsEnabledMessageCompanion.put(bArr, i, i2);
        }
    }
}
