package androidx.compose.ui.text.input;

import androidx.compose.ui.text.JvmCharHelpers_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000b8\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Landroidx/compose/ui/text/input/MoveCursorCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "Landroidx/compose/ui/text/input/EditingBuffer;", "p0", "", "ColorUtils", "(Landroidx/compose/ui/text/input/EditingBuffer;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MoveCursorCommand implements EditCommand {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof MoveCursorCommand) && this.IsEnabledMessage == ((MoveCursorCommand) p0).IsEnabledMessage;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveCursorCommand(amount=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void ColorUtils(EditingBuffer p0) {
        int i = p0.Messages_gKt;
        int i2 = p0.IsEnabledMessage;
        if (i != i2 || i2 == -1) {
            int i3 = p0.Messages_gKt;
            p0.FlutterError(i3, i3);
        }
        int i4 = p0.Messages_gKt;
        String string = p0.toString();
        int i5 = this.IsEnabledMessage;
        int i6 = 0;
        if (i5 <= 0) {
            int i7 = -i5;
            while (i6 < i7) {
                int iColorUtils = JvmCharHelpers_androidKt.ColorUtils(string, i4);
                if (iColorUtils == -1) {
                    break;
                }
                i6++;
                i4 = iColorUtils;
            }
        } else {
            while (i6 < i5) {
                int iIsEnabledMessage = JvmCharHelpers_androidKt.IsEnabledMessage(string, i4);
                if (iIsEnabledMessage == -1) {
                    break;
                }
                i6++;
                i4 = iIsEnabledMessage;
            }
        }
        p0.FlutterError(i4, i4);
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
