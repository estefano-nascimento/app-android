package androidx.compose.material3;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010\u0015JA\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0013\b\u0002\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\u0002\b\u001b2\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a¢\u0006\u0002\b\u001bH\u0007¢\u0006\u0002\u0010\u001dJ\"\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010&J\u008a\u0001\u0010%\u001a\u00020\u000f2\b\b\u0002\u0010'\u001a\u00020!2\b\b\u0002\u0010(\u001a\u00020!2\b\b\u0002\u0010)\u001a\u00020!2\b\b\u0002\u0010*\u001a\u00020!2\b\b\u0002\u0010+\u001a\u00020!2\b\b\u0002\u0010,\u001a\u00020!2\b\b\u0002\u0010-\u001a\u00020!2\b\b\u0002\u0010.\u001a\u00020!2\b\b\u0002\u0010/\u001a\u00020!2\b\b\u0002\u00100\u001a\u00020!2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u00102\u001a\u00020!H\u0007ø\u0001\u0000¢\u0006\u0004\b3\u00104J'\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u0002082\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010:R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006;"}, d2 = {"Landroidx/compose/material3/SegmentedButtonDefaults;", "", "()V", "BorderWidth", "Landroidx/compose/ui/unit/Dp;", "getBorderWidth-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "IconSize", "getIconSize-D9Ej5fM", "baseShape", "Landroidx/compose/foundation/shape/CornerBasedShape;", "getBaseShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/shape/CornerBasedShape;", "defaultSegmentedButtonColors", "Landroidx/compose/material3/SegmentedButtonColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultSegmentedButtonColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SegmentedButtonColors;", "ActiveIcon", "", "(Landroidx/compose/runtime/Composer;I)V", "Icon", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "activeContent", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "inactiveContent", "(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "borderStroke", "Landroidx/compose/foundation/BorderStroke;", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "width", "borderStroke-l07J4OM", "(JF)Landroidx/compose/foundation/BorderStroke;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SegmentedButtonColors;", "activeContainerColor", "activeContentColor", "activeBorderColor", "inactiveContainerColor", "inactiveContentColor", "inactiveBorderColor", "disabledActiveContainerColor", "disabledActiveContentColor", "disabledActiveBorderColor", "disabledInactiveContainerColor", "disabledInactiveContentColor", "disabledInactiveBorderColor", "colors-XqyqHi0", "(JJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SegmentedButtonColors;", "itemShape", "Landroidx/compose/ui/graphics/Shape;", FirebaseAnalytics.Param.INDEX, "", "count", "(IILandroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/graphics/Shape;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SegmentedButtonDefaults {
    private static final float ColorUtils;
    public static final SegmentedButtonDefaults ColorUtilsCompanion = new SegmentedButtonDefaults();
    private static final float IsEnabledMessage;

    private SegmentedButtonDefaults() {
    }

    public static SegmentedButtonColors IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(679457321);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        SegmentedButtonColors segmentedButtonColors = colorSchemeFlutterError.IEngagementSignalsCallbackDefault;
        if (segmentedButtonColors == null) {
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens = OutlinedSegmentedButtonTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedSegmentedButtonTokens.Messages_gKt());
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens2 = OutlinedSegmentedButtonTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedSegmentedButtonTokens.WakelockPlusApiCompanion());
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens3 = OutlinedSegmentedButtonTokens.INSTANCE;
            long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedSegmentedButtonTokens.ToggleMessageCompanion());
            long write = colorSchemeFlutterError.getWrite();
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens4 = OutlinedSegmentedButtonTokens.INSTANCE;
            long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedSegmentedButtonTokens.WakelockPlusApiCompanionExternalSyntheticLambda0());
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens5 = OutlinedSegmentedButtonTokens.INSTANCE;
            long jColorUtilsCompanion5 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedSegmentedButtonTokens.ToggleMessageCompanion());
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens6 = OutlinedSegmentedButtonTokens.INSTANCE;
            long jColorUtilsCompanion6 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedSegmentedButtonTokens.Messages_gKt());
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens7 = OutlinedSegmentedButtonTokens.INSTANCE;
            long jColorUtilsCompanion7 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedSegmentedButtonTokens.ColorUtilsCompanion());
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens8 = OutlinedSegmentedButtonTokens.INSTANCE;
            long jFlutterError = Color.FlutterError(jColorUtilsCompanion7, OutlinedSegmentedButtonTokens.IsEnabledMessageCompanion());
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens9 = OutlinedSegmentedButtonTokens.INSTANCE;
            long jColorUtilsCompanion8 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedSegmentedButtonTokens.ToggleMessageCompanion());
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens10 = OutlinedSegmentedButtonTokens.INSTANCE;
            long jFlutterError2 = Color.FlutterError(jColorUtilsCompanion8, OutlinedSegmentedButtonTokens.IsEnabledMessage());
            long write2 = colorSchemeFlutterError.getWrite();
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens11 = OutlinedSegmentedButtonTokens.INSTANCE;
            long jColorUtilsCompanion9 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedSegmentedButtonTokens.ColorUtilsCompanion());
            OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens12 = OutlinedSegmentedButtonTokens.INSTANCE;
            segmentedButtonColors = new SegmentedButtonColors(jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, write, jColorUtilsCompanion4, jColorUtilsCompanion5, jColorUtilsCompanion6, jFlutterError, jFlutterError2, write2, jColorUtilsCompanion9, ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedSegmentedButtonTokens.ToggleMessageCompanion()), null);
            colorSchemeFlutterError.IEngagementSignalsCallbackDefault = segmentedButtonColors;
        }
        composer.Messages_gKt();
        return segmentedButtonColors;
    }

    static {
        OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens = OutlinedSegmentedButtonTokens.INSTANCE;
        ColorUtils = OutlinedSegmentedButtonTokens.WakelockPlusApi();
        OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens2 = OutlinedSegmentedButtonTokens.INSTANCE;
        IsEnabledMessage = OutlinedSegmentedButtonTokens.ColorUtils();
    }

    public final void IsEnabledMessage(Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-1273041460);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Icons.Filled filled = Icons.Filled.INSTANCE;
            IconKt.IsEnabledMessage(CheckKt.FlutterError(), null, SizeKt.ToggleMessageCompanion(Modifier.INSTANCE, IsEnabledMessage), 0L, composerFlutterError, 48, 8);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$ActiveIcon$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.ColorUtils.IsEnabledMessage(composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(final boolean r17, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r18, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r19, androidx.compose.runtime.Composer r20, final int r21, final int r22) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SegmentedButtonDefaults.IsEnabledMessageCompanion(boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static float ColorUtilsCompanion() {
        return IsEnabledMessage;
    }

    public static float FlutterError() {
        return ColorUtils;
    }
}
