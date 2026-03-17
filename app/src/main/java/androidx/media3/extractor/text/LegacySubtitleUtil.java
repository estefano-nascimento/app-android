package androidx.media3.extractor.text;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Consumer;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class LegacySubtitleUtil {
    private LegacySubtitleUtil() {
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void IsEnabledMessage(androidx.media3.extractor.text.Subtitle r12, androidx.media3.extractor.text.SubtitleParser.OutputOptions r13, androidx.media3.common.util.Consumer<androidx.media3.extractor.text.CuesWithTiming> r14) {
        /*
            long r0 = r13.ColorUtils
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            if (r4 != 0) goto Le
            r4 = r5
            goto L26
        Le:
            int r4 = r12.IsEnabledMessageCompanion(r0)
            r6 = -1
            if (r4 != r6) goto L19
            int r4 = r12.IsEnabledMessage()
        L19:
            if (r4 <= 0) goto L26
            int r6 = r4 + (-1)
            long r7 = r12.IsEnabledMessage(r6)
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 != 0) goto L26
            r4 = r6
        L26:
            long r0 = r13.ColorUtils
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L59
            int r0 = r12.IsEnabledMessage()
            if (r4 >= r0) goto L59
            long r0 = r13.ColorUtils
            java.util.List r7 = r12.FlutterError(r0)
            long r0 = r12.IsEnabledMessage(r4)
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L59
            long r2 = r13.ColorUtils
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L59
            androidx.media3.extractor.text.CuesWithTiming r2 = new androidx.media3.extractor.text.CuesWithTiming
            long r8 = r13.ColorUtils
            long r10 = r13.ColorUtils
            long r10 = r0 - r10
            r6 = r2
            r6.<init>(r7, r8, r10)
            r14.FlutterError(r2)
            r0 = 1
            goto L5a
        L59:
            r0 = r5
        L5a:
            r1 = r4
        L5b:
            int r2 = r12.IsEnabledMessage()
            if (r1 >= r2) goto L67
            IsEnabledMessageCompanion(r12, r1, r14)
            int r1 = r1 + 1
            goto L5b
        L67:
            boolean r1 = r13.IsEnabledMessage
            if (r1 == 0) goto L94
            if (r0 == 0) goto L6f
            int r4 = r4 + (-1)
        L6f:
            if (r5 >= r4) goto L77
            IsEnabledMessageCompanion(r12, r5, r14)
            int r5 = r5 + 1
            goto L6f
        L77:
            if (r0 == 0) goto L94
            long r0 = r13.ColorUtils
            java.util.List r6 = r12.FlutterError(r0)
            long r7 = r12.IsEnabledMessage(r4)
            long r0 = r13.ColorUtils
            androidx.media3.extractor.text.CuesWithTiming r13 = new androidx.media3.extractor.text.CuesWithTiming
            long r2 = r12.IsEnabledMessage(r4)
            long r9 = r0 - r2
            r5 = r13
            r5.<init>(r6, r7, r9)
            r14.FlutterError(r13)
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.LegacySubtitleUtil.IsEnabledMessage(androidx.media3.extractor.text.Subtitle, androidx.media3.extractor.text.SubtitleParser$OutputOptions, androidx.media3.common.util.Consumer):void");
    }

    private static void IsEnabledMessageCompanion(Subtitle subtitle, int i, Consumer<CuesWithTiming> consumer) {
        long jIsEnabledMessage = subtitle.IsEnabledMessage(i);
        List<Cue> listFlutterError = subtitle.FlutterError(jIsEnabledMessage);
        if (listFlutterError.isEmpty()) {
            return;
        }
        if (i == subtitle.IsEnabledMessage() - 1) {
            throw new IllegalStateException();
        }
        long jIsEnabledMessage2 = subtitle.IsEnabledMessage(i + 1) - subtitle.IsEnabledMessage(i);
        if (jIsEnabledMessage2 > 0) {
            consumer.FlutterError(new CuesWithTiming(listFlutterError, jIsEnabledMessage, jIsEnabledMessage2));
        }
    }
}
