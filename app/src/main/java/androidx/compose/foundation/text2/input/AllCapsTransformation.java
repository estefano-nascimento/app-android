package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text2.input.TextFieldBuffer;
import androidx.compose.ui.text.StringKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.intl.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00138\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Landroidx/compose/foundation/text2/input/AllCapsTransformation;", "Landroidx/compose/foundation/text2/input/InputTransformation;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text2/input/TextFieldBuffer;", "p1", "", "IsEnabledMessage", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/TextFieldBuffer;)V", "Landroidx/compose/foundation/text/KeyboardOptions;", "Landroidx/compose/foundation/text/KeyboardOptions;", "()Landroidx/compose/foundation/text/KeyboardOptions;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/intl/Locale;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/intl/Locale;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class AllCapsTransformation implements InputTransformation {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final KeyboardOptions ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Locale FlutterError;

    @Override // androidx.compose.foundation.text2.input.InputTransformation
    public final void IsEnabledMessage(TextFieldCharSequence p0, TextFieldBuffer p1) {
        TextFieldBuffer.ChangeList changeList = p1.FlutterError;
        if (changeList == null) {
            changeList = EmptyChangeList.INSTANCE;
        }
        TextFieldBuffer.ChangeList changeList2 = changeList;
        for (int i = 0; i < changeList2.ColorUtilsCompanion(); i++) {
            long jColorUtils = changeList2.ColorUtils(i);
            changeList2.IsEnabledMessage(i);
            if (!TextRange.ColorUtils(jColorUtils)) {
                int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(jColorUtils);
                int iToggleMessage = TextRange.ToggleMessage(jColorUtils);
                String strIsEnabledMessage = StringKt.IsEnabledMessage(TextRangeKt.ColorUtilsCompanion(p1.ColorUtils, jColorUtils), this.FlutterError);
                p1.ColorUtils(iToggleMessageCompanion, iToggleMessage, strIsEnabledMessage, 0, strIsEnabledMessage.length());
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InputTransformation.allCaps(locale=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return this.FlutterError.hashCode();
    }

    @Override // androidx.compose.foundation.text2.input.InputTransformation
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final KeyboardOptions getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof AllCapsTransformation) && Intrinsics.areEqual(this.FlutterError, ((AllCapsTransformation) p0).FlutterError);
    }
}
