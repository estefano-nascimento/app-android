package androidx.content.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
class IterableByteBufferInputStream extends InputStream {
    private byte[] ColorUtils;
    private int ColorUtilsCompanion;
    private int FlutterError;
    private long IsEnabledMessage;
    private ByteBuffer IsEnabledMessageCompanion;
    private Iterator<ByteBuffer> Messages_gKt;
    private boolean ToggleMessage;
    private int ToggleMessageCompanion;
    private int WakelockPlusApiCompanion;

    private void FlutterError(int i) {
        int i2 = this.ColorUtilsCompanion + i;
        this.ColorUtilsCompanion = i2;
        if (i2 == this.IsEnabledMessageCompanion.limit()) {
            this.WakelockPlusApiCompanion++;
            if (this.Messages_gKt.hasNext()) {
                ByteBuffer next = this.Messages_gKt.next();
                this.IsEnabledMessageCompanion = next;
                this.ColorUtilsCompanion = next.position();
                if (this.IsEnabledMessageCompanion.hasArray()) {
                    this.ToggleMessage = true;
                    this.ColorUtils = this.IsEnabledMessageCompanion.array();
                    this.FlutterError = this.IsEnabledMessageCompanion.arrayOffset();
                } else {
                    this.ToggleMessage = false;
                    this.IsEnabledMessage = UnsafeUtil.FlutterError(this.IsEnabledMessageCompanion);
                    this.ColorUtils = null;
                }
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte bColorUtils;
        if (this.WakelockPlusApiCompanion == this.ToggleMessageCompanion) {
            return -1;
        }
        if (this.ToggleMessage) {
            bColorUtils = this.ColorUtils[this.ColorUtilsCompanion + this.FlutterError];
            FlutterError(1);
        } else {
            bColorUtils = UnsafeUtil.ColorUtils(((long) this.ColorUtilsCompanion) + this.IsEnabledMessage);
            FlutterError(1);
        }
        return bColorUtils & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.WakelockPlusApiCompanion == this.ToggleMessageCompanion) {
            return -1;
        }
        int iLimit = this.IsEnabledMessageCompanion.limit();
        int i3 = this.ColorUtilsCompanion;
        int i4 = iLimit - i3;
        if (i2 > i4) {
            i2 = i4;
        }
        if (this.ToggleMessage) {
            System.arraycopy(this.ColorUtils, i3 + this.FlutterError, bArr, i, i2);
            FlutterError(i2);
        } else {
            int iPosition = this.IsEnabledMessageCompanion.position();
            this.IsEnabledMessageCompanion.position(this.ColorUtilsCompanion);
            this.IsEnabledMessageCompanion.get(bArr, i, i2);
            this.IsEnabledMessageCompanion.position(iPosition);
            FlutterError(i2);
        }
        return i2;
    }
}
