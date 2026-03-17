package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "", "ColorUtilsCompanion", "(F)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextDelegateKt {
    public static final int ColorUtilsCompanion(float f) {
        return MathKt.roundToInt((float) Math.ceil(f));
    }

    public static /* synthetic */ TextDelegate FlutterError(TextDelegate textDelegate, AnnotatedString annotatedString, TextStyle textStyle, Density density, FontFamily.Resolver resolver, boolean z, List list) {
        TextOverflow.Companion companion = TextOverflow.INSTANCE;
        int iColorUtilsCompanion = TextOverflow.Companion.ColorUtilsCompanion();
        if (Intrinsics.areEqual(textDelegate.getWakelockPlusApiCompanionExternalSyntheticLambda1(), annotatedString) && Intrinsics.areEqual(textDelegate.getWakelockPlusApi(), textStyle)) {
            if (textDelegate.getMessages_gKt() == z && TextOverflow.IsEnabledMessageCompanion(textDelegate.getWakelockPlusApiCompanion(), iColorUtilsCompanion) && textDelegate.getColorUtils() == Integer.MAX_VALUE && textDelegate.getFlutterError() == 1) {
                if (Intrinsics.areEqual(textDelegate.getIsEnabledMessageCompanion(), density)) {
                    if (Intrinsics.areEqual(textDelegate.ToggleMessageCompanion(), list) && textDelegate.getColorUtilsCompanion() == resolver) {
                        return textDelegate;
                    }
                    return new TextDelegate(annotatedString, textStyle, Integer.MAX_VALUE, 1, z, iColorUtilsCompanion, density, resolver, list, null);
                }
            }
        }
        return new TextDelegate(annotatedString, textStyle, Integer.MAX_VALUE, 1, z, iColorUtilsCompanion, density, resolver, list, null);
    }
}
