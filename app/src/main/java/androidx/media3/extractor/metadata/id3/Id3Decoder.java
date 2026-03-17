package androidx.media3.extractor.metadata.id3;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.SignedBytes;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class Id3Decoder extends SimpleMetadataDecoder {
    public static final FramePredicate IsEnabledMessage = new FramePredicate() { // from class: androidx.media3.extractor.metadata.id3.Id3Decoder$$ExternalSyntheticLambda0
        @Override // androidx.media3.extractor.metadata.id3.Id3Decoder.FramePredicate
        public final boolean IsEnabledMessage(int i, int i2, int i3, int i4, int i5) {
            return Id3Decoder.IsEnabledMessageCompanion();
        }
    };
    private final FramePredicate ColorUtils;

    public interface FramePredicate {
        boolean IsEnabledMessage(int i, int i2, int i3, int i4, int i5);
    }

    static /* synthetic */ boolean IsEnabledMessageCompanion() {
        return false;
    }

    public Id3Decoder() {
        this(null);
    }

    public Id3Decoder(FramePredicate framePredicate) {
        this.ColorUtils = framePredicate;
    }

    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    public final Metadata FlutterError(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        return FlutterError(byteBuffer.array(), byteBuffer.limit());
    }

    public final Metadata FlutterError(byte[] bArr, int i) throws Throwable {
        ArrayList arrayList = new ArrayList();
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr, i);
        Id3Header id3HeaderFlutterError = FlutterError(parsableByteArray);
        if (id3HeaderFlutterError == null) {
            return null;
        }
        int i2 = parsableByteArray.ColorUtils;
        int i3 = id3HeaderFlutterError.IsEnabledMessageCompanion == 2 ? 6 : 10;
        int iColorUtilsCompanion = id3HeaderFlutterError.ColorUtilsCompanion;
        if (id3HeaderFlutterError.FlutterError) {
            iColorUtilsCompanion = ColorUtilsCompanion(parsableByteArray, id3HeaderFlutterError.ColorUtilsCompanion);
        }
        int i4 = i2 + iColorUtilsCompanion;
        boolean z = true;
        Assertions.ColorUtilsCompanion(i4 >= 0 && i4 <= parsableByteArray.IsEnabledMessage.length);
        parsableByteArray.ColorUtilsCompanion = i4;
        if (IsEnabledMessage(parsableByteArray, id3HeaderFlutterError.IsEnabledMessageCompanion, i3, false)) {
            z = false;
        } else if (id3HeaderFlutterError.IsEnabledMessageCompanion != 4 || !IsEnabledMessage(parsableByteArray, 4, i3, true)) {
            StringBuilder sb = new StringBuilder("Failed to validate ID3 tag with majorVersion=");
            sb.append(id3HeaderFlutterError.IsEnabledMessageCompanion);
            Log.ColorUtils("Id3Decoder", sb.toString());
            return null;
        }
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils >= i3) {
            Id3Frame id3FrameFlutterError = FlutterError(id3HeaderFlutterError.IsEnabledMessageCompanion, parsableByteArray, z, i3, this.ColorUtils);
            if (id3FrameFlutterError != null) {
                arrayList.add(id3FrameFlutterError);
            }
        }
        return new Metadata(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x03f6 A[Catch: all -> 0x048d, Exception -> 0x0490, OutOfMemoryError -> 0x0493, TRY_ENTER, TryCatch #25 {all -> 0x048d, blocks: (B:236:0x0318, B:261:0x0353, B:264:0x035b, B:271:0x036f, B:273:0x0373, B:275:0x037a, B:274:0x0376, B:303:0x03c6, B:321:0x03f8, B:341:0x0460, B:347:0x0479, B:349:0x047d, B:351:0x0484, B:350:0x0480, B:335:0x0436, B:320:0x03f6), top: B:570:0x02ce }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0403 A[Catch: all -> 0x03e6, Exception -> 0x03ea, OutOfMemoryError -> 0x03f4, TRY_ENTER, TryCatch #25 {Exception -> 0x03ea, OutOfMemoryError -> 0x03f4, all -> 0x03e6, blocks: (B:310:0x03dd, B:324:0x0403, B:330:0x042d, B:338:0x044b, B:311:0x03e0, B:312:0x03e3), top: B:581:0x03d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x047d A[Catch: all -> 0x048d, Exception -> 0x0490, OutOfMemoryError -> 0x0493, TryCatch #25 {all -> 0x048d, blocks: (B:236:0x0318, B:261:0x0353, B:264:0x035b, B:271:0x036f, B:273:0x0373, B:275:0x037a, B:274:0x0376, B:303:0x03c6, B:321:0x03f8, B:341:0x0460, B:347:0x0479, B:349:0x047d, B:351:0x0484, B:350:0x0480, B:335:0x0436, B:320:0x03f6), top: B:570:0x02ce }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0480 A[Catch: all -> 0x048d, Exception -> 0x0490, OutOfMemoryError -> 0x0493, TryCatch #25 {all -> 0x048d, blocks: (B:236:0x0318, B:261:0x0353, B:264:0x035b, B:271:0x036f, B:273:0x0373, B:275:0x037a, B:274:0x0376, B:303:0x03c6, B:321:0x03f8, B:341:0x0460, B:347:0x0479, B:349:0x047d, B:351:0x0484, B:350:0x0480, B:335:0x0436, B:320:0x03f6), top: B:570:0x02ce }] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x07a0  */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v11 */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v20 */
    /* JADX WARN: Type inference failed for: r23v21 */
    /* JADX WARN: Type inference failed for: r23v22 */
    /* JADX WARN: Type inference failed for: r23v23 */
    /* JADX WARN: Type inference failed for: r23v24 */
    /* JADX WARN: Type inference failed for: r23v25 */
    /* JADX WARN: Type inference failed for: r23v26 */
    /* JADX WARN: Type inference failed for: r23v27 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v30 */
    /* JADX WARN: Type inference failed for: r23v31 */
    /* JADX WARN: Type inference failed for: r23v32 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r6v63 */
    /* JADX WARN: Type inference failed for: r6v64 */
    /* JADX WARN: Type inference failed for: r6v65, types: [int] */
    /* JADX WARN: Type inference failed for: r6v66 */
    /* JADX WARN: Type inference failed for: r6v72 */
    /* JADX WARN: Type inference failed for: r6v73 */
    /* JADX WARN: Type inference failed for: r6v74 */
    /* JADX WARN: Type inference failed for: r6v75 */
    /* JADX WARN: Type inference failed for: r6v76 */
    /* JADX WARN: Type inference failed for: r6v77 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.media3.extractor.metadata.id3.Id3Frame FlutterError(int r34, androidx.media3.common.util.ParsableByteArray r35, boolean r36, int r37, androidx.media3.extractor.metadata.id3.Id3Decoder.FramePredicate r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1961
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.metadata.id3.Id3Decoder.FlutterError(int, androidx.media3.common.util.ParsableByteArray, boolean, int, androidx.media3.extractor.metadata.id3.Id3Decoder$FramePredicate):androidx.media3.extractor.metadata.id3.Id3Frame");
    }

    private static ImmutableList<String> FlutterError(byte[] bArr, int i, int i2) {
        Charset charset;
        if (i2 >= bArr.length) {
            return ImmutableList.of("");
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        int iIsEnabledMessage = IsEnabledMessage(bArr, i2, i);
        while (i2 < iIsEnabledMessage) {
            int i3 = iIsEnabledMessage - i2;
            int i4 = 2;
            if (i == 1) {
                charset = Charsets.UTF_16;
            } else if (i == 2) {
                charset = Charsets.UTF_16BE;
            } else if (i == 3) {
                charset = Charsets.UTF_8;
            } else {
                charset = Charsets.ISO_8859_1;
            }
            builder.add(new String(bArr, i2, i3, charset));
            if (i == 0 || i == 3) {
                i4 = 1;
            }
            i2 = i4 + iIsEnabledMessage;
            iIsEnabledMessage = IsEnabledMessage(bArr, i2, i);
        }
        ImmutableList<String> immutableListBuild = builder.build();
        return immutableListBuild.isEmpty() ? ImmutableList.of("") : immutableListBuild;
    }

    private static String FlutterError(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    static final class Id3Header {
        private final int ColorUtilsCompanion;
        private final boolean FlutterError;
        private final int IsEnabledMessageCompanion;

        public Id3Header(int i, boolean z, int i2) {
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = z;
            this.ColorUtilsCompanion = i2;
        }
    }

    private static Id3Header FlutterError(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils < 10) {
            Log.ColorUtils("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iCoroutineDebuggingKt = parsableByteArray.CoroutineDebuggingKt();
        boolean z = false;
        if (iCoroutineDebuggingKt != 4801587) {
            StringBuilder sb = new StringBuilder("Unexpected first three bytes of ID3 tag header: 0x");
            sb.append(String.format("%06X", Integer.valueOf(iCoroutineDebuggingKt)));
            Log.ColorUtils("Id3Decoder", sb.toString());
            return null;
        }
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        int i2 = bArr[i] & 255;
        parsableByteArray.IsEnabledMessageCompanion(1);
        byte[] bArr2 = parsableByteArray.IsEnabledMessage;
        int i3 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i3 + 1;
        byte b = bArr2[i3];
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = parsableByteArray.WakelockPlusApiCompanionExternalSyntheticLambda0();
        if (i2 == 2) {
            if ((b & SignedBytes.MAX_POWER_OF_TWO) != 0) {
                Log.ColorUtils("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (i2 == 3) {
            if ((b & SignedBytes.MAX_POWER_OF_TWO) != 0) {
                int iFlutterError = parsableByteArray.FlutterError();
                parsableByteArray.IsEnabledMessageCompanion(iFlutterError);
                iWakelockPlusApiCompanionExternalSyntheticLambda0 -= iFlutterError + 4;
            }
        } else {
            if (i2 != 4) {
                StringBuilder sb2 = new StringBuilder("Skipped ID3 tag with unsupported majorVersion=");
                sb2.append(i2);
                Log.ColorUtils("Id3Decoder", sb2.toString());
                return null;
            }
            if ((b & SignedBytes.MAX_POWER_OF_TWO) != 0) {
                int iWakelockPlusApiCompanionExternalSyntheticLambda02 = parsableByteArray.WakelockPlusApiCompanionExternalSyntheticLambda0();
                parsableByteArray.IsEnabledMessageCompanion(iWakelockPlusApiCompanionExternalSyntheticLambda02 - 4);
                iWakelockPlusApiCompanionExternalSyntheticLambda0 -= iWakelockPlusApiCompanionExternalSyntheticLambda02;
            }
            if ((b & 16) != 0) {
                iWakelockPlusApiCompanionExternalSyntheticLambda0 -= 10;
            }
        }
        if (i2 < 4 && (b & 128) != 0) {
            z = true;
        }
        return new Id3Header(i2, z, iWakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    private static int ColorUtilsCompanion(ParsableByteArray parsableByteArray, int i) {
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i2 = parsableByteArray.ColorUtils;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0056 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008c A[PHI: r5
      0x008c: PHI (r5v18 int) = (r5v7 int), (r5v21 int) binds: [B:49:0x0099, B:41:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c A[PHI: r5
      0x009c: PHI (r5v9 int) = (r5v7 int), (r5v21 int) binds: [B:49:0x0099, B:41:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean IsEnabledMessage(androidx.media3.common.util.ParsableByteArray r20, int r21, int r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.metadata.id3.Id3Decoder.IsEnabledMessage(androidx.media3.common.util.ParsableByteArray, int, int, boolean):boolean");
    }

    private static int IsEnabledMessage(byte[] bArr, int i, int i2) {
        int length = i;
        while (true) {
            if (length < bArr.length) {
                if (bArr[length] == 0) {
                    break;
                }
                length++;
            } else {
                length = bArr.length;
                break;
            }
        }
        if (i2 == 0 || i2 == 3) {
            return length;
        }
        while (length < bArr.length - 1) {
            if ((length - i) % 2 != 0 || bArr[length + 1] != 0) {
                while (true) {
                    length++;
                    if (length < bArr.length) {
                        if (bArr[length] == 0) {
                            break;
                        }
                    } else {
                        length = bArr.length;
                        break;
                    }
                }
            } else {
                return length;
            }
        }
        return bArr.length;
    }
}
