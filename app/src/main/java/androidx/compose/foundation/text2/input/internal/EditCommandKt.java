package androidx.compose.foundation.text2.input.internal;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\n\u001a#\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000b\u0010\n\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\t\u001a#\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\n\u001a#\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\u0007"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/EditingBuffer;", "", "p0", "", "p1", "", "IsEnabledMessage", "(Landroidx/compose/foundation/text2/input/internal/EditingBuffer;Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text2/input/internal/EditingBuffer;)V", "(Landroidx/compose/foundation/text2/input/internal/EditingBuffer;II)V", "ColorUtilsCompanion", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EditCommandKt {
    public static final void IsEnabledMessageCompanion(EditingBuffer editingBuffer) {
        editingBuffer.ColorUtils(0, editingBuffer.ColorUtils.length(), "");
    }

    public static final void IsEnabledMessage(EditingBuffer editingBuffer, String str, int i) {
        if (editingBuffer.IsEnabledMessage != -1) {
            editingBuffer.ColorUtils(editingBuffer.IsEnabledMessage, editingBuffer.ColorUtilsCompanion, str);
        } else {
            editingBuffer.ColorUtils(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt, str);
        }
        int i2 = editingBuffer.WakelockPlusApiCompanion;
        int i3 = editingBuffer.Messages_gKt;
        int iCoerceIn = RangesKt.coerceIn(i > 0 ? (r1 + i) - 1 : ((i2 == i3 ? i3 : -1) + i) - str.length(), 0, editingBuffer.ColorUtils.length());
        int iCoerceIn2 = RangesKt.coerceIn(iCoerceIn, 0, editingBuffer.ColorUtils.length());
        int iCoerceIn3 = RangesKt.coerceIn(iCoerceIn, 0, editingBuffer.ColorUtils.length());
        editingBuffer.FlutterError(iCoerceIn2);
        editingBuffer.IsEnabledMessageCompanion(iCoerceIn3);
    }

    public static final void IsEnabledMessage(EditingBuffer editingBuffer, int i, int i2) {
        if (i < 0 || i2 < 0) {
            StringBuilder sb = new StringBuilder("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ");
            sb.append(i);
            sb.append(" and ");
            sb.append(i2);
            sb.append(" respectively.");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        int i3 = editingBuffer.Messages_gKt;
        int length = i3 + i2;
        if (((i2 ^ length) & (i3 ^ length)) < 0) {
            length = editingBuffer.ColorUtils.length();
        }
        editingBuffer.IsEnabledMessage(editingBuffer.Messages_gKt, Math.min(length, editingBuffer.ColorUtils.length()));
        int i4 = editingBuffer.WakelockPlusApiCompanion;
        int i5 = i4 - i;
        if (((i ^ i4) & (i4 ^ i5)) < 0) {
            i5 = 0;
        }
        editingBuffer.IsEnabledMessage(Math.max(0, i5), editingBuffer.WakelockPlusApiCompanion);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtilsCompanion(androidx.compose.foundation.text2.input.internal.EditingBuffer r7, int r8, int r9) {
        /*
            if (r8 < 0) goto L8d
            if (r9 < 0) goto L8d
            r0 = 0
            r1 = r0
            r2 = r1
        L7:
            if (r2 >= r8) goto L3a
            int r3 = r1 + 1
            int r4 = r7.WakelockPlusApiCompanion
            if (r4 <= r3) goto L32
            int r4 = r7.WakelockPlusApiCompanion
            int r4 = r4 - r3
            int r4 = r4 + (-1)
            androidx.compose.foundation.text2.input.internal.PartialGapBuffer r5 = r7.ColorUtils
            char r4 = r5.charAt(r4)
            int r5 = r7.WakelockPlusApiCompanion
            int r5 = r5 - r3
            androidx.compose.foundation.text2.input.internal.PartialGapBuffer r6 = r7.ColorUtils
            char r5 = r6.charAt(r5)
            boolean r4 = java.lang.Character.isHighSurrogate(r4)
            if (r4 == 0) goto L32
            boolean r4 = java.lang.Character.isLowSurrogate(r5)
            if (r4 == 0) goto L32
            int r1 = r1 + 2
            goto L33
        L32:
            r1 = r3
        L33:
            int r3 = r7.WakelockPlusApiCompanion
            if (r1 == r3) goto L3a
            int r2 = r2 + 1
            goto L7
        L3a:
            r8 = r0
        L3b:
            if (r8 >= r9) goto L7c
            int r2 = r0 + 1
            int r3 = r7.Messages_gKt
            int r3 = r3 + r2
            androidx.compose.foundation.text2.input.internal.PartialGapBuffer r4 = r7.ColorUtils
            int r4 = r4.length()
            if (r3 >= r4) goto L6d
            int r3 = r7.Messages_gKt
            int r3 = r3 + r2
            int r3 = r3 + (-1)
            androidx.compose.foundation.text2.input.internal.PartialGapBuffer r4 = r7.ColorUtils
            char r3 = r4.charAt(r3)
            int r4 = r7.Messages_gKt
            int r4 = r4 + r2
            androidx.compose.foundation.text2.input.internal.PartialGapBuffer r5 = r7.ColorUtils
            char r4 = r5.charAt(r4)
            boolean r3 = java.lang.Character.isHighSurrogate(r3)
            if (r3 == 0) goto L6d
            boolean r3 = java.lang.Character.isLowSurrogate(r4)
            if (r3 == 0) goto L6d
            int r0 = r0 + 2
            goto L6e
        L6d:
            r0 = r2
        L6e:
            int r2 = r7.Messages_gKt
            int r2 = r2 + r0
            androidx.compose.foundation.text2.input.internal.PartialGapBuffer r3 = r7.ColorUtils
            int r3 = r3.length()
            if (r2 == r3) goto L7c
            int r8 = r8 + 1
            goto L3b
        L7c:
            int r8 = r7.Messages_gKt
            int r9 = r7.Messages_gKt
            int r9 = r9 + r0
            r7.IsEnabledMessage(r8, r9)
            int r8 = r7.WakelockPlusApiCompanion
            int r8 = r8 - r1
            int r9 = r7.WakelockPlusApiCompanion
            r7.IsEnabledMessage(r8, r9)
            return
        L8d:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were "
            r7.<init>(r0)
            r7.append(r8)
            java.lang.String r8 = " and "
            r7.append(r8)
            r7.append(r9)
            java.lang.String r8 = " respectively."
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.EditCommandKt.ColorUtilsCompanion(androidx.compose.foundation.text2.input.internal.EditingBuffer, int, int):void");
    }

    public static final void IsEnabledMessage(EditingBuffer editingBuffer) {
        editingBuffer.IsEnabledMessage = -1;
        editingBuffer.ColorUtilsCompanion = -1;
    }

    public static final void IsEnabledMessageCompanion(EditingBuffer editingBuffer, int i, int i2) {
        if (editingBuffer.IsEnabledMessage != -1) {
            editingBuffer.IsEnabledMessage = -1;
            editingBuffer.ColorUtilsCompanion = -1;
        }
        int iCoerceIn = RangesKt.coerceIn(i, 0, editingBuffer.ColorUtils.length());
        int iCoerceIn2 = RangesKt.coerceIn(i2, 0, editingBuffer.ColorUtils.length());
        if (iCoerceIn != iCoerceIn2) {
            if (iCoerceIn < iCoerceIn2) {
                editingBuffer.FlutterError(iCoerceIn, iCoerceIn2);
            } else {
                editingBuffer.FlutterError(iCoerceIn2, iCoerceIn);
            }
        }
    }

    public static final void ColorUtils(EditingBuffer editingBuffer, String str, int i) {
        if (editingBuffer.IsEnabledMessage != -1) {
            int i2 = editingBuffer.IsEnabledMessage;
            String str2 = str;
            editingBuffer.ColorUtils(i2, editingBuffer.ColorUtilsCompanion, str2);
            if (str2.length() > 0) {
                editingBuffer.FlutterError(i2, str.length() + i2);
            }
        } else {
            int i3 = editingBuffer.WakelockPlusApiCompanion;
            String str3 = str;
            editingBuffer.ColorUtils(i3, editingBuffer.Messages_gKt, str3);
            if (str3.length() > 0) {
                editingBuffer.FlutterError(i3, str.length() + i3);
            }
        }
        int i4 = editingBuffer.WakelockPlusApiCompanion;
        int i5 = editingBuffer.Messages_gKt;
        int iCoerceIn = RangesKt.coerceIn(i > 0 ? (r1 + i) - 1 : ((i4 == i5 ? i5 : -1) + i) - str.length(), 0, editingBuffer.ColorUtils.length());
        int iCoerceIn2 = RangesKt.coerceIn(iCoerceIn, 0, editingBuffer.ColorUtils.length());
        int iCoerceIn3 = RangesKt.coerceIn(iCoerceIn, 0, editingBuffer.ColorUtils.length());
        editingBuffer.FlutterError(iCoerceIn2);
        editingBuffer.IsEnabledMessageCompanion(iCoerceIn3);
    }
}
