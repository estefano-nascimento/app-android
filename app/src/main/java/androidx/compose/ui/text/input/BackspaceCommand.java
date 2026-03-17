package androidx.compose.ui.text.input;

import androidx.compose.ui.text.JvmCharHelpers_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Landroidx/compose/ui/text/input/BackspaceCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "<init>", "()V", "Landroidx/compose/ui/text/input/EditingBuffer;", "p0", "", "ColorUtils", "(Landroidx/compose/ui/text/input/EditingBuffer;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BackspaceCommand implements EditCommand {
    public final boolean equals(Object p0) {
        return p0 instanceof BackspaceCommand;
    }

    public final int hashCode() {
        return Reflection.getOrCreateKotlinClass(getClass()).hashCode();
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void ColorUtils(EditingBuffer p0) {
        if (p0.ColorUtilsCompanion != -1) {
            p0.ColorUtilsCompanion(p0.ColorUtilsCompanion, p0.ColorUtils);
            return;
        }
        int i = p0.Messages_gKt;
        int i2 = p0.IsEnabledMessage;
        if (i != i2 || i2 == -1) {
            int i3 = p0.Messages_gKt;
            int i4 = p0.IsEnabledMessage;
            int i5 = p0.Messages_gKt;
            p0.FlutterError(i5, i5);
            p0.ColorUtilsCompanion(i3, i4);
            return;
        }
        int i6 = p0.Messages_gKt;
        int i7 = p0.IsEnabledMessage;
        if (i6 == i7 && i7 == 0) {
            return;
        }
        String string = p0.toString();
        int i8 = p0.Messages_gKt;
        int i9 = p0.IsEnabledMessage;
        if (i8 != i9) {
            i9 = -1;
        }
        int iColorUtils = JvmCharHelpers_androidKt.ColorUtils(string, i9);
        int i10 = p0.Messages_gKt;
        int i11 = p0.IsEnabledMessage;
        p0.ColorUtilsCompanion(iColorUtils, i10 == i11 ? i11 : -1);
    }

    public final String toString() {
        return "BackspaceCommand()";
    }
}
