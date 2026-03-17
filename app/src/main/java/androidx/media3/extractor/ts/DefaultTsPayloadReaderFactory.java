package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.SignedBytes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.Factory {
    private final int FlutterError;
    private final List<Format> IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public DefaultTsPayloadReaderFactory() {
        this((byte) 0);
    }

    public DefaultTsPayloadReaderFactory(byte b) {
        this(0, ImmutableList.of());
    }

    public DefaultTsPayloadReaderFactory(int i, List<Format> list) {
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = list;
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader.Factory
    public final SparseArray<TsPayloadReader> FlutterError() {
        return new SparseArray<>();
    }

    private List<Format> ColorUtils(TsPayloadReader.EsInfo esInfo) {
        String str;
        int i;
        List<byte[]> listFlutterError;
        if ((this.FlutterError & 32) != 0) {
            return this.IsEnabledMessageCompanion;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(esInfo.ColorUtilsCompanion);
        List<Format> arrayList = this.IsEnabledMessageCompanion;
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i2 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i2 + 1;
            int i3 = bArr[i2] & 255;
            byte[] bArr2 = parsableByteArray.IsEnabledMessage;
            int i4 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i4 + 1;
            int i5 = bArr2[i4] & 255;
            int i6 = parsableByteArray.ColorUtils;
            boolean z = false;
            if (i3 == 134) {
                arrayList = new ArrayList<>();
                byte[] bArr3 = parsableByteArray.IsEnabledMessage;
                int i7 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i7 + 1;
                byte b = bArr3[i7];
                for (int i8 = 0; i8 < (b & Ascii.US); i8++) {
                    String strFlutterError = parsableByteArray.FlutterError(3);
                    byte[] bArr4 = parsableByteArray.IsEnabledMessage;
                    int i9 = parsableByteArray.ColorUtils;
                    parsableByteArray.ColorUtils = i9 + 1;
                    byte b2 = bArr4[i9];
                    boolean z2 = (b2 & 128) != 0;
                    if (z2) {
                        i = b2 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i = 1;
                    }
                    byte[] bArr5 = parsableByteArray.IsEnabledMessage;
                    int i10 = parsableByteArray.ColorUtils;
                    parsableByteArray.ColorUtils = i10 + 1;
                    byte b3 = (byte) (bArr5[i10] & 255);
                    parsableByteArray.IsEnabledMessageCompanion(1);
                    if (z2) {
                        listFlutterError = CodecSpecificDataUtil.FlutterError((b3 & SignedBytes.MAX_POWER_OF_TWO) != 0);
                    } else {
                        listFlutterError = null;
                    }
                    Format.Builder builder = new Format.Builder();
                    builder.IEngagementSignalsCallback = androidx.media3.common.MimeTypes.ArtificialStackFrames(str);
                    builder._BOUNDARY = strFlutterError;
                    builder.IsEnabledMessage = i;
                    builder._CREATION = listFlutterError;
                    arrayList.add(new Format(builder, (byte) 0));
                }
            }
            int i11 = i6 + i5;
            if (i11 >= 0 && i11 <= parsableByteArray.ColorUtilsCompanion) {
                z = true;
            }
            Assertions.ColorUtilsCompanion(z);
            parsableByteArray.ColorUtils = i11;
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    @Override // androidx.media3.extractor.ts.TsPayloadReader.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.media3.extractor.ts.TsPayloadReader FlutterError(int r9, androidx.media3.extractor.ts.TsPayloadReader.EsInfo r10) {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.DefaultTsPayloadReaderFactory.FlutterError(int, androidx.media3.extractor.ts.TsPayloadReader$EsInfo):androidx.media3.extractor.ts.TsPayloadReader");
    }
}
