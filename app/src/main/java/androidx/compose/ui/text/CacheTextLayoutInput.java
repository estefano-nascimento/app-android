package androidx.compose.ui.text;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.TextUnit;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/ui/text/CacheTextLayoutInput;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/text/TextLayoutInput;", "FlutterError", "Landroidx/compose/ui/text/TextLayoutInput;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CacheTextLayoutInput {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextLayoutInput ColorUtilsCompanion;

    public final int hashCode() {
        int i;
        int iHashCode;
        TextLayoutInput textLayoutInput = this.ColorUtilsCompanion;
        int iHashCode2 = textLayoutInput.getWakelockPlusApiCodec().hashCode();
        TextStyle toggleMessageCompanion = textLayoutInput.getToggleMessageCompanion();
        SpanStyle spanStyle = toggleMessageCompanion.ColorUtils;
        int iToggleMessageCompanion = TextUnit.ToggleMessageCompanion(spanStyle.WakelockPlusApi);
        FontWeight fontWeight = spanStyle.ToggleMessageCompanion;
        int iHashCode3 = fontWeight != null ? fontWeight.hashCode() : 0;
        FontStyle fontStyle = spanStyle.WakelockPlusApiCompanion;
        int iFlutterError = fontStyle != null ? FontStyle.FlutterError(fontStyle.ColorUtils) : 0;
        FontSynthesis fontSynthesis = spanStyle.ToggleMessage;
        int iFlutterError2 = fontSynthesis != null ? FontSynthesis.FlutterError(fontSynthesis.ColorUtils) : 0;
        FontFamily fontFamily = spanStyle.IsEnabledMessage;
        int iHashCode4 = fontFamily != null ? fontFamily.hashCode() : 0;
        String str = spanStyle.FlutterError;
        int iHashCode5 = str != null ? str.hashCode() : 0;
        int iToggleMessageCompanion2 = TextUnit.ToggleMessageCompanion(spanStyle.Messages_gKt);
        BaselineShift baselineShift = spanStyle.ColorUtils;
        int iColorUtilsCompanion = baselineShift != null ? BaselineShift.ColorUtilsCompanion(baselineShift.IsEnabledMessageCompanion) : 0;
        TextGeometricTransform textGeometricTransform = spanStyle._BOUNDARY;
        int iHashCode6 = textGeometricTransform != null ? textGeometricTransform.hashCode() : 0;
        LocaleList localeList = spanStyle.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (localeList != null) {
            iHashCode = localeList.hashCode();
            i = iFlutterError;
        } else {
            i = iFlutterError;
            iHashCode = 0;
        }
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(spanStyle.IsEnabledMessageCompanion);
        PlatformSpanStyle platformSpanStyle = spanStyle.ArtificialStackFrames;
        int iHashCode7 = (((((((((((((((((((((iToggleMessageCompanion * 31) + iHashCode3) * 31) + i) * 31) + iFlutterError2) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iToggleMessageCompanion2) * 31) + iColorUtilsCompanion) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda0) * 31) + (platformSpanStyle != null ? platformSpanStyle.hashCode() : 0);
        int iHashCode8 = toggleMessageCompanion.ColorUtilsCompanion.hashCode();
        PlatformTextStyle platformTextStyle = toggleMessageCompanion.IsEnabledMessageCompanion;
        int iHashCode9 = (((iHashCode7 * 31) + iHashCode8) * 31) + (platformTextStyle != null ? platformTextStyle.hashCode() : 0);
        int iHashCode10 = textLayoutInput.WakelockPlusApi().hashCode();
        int wakelockPlusApiCompanion = textLayoutInput.getWakelockPlusApiCompanion();
        int iM = UByte$$ExternalSyntheticBackport0.m(textLayoutInput.getToggleMessage());
        int iIsEnabledMessage = TextOverflow.IsEnabledMessage(textLayoutInput.getMessages_gKt());
        int iHashCode11 = textLayoutInput.getColorUtilsCompanion().hashCode();
        return (((((((((((((((((((iHashCode2 * 31) + iHashCode9) * 31) + iHashCode10) * 31) + wakelockPlusApiCompanion) * 31) + iM) * 31) + iIsEnabledMessage) * 31) + iHashCode11) * 31) + textLayoutInput.getColorUtils().hashCode()) * 31) + textLayoutInput.getIsEnabledMessage().hashCode()) * 31) + Constraints.WakelockPlusApiCompanion(textLayoutInput.getFlutterError())) * 31) + Constraints.Messages_gKt(textLayoutInput.getFlutterError());
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof CacheTextLayoutInput)) {
            return false;
        }
        TextLayoutInput textLayoutInput = this.ColorUtilsCompanion;
        CacheTextLayoutInput cacheTextLayoutInput = (CacheTextLayoutInput) p0;
        return Intrinsics.areEqual(textLayoutInput.getWakelockPlusApiCodec(), cacheTextLayoutInput.ColorUtilsCompanion.getWakelockPlusApiCodec()) && textLayoutInput.getToggleMessageCompanion().FlutterError(cacheTextLayoutInput.ColorUtilsCompanion.getToggleMessageCompanion()) && Intrinsics.areEqual(textLayoutInput.WakelockPlusApi(), cacheTextLayoutInput.ColorUtilsCompanion.WakelockPlusApi()) && textLayoutInput.getWakelockPlusApiCompanion() == cacheTextLayoutInput.ColorUtilsCompanion.getWakelockPlusApiCompanion() && textLayoutInput.getToggleMessage() == cacheTextLayoutInput.ColorUtilsCompanion.getToggleMessage() && TextOverflow.IsEnabledMessageCompanion(textLayoutInput.getMessages_gKt(), cacheTextLayoutInput.ColorUtilsCompanion.getMessages_gKt()) && Intrinsics.areEqual(textLayoutInput.getColorUtilsCompanion(), cacheTextLayoutInput.ColorUtilsCompanion.getColorUtilsCompanion()) && textLayoutInput.getColorUtils() == cacheTextLayoutInput.ColorUtilsCompanion.getColorUtils() && textLayoutInput.getIsEnabledMessage() == cacheTextLayoutInput.ColorUtilsCompanion.getIsEnabledMessage() && Constraints.WakelockPlusApiCompanion(textLayoutInput.getFlutterError()) == Constraints.WakelockPlusApiCompanion(cacheTextLayoutInput.ColorUtilsCompanion.getFlutterError()) && Constraints.Messages_gKt(textLayoutInput.getFlutterError()) == Constraints.Messages_gKt(cacheTextLayoutInput.ColorUtilsCompanion.getFlutterError());
    }
}
