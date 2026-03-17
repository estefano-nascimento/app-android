package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0007\u001a\u00020\u00068\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/text/input/VisualTransformation;", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "Landroidx/compose/ui/text/input/TransformedText;", "FlutterError", "(Landroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/ui/text/AnnotatedString;)Landroidx/compose/ui/text/input/TransformedText;", "Landroidx/compose/ui/text/input/OffsetMapping;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/input/OffsetMapping;", "ColorUtils", "()Landroidx/compose/ui/text/input/OffsetMapping;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ValidatingOffsetMappingKt {
    private static final OffsetMapping ColorUtilsCompanion;

    static {
        OffsetMapping.Companion companion = OffsetMapping.INSTANCE;
        ColorUtilsCompanion = new ValidatingOffsetMapping(OffsetMapping.Companion.FlutterError(), 0, 0);
    }

    public static final TransformedText FlutterError(VisualTransformation visualTransformation, AnnotatedString annotatedString) {
        TransformedText transformedTextIsEnabledMessage = visualTransformation.IsEnabledMessage(annotatedString);
        return new TransformedText(transformedTextIsEnabledMessage.getIsEnabledMessage(), new ValidatingOffsetMapping(transformedTextIsEnabledMessage.getIsEnabledMessageCompanion(), annotatedString.length(), transformedTextIsEnabledMessage.getIsEnabledMessage().length()));
    }

    public static final OffsetMapping ColorUtils() {
        return ColorUtilsCompanion;
    }
}
