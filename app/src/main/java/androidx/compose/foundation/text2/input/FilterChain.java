package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text.KeyboardOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00178WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016"}, d2 = {"Landroidx/compose/foundation/text2/input/FilterChain;", "Landroidx/compose/foundation/text2/input/InputTransformation;", "p0", "p1", "<init>", "(Landroidx/compose/foundation/text2/input/InputTransformation;Landroidx/compose/foundation/text2/input/InputTransformation;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text2/input/TextFieldBuffer;", "", "IsEnabledMessage", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/TextFieldBuffer;)V", "ColorUtils", "Landroidx/compose/foundation/text2/input/InputTransformation;", "Landroidx/compose/foundation/text/KeyboardOptions;", "()Landroidx/compose/foundation/text/KeyboardOptions;", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FilterChain implements InputTransformation {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final InputTransformation IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final InputTransformation ColorUtilsCompanion;

    public FilterChain(InputTransformation inputTransformation, InputTransformation inputTransformation2) {
        this.IsEnabledMessage = inputTransformation;
        this.ColorUtilsCompanion = inputTransformation2;
    }

    @Override // androidx.compose.foundation.text2.input.InputTransformation
    public final KeyboardOptions IsEnabledMessage() {
        KeyboardOptions keyboardOptionsIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
        return keyboardOptionsIsEnabledMessage == null ? this.IsEnabledMessage.IsEnabledMessage() : keyboardOptionsIsEnabledMessage;
    }

    @Override // androidx.compose.foundation.text2.input.InputTransformation
    public final void IsEnabledMessage(TextFieldCharSequence p0, TextFieldBuffer p1) {
        this.IsEnabledMessage.IsEnabledMessage(p0, p1);
        this.ColorUtilsCompanion.IsEnabledMessage(p0, p1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.IsEnabledMessage);
        sb.append(".then(");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        FilterChain filterChain = (FilterChain) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, filterChain.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, filterChain.ColorUtilsCompanion) && Intrinsics.areEqual(IsEnabledMessage(), filterChain.IsEnabledMessage());
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        int iHashCode2 = this.ColorUtilsCompanion.hashCode();
        KeyboardOptions keyboardOptionsIsEnabledMessage = IsEnabledMessage();
        return (((iHashCode * 31) + iHashCode2) * 32) + (keyboardOptionsIsEnabledMessage != null ? keyboardOptionsIsEnabledMessage.hashCode() : 0);
    }
}
