package androidx.media3.extractor.text.dvb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.core.trackselection.AdaptiveTrackSelection;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class DvbParser implements SubtitleParser {
    private Bitmap IsEnabledMessage;
    private final Canvas IsEnabledMessageCompanion;
    private final Paint Messages_gKt;
    private final Paint ToggleMessage;
    private final SubtitleService ToggleMessageCompanion;
    private final ClutDefinition WakelockPlusApi;
    private final DisplayDefinition WakelockPlusApiCompanion;
    private static final byte[] ColorUtils = {0, 7, 8, Ascii.SI};
    private static final byte[] FlutterError = {0, 119, -120, -1};
    private static final byte[] ColorUtilsCompanion = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, ByteSourceJsonBootstrapper.UTF8_BOM_2, -52, -35, -18, -1};

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final int IsEnabledMessageCompanion() {
        return 2;
    }

    public DvbParser(List<byte[]> list) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(list.get(0));
        int i_CREATION = parsableByteArray._CREATION();
        int i_CREATION2 = parsableByteArray._CREATION();
        Paint paint = new Paint();
        this.Messages_gKt = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.ToggleMessage = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.IsEnabledMessageCompanion = new Canvas();
        this.WakelockPlusApiCompanion = new DisplayDefinition(AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 575, 0, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 0, 575);
        this.WakelockPlusApi = new ClutDefinition(0, new int[]{0, -1, -16777216, -8421505}, FlutterError(), ColorUtilsCompanion());
        this.ToggleMessageCompanion = new SubtitleService(i_CREATION, i_CREATION2);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final void ColorUtils() {
        SubtitleService subtitleService = this.ToggleMessageCompanion;
        subtitleService.WakelockPlusApiCompanion.clear();
        subtitleService.IsEnabledMessageCompanion.clear();
        subtitleService.Messages_gKt.clear();
        subtitleService.ColorUtils.clear();
        subtitleService.ColorUtilsCompanion.clear();
        subtitleService.FlutterError = null;
        subtitleService.ToggleMessageCompanion = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0274  */
    @Override // androidx.media3.extractor.text.SubtitleParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(byte[] r34, int r35, int r36, androidx.media3.extractor.text.SubtitleParser.OutputOptions r37, androidx.media3.common.util.Consumer<androidx.media3.extractor.text.CuesWithTiming> r38) {
        /*
            Method dump skipped, instruction units count: 1066
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.dvb.DvbParser.IsEnabledMessage(byte[], int, int, androidx.media3.extractor.text.SubtitleParser$OutputOptions, androidx.media3.common.util.Consumer):void");
    }

    private static ClutDefinition ColorUtilsCompanion(ParsableBitArray parsableBitArray, int i) {
        int iIsEnabledMessage;
        int iIsEnabledMessage2;
        int iIsEnabledMessage3;
        int iIsEnabledMessage4;
        int i2 = 8;
        int iIsEnabledMessage5 = parsableBitArray.IsEnabledMessage(8);
        parsableBitArray.ColorUtils(8);
        int i3 = i - 2;
        int i4 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] iArrFlutterError = FlutterError();
        int[] iArrColorUtilsCompanion = ColorUtilsCompanion();
        while (i3 > 0) {
            int iIsEnabledMessage6 = parsableBitArray.IsEnabledMessage(i2);
            int iIsEnabledMessage7 = parsableBitArray.IsEnabledMessage(i2);
            int[] iArr2 = (iIsEnabledMessage7 & 128) != 0 ? iArr : (iIsEnabledMessage7 & 64) != 0 ? iArrFlutterError : iArrColorUtilsCompanion;
            if ((iIsEnabledMessage7 & 1) != 0) {
                iIsEnabledMessage2 = parsableBitArray.IsEnabledMessage(i2);
                iIsEnabledMessage3 = parsableBitArray.IsEnabledMessage(i2);
                iIsEnabledMessage4 = parsableBitArray.IsEnabledMessage(i2);
                iIsEnabledMessage = parsableBitArray.IsEnabledMessage(i2);
                i3 -= 6;
            } else {
                int iIsEnabledMessage8 = parsableBitArray.IsEnabledMessage(6);
                int iIsEnabledMessage9 = parsableBitArray.IsEnabledMessage(4);
                int iIsEnabledMessage10 = parsableBitArray.IsEnabledMessage(4) << 4;
                i3 -= 4;
                int i5 = iIsEnabledMessage9 << 4;
                iIsEnabledMessage = parsableBitArray.IsEnabledMessage(2) << 6;
                iIsEnabledMessage2 = iIsEnabledMessage8 << 2;
                iIsEnabledMessage3 = i5;
                iIsEnabledMessage4 = iIsEnabledMessage10;
            }
            if (iIsEnabledMessage2 == 0) {
                iIsEnabledMessage3 = i4;
                iIsEnabledMessage4 = iIsEnabledMessage3;
                iIsEnabledMessage = 255;
            }
            double d = iIsEnabledMessage2;
            double d2 = iIsEnabledMessage3 - 128;
            double d3 = iIsEnabledMessage4 - 128;
            iArr2[iIsEnabledMessage6] = Util.IsEnabledMessage((int) (d + (d3 * 1.772d)), 0, 255) | (((byte) (255 - (iIsEnabledMessage & 255))) << Ascii.CAN) | (Util.IsEnabledMessage((int) (d + (1.402d * d2)), 0, 255) << 16) | (Util.IsEnabledMessage((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8);
            i4 = 0;
            iArrColorUtilsCompanion = iArrColorUtilsCompanion;
            i2 = 8;
            iIsEnabledMessage5 = iIsEnabledMessage5;
        }
        return new ClutDefinition(iIsEnabledMessage5, iArr, iArrFlutterError, iArrColorUtilsCompanion);
    }

    private static ObjectData IsEnabledMessage(ParsableBitArray parsableBitArray) {
        int iIsEnabledMessage = parsableBitArray.IsEnabledMessage(16);
        parsableBitArray.ColorUtils(4);
        int iIsEnabledMessage2 = parsableBitArray.IsEnabledMessage(2);
        boolean zColorUtilsCompanion = parsableBitArray.ColorUtilsCompanion();
        parsableBitArray.ColorUtils(1);
        byte[] bArr = Util.ColorUtilsCompanion;
        byte[] bArr2 = Util.ColorUtilsCompanion;
        if (iIsEnabledMessage2 == 1) {
            parsableBitArray.ColorUtils(parsableBitArray.IsEnabledMessage(8) * 16);
        } else if (iIsEnabledMessage2 == 0) {
            int iIsEnabledMessage3 = parsableBitArray.IsEnabledMessage(16);
            int iIsEnabledMessage4 = parsableBitArray.IsEnabledMessage(16);
            if (iIsEnabledMessage3 > 0) {
                bArr = new byte[iIsEnabledMessage3];
                parsableBitArray.FlutterError(bArr, iIsEnabledMessage3);
            }
            if (iIsEnabledMessage4 > 0) {
                bArr2 = new byte[iIsEnabledMessage4];
                parsableBitArray.FlutterError(bArr2, iIsEnabledMessage4);
            } else {
                bArr2 = bArr;
            }
        }
        return new ObjectData(iIsEnabledMessage, zColorUtilsCompanion, bArr, bArr2);
    }

    private static int[] FlutterError() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = (-16777216) | (((i & 1) != 0 ? 255 : 0) << 16) | (((i & 2) != 0 ? 255 : 0) << 8) | ((i & 4) == 0 ? 0 : 255);
            } else {
                iArr[i] = (-16777216) | (((i & 1) != 0 ? 127 : 0) << 16) | (((i & 2) != 0 ? 127 : 0) << 8) | ((i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] ColorUtilsCompanion() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = (((i & 2) != 0 ? 255 : 0) << 8) | (((i & 1) != 0 ? 255 : 0) << 16) | 1056964608 | ((i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & 136;
                if (i2 == 0) {
                    iArr[i] = ((((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0)) << 8) | ((((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0)) << 16) | (-16777216) | (((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = ((((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0)) << 8) | ((((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0)) << 16) | 2130706432 | (((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = (((((i & 2) != 0 ? 43 : 0) + 127) + ((i & 32) != 0 ? 85 : 0)) << 8) | (((((i & 1) != 0 ? 43 : 0) + 127) + ((i & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = ((((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0)) << 8) | ((((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0217 A[LOOP:3: B:88:0x016b->B:122:0x0217, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void IsEnabledMessageCompanion(byte[] r23, int[] r24, int r25, int r26, int r27, android.graphics.Paint r28, android.graphics.Canvas r29) {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.dvb.DvbParser.IsEnabledMessageCompanion(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    static final class SubtitleService {
        public DisplayDefinition FlutterError;
        public final int IsEnabledMessage;
        public final int ToggleMessage;
        public PageComposition ToggleMessageCompanion;
        public final SparseArray<RegionComposition> WakelockPlusApiCompanion = new SparseArray<>();
        public final SparseArray<ClutDefinition> IsEnabledMessageCompanion = new SparseArray<>();
        public final SparseArray<ObjectData> Messages_gKt = new SparseArray<>();
        public final SparseArray<ClutDefinition> ColorUtils = new SparseArray<>();
        public final SparseArray<ObjectData> ColorUtilsCompanion = new SparseArray<>();

        public SubtitleService(int i, int i2) {
            this.ToggleMessage = i;
            this.IsEnabledMessage = i2;
        }
    }

    static final class DisplayDefinition {
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final int WakelockPlusApiCompanion;

        public DisplayDefinition(int i, int i2, int i3, int i4, int i5, int i6) {
            this.WakelockPlusApiCompanion = i;
            this.FlutterError = i2;
            this.IsEnabledMessageCompanion = i3;
            this.ColorUtils = i4;
            this.ColorUtilsCompanion = i5;
            this.IsEnabledMessage = i6;
        }
    }

    static final class PageComposition {
        public final int ColorUtils;
        public final int FlutterError;
        public final SparseArray<PageRegion> IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        public PageComposition(int i, int i2, int i3, SparseArray<PageRegion> sparseArray) {
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = i2;
            this.ColorUtils = i3;
            this.IsEnabledMessage = sparseArray;
        }
    }

    static final class PageRegion {
        public final int ColorUtilsCompanion;
        public final int IsEnabledMessageCompanion;

        public PageRegion(int i, int i2) {
            this.IsEnabledMessageCompanion = i;
            this.ColorUtilsCompanion = i2;
        }
    }

    static final class RegionComposition {
        public final boolean ColorUtils;
        public final int ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final int Messages_gKt;
        public final int ToggleMessage;
        public final int ToggleMessageCompanion;
        public final SparseArray<RegionObject> WakelockPlusApi;
        public final int WakelockPlusApiCompanion;
        public final int WakelockPlusApiCompanionExternalSyntheticLambda1;

        public RegionComposition(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<RegionObject> sparseArray) {
            this.ColorUtilsCompanion = i;
            this.ColorUtils = z;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
            this.FlutterError = i3;
            this.ToggleMessage = i4;
            this.IsEnabledMessageCompanion = i5;
            this.IsEnabledMessage = i6;
            this.WakelockPlusApiCompanion = i7;
            this.ToggleMessageCompanion = i8;
            this.Messages_gKt = i9;
            this.WakelockPlusApi = sparseArray;
        }
    }

    static final class RegionObject {
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final int WakelockPlusApi;

        public RegionObject(int i, int i2, int i3, int i4, int i5, int i6) {
            this.IsEnabledMessage = i;
            this.ColorUtils = i2;
            this.ColorUtilsCompanion = i3;
            this.WakelockPlusApi = i4;
            this.FlutterError = i5;
            this.IsEnabledMessageCompanion = i6;
        }
    }

    static final class ClutDefinition {
        public final int[] ColorUtils;
        public final int[] ColorUtilsCompanion;
        public final int FlutterError;
        public final int[] IsEnabledMessageCompanion;

        public ClutDefinition(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = iArr;
            this.ColorUtils = iArr2;
            this.ColorUtilsCompanion = iArr3;
        }
    }

    static final class ObjectData {
        public final int ColorUtils;
        public final boolean ColorUtilsCompanion;
        public final byte[] IsEnabledMessage;
        public final byte[] IsEnabledMessageCompanion;

        public ObjectData(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.ColorUtils = i;
            this.ColorUtilsCompanion = z;
            this.IsEnabledMessage = bArr;
            this.IsEnabledMessageCompanion = bArr2;
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final /* synthetic */ Subtitle FlutterError(byte[] bArr, int i, int i2) {
        return SubtitleParser.CC.ColorUtilsCompanion(this, bArr, i, i2);
    }
}
