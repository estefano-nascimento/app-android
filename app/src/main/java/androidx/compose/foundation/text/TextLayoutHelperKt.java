package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ar\u0010\u0017\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "p2", "", "p3", "", "p4", "Landroidx/compose/ui/text/style/TextOverflow;", "p5", "Landroidx/compose/ui/unit/Density;", "p6", "Landroidx/compose/ui/unit/LayoutDirection;", "p7", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p8", "Landroidx/compose/ui/unit/Constraints;", "p9", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IZILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;J)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextLayoutHelperKt {
    public static final boolean IsEnabledMessageCompanion(TextLayoutResult textLayoutResult, AnnotatedString annotatedString, TextStyle textStyle, List<AnnotatedString.Range<Placeholder>> list, int i, boolean z, int i2, Density density, LayoutDirection layoutDirection, FontFamily.Resolver resolver, long j) {
        TextLayoutInput isEnabledMessageCompanion = textLayoutResult.getIsEnabledMessageCompanion();
        if (textLayoutResult.getFlutterError().getIsEnabledMessage().ColorUtils() || !Intrinsics.areEqual(isEnabledMessageCompanion.getWakelockPlusApiCodec(), annotatedString) || !isEnabledMessageCompanion.getToggleMessageCompanion().FlutterError(textStyle) || !Intrinsics.areEqual(isEnabledMessageCompanion.WakelockPlusApi(), list) || isEnabledMessageCompanion.getWakelockPlusApiCompanion() != i || isEnabledMessageCompanion.getToggleMessage() != z || !TextOverflow.IsEnabledMessageCompanion(isEnabledMessageCompanion.getMessages_gKt(), i2) || !Intrinsics.areEqual(isEnabledMessageCompanion.getColorUtilsCompanion(), density) || isEnabledMessageCompanion.getColorUtils() != layoutDirection || !Intrinsics.areEqual(isEnabledMessageCompanion.getIsEnabledMessage(), resolver) || Constraints.WakelockPlusApi(j) != Constraints.WakelockPlusApi(isEnabledMessageCompanion.getFlutterError())) {
            return false;
        }
        if (!z) {
            TextOverflow.Companion companion = TextOverflow.INSTANCE;
            if (!TextOverflow.IsEnabledMessageCompanion(i2, TextOverflow.Companion.ColorUtils())) {
                return true;
            }
        }
        return Constraints.WakelockPlusApiCompanion(j) == Constraints.WakelockPlusApiCompanion(isEnabledMessageCompanion.getFlutterError()) && Constraints.Messages_gKt(j) == Constraints.Messages_gKt(isEnabledMessageCompanion.getFlutterError());
    }
}
