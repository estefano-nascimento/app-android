package androidx.compose.ui.text.input;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014"}, d2 = {"Landroidx/compose/ui/text/input/DeleteSurroundingTextInCodePointsCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "", "p0", "p1", "<init>", "(II)V", "Landroidx/compose/ui/text/input/EditingBuffer;", "", "ColorUtils", "(Landroidx/compose/ui/text/input/EditingBuffer;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "I", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DeleteSurroundingTextInCodePointsCommand implements EditCommand {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    public DeleteSurroundingTextInCodePointsCommand(int i, int i2) {
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = i2;
        if (i < 0 || i2 < 0) {
            StringBuilder sb = new StringBuilder("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ");
            sb.append(i);
            sb.append(" and ");
            sb.append(i2);
            sb.append(" respectively.");
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof DeleteSurroundingTextInCodePointsCommand)) {
            return false;
        }
        DeleteSurroundingTextInCodePointsCommand deleteSurroundingTextInCodePointsCommand = (DeleteSurroundingTextInCodePointsCommand) p0;
        return this.IsEnabledMessage == deleteSurroundingTextInCodePointsCommand.IsEnabledMessage && this.ColorUtilsCompanion == deleteSurroundingTextInCodePointsCommand.ColorUtilsCompanion;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.IsEnabledMessage);
        sb.append(", lengthAfterCursor=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // androidx.compose.ui.text.input.EditCommand
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(androidx.compose.ui.text.input.EditingBuffer r9) {
        /*
            r8 = this;
            int r0 = r8.IsEnabledMessage
            r1 = 0
            r2 = r1
            r3 = r2
        L5:
            if (r3 >= r0) goto L32
            int r4 = r2 + 1
            int r5 = r9.Messages_gKt
            if (r5 <= r4) goto L2a
            int r5 = r9.Messages_gKt
            int r5 = r5 - r4
            int r5 = r5 + (-1)
            androidx.compose.ui.text.input.PartialGapBuffer r6 = r9.FlutterError
            char r5 = r6.IsEnabledMessage(r5)
            int r6 = r9.Messages_gKt
            int r6 = r6 - r4
            androidx.compose.ui.text.input.PartialGapBuffer r7 = r9.FlutterError
            char r6 = r7.IsEnabledMessage(r6)
            boolean r5 = androidx.compose.ui.text.input.EditCommandKt.ColorUtils(r5, r6)
            if (r5 == 0) goto L2a
            int r2 = r2 + 2
            goto L2b
        L2a:
            r2 = r4
        L2b:
            int r4 = r9.Messages_gKt
            if (r2 == r4) goto L32
            int r3 = r3 + 1
            goto L5
        L32:
            int r0 = r8.ColorUtilsCompanion
            r3 = r1
        L35:
            if (r3 >= r0) goto L70
            int r4 = r1 + 1
            int r5 = r9.IsEnabledMessage
            int r5 = r5 + r4
            androidx.compose.ui.text.input.PartialGapBuffer r6 = r9.FlutterError
            int r6 = r6.IsEnabledMessage()
            if (r5 >= r6) goto L61
            int r5 = r9.IsEnabledMessage
            int r5 = r5 + r4
            int r5 = r5 + (-1)
            androidx.compose.ui.text.input.PartialGapBuffer r6 = r9.FlutterError
            char r5 = r6.IsEnabledMessage(r5)
            int r6 = r9.IsEnabledMessage
            int r6 = r6 + r4
            androidx.compose.ui.text.input.PartialGapBuffer r7 = r9.FlutterError
            char r6 = r7.IsEnabledMessage(r6)
            boolean r5 = androidx.compose.ui.text.input.EditCommandKt.ColorUtils(r5, r6)
            if (r5 == 0) goto L61
            int r1 = r1 + 2
            goto L62
        L61:
            r1 = r4
        L62:
            int r4 = r9.IsEnabledMessage
            int r4 = r4 + r1
            androidx.compose.ui.text.input.PartialGapBuffer r5 = r9.FlutterError
            int r5 = r5.IsEnabledMessage()
            if (r4 == r5) goto L70
            int r3 = r3 + 1
            goto L35
        L70:
            int r0 = r9.IsEnabledMessage
            int r3 = r9.IsEnabledMessage
            int r3 = r3 + r1
            r9.ColorUtilsCompanion(r0, r3)
            int r0 = r9.Messages_gKt
            int r0 = r0 - r2
            int r1 = r9.Messages_gKt
            r9.ColorUtilsCompanion(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.input.DeleteSurroundingTextInCodePointsCommand.ColorUtils(androidx.compose.ui.text.input.EditingBuffer):void");
    }

    public final int hashCode() {
        return (this.IsEnabledMessage * 31) + this.ColorUtilsCompanion;
    }
}
