package androidx.compose.ui.text.input;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014"}, d2 = {"Landroidx/compose/ui/text/input/SetComposingRegionCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "", "p0", "p1", "<init>", "(II)V", "Landroidx/compose/ui/text/input/EditingBuffer;", "", "ColorUtils", "(Landroidx/compose/ui/text/input/EditingBuffer;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "I", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SetComposingRegionCommand implements EditCommand {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    public SetComposingRegionCommand(int i, int i2) {
        this.IsEnabledMessage = i;
        this.FlutterError = i2;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SetComposingRegionCommand)) {
            return false;
        }
        SetComposingRegionCommand setComposingRegionCommand = (SetComposingRegionCommand) p0;
        return this.IsEnabledMessage == setComposingRegionCommand.IsEnabledMessage && this.FlutterError == setComposingRegionCommand.FlutterError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.IsEnabledMessage);
        sb.append(", end=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void ColorUtils(EditingBuffer p0) {
        if (p0.ColorUtilsCompanion != -1) {
            p0.ColorUtilsCompanion = -1;
            p0.ColorUtils = -1;
        }
        int iCoerceIn = RangesKt.coerceIn(this.IsEnabledMessage, 0, p0.FlutterError.IsEnabledMessage());
        int iCoerceIn2 = RangesKt.coerceIn(this.FlutterError, 0, p0.FlutterError.IsEnabledMessage());
        if (iCoerceIn != iCoerceIn2) {
            if (iCoerceIn < iCoerceIn2) {
                p0.IsEnabledMessageCompanion(iCoerceIn, iCoerceIn2);
            } else {
                p0.IsEnabledMessageCompanion(iCoerceIn2, iCoerceIn);
            }
        }
    }

    public final int hashCode() {
        return (this.IsEnabledMessage * 31) + this.FlutterError;
    }
}
