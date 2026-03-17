package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text.StringHelpers_jvmKt;
import androidx.compose.foundation.text2.input.internal.CodepointHelpers_jvmKt;
import androidx.compose.foundation.text2.input.internal.OffsetMappingCalculator;
import androidx.compose.foundation.text2.input.internal.OpArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0004\u001a\u00020\t*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0004\u0010\n"}, d2 = {"Landroidx/compose/foundation/text2/input/CodepointTransformation$Companion;", "", "p0", "Landroidx/compose/foundation/text2/input/CodepointTransformation;", "IsEnabledMessageCompanion", "()Landroidx/compose/foundation/text2/input/CodepointTransformation;", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text2/input/internal/OffsetMappingCalculator;", "p1", "", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/CodepointTransformation;Landroidx/compose/foundation/text2/input/internal/OffsetMappingCalculator;)Ljava/lang/CharSequence;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CodepointTransformationKt {
    public static final CodepointTransformation IsEnabledMessageCompanion() {
        return new MaskCodepointTransformation(Typography.bullet);
    }

    public static final CharSequence IsEnabledMessageCompanion(TextFieldCharSequence textFieldCharSequence, CodepointTransformation codepointTransformation, OffsetMappingCalculator offsetMappingCalculator) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        while (i < textFieldCharSequence.length()) {
            int iFlutterError = CodepointHelpers_jvmKt.FlutterError(textFieldCharSequence, i);
            int iIsEnabledMessage = codepointTransformation.IsEnabledMessage(i2, iFlutterError);
            int iIsEnabledMessageCompanion = CodepointHelpers_jvmKt.IsEnabledMessageCompanion(iFlutterError);
            if (iIsEnabledMessage != iFlutterError) {
                int iIsEnabledMessageCompanion2 = CodepointHelpers_jvmKt.IsEnabledMessageCompanion(iIsEnabledMessage);
                int length = sb.length();
                int length2 = sb.length() + iIsEnabledMessageCompanion;
                if (iIsEnabledMessageCompanion2 < 0) {
                    StringBuilder sb2 = new StringBuilder("Expected newLen to be ≥ 0, was ");
                    sb2.append(iIsEnabledMessageCompanion2);
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
                int iMin = Math.min(length, length2);
                int iMax = Math.max(iMin, length2) - iMin;
                if (iMax >= 2 || iMax != iIsEnabledMessageCompanion2) {
                    int i3 = offsetMappingCalculator.IsEnabledMessageCompanion + 1;
                    if (i3 > OpArray.IsEnabledMessageCompanion(offsetMappingCalculator.ColorUtilsCompanion)) {
                        offsetMappingCalculator.ColorUtilsCompanion = OpArray.ColorUtilsCompanion(offsetMappingCalculator.ColorUtilsCompanion, Math.max(i3 * 2, OpArray.IsEnabledMessageCompanion(offsetMappingCalculator.ColorUtilsCompanion) * 2));
                    }
                    OpArray.ColorUtils(offsetMappingCalculator.ColorUtilsCompanion, offsetMappingCalculator.IsEnabledMessageCompanion, iMin, iMax, iIsEnabledMessageCompanion2);
                    offsetMappingCalculator.IsEnabledMessageCompanion = i3;
                }
                z = true;
            }
            StringHelpers_jvmKt.ColorUtils(sb, iIsEnabledMessage);
            i += iIsEnabledMessageCompanion;
            i2++;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return z ? string : textFieldCharSequence;
    }
}
