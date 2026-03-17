package androidx.compose.ui.text.input;

import androidx.compose.ui.text.AnnotatedString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0013"}, d2 = {"Landroidx/compose/ui/text/input/SetComposingTextCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;I)V", "Landroidx/compose/ui/text/AnnotatedString;", "(Landroidx/compose/ui/text/AnnotatedString;I)V", "Landroidx/compose/ui/text/input/EditingBuffer;", "", "ColorUtils", "(Landroidx/compose/ui/text/input/EditingBuffer;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Landroidx/compose/ui/text/AnnotatedString;", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SetComposingTextCommand implements EditCommand {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final AnnotatedString ColorUtilsCompanion;

    private SetComposingTextCommand(AnnotatedString annotatedString, int i) {
        this.ColorUtilsCompanion = annotatedString;
        this.IsEnabledMessageCompanion = i;
    }

    public SetComposingTextCommand(String str, int i) {
        this(new AnnotatedString(str, null, null, 6, null), i);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SetComposingTextCommand)) {
            return false;
        }
        SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) p0;
        return Intrinsics.areEqual(this.ColorUtilsCompanion.getColorUtils(), setComposingTextCommand.ColorUtilsCompanion.getColorUtils()) && this.IsEnabledMessageCompanion == setComposingTextCommand.IsEnabledMessageCompanion;
    }

    public final int hashCode() {
        return (this.ColorUtilsCompanion.getColorUtils().hashCode() * 31) + this.IsEnabledMessageCompanion;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.ColorUtilsCompanion.getColorUtils());
        sb.append("', newCursorPosition=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void ColorUtils(EditingBuffer p0) {
        if (p0.ColorUtilsCompanion != -1) {
            int i = p0.ColorUtilsCompanion;
            p0.IsEnabledMessage(p0.ColorUtilsCompanion, p0.ColorUtils, this.ColorUtilsCompanion.getColorUtils());
            if (this.ColorUtilsCompanion.getColorUtils().length() > 0) {
                p0.IsEnabledMessageCompanion(i, this.ColorUtilsCompanion.getColorUtils().length() + i);
            }
        } else {
            int i2 = p0.Messages_gKt;
            p0.IsEnabledMessage(p0.Messages_gKt, p0.IsEnabledMessage, this.ColorUtilsCompanion.getColorUtils());
            if (this.ColorUtilsCompanion.getColorUtils().length() > 0) {
                p0.IsEnabledMessageCompanion(i2, this.ColorUtilsCompanion.getColorUtils().length() + i2);
            }
        }
        int i3 = p0.Messages_gKt;
        int i4 = p0.IsEnabledMessage;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.IsEnabledMessageCompanion;
        int iCoerceIn = RangesKt.coerceIn(i6 > 0 ? (i5 + i6) - 1 : (i5 + i6) - this.ColorUtilsCompanion.getColorUtils().length(), 0, p0.FlutterError.IsEnabledMessage());
        p0.FlutterError(iCoerceIn, iCoerceIn);
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
