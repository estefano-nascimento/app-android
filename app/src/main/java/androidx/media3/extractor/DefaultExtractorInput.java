package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultExtractorInput implements ExtractorInput {
    private int ColorUtils;
    private final DataReader FlutterError;
    private long IsEnabledMessage;
    public int IsEnabledMessageCompanion;
    private final long Messages_gKt;
    private byte[] ColorUtilsCompanion = new byte[C.DEFAULT_BUFFER_SEGMENT_SIZE];
    private final byte[] ToggleMessageCompanion = new byte[4096];

    static {
        MediaLibraryInfo.FlutterError("media3.extractor");
    }

    public DefaultExtractorInput(DataReader dataReader, long j, long j2) {
        this.FlutterError = dataReader;
        this.IsEnabledMessage = j;
        this.Messages_gKt = j2;
    }

    @Override // androidx.media3.extractor.ExtractorInput, androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        int iColorUtils = ColorUtils(bArr, i, i2);
        if (iColorUtils == 0) {
            iColorUtils = ColorUtilsCompanion(bArr, i, i2, 0, true);
        }
        if (iColorUtils != -1) {
            this.IsEnabledMessage += (long) iColorUtils;
        }
        return iColorUtils;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final boolean ColorUtilsCompanion(byte[] bArr, int i, int i2, boolean z) throws IOException {
        int iColorUtils = ColorUtils(bArr, i, i2);
        while (iColorUtils < i2 && iColorUtils != -1) {
            iColorUtils = ColorUtilsCompanion(bArr, i, i2, iColorUtils, z);
        }
        if (iColorUtils != -1) {
            this.IsEnabledMessage += (long) iColorUtils;
        }
        return iColorUtils != -1;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final void IsEnabledMessage(byte[] bArr, int i, int i2) throws IOException {
        ColorUtilsCompanion(bArr, i, i2, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final int FlutterError(int i) throws IOException {
        int iMin = Math.min(this.ColorUtils, i);
        ColorUtils(iMin);
        if (iMin == 0) {
            byte[] bArr = this.ToggleMessageCompanion;
            iMin = ColorUtilsCompanion(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        if (iMin != -1) {
            this.IsEnabledMessage += (long) iMin;
        }
        return iMin;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final int FlutterError(byte[] bArr, int i, int i2) throws IOException {
        int iMin;
        ColorUtilsCompanion(i2);
        int i3 = this.ColorUtils;
        int i4 = this.IsEnabledMessageCompanion;
        int i5 = i3 - i4;
        if (i5 == 0) {
            iMin = ColorUtilsCompanion(this.ColorUtilsCompanion, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.ColorUtils += iMin;
        } else {
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, bArr, i, iMin);
        this.IsEnabledMessageCompanion += iMin;
        return iMin;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final boolean ColorUtils(byte[] bArr, int i, int i2, boolean z) throws IOException {
        if (!FlutterError(i2, z)) {
            return false;
        }
        System.arraycopy(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion - i2, bArr, i, i2);
        return true;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2) throws IOException {
        ColorUtils(bArr, i, i2, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final boolean FlutterError(int i, boolean z) throws IOException {
        ColorUtilsCompanion(i);
        int iColorUtilsCompanion = this.ColorUtils - this.IsEnabledMessageCompanion;
        while (iColorUtilsCompanion < i) {
            iColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, i, iColorUtilsCompanion, z);
            if (iColorUtilsCompanion == -1) {
                return false;
            }
            this.ColorUtils = this.IsEnabledMessageCompanion + iColorUtilsCompanion;
        }
        this.IsEnabledMessageCompanion += i;
        return true;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final void IsEnabledMessage(int i) throws IOException {
        FlutterError(i, false);
    }

    private void ColorUtilsCompanion(int i) {
        int i2 = this.IsEnabledMessageCompanion + i;
        byte[] bArr = this.ColorUtilsCompanion;
        if (i2 > bArr.length) {
            this.ColorUtilsCompanion = Arrays.copyOf(this.ColorUtilsCompanion, Util.IsEnabledMessage(bArr.length * 2, C.DEFAULT_BUFFER_SEGMENT_SIZE + i2, i2 + 524288));
        }
    }

    private int ColorUtils(byte[] bArr, int i, int i2) {
        int i3 = this.ColorUtils;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.ColorUtilsCompanion, 0, bArr, i, iMin);
        ColorUtils(iMin);
        return iMin;
    }

    private void ColorUtils(int i) {
        int i2 = this.ColorUtils - i;
        this.ColorUtils = i2;
        this.IsEnabledMessageCompanion = 0;
        byte[] bArr = this.ColorUtilsCompanion;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[C.DEFAULT_BUFFER_SEGMENT_SIZE + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.ColorUtilsCompanion = bArr2;
    }

    private int ColorUtilsCompanion(byte[] bArr, int i, int i2, int i3, boolean z) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(bArr, i + i3, i2 - i3);
        if (iColorUtilsCompanion != -1) {
            return i3 + iColorUtilsCompanion;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final void IsEnabledMessageCompanion(int i) throws IOException {
        int iMin = Math.min(this.ColorUtils, i);
        ColorUtils(iMin);
        int iColorUtilsCompanion = iMin;
        while (iColorUtilsCompanion < i && iColorUtilsCompanion != -1) {
            iColorUtilsCompanion = ColorUtilsCompanion(this.ToggleMessageCompanion, -iColorUtilsCompanion, Math.min(i, this.ToggleMessageCompanion.length + iColorUtilsCompanion), iColorUtilsCompanion, false);
        }
        if (iColorUtilsCompanion != -1) {
            this.IsEnabledMessage += (long) iColorUtilsCompanion;
        }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final void IsEnabledMessageCompanion() {
        this.IsEnabledMessageCompanion = 0;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final long ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final long FlutterError() {
        return this.IsEnabledMessage + ((long) this.IsEnabledMessageCompanion);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final long ColorUtils() {
        return this.Messages_gKt;
    }
}
