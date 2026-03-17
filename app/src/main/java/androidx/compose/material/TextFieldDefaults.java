package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JP\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u00102\b\b\u0002\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%J×\u0001\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020\u00190*¢\u0006\u0002\b+2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0015\b\u0002\u0010/\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00100\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u00103\u001a\u0002042\u0013\b\u0002\u00105\u001a\r\u0012\u0004\u0012\u00020\u00190*¢\u0006\u0002\b+H\u0007¢\u0006\u0002\u00106JÂ\u0001\u00107\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020\u00190*¢\u0006\u0002\b+2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0015\b\u0002\u0010/\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00100\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010*¢\u0006\u0002\b+2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u00103\u001a\u000204H\u0007¢\u0006\u0002\u00108Jä\u0001\u00109\u001a\u00020 2\b\b\u0002\u0010:\u001a\u00020;2\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020;2\b\b\u0002\u0010>\u001a\u00020;2\b\b\u0002\u0010?\u001a\u00020;2\b\b\u0002\u0010@\u001a\u00020;2\b\b\u0002\u0010A\u001a\u00020;2\b\b\u0002\u0010B\u001a\u00020;2\b\b\u0002\u0010C\u001a\u00020;2\b\b\u0002\u0010D\u001a\u00020;2\b\b\u0002\u0010E\u001a\u00020;2\b\b\u0002\u0010F\u001a\u00020;2\b\b\u0002\u0010G\u001a\u00020;2\b\b\u0002\u0010H\u001a\u00020;2\b\b\u0002\u0010I\u001a\u00020;2\b\b\u0002\u0010J\u001a\u00020;2\b\b\u0002\u0010K\u001a\u00020;2\b\b\u0002\u0010L\u001a\u00020;2\b\b\u0002\u0010M\u001a\u00020;2\b\b\u0002\u0010N\u001a\u00020;2\b\b\u0002\u0010O\u001a\u00020;H\u0007ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ:\u0010R\u001a\u0002042\b\b\u0002\u0010S\u001a\u00020\u00062\b\b\u0002\u0010T\u001a\u00020\u00062\b\b\u0002\u0010U\u001a\u00020\u00062\b\b\u0002\u0010V\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\bW\u0010XJä\u0001\u0010Y\u001a\u00020 2\b\b\u0002\u0010:\u001a\u00020;2\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020;2\b\b\u0002\u0010>\u001a\u00020;2\b\b\u0002\u0010?\u001a\u00020;2\b\b\u0002\u0010Z\u001a\u00020;2\b\b\u0002\u0010[\u001a\u00020;2\b\b\u0002\u0010\\\u001a\u00020;2\b\b\u0002\u0010]\u001a\u00020;2\b\b\u0002\u0010D\u001a\u00020;2\b\b\u0002\u0010E\u001a\u00020;2\b\b\u0002\u0010F\u001a\u00020;2\b\b\u0002\u0010G\u001a\u00020;2\b\b\u0002\u0010H\u001a\u00020;2\b\b\u0002\u0010I\u001a\u00020;2\b\b\u0002\u0010J\u001a\u00020;2\b\b\u0002\u0010K\u001a\u00020;2\b\b\u0002\u0010L\u001a\u00020;2\b\b\u0002\u0010M\u001a\u00020;2\b\b\u0002\u0010N\u001a\u00020;2\b\b\u0002\u0010O\u001a\u00020;H\u0007ø\u0001\u0000¢\u0006\u0004\b^\u0010QJ:\u0010_\u001a\u0002042\b\b\u0002\u0010S\u001a\u00020\u00062\b\b\u0002\u0010U\u001a\u00020\u00062\b\b\u0002\u0010T\u001a\u00020\u00062\b\b\u0002\u0010V\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b`\u0010XJ:\u0010a\u001a\u0002042\b\b\u0002\u0010S\u001a\u00020\u00062\b\b\u0002\u0010T\u001a\u00020\u00062\b\b\u0002\u0010U\u001a\u00020\u00062\b\b\u0002\u0010V\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\bb\u0010XJJ\u0010c\u001a\u00020d*\u00020d2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010e\u001a\u00020\u00062\b\b\u0002\u0010f\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\bg\u0010hR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u000b\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\f\u0010\bR\u0019\u0010\r\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0015\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0016\u0010\bR\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006i"}, d2 = {"Landroidx/compose/material/TextFieldDefaults;", "", "()V", "BackgroundOpacity", "", "FocusedBorderThickness", "Landroidx/compose/ui/unit/Dp;", "getFocusedBorderThickness-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "IconOpacity", "MinHeight", "getMinHeight-D9Ej5fM", "MinWidth", "getMinWidth-D9Ej5fM", "OutlinedTextFieldShape", "Landroidx/compose/ui/graphics/Shape;", "getOutlinedTextFieldShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "TextFieldShape", "getTextFieldShape", "UnfocusedBorderThickness", "getUnfocusedBorderThickness-D9Ej5fM", "UnfocusedIndicatorLineOpacity", "BorderBox", "", "enabled", "", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "colors", "Landroidx/compose/material/TextFieldColors;", "shape", "focusedBorderThickness", "unfocusedBorderThickness", "BorderBox-nbWgWpA", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "OutlinedTextFieldDecorationBox", "value", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "singleLine", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "label", "placeholder", "leadingIcon", "trailingIcon", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "border", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "TextFieldDecorationBox", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;III)V", "outlinedTextFieldColors", "textColor", "Landroidx/compose/ui/graphics/Color;", "disabledTextColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "cursorColor", "errorCursorColor", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "outlinedTextFieldColors-dx8h9Zs", "(JJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIII)Landroidx/compose/material/TextFieldColors;", "outlinedTextFieldPadding", "start", "top", TtmlNode.END, "bottom", "outlinedTextFieldPadding-a9UjIt4", "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "textFieldColors", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "textFieldColors-dx8h9Zs", "textFieldWithLabelPadding", "textFieldWithLabelPadding-a9UjIt4", "textFieldWithoutLabelPadding", "textFieldWithoutLabelPadding-a9UjIt4", "indicatorLine", "Landroidx/compose/ui/Modifier;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "indicatorLine-gv0btCI", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material/TextFieldColors;FF)Landroidx/compose/ui/Modifier;", "material_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldDefaults {
    public static final TextFieldDefaults FlutterError = new TextFieldDefaults();
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(56.0f);
    private static final float ColorUtilsCompanion = Dp.FlutterError(280.0f);
    private static final float ColorUtils = Dp.FlutterError(1.0f);
    private static final float IsEnabledMessage = Dp.FlutterError(2.0f);

    public static Shape ColorUtilsCompanion(Composer composer) {
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        return MaterialTheme.IsEnabledMessage(composer).getIsEnabledMessage();
    }

    private TextFieldDefaults() {
    }

    public static Shape IsEnabledMessageCompanion(Composer composer) {
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        return CornerBasedShape.IsEnabledMessage(MaterialTheme.IsEnabledMessage(composer).getIsEnabledMessage(), null, null, CornerSizeKt.IsEnabledMessageCompanion(), CornerSizeKt.IsEnabledMessageCompanion(), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(final boolean r20, final boolean r21, final androidx.compose.foundation.interaction.InteractionSource r22, final androidx.compose.material.TextFieldColors r23, androidx.compose.ui.graphics.Shape r24, float r25, float r26, androidx.compose.runtime.Composer r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TextFieldDefaults.ColorUtilsCompanion(boolean, boolean, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.material.TextFieldColors, androidx.compose.ui.graphics.Shape, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    private static /* synthetic */ PaddingValues FlutterError() {
        return PaddingKt.IsEnabledMessageCompanion(TextFieldImplKt.IsEnabledMessage(), TextFieldImplKt.IsEnabledMessage(), TextFieldImplKt.IsEnabledMessage(), TextFieldImplKt.IsEnabledMessage());
    }

    public static TextFieldColors FlutterError(Composer composer) {
        composer.IsEnabledMessage(231892599);
        long jFlutterError = Color.FlutterError(((Color) composer.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt, ((Number) composer.IsEnabledMessage((CompositionLocal) ContentAlphaKt.FlutterError())).floatValue());
        ContentAlpha contentAlpha = ContentAlpha.INSTANCE;
        long jFlutterError2 = Color.FlutterError(jFlutterError, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jFlutterError3 = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.12f);
        MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
        long jToggleMessageCompanion = MaterialTheme.FlutterError(composer).ToggleMessageCompanion();
        MaterialTheme materialTheme3 = MaterialTheme.INSTANCE;
        long jIsEnabledMessage = MaterialTheme.FlutterError(composer).IsEnabledMessage();
        MaterialTheme materialTheme4 = MaterialTheme.INSTANCE;
        long jToggleMessageCompanion2 = MaterialTheme.FlutterError(composer).ToggleMessageCompanion();
        ContentAlpha contentAlpha2 = ContentAlpha.INSTANCE;
        long jFlutterError4 = Color.FlutterError(jToggleMessageCompanion2, ContentAlpha.ColorUtils(composer));
        MaterialTheme materialTheme5 = MaterialTheme.INSTANCE;
        long jFlutterError5 = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.42f);
        ContentAlpha contentAlpha3 = ContentAlpha.INSTANCE;
        long jFlutterError6 = Color.FlutterError(jFlutterError5, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme6 = MaterialTheme.INSTANCE;
        long jIsEnabledMessage2 = MaterialTheme.FlutterError(composer).IsEnabledMessage();
        MaterialTheme materialTheme7 = MaterialTheme.INSTANCE;
        long jFlutterError7 = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.54f);
        ContentAlpha contentAlpha4 = ContentAlpha.INSTANCE;
        long jFlutterError8 = Color.FlutterError(jFlutterError7, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme8 = MaterialTheme.INSTANCE;
        long jFlutterError9 = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.54f);
        ContentAlpha contentAlpha5 = ContentAlpha.INSTANCE;
        long jFlutterError10 = Color.FlutterError(jFlutterError9, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme9 = MaterialTheme.INSTANCE;
        long jIsEnabledMessage3 = MaterialTheme.FlutterError(composer).IsEnabledMessage();
        MaterialTheme materialTheme10 = MaterialTheme.INSTANCE;
        long jToggleMessageCompanion3 = MaterialTheme.FlutterError(composer).ToggleMessageCompanion();
        ContentAlpha contentAlpha6 = ContentAlpha.INSTANCE;
        long jFlutterError11 = Color.FlutterError(jToggleMessageCompanion3, ContentAlpha.ColorUtils(composer));
        MaterialTheme materialTheme11 = MaterialTheme.INSTANCE;
        long jWakelockPlusApi = MaterialTheme.FlutterError(composer).WakelockPlusApi();
        ContentAlpha contentAlpha7 = ContentAlpha.INSTANCE;
        long jFlutterError12 = Color.FlutterError(jWakelockPlusApi, ContentAlpha.ColorUtilsCompanion(composer));
        ContentAlpha contentAlpha8 = ContentAlpha.INSTANCE;
        long jFlutterError13 = Color.FlutterError(jFlutterError12, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme12 = MaterialTheme.INSTANCE;
        long jIsEnabledMessage4 = MaterialTheme.FlutterError(composer).IsEnabledMessage();
        MaterialTheme materialTheme13 = MaterialTheme.INSTANCE;
        long jWakelockPlusApi2 = MaterialTheme.FlutterError(composer).WakelockPlusApi();
        ContentAlpha contentAlpha9 = ContentAlpha.INSTANCE;
        long jFlutterError14 = Color.FlutterError(jWakelockPlusApi2, ContentAlpha.ColorUtilsCompanion(composer));
        ContentAlpha contentAlpha10 = ContentAlpha.INSTANCE;
        DefaultTextFieldColors defaultTextFieldColors = new DefaultTextFieldColors(jFlutterError, jFlutterError2, jToggleMessageCompanion, jIsEnabledMessage, jFlutterError4, jFlutterError5, jIsEnabledMessage2, jFlutterError6, jFlutterError7, jFlutterError8, jFlutterError7, jFlutterError9, jFlutterError10, jIsEnabledMessage3, jFlutterError3, jFlutterError11, jFlutterError12, jFlutterError13, jIsEnabledMessage4, jFlutterError14, Color.FlutterError(jFlutterError14, ContentAlpha.FlutterError(composer)), (byte) 0);
        composer.Messages_gKt();
        return defaultTextFieldColors;
    }

    public static TextFieldColors IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(1762667317);
        long jFlutterError = Color.FlutterError(((Color) composer.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt, ((Number) composer.IsEnabledMessage((CompositionLocal) ContentAlphaKt.FlutterError())).floatValue());
        ContentAlpha contentAlpha = ContentAlpha.INSTANCE;
        long jFlutterError2 = Color.FlutterError(jFlutterError, ContentAlpha.FlutterError(composer));
        Color.Companion companion = Color.INSTANCE;
        long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jToggleMessageCompanion = MaterialTheme.FlutterError(composer).ToggleMessageCompanion();
        MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
        long jIsEnabledMessage2 = MaterialTheme.FlutterError(composer).IsEnabledMessage();
        MaterialTheme materialTheme3 = MaterialTheme.INSTANCE;
        long jToggleMessageCompanion2 = MaterialTheme.FlutterError(composer).ToggleMessageCompanion();
        ContentAlpha contentAlpha2 = ContentAlpha.INSTANCE;
        long jFlutterError3 = Color.FlutterError(jToggleMessageCompanion2, ContentAlpha.ColorUtils(composer));
        MaterialTheme materialTheme4 = MaterialTheme.INSTANCE;
        long jWakelockPlusApi = MaterialTheme.FlutterError(composer).WakelockPlusApi();
        ContentAlpha contentAlpha3 = ContentAlpha.INSTANCE;
        long jFlutterError4 = Color.FlutterError(jWakelockPlusApi, ContentAlpha.FlutterError(composer));
        ContentAlpha contentAlpha4 = ContentAlpha.INSTANCE;
        long jFlutterError5 = Color.FlutterError(jFlutterError4, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme5 = MaterialTheme.INSTANCE;
        long jIsEnabledMessage3 = MaterialTheme.FlutterError(composer).IsEnabledMessage();
        MaterialTheme materialTheme6 = MaterialTheme.INSTANCE;
        long jFlutterError6 = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.54f);
        ContentAlpha contentAlpha5 = ContentAlpha.INSTANCE;
        long jFlutterError7 = Color.FlutterError(jFlutterError6, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme7 = MaterialTheme.INSTANCE;
        long jFlutterError8 = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.54f);
        ContentAlpha contentAlpha6 = ContentAlpha.INSTANCE;
        long jFlutterError9 = Color.FlutterError(jFlutterError8, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme8 = MaterialTheme.INSTANCE;
        long jIsEnabledMessage4 = MaterialTheme.FlutterError(composer).IsEnabledMessage();
        MaterialTheme materialTheme9 = MaterialTheme.INSTANCE;
        long jToggleMessageCompanion3 = MaterialTheme.FlutterError(composer).ToggleMessageCompanion();
        ContentAlpha contentAlpha7 = ContentAlpha.INSTANCE;
        long jFlutterError10 = Color.FlutterError(jToggleMessageCompanion3, ContentAlpha.ColorUtils(composer));
        MaterialTheme materialTheme10 = MaterialTheme.INSTANCE;
        long jWakelockPlusApi2 = MaterialTheme.FlutterError(composer).WakelockPlusApi();
        ContentAlpha contentAlpha8 = ContentAlpha.INSTANCE;
        long jFlutterError11 = Color.FlutterError(jWakelockPlusApi2, ContentAlpha.ColorUtilsCompanion(composer));
        ContentAlpha contentAlpha9 = ContentAlpha.INSTANCE;
        long jFlutterError12 = Color.FlutterError(jFlutterError11, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme11 = MaterialTheme.INSTANCE;
        long jIsEnabledMessage5 = MaterialTheme.FlutterError(composer).IsEnabledMessage();
        MaterialTheme materialTheme12 = MaterialTheme.INSTANCE;
        long jWakelockPlusApi3 = MaterialTheme.FlutterError(composer).WakelockPlusApi();
        ContentAlpha contentAlpha10 = ContentAlpha.INSTANCE;
        long jFlutterError13 = Color.FlutterError(jWakelockPlusApi3, ContentAlpha.ColorUtilsCompanion(composer));
        ContentAlpha contentAlpha11 = ContentAlpha.INSTANCE;
        DefaultTextFieldColors defaultTextFieldColors = new DefaultTextFieldColors(jFlutterError, jFlutterError2, jToggleMessageCompanion, jIsEnabledMessage2, jFlutterError3, jFlutterError4, jIsEnabledMessage3, jFlutterError5, jFlutterError6, jFlutterError7, jFlutterError6, jFlutterError8, jFlutterError9, jIsEnabledMessage4, jIsEnabledMessage, jFlutterError10, jFlutterError11, jFlutterError12, jIsEnabledMessage5, jFlutterError13, Color.FlutterError(jFlutterError13, ContentAlpha.FlutterError(composer)), (byte) 0);
        composer.Messages_gKt();
        return defaultTextFieldColors;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(final java.lang.String r37, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, final boolean r39, final boolean r40, final androidx.compose.ui.text.input.VisualTransformation r41, final androidx.compose.foundation.interaction.InteractionSource r42, boolean r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r45, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r46, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.material.TextFieldColors r48, androidx.compose.foundation.layout.PaddingValues r49, androidx.compose.runtime.Composer r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instruction units count: 784
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TextFieldDefaults.IsEnabledMessage(java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.interaction.InteractionSource, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.material.TextFieldColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(final java.lang.String r31, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, final boolean r33, final boolean r34, final androidx.compose.ui.text.input.VisualTransformation r35, final androidx.compose.foundation.interaction.InteractionSource r36, boolean r37, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.material.TextFieldColors r42, androidx.compose.foundation.layout.PaddingValues r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, androidx.compose.runtime.Composer r45, final int r46, final int r47, final int r48) {
        /*
            Method dump skipped, instruction units count: 822
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TextFieldDefaults.IsEnabledMessage(java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.interaction.InteractionSource, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.material.TextFieldColors, androidx.compose.foundation.layout.PaddingValues, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static /* synthetic */ Modifier ColorUtilsCompanion(Modifier modifier, final boolean z, final boolean z2, final InteractionSource interactionSource, final TextFieldColors textFieldColors) {
        final float f = IsEnabledMessage;
        final float f2 = ColorUtils;
        return ComposedModifierKt.ColorUtilsCompanion(modifier, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$indicatorLine-gv0btCI$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessageCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "indicatorLine";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(z)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("isError", Boolean.valueOf(z2)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("interactionSource", interactionSource));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("colors", textFieldColors));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("focusedIndicatorLineThickness", Dp.IsEnabledMessageCompanion(f)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("unfocusedIndicatorLineThickness", Dp.IsEnabledMessageCompanion(f2)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.material.TextFieldDefaults$indicatorLine$2
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return ColorUtilsCompanion(modifier2, composer, num.intValue());
            }

            public final Modifier ColorUtilsCompanion(Modifier modifier2, Composer composer, int i) {
                composer.IsEnabledMessage(1398930845);
                Modifier modifierIsEnabledMessageCompanion = TextFieldKt.IsEnabledMessageCompanion(Modifier.INSTANCE, (BorderStroke) TextFieldDefaultsKt.IsEnabledMessageCompanion(z, z2, interactionSource, textFieldColors, f, f2, composer, 0).getIsEnabledMessage());
                composer.Messages_gKt();
                return modifierIsEnabledMessageCompanion;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        });
    }

    public static float ColorUtils() {
        return ColorUtilsCompanion;
    }

    public static float IsEnabledMessageCompanion() {
        return IsEnabledMessageCompanion;
    }
}
