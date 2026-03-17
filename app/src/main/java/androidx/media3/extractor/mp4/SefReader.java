package androidx.media3.extractor.mp4;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.metadata.mp4.SlowMotionData;
import com.google.common.base.Splitter;
import io.ktor.util.date.GMTDateParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class SefReader {
    final List<DataReference> ColorUtils = new ArrayList();
    int IsEnabledMessage = 0;
    int IsEnabledMessageCompanion;
    private static final Splitter FlutterError = Splitter.on(':');
    private static final Splitter ColorUtilsCompanion = Splitter.on(GMTDateParser.ANY);

    static SlowMotionData ColorUtils(ParsableByteArray parsableByteArray, int i) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List<String> listSplitToList = ColorUtilsCompanion.splitToList(parsableByteArray.FlutterError(i));
        for (int i2 = 0; i2 < listSplitToList.size(); i2++) {
            List<String> listSplitToList2 = FlutterError.splitToList(listSplitToList.get(i2));
            if (listSplitToList2.size() != 3) {
                throw ParserException.ColorUtils(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong(listSplitToList2.get(0)), Long.parseLong(listSplitToList2.get(1)), 1 << (Integer.parseInt(listSplitToList2.get(2)) - 1)));
            } catch (NumberFormatException e) {
                throw ParserException.ColorUtils(null, e);
            }
        }
        return new SlowMotionData(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static int ColorUtils(java.lang.String r5) throws androidx.media3.common.ParserException {
        /*
            r5.hashCode()
            int r0 = r5.hashCode()
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case -1711564334: goto L37;
                case -1332107749: goto L2d;
                case -1251387154: goto L23;
                case -830665521: goto L19;
                case 1760745220: goto Lf;
                default: goto Le;
            }
        Le:
            goto L41
        Lf:
            java.lang.String r0 = "Super_SlowMotion_BGM"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L41
            r5 = r1
            goto L42
        L19:
            java.lang.String r0 = "Super_SlowMotion_Deflickering_On"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L41
            r5 = r2
            goto L42
        L23:
            java.lang.String r0 = "Super_SlowMotion_Data"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L41
            r5 = r3
            goto L42
        L2d:
            java.lang.String r0 = "Super_SlowMotion_Edit_Data"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L41
            r5 = r4
            goto L42
        L37:
            java.lang.String r0 = "SlowMotion_Data"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L41
            r5 = 0
            goto L42
        L41:
            r5 = -1
        L42:
            if (r5 == 0) goto L60
            if (r5 == r4) goto L5d
            if (r5 == r3) goto L5a
            if (r5 == r2) goto L57
            if (r5 != r1) goto L4f
            r5 = 2817(0xb01, float:3.947E-42)
            return r5
        L4f:
            java.lang.String r5 = "Invalid SEF name"
            r0 = 0
            androidx.media3.common.ParserException r5 = androidx.media3.common.ParserException.ColorUtils(r5, r0)
            throw r5
        L57:
            r5 = 2820(0xb04, float:3.952E-42)
            return r5
        L5a:
            r5 = 2816(0xb00, float:3.946E-42)
            return r5
        L5d:
            r5 = 2819(0xb03, float:3.95E-42)
            return r5
        L60:
            r5 = 2192(0x890, float:3.072E-42)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mp4.SefReader.ColorUtils(java.lang.String):int");
    }

    static final class DataReference {
        public final long ColorUtils;
        public final int ColorUtilsCompanion;
        public final int IsEnabledMessage;

        public DataReference(int i, long j, int i2) {
            this.ColorUtilsCompanion = i;
            this.ColorUtils = j;
            this.IsEnabledMessage = i2;
        }
    }
}
