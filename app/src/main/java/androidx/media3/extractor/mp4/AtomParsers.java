package androidx.media3.extractor.mp4;

import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4LocationData;
import androidx.media3.container.Mp4TimestampData;
import androidx.media3.extractor.ExtractorUtil;
import androidx.media3.extractor.mp4.Atom;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
final class AtomParsers {
    private static final byte[] IsEnabledMessageCompanion = Util.IsEnabledMessage("OpusHead");

    interface SampleSizeBox {
        int ColorUtilsCompanion();

        int IsEnabledMessage();

        int IsEnabledMessageCompanion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02ac A[ADDED_TO_REGION, LOOP:10: B:107:0x02ac->B:111:0x02b6, LOOP_START, PHI: r16
      0x02ac: PHI (r16v4 int) = (r16v3 int), (r16v5 int) binds: [B:106:0x02aa, B:111:0x02b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<androidx.media3.extractor.mp4.TrackSampleTable> FlutterError(androidx.media3.extractor.mp4.Atom.ContainerAtom r42, androidx.media3.extractor.GaplessInfoHolder r43, long r44, androidx.media3.common.DrmInitData r46, boolean r47, boolean r48, com.google.common.base.Function<androidx.media3.extractor.mp4.Track, androidx.media3.extractor.mp4.Track> r49) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instruction units count: 1518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mp4.AtomParsers.FlutterError(androidx.media3.extractor.mp4.Atom$ContainerAtom, androidx.media3.extractor.GaplessInfoHolder, long, androidx.media3.common.DrmInitData, boolean, boolean, com.google.common.base.Function):java.util.List");
    }

    public static Metadata ColorUtils(Atom.LeafAtom leafAtom) {
        Metadata metadataIsEnabledMessageCompanion;
        Metadata metadata;
        ParsableByteArray parsableByteArray = leafAtom.FlutterError;
        Assertions.ColorUtilsCompanion(8 <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = 8;
        Metadata metadata2 = new Metadata(new Metadata.Entry[0]);
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils >= 8) {
            int i = parsableByteArray.ColorUtils;
            int iFlutterError = parsableByteArray.FlutterError();
            int iFlutterError2 = parsableByteArray.FlutterError();
            if (iFlutterError2 == 1835365473) {
                Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray.ColorUtilsCompanion);
                parsableByteArray.ColorUtils = i;
                int i2 = i + iFlutterError;
                parsableByteArray.IsEnabledMessageCompanion(8);
                ColorUtilsCompanion(parsableByteArray);
                while (true) {
                    metadata = null;
                    if (parsableByteArray.ColorUtils >= i2) {
                        break;
                    }
                    int i3 = parsableByteArray.ColorUtils;
                    int iFlutterError3 = parsableByteArray.FlutterError();
                    if (parsableByteArray.FlutterError() == 1768715124) {
                        Assertions.ColorUtilsCompanion(i3 >= 0 && i3 <= parsableByteArray.ColorUtilsCompanion);
                        parsableByteArray.ColorUtils = i3;
                        int i4 = i3 + iFlutterError3;
                        parsableByteArray.IsEnabledMessageCompanion(8);
                        ArrayList arrayList = new ArrayList();
                        while (parsableByteArray.ColorUtils < i4) {
                            Metadata.Entry entryColorUtilsCompanion = MetadataUtil.ColorUtilsCompanion(parsableByteArray);
                            if (entryColorUtilsCompanion != null) {
                                arrayList.add(entryColorUtilsCompanion);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            metadata = new Metadata(arrayList);
                        }
                    } else {
                        int i5 = i3 + iFlutterError3;
                        Assertions.ColorUtilsCompanion(i5 >= 0 && i5 <= parsableByteArray.ColorUtilsCompanion);
                        parsableByteArray.ColorUtils = i5;
                    }
                }
                if (metadata != null) {
                    metadata2 = metadata2.IsEnabledMessageCompanion(metadata.entries);
                }
            } else if (iFlutterError2 == 1936553057) {
                Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray.ColorUtilsCompanion);
                parsableByteArray.ColorUtils = i;
                Metadata metadataColorUtilsCompanion = SmtaAtomUtil.ColorUtilsCompanion(parsableByteArray, i + iFlutterError);
                if (metadataColorUtilsCompanion != null) {
                    metadata2 = metadata2.IsEnabledMessageCompanion(metadataColorUtilsCompanion.entries);
                }
            } else if (iFlutterError2 == -1451722374 && (metadataIsEnabledMessageCompanion = IsEnabledMessageCompanion(parsableByteArray)) != null) {
                metadata2 = metadata2.IsEnabledMessageCompanion(metadataIsEnabledMessageCompanion.entries);
            }
            int i6 = i + iFlutterError;
            Assertions.ColorUtilsCompanion(i6 >= 0 && i6 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = i6;
        }
        return metadata2;
    }

    public static Mp4TimestampData FlutterError(ParsableByteArray parsableByteArray) {
        long jWakelockPlusApi;
        long jWakelockPlusApi2;
        Assertions.ColorUtilsCompanion(8 <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = 8;
        if (Atom.ColorUtilsCompanion(parsableByteArray.FlutterError()) == 0) {
            jWakelockPlusApi = parsableByteArray.ICustomTabsCallbackDefault();
            jWakelockPlusApi2 = parsableByteArray.ICustomTabsCallbackDefault();
        } else {
            jWakelockPlusApi = parsableByteArray.WakelockPlusApi();
            jWakelockPlusApi2 = parsableByteArray.WakelockPlusApi();
        }
        return new Mp4TimestampData(jWakelockPlusApi, jWakelockPlusApi2, parsableByteArray.ICustomTabsCallbackDefault());
    }

    public static Metadata IsEnabledMessageCompanion(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomFlutterError = containerAtom.FlutterError(com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom.TYPE_hdlr);
        Atom.LeafAtom leafAtomFlutterError2 = containerAtom.FlutterError(com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom.TYPE_keys);
        Atom.LeafAtom leafAtomFlutterError3 = containerAtom.FlutterError(com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom.TYPE_ilst);
        if (leafAtomFlutterError == null || leafAtomFlutterError2 == null || leafAtomFlutterError3 == null || IsEnabledMessage(leafAtomFlutterError.FlutterError) != 1835299937) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomFlutterError2.FlutterError;
        Assertions.ColorUtilsCompanion(12 <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = 12;
        int iFlutterError = parsableByteArray.FlutterError();
        String[] strArr = new String[iFlutterError];
        for (int i = 0; i < iFlutterError; i++) {
            int iFlutterError2 = parsableByteArray.FlutterError();
            parsableByteArray.IsEnabledMessageCompanion(4);
            strArr[i] = parsableByteArray.FlutterError(iFlutterError2 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafAtomFlutterError3.FlutterError;
        Assertions.ColorUtilsCompanion(8 <= parsableByteArray2.ColorUtilsCompanion);
        parsableByteArray2.ColorUtils = 8;
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.ColorUtilsCompanion - parsableByteArray2.ColorUtils > 8) {
            int i2 = parsableByteArray2.ColorUtils;
            int iFlutterError3 = parsableByteArray2.FlutterError();
            int iFlutterError4 = parsableByteArray2.FlutterError() - 1;
            if (iFlutterError4 >= 0 && iFlutterError4 < iFlutterError) {
                MdtaMetadataEntry mdtaMetadataEntryFlutterError = MetadataUtil.FlutterError(parsableByteArray2, i2 + iFlutterError3, strArr[iFlutterError4]);
                if (mdtaMetadataEntryFlutterError != null) {
                    arrayList.add(mdtaMetadataEntryFlutterError);
                }
            } else {
                StringBuilder sb = new StringBuilder("Skipped metadata with unknown key index: ");
                sb.append(iFlutterError4);
                Log.ColorUtils("AtomParsers", sb.toString());
            }
            int i3 = i2 + iFlutterError3;
            Assertions.ColorUtilsCompanion(i3 >= 0 && i3 <= parsableByteArray2.ColorUtilsCompanion);
            parsableByteArray2.ColorUtils = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:257:0x0424 A[PHI: r34
      0x0424: PHI (r34v8 int) = (r34v7 int), (r34v11 int) binds: [B:255:0x0420, B:250:0x0412] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x07f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:448:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0ad8  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0aee  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0ba5  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0baa  */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0bc5  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0bcc  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0bf8  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0bfa  */
    /* JADX WARN: Removed duplicated region for block: B:750:0x0f9b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.media3.extractor.mp4.Track IsEnabledMessage(androidx.media3.extractor.mp4.Atom.ContainerAtom r62, androidx.media3.extractor.mp4.Atom.LeafAtom r63, long r64, androidx.media3.common.DrmInitData r66, boolean r67, boolean r68) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instruction units count: 4056
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mp4.AtomParsers.IsEnabledMessage(androidx.media3.extractor.mp4.Atom$ContainerAtom, androidx.media3.extractor.mp4.Atom$LeafAtom, long, androidx.media3.common.DrmInitData, boolean, boolean):androidx.media3.extractor.mp4.Track");
    }

    private static Metadata IsEnabledMessageCompanion(ParsableByteArray parsableByteArray) {
        short sWakelockPlusApiCompanionExternalSyntheticLambda1 = parsableByteArray.WakelockPlusApiCompanionExternalSyntheticLambda1();
        parsableByteArray.IsEnabledMessageCompanion(2);
        String strFlutterError = parsableByteArray.FlutterError(sWakelockPlusApiCompanionExternalSyntheticLambda1);
        int iMax = Math.max(strFlutterError.lastIndexOf(43), strFlutterError.lastIndexOf(45));
        try {
            return new Metadata(new Mp4LocationData(Float.parseFloat(strFlutterError.substring(0, iMax)), Float.parseFloat(strFlutterError.substring(iMax, strFlutterError.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static int IsEnabledMessage(ParsableByteArray parsableByteArray) {
        Assertions.ColorUtilsCompanion(16 <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = 16;
        return parsableByteArray.FlutterError();
    }

    private static ByteBuffer IsEnabledMessageCompanion() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static EsdsData IsEnabledMessage(ParsableByteArray parsableByteArray, int i) {
        int i2 = i + 12;
        Assertions.ColorUtilsCompanion(i2 >= 0 && i2 <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = i2;
        parsableByteArray.IsEnabledMessageCompanion(1);
        ColorUtils(parsableByteArray);
        parsableByteArray.IsEnabledMessageCompanion(2);
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i3 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i3 + 1;
        byte b = bArr[i3];
        if ((b & 128) != 0) {
            parsableByteArray.IsEnabledMessageCompanion(2);
        }
        if ((b & SignedBytes.MAX_POWER_OF_TWO) != 0) {
            byte[] bArr2 = parsableByteArray.IsEnabledMessage;
            int i4 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i4 + 1;
            parsableByteArray.IsEnabledMessageCompanion(bArr2[i4] & 255);
        }
        if ((b & 32) != 0) {
            parsableByteArray.IsEnabledMessageCompanion(2);
        }
        parsableByteArray.IsEnabledMessageCompanion(1);
        ColorUtils(parsableByteArray);
        byte[] bArr3 = parsableByteArray.IsEnabledMessage;
        int i5 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i5 + 1;
        String strFlutterError = MimeTypes.FlutterError(bArr3[i5] & 255);
        if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MPEG.equals(strFlutterError) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_DTS.equals(strFlutterError) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_DTS_HD.equals(strFlutterError)) {
            return new EsdsData(strFlutterError, null, -1L, -1L);
        }
        parsableByteArray.IsEnabledMessageCompanion(4);
        long jICustomTabsCallbackDefault = parsableByteArray.ICustomTabsCallbackDefault();
        long jICustomTabsCallbackDefault2 = parsableByteArray.ICustomTabsCallbackDefault();
        parsableByteArray.IsEnabledMessageCompanion(1);
        int iColorUtils = ColorUtils(parsableByteArray);
        byte[] bArr4 = new byte[iColorUtils];
        parsableByteArray.IsEnabledMessageCompanion(bArr4, 0, iColorUtils);
        if (jICustomTabsCallbackDefault2 <= 0) {
            jICustomTabsCallbackDefault2 = -1;
        }
        return new EsdsData(strFlutterError, bArr4, jICustomTabsCallbackDefault2, jICustomTabsCallbackDefault > 0 ? jICustomTabsCallbackDefault : -1L);
    }

    private static int ColorUtils(ParsableByteArray parsableByteArray) {
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        byte b = bArr[i];
        int i2 = b & 255;
        int i3 = b & 127;
        while ((i2 & 128) == 128) {
            byte[] bArr2 = parsableByteArray.IsEnabledMessage;
            int i4 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i4 + 1;
            byte b2 = bArr2[i4];
            i3 = (i3 << 7) | (b2 & 127);
            i2 = b2 & 255;
        }
        return i3;
    }

    private AtomParsers() {
    }

    static final class ChunkIterator {
        public int ColorUtils;
        public final int ColorUtilsCompanion;
        private final ParsableByteArray FlutterError;
        public long IsEnabledMessage;
        public int IsEnabledMessageCompanion;
        private final ParsableByteArray Messages_gKt;
        private int ToggleMessageCompanion;
        private final boolean WakelockPlusApi;
        private int WakelockPlusApiCompanion;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) throws ParserException {
            this.Messages_gKt = parsableByteArray;
            this.FlutterError = parsableByteArray2;
            this.WakelockPlusApi = z;
            Assertions.ColorUtilsCompanion(12 <= parsableByteArray2.ColorUtilsCompanion);
            parsableByteArray2.ColorUtils = 12;
            this.ColorUtilsCompanion = parsableByteArray2._BOUNDARY();
            Assertions.ColorUtilsCompanion(12 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = 12;
            this.WakelockPlusApiCompanion = parsableByteArray._BOUNDARY();
            ExtractorUtil.IsEnabledMessage(parsableByteArray.FlutterError() == 1, "first_chunk must be 1");
            this.ColorUtils = -1;
        }

        public final boolean ColorUtilsCompanion() {
            long jICustomTabsCallbackDefault;
            int i = this.ColorUtils + 1;
            this.ColorUtils = i;
            if (i == this.ColorUtilsCompanion) {
                return false;
            }
            if (this.WakelockPlusApi) {
                jICustomTabsCallbackDefault = this.FlutterError.ICustomTabsCallback();
            } else {
                jICustomTabsCallbackDefault = this.FlutterError.ICustomTabsCallbackDefault();
            }
            this.IsEnabledMessage = jICustomTabsCallbackDefault;
            if (this.ColorUtils == this.ToggleMessageCompanion) {
                this.IsEnabledMessageCompanion = this.Messages_gKt._BOUNDARY();
                this.Messages_gKt.IsEnabledMessageCompanion(4);
                int i2 = this.WakelockPlusApiCompanion - 1;
                this.WakelockPlusApiCompanion = i2;
                this.ToggleMessageCompanion = i2 > 0 ? this.Messages_gKt._BOUNDARY() - 1 : -1;
            }
            return true;
        }
    }

    static final class TkhdData {
        private final int ColorUtils;
        private final long IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        public TkhdData(int i, long j, int i2) {
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = j;
            this.ColorUtils = i2;
        }
    }

    static final class StsdData {
        public int ColorUtilsCompanion;
        public int FlutterError = 0;
        public Format IsEnabledMessage;
        public final TrackEncryptionBox[] IsEnabledMessageCompanion;

        public StsdData(int i) {
            this.IsEnabledMessageCompanion = new TrackEncryptionBox[i];
        }
    }

    static final class EsdsData {
        private final long ColorUtils;
        private final long FlutterError;
        private final String IsEnabledMessage;
        private final byte[] IsEnabledMessageCompanion;

        public EsdsData(String str, byte[] bArr, long j, long j2) {
            this.IsEnabledMessage = str;
            this.IsEnabledMessageCompanion = bArr;
            this.FlutterError = j;
            this.ColorUtils = j2;
        }
    }

    static final class StszSampleSizeBox implements SampleSizeBox {
        private final int ColorUtilsCompanion;
        private final ParsableByteArray FlutterError;
        private final int IsEnabledMessage;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom, Format format) {
            ParsableByteArray parsableByteArray = leafAtom.FlutterError;
            this.FlutterError = parsableByteArray;
            Assertions.ColorUtilsCompanion(12 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = 12;
            int i_BOUNDARY = parsableByteArray._BOUNDARY();
            if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_RAW.equals(format.MediaBrowserCompatApi21Impl)) {
                int iIsEnabledMessage = Util.IsEnabledMessage(format.read, format.IPostMessageService);
                if (i_BOUNDARY == 0 || i_BOUNDARY % iIsEnabledMessage != 0) {
                    StringBuilder sb = new StringBuilder("Audio sample size mismatch. stsd sample size: ");
                    sb.append(iIsEnabledMessage);
                    sb.append(", stsz sample size: ");
                    sb.append(i_BOUNDARY);
                    Log.ColorUtils("AtomParsers", sb.toString());
                    i_BOUNDARY = iIsEnabledMessage;
                }
            }
            this.IsEnabledMessage = i_BOUNDARY == 0 ? -1 : i_BOUNDARY;
            this.ColorUtilsCompanion = parsableByteArray._BOUNDARY();
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        public final int IsEnabledMessageCompanion() {
            int i = this.IsEnabledMessage;
            return i == -1 ? this.FlutterError._BOUNDARY() : i;
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        public final int ColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        public final int IsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int ColorUtils;
        private int ColorUtilsCompanion;
        private final ParsableByteArray FlutterError;
        private final int IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        public final int IsEnabledMessage() {
            return -1;
        }

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.FlutterError;
            this.FlutterError = parsableByteArray;
            Assertions.ColorUtilsCompanion(12 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = 12;
            this.IsEnabledMessageCompanion = parsableByteArray._BOUNDARY() & 255;
            this.IsEnabledMessage = parsableByteArray._BOUNDARY();
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        public final int IsEnabledMessageCompanion() {
            int i = this.IsEnabledMessageCompanion;
            if (i == 8) {
                ParsableByteArray parsableByteArray = this.FlutterError;
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int i2 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i2 + 1;
                return bArr[i2] & 255;
            }
            if (i == 16) {
                return this.FlutterError._CREATION();
            }
            int i3 = this.ColorUtils;
            this.ColorUtils = i3 + 1;
            if (i3 % 2 != 0) {
                return this.ColorUtilsCompanion & 15;
            }
            ParsableByteArray parsableByteArray2 = this.FlutterError;
            byte[] bArr2 = parsableByteArray2.IsEnabledMessage;
            int i4 = parsableByteArray2.ColorUtils;
            parsableByteArray2.ColorUtils = i4 + 1;
            byte b = bArr2[i4];
            this.ColorUtilsCompanion = b & 255;
            return (b & 240) >> 4;
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        public final int ColorUtilsCompanion() {
            return this.IsEnabledMessage;
        }
    }

    public static void ColorUtilsCompanion(ParsableByteArray parsableByteArray) {
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.IsEnabledMessageCompanion(4);
        if (parsableByteArray.FlutterError() != 1751411826) {
            i += 4;
        }
        Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = i;
    }

    private static Pair<Integer, TrackEncryptionBox> IsEnabledMessage(ParsableByteArray parsableByteArray, int i, int i2) throws ParserException {
        Integer num;
        TrackEncryptionBox trackEncryptionBox;
        Pair<Integer, TrackEncryptionBox> pairCreate;
        int i3;
        int i4;
        byte[] bArr;
        int i5 = parsableByteArray.ColorUtils;
        while (i5 - i < i2) {
            Assertions.ColorUtilsCompanion(i5 >= 0 && i5 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = i5;
            int iFlutterError = parsableByteArray.FlutterError();
            ExtractorUtil.IsEnabledMessage(iFlutterError > 0, "childAtomSize must be positive");
            if (parsableByteArray.FlutterError() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                String strFlutterError = null;
                Integer numValueOf = null;
                while (i6 - i5 < iFlutterError) {
                    Assertions.ColorUtilsCompanion(i6 >= 0 && i6 <= parsableByteArray.ColorUtilsCompanion);
                    parsableByteArray.ColorUtils = i6;
                    int iFlutterError2 = parsableByteArray.FlutterError();
                    int iFlutterError3 = parsableByteArray.FlutterError();
                    if (iFlutterError3 == 1718775137) {
                        numValueOf = Integer.valueOf(parsableByteArray.FlutterError());
                    } else if (iFlutterError3 == 1935894637) {
                        parsableByteArray.IsEnabledMessageCompanion(4);
                        strFlutterError = parsableByteArray.FlutterError(4);
                    } else if (iFlutterError3 == 1935894633) {
                        i8 = i6;
                        i7 = iFlutterError2;
                    }
                    i6 += iFlutterError2;
                }
                if (C.CENC_TYPE_cenc.equals(strFlutterError) || C.CENC_TYPE_cbc1.equals(strFlutterError) || C.CENC_TYPE_cens.equals(strFlutterError) || C.CENC_TYPE_cbcs.equals(strFlutterError)) {
                    ExtractorUtil.IsEnabledMessage(numValueOf != null, "frma atom is mandatory");
                    ExtractorUtil.IsEnabledMessage(i8 != -1, "schi atom is mandatory");
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            num = numValueOf;
                            trackEncryptionBox = null;
                            break;
                        }
                        Assertions.ColorUtilsCompanion(i9 >= 0 && i9 <= parsableByteArray.ColorUtilsCompanion);
                        parsableByteArray.ColorUtils = i9;
                        int iFlutterError4 = parsableByteArray.FlutterError();
                        if (parsableByteArray.FlutterError() == 1952804451) {
                            int iColorUtilsCompanion = Atom.ColorUtilsCompanion(parsableByteArray.FlutterError());
                            parsableByteArray.IsEnabledMessageCompanion(1);
                            if (iColorUtilsCompanion == 0) {
                                parsableByteArray.IsEnabledMessageCompanion(1);
                                i3 = 0;
                                i4 = 0;
                            } else {
                                byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                                int i10 = parsableByteArray.ColorUtils;
                                parsableByteArray.ColorUtils = i10 + 1;
                                byte b = bArr2[i10];
                                i3 = b & Ascii.SI;
                                i4 = (b & 240) >> 4;
                            }
                            byte[] bArr3 = parsableByteArray.IsEnabledMessage;
                            int i11 = parsableByteArray.ColorUtils;
                            parsableByteArray.ColorUtils = i11 + 1;
                            boolean z = (bArr3[i11] & 255) == 1;
                            byte[] bArr4 = parsableByteArray.IsEnabledMessage;
                            int i12 = parsableByteArray.ColorUtils;
                            parsableByteArray.ColorUtils = i12 + 1;
                            int i13 = bArr4[i12] & 255;
                            byte[] bArr5 = new byte[16];
                            parsableByteArray.IsEnabledMessageCompanion(bArr5, 0, 16);
                            if (z && i13 == 0) {
                                byte[] bArr6 = parsableByteArray.IsEnabledMessage;
                                int i14 = parsableByteArray.ColorUtils;
                                parsableByteArray.ColorUtils = i14 + 1;
                                int i15 = bArr6[i14] & 255;
                                byte[] bArr7 = new byte[i15];
                                parsableByteArray.IsEnabledMessageCompanion(bArr7, 0, i15);
                                bArr = bArr7;
                            } else {
                                bArr = null;
                            }
                            num = numValueOf;
                            trackEncryptionBox = new TrackEncryptionBox(z, strFlutterError, i13, bArr5, i4, i3, bArr);
                        } else {
                            i9 += iFlutterError4;
                        }
                    }
                    ExtractorUtil.IsEnabledMessage(trackEncryptionBox != null, "tenc atom is mandatory");
                    pairCreate = Pair.create(num, (TrackEncryptionBox) Util.ColorUtilsCompanion(trackEncryptionBox));
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i5 += iFlutterError;
        }
        return null;
    }
}
