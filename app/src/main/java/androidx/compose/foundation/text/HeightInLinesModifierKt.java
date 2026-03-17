package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a(\u0010\u0006\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002"}, d2 = {"DefaultMinLines", "", "validateMinMaxLines", "", "minLines", "maxLines", "heightInLines", "Landroidx/compose/ui/Modifier;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "foundation_release", "typeface", ""}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HeightInLinesModifierKt {
    public static final void IsEnabledMessage(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            StringBuilder sb = new StringBuilder("both minLines ");
            sb.append(i);
            sb.append(" and maxLines ");
            sb.append(i2);
            sb.append(" must be greater than zero");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i <= i2) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("minLines ");
        sb2.append(i);
        sb2.append(" must be less than or equal to maxLines ");
        sb2.append(i2);
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    public static final Modifier IsEnabledMessage(Modifier modifier, final TextStyle textStyle, final int i, final int i2) {
        return ComposedModifierKt.ColorUtilsCompanion(modifier, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$heightInLines$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                ColorUtilsCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "heightInLines";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("minLines", Integer.valueOf(i)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("maxLines", Integer.valueOf(i2)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("textStyle", textStyle));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$heightInLines$2
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return IsEnabledMessageCompanion(modifier2, composer, num.intValue());
            }

            public final Modifier IsEnabledMessageCompanion(Modifier modifier2, Composer composer, int i3) {
                int iColorUtilsCompanion;
                int iFlutterError;
                float fColorUtils;
                float fColorUtils2;
                composer.IsEnabledMessage(408240218);
                HeightInLinesModifierKt.IsEnabledMessage(i, i2);
                if (i == 1 && i2 == Integer.MAX_VALUE) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    composer.Messages_gKt();
                    return companion;
                }
                Density density = (Density) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
                FontFamily.Resolver resolver = (FontFamily.Resolver) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.FlutterError());
                LayoutDirection layoutDirection = (LayoutDirection) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi());
                TextStyle textStyle2 = textStyle;
                composer.IsEnabledMessage(511388516);
                boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(textStyle2);
                boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(layoutDirection);
                Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
                if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = TextStyleKt.ColorUtils(textStyle2, layoutDirection);
                    composer.FlutterError(objICustomTabsCallback_Parcel);
                }
                composer.Messages_gKt();
                TextStyle textStyle3 = (TextStyle) objICustomTabsCallback_Parcel;
                composer.IsEnabledMessage(511388516);
                boolean zIsEnabledMessageCompanion3 = composer.IsEnabledMessageCompanion(resolver);
                boolean zIsEnabledMessageCompanion4 = composer.IsEnabledMessageCompanion(textStyle3);
                Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
                if ((zIsEnabledMessageCompanion3 | zIsEnabledMessageCompanion4) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                    FontFamily isEnabledMessage = textStyle3.ColorUtils.getIsEnabledMessage();
                    FontWeight toggleMessageCompanion = textStyle3.ColorUtils.getToggleMessageCompanion();
                    if (toggleMessageCompanion == null) {
                        FontWeight.Companion companion2 = FontWeight.INSTANCE;
                        toggleMessageCompanion = FontWeight.Companion.IsEnabledMessageCompanion();
                    }
                    FontStyle wakelockPlusApiCompanion = textStyle3.ColorUtils.getWakelockPlusApiCompanion();
                    if (wakelockPlusApiCompanion == null) {
                        FontStyle.Companion companion3 = FontStyle.INSTANCE;
                        iColorUtilsCompanion = FontStyle.Companion.ColorUtilsCompanion();
                    } else {
                        iColorUtilsCompanion = wakelockPlusApiCompanion.ColorUtils;
                    }
                    FontSynthesis toggleMessage = textStyle3.ColorUtils.getToggleMessage();
                    if (toggleMessage == null) {
                        FontSynthesis.Companion companion4 = FontSynthesis.INSTANCE;
                        iFlutterError = FontSynthesis.Companion.FlutterError();
                    } else {
                        iFlutterError = toggleMessage.ColorUtils;
                    }
                    objICustomTabsCallback_Parcel2 = resolver.FlutterError(isEnabledMessage, toggleMessageCompanion, iColorUtilsCompanion, iFlutterError);
                    composer.FlutterError(objICustomTabsCallback_Parcel2);
                }
                composer.Messages_gKt();
                State state = (State) objICustomTabsCallback_Parcel2;
                Object[] objArr = {density, resolver, textStyle, layoutDirection, state.getIsEnabledMessage()};
                composer.IsEnabledMessage(-568225417);
                boolean zIsEnabledMessageCompanion5 = false;
                for (int i4 = 0; i4 < 5; i4++) {
                    zIsEnabledMessageCompanion5 |= composer.IsEnabledMessageCompanion(objArr[i4]);
                }
                Object objICustomTabsCallback_Parcel3 = composer.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion5 || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel3 = Integer.valueOf(IntSize.IsEnabledMessageCompanion(TextFieldDelegateKt.FlutterError(textStyle3, density, resolver, TextFieldDelegateKt.ColorUtils(), 1)));
                    composer.FlutterError(objICustomTabsCallback_Parcel3);
                }
                composer.Messages_gKt();
                int iIntValue = ((Number) objICustomTabsCallback_Parcel3).intValue();
                Object[] objArr2 = {density, resolver, textStyle, layoutDirection, state.getIsEnabledMessage()};
                composer.IsEnabledMessage(-568225417);
                boolean zIsEnabledMessageCompanion6 = false;
                for (int i5 = 0; i5 < 5; i5++) {
                    zIsEnabledMessageCompanion6 |= composer.IsEnabledMessageCompanion(objArr2[i5]);
                }
                Object objICustomTabsCallback_Parcel4 = composer.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion6 || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(TextFieldDelegateKt.ColorUtils());
                    sb.append('\n');
                    sb.append(TextFieldDelegateKt.ColorUtils());
                    objICustomTabsCallback_Parcel4 = Integer.valueOf(IntSize.IsEnabledMessageCompanion(TextFieldDelegateKt.FlutterError(textStyle3, density, resolver, sb.toString(), 2)));
                    composer.FlutterError(objICustomTabsCallback_Parcel4);
                }
                composer.Messages_gKt();
                int iIntValue2 = ((Number) objICustomTabsCallback_Parcel4).intValue() - iIntValue;
                int i6 = i;
                Integer numValueOf = i6 == 1 ? null : Integer.valueOf(((i6 - 1) * iIntValue2) + iIntValue);
                int i7 = i2;
                Integer numValueOf2 = i7 != Integer.MAX_VALUE ? Integer.valueOf(iIntValue + (iIntValue2 * (i7 - 1))) : null;
                Modifier.Companion companion5 = Modifier.INSTANCE;
                if (numValueOf != null) {
                    fColorUtils = density.a_(numValueOf.intValue());
                } else {
                    Dp.Companion companion6 = Dp.INSTANCE;
                    fColorUtils = Dp.Companion.ColorUtils();
                }
                if (numValueOf2 != null) {
                    fColorUtils2 = density.a_(numValueOf2.intValue());
                } else {
                    Dp.Companion companion7 = Dp.INSTANCE;
                    fColorUtils2 = Dp.Companion.ColorUtils();
                }
                Modifier modifierColorUtils = SizeKt.ColorUtils(companion5, fColorUtils, fColorUtils2);
                composer.Messages_gKt();
                return modifierColorUtils;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        });
    }
}
