package org.apache.commons.codec.binary;

import java.util.Arrays;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.EncoderException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseNCodec implements BinaryEncoder, BinaryDecoder {
    private final int ColorUtils;
    protected final byte ColorUtilsCompanion;

    @Deprecated
    protected final byte FlutterError;
    protected final int IsEnabledMessage;
    private final int IsEnabledMessageCompanion;
    private final int WakelockPlusApiCompanion;

    abstract void ColorUtilsCompanion(byte[] bArr, int i, int i2, Context context);

    protected abstract boolean ColorUtilsCompanion(byte b);

    abstract void IsEnabledMessageCompanion(byte[] bArr, int i, int i2, Context context);

    static class Context {
        boolean ColorUtils;
        long ColorUtilsCompanion;
        int FlutterError;
        byte[] IsEnabledMessage;
        int IsEnabledMessageCompanion;
        int ToggleMessage;
        int WakelockPlusApi;
        int WakelockPlusApiCompanion;

        Context() {
        }

        public String toString() {
            return String.format("%s[buffer=%s, currentLinePos=%s, eof=%s, ibitWorkArea=%s, lbitWorkArea=%s, modulus=%s, pos=%s, readPos=%s]", getClass().getSimpleName(), Arrays.toString(this.IsEnabledMessage), Integer.valueOf(this.IsEnabledMessageCompanion), Boolean.valueOf(this.ColorUtils), Integer.valueOf(this.FlutterError), Long.valueOf(this.ColorUtilsCompanion), Integer.valueOf(this.WakelockPlusApiCompanion), Integer.valueOf(this.WakelockPlusApi), Integer.valueOf(this.ToggleMessage));
        }
    }

    protected BaseNCodec(int i, int i2) {
        this(3, 4, i, i2, kotlin.io.encoding.Base64.padSymbol);
    }

    protected BaseNCodec(int i, int i2, int i3, int i4, byte b) {
        this.FlutterError = kotlin.io.encoding.Base64.padSymbol;
        this.WakelockPlusApiCompanion = i;
        this.IsEnabledMessageCompanion = i2;
        this.IsEnabledMessage = (i3 <= 0 || i4 <= 0) ? 0 : (i3 / i2) * i2;
        this.ColorUtils = i4;
        this.ColorUtilsCompanion = kotlin.io.encoding.Base64.padSymbol;
    }

    static boolean FlutterError(Context context) {
        return context.IsEnabledMessage != null;
    }

    static int ColorUtils(Context context) {
        if (context.IsEnabledMessage != null) {
            return context.WakelockPlusApi - context.ToggleMessage;
        }
        return 0;
    }

    protected final byte[] ColorUtilsCompanion(int i, Context context) {
        if (context.IsEnabledMessage != null && context.IsEnabledMessage.length >= context.WakelockPlusApi + i) {
            return context.IsEnabledMessage;
        }
        if (context.IsEnabledMessage == null) {
            context.IsEnabledMessage = new byte[8192];
            context.WakelockPlusApi = 0;
            context.ToggleMessage = 0;
        } else {
            byte[] bArr = new byte[context.IsEnabledMessage.length * 2];
            System.arraycopy(context.IsEnabledMessage, 0, bArr, 0, context.IsEnabledMessage.length);
            context.IsEnabledMessage = bArr;
        }
        return context.IsEnabledMessage;
    }

    static int ColorUtils(byte[] bArr, int i, int i2, Context context) {
        if (context.IsEnabledMessage == null) {
            return context.ColorUtils ? -1 : 0;
        }
        int iMin = Math.min(context.IsEnabledMessage != null ? context.WakelockPlusApi - context.ToggleMessage : 0, i2);
        System.arraycopy(context.IsEnabledMessage, context.ToggleMessage, bArr, i, iMin);
        context.ToggleMessage += iMin;
        if (context.ToggleMessage >= context.WakelockPlusApi) {
            context.IsEnabledMessage = null;
        }
        return iMin;
    }

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (!(obj instanceof byte[])) {
            throw new EncoderException("Parameter supplied to Base-N encode is not a byte[]");
        }
        return ColorUtils((byte[]) obj);
    }

    public final byte[] FlutterError(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Context context = new Context();
        ColorUtilsCompanion(bArr, 0, bArr.length, context);
        ColorUtilsCompanion(bArr, 0, -1, context);
        int i = context.WakelockPlusApi;
        byte[] bArr2 = new byte[i];
        ColorUtils(bArr2, 0, i, context);
        return bArr2;
    }

    public final byte[] ColorUtils(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Context context = new Context();
        IsEnabledMessageCompanion(bArr, 0, bArr.length, context);
        IsEnabledMessageCompanion(bArr, 0, -1, context);
        int i = context.WakelockPlusApi - context.ToggleMessage;
        byte[] bArr2 = new byte[i];
        ColorUtils(bArr2, 0, i, context);
        return bArr2;
    }

    protected final boolean IsEnabledMessage(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b : bArr) {
            if (this.ColorUtilsCompanion == b || ColorUtilsCompanion(b)) {
                return true;
            }
        }
        return false;
    }

    public final long ColorUtilsCompanion(byte[] bArr) {
        int length = bArr.length;
        long j = ((long) (((length + r0) - 1) / this.WakelockPlusApiCompanion)) * ((long) this.IsEnabledMessageCompanion);
        int i = this.IsEnabledMessage;
        if (i <= 0) {
            return j;
        }
        long j2 = i;
        return j + ((((j2 + j) - 1) / j2) * ((long) this.ColorUtils));
    }
}
