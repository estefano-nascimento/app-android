package androidx.media3.decoder;

import androidx.media3.common.Format;
import androidx.media3.common.MediaLibraryInfo;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public class DecoderInputBuffer extends Buffer {
    public final CryptoInfo ColorUtils;
    public Format ColorUtilsCompanion;
    public ByteBuffer FlutterError;
    public ByteBuffer IsEnabledMessageCompanion;
    public long ToggleMessage;
    public boolean ToggleMessageCompanion;
    private final int WakelockPlusApi;
    private final int WakelockPlusApiCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface BufferReplacementMode {
    }

    static {
        MediaLibraryInfo.FlutterError("media3.decoder");
    }

    public static final class InsufficientCapacityException extends IllegalStateException {
        public final int ColorUtils;
        public final int ColorUtilsCompanion;

        public InsufficientCapacityException(int i, int i2) {
            StringBuilder sb = new StringBuilder("Buffer too small (");
            sb.append(i);
            sb.append(" < ");
            sb.append(i2);
            sb.append(")");
            super(sb.toString());
            this.ColorUtilsCompanion = i;
            this.ColorUtils = i2;
        }
    }

    public static DecoderInputBuffer ColorUtilsCompanion() {
        return new DecoderInputBuffer(0);
    }

    public DecoderInputBuffer(int i) {
        this(i, (byte) 0);
    }

    private DecoderInputBuffer(int i, byte b) {
        this.ColorUtils = new CryptoInfo();
        this.WakelockPlusApi = i;
        this.WakelockPlusApiCompanion = 0;
    }

    @EnsuresNonNull
    public final void ColorUtilsCompanion(int i) {
        int i2 = i + this.WakelockPlusApiCompanion;
        ByteBuffer byteBuffer = this.IsEnabledMessageCompanion;
        if (byteBuffer == null) {
            this.IsEnabledMessageCompanion = ColorUtils(i2);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (iCapacity >= i3) {
            this.IsEnabledMessageCompanion = byteBuffer;
            return;
        }
        ByteBuffer byteBufferColorUtils = ColorUtils(i3);
        byteBufferColorUtils.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferColorUtils.put(byteBuffer);
        }
        this.IsEnabledMessageCompanion = byteBufferColorUtils;
    }

    @Override // androidx.media3.decoder.Buffer
    public void FlutterError() {
        super.FlutterError();
        ByteBuffer byteBuffer = this.IsEnabledMessageCompanion;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.FlutterError;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.ToggleMessageCompanion = false;
    }

    private ByteBuffer ColorUtils(int i) {
        int i2 = this.WakelockPlusApi;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.IsEnabledMessageCompanion;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i);
    }

    public final boolean IsEnabledMessageCompanion() {
        return (this.IsEnabledMessage & 1073741824) == 1073741824;
    }
}
