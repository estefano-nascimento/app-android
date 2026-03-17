package androidx.compose.foundation.text;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004"}, d2 = {"", "", "p0", "FlutterError", "(Ljava/lang/String;I)I", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StringHelpers_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int FlutterError(java.lang.String r4, int r5) {
        /*
            boolean r0 = androidx.emoji2.text.EmojiCompat.IsEnabledMessage()
            r1 = 0
            if (r0 == 0) goto L13
            androidx.emoji2.text.EmojiCompat r0 = androidx.emoji2.text.EmojiCompat.IsEnabledMessageCompanion()
            int r2 = r0.ColorUtils()
            r3 = 1
            if (r2 != r3) goto L13
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 == 0) goto L2d
            r2 = r4
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r0 = r0.IsEnabledMessage(r2, r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = r0
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = -1
            if (r2 != r3) goto L2c
            goto L2d
        L2c:
            r1 = r0
        L2d:
            if (r1 == 0) goto L34
            int r4 = r1.intValue()
            return r4
        L34:
            java.text.BreakIterator r0 = java.text.BreakIterator.getCharacterInstance()
            r0.setText(r4)
            int r4 = r0.following(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.StringHelpers_androidKt.FlutterError(java.lang.String, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int ColorUtils(java.lang.String r5, int r6) {
        /*
            boolean r0 = androidx.emoji2.text.EmojiCompat.IsEnabledMessage()
            r1 = 0
            if (r0 == 0) goto L13
            androidx.emoji2.text.EmojiCompat r0 = androidx.emoji2.text.EmojiCompat.IsEnabledMessageCompanion()
            int r2 = r0.ColorUtils()
            r3 = 1
            if (r2 != r3) goto L13
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 == 0) goto L34
            r2 = r5
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r3 = r6 + (-1)
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)
            int r0 = r0.FlutterError(r2, r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = r0
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = -1
            if (r2 != r3) goto L33
            goto L34
        L33:
            r1 = r0
        L34:
            if (r1 == 0) goto L3b
            int r5 = r1.intValue()
            return r5
        L3b:
            java.text.BreakIterator r0 = java.text.BreakIterator.getCharacterInstance()
            r0.setText(r5)
            int r5 = r0.preceding(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.StringHelpers_androidKt.ColorUtils(java.lang.String, int):int");
    }
}
