package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text2.input.InputTransformation;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R-\u0010\u0018\u001a\u001e\u0012\t\u0012\u00070\u0014¢\u0006\u0002\b\u0015\u0012\t\u0012\u00070\u0014¢\u0006\u0002\b\u0015\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/foundation/text2/input/InputTransformationByValue;", "Landroidx/compose/foundation/text2/input/InputTransformation;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text2/input/TextFieldBuffer;", "p1", "", "IsEnabledMessage", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/TextFieldBuffer;)V", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function2;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class InputTransformationByValue implements InputTransformation {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function2<CharSequence, CharSequence, CharSequence> ColorUtils;

    @Override // androidx.compose.foundation.text2.input.InputTransformation
    public final void IsEnabledMessage(TextFieldCharSequence p0, TextFieldBuffer p1) {
        TextFieldCharSequence textFieldCharSequenceIsEnabledMessageCompanion = TextFieldCharSequenceKt.IsEnabledMessageCompanion(p1.ColorUtils.toString(), p1.IsEnabledMessageCompanion, null);
        CharSequence charSequenceInvoke = this.ColorUtils.invoke(p0, textFieldCharSequenceIsEnabledMessageCompanion);
        if (charSequenceInvoke == textFieldCharSequenceIsEnabledMessageCompanion) {
            return;
        }
        if (charSequenceInvoke == p0) {
            p1.ColorUtilsCompanion();
        } else {
            p1.IsEnabledMessageCompanion(charSequenceInvoke);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InputTransformation.byValue(transformation=");
        sb.append(this.ColorUtils);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode();
    }

    @Override // androidx.compose.foundation.text2.input.InputTransformation
    public final /* synthetic */ KeyboardOptions IsEnabledMessage() {
        return InputTransformation.CC.FlutterError();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof InputTransformationByValue) && Intrinsics.areEqual(this.ColorUtils, ((InputTransformationByValue) p0).ColorUtils);
    }
}
