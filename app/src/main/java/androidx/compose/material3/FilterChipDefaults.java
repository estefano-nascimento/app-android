package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.FilterChipTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0015\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0016J\u008a\u0001\u0010\u0015\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00182\b\b\u0002\u0010!\u001a\u00020\u00182\b\b\u0002\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%JN\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010)\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020\u00042\b\b\u0002\u0010-\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b.\u0010/J^\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u00020\u00182\b\b\u0002\u00106\u001a\u00020\u00182\b\b\u0002\u00107\u001a\u00020\u00182\b\b\u0002\u00108\u001a\u00020\u00182\b\b\u0002\u00109\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0016J\u008a\u0001\u0010=\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00182\b\b\u0002\u0010!\u001a\u00020\u00182\b\b\u0002\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b>\u0010%JN\u0010?\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010)\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020\u00042\b\b\u0002\u0010-\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b@\u0010/R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006A"}, d2 = {"Landroidx/compose/material3/FilterChipDefaults;", "", "()V", "Height", "Landroidx/compose/ui/unit/Dp;", "getHeight-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultElevatedFilterChipColors", "Landroidx/compose/material3/SelectableChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultElevatedFilterChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SelectableChipColors;", "defaultFilterChipColors", "getDefaultFilterChipColors$material3_release", "elevatedFilterChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SelectableChipColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "labelColor", "iconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "elevatedFilterChipColors-XqyqHi0", "(JJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SelectableChipColors;", "elevatedFilterChipElevation", "Landroidx/compose/material3/SelectableChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "elevatedFilterChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SelectableChipElevation;", "filterChipBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "selected", "borderColor", "selectedBorderColor", "disabledBorderColor", "disabledSelectedBorderColor", "borderWidth", "selectedBorderWidth", "filterChipBorder-_7El2pE", "(ZZJJJJFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "filterChipColors", "filterChipColors-XqyqHi0", "filterChipElevation", "filterChipElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FilterChipDefaults {
    private static final float FlutterError;
    private static final float IsEnabledMessage;
    public static final FilterChipDefaults IsEnabledMessageCompanion = new FilterChipDefaults();

    private FilterChipDefaults() {
    }

    static {
        FilterChipTokens filterChipTokens = FilterChipTokens.INSTANCE;
        FlutterError = FilterChipTokens.IsEnabledMessageCompanion();
        FilterChipTokens filterChipTokens2 = FilterChipTokens.INSTANCE;
        IsEnabledMessage = FilterChipTokens.ICustomTabsServiceDefault();
    }

    public static SelectableChipElevation IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(-757972185);
        FilterChipTokens filterChipTokens = FilterChipTokens.INSTANCE;
        float fWakelockPlusApiCompanioncodec2 = FilterChipTokens.WakelockPlusApiCompanioncodec2();
        FilterChipTokens filterChipTokens2 = FilterChipTokens.INSTANCE;
        float fICustomTabsCallbackStub = FilterChipTokens.ICustomTabsCallbackStub();
        FilterChipTokens filterChipTokens3 = FilterChipTokens.INSTANCE;
        float fCoroutineDebuggingKt = FilterChipTokens.CoroutineDebuggingKt();
        FilterChipTokens filterChipTokens4 = FilterChipTokens.INSTANCE;
        float f_CREATION = FilterChipTokens._CREATION();
        FilterChipTokens filterChipTokens5 = FilterChipTokens.INSTANCE;
        SelectableChipElevation selectableChipElevation = new SelectableChipElevation(fWakelockPlusApiCompanioncodec2, fICustomTabsCallbackStub, fCoroutineDebuggingKt, f_CREATION, FilterChipTokens.Messages_gKt(), fWakelockPlusApiCompanioncodec2, (byte) 0);
        composer.Messages_gKt();
        return selectableChipElevation;
    }

    public static BorderStroke ColorUtilsCompanion(boolean z, boolean z2, Composer composer) {
        composer.IsEnabledMessage(-1138342447);
        FilterChipTokens filterChipTokens = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(FilterChipTokens.ICustomTabsService(), composer);
        Color.Companion companion = Color.INSTANCE;
        long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        FilterChipTokens filterChipTokens2 = FilterChipTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilterChipTokens.ICustomTabsCallback(), composer), 0.12f);
        Color.Companion companion2 = Color.INSTANCE;
        long jIsEnabledMessage2 = Color.Companion.IsEnabledMessage();
        FilterChipTokens filterChipTokens3 = FilterChipTokens.INSTANCE;
        float fICustomTabsCallbackStubProxy = FilterChipTokens.ICustomTabsCallbackStubProxy();
        FilterChipTokens filterChipTokens4 = FilterChipTokens.INSTANCE;
        float fICustomTabsCallback_Parcel = FilterChipTokens.ICustomTabsCallback_Parcel();
        if (!z) {
            jColorUtilsCompanion = z2 ? jIsEnabledMessage2 : jFlutterError;
        } else if (z2) {
            jColorUtilsCompanion = jIsEnabledMessage;
        }
        if (z2) {
            fICustomTabsCallbackStubProxy = fICustomTabsCallback_Parcel;
        }
        BorderStroke borderStrokeIsEnabledMessageCompanion = BorderStrokeKt.IsEnabledMessageCompanion(fICustomTabsCallbackStubProxy, jColorUtilsCompanion);
        composer.Messages_gKt();
        return borderStrokeIsEnabledMessageCompanion;
    }

    public static SelectableChipElevation IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(684803697);
        FilterChipTokens filterChipTokens = FilterChipTokens.INSTANCE;
        float fToggleMessage = FilterChipTokens.ToggleMessage();
        FilterChipTokens filterChipTokens2 = FilterChipTokens.INSTANCE;
        float fArtificialStackFrames = FilterChipTokens.ArtificialStackFrames();
        FilterChipTokens filterChipTokens3 = FilterChipTokens.INSTANCE;
        float fToggleMessageCompanion = FilterChipTokens.ToggleMessageCompanion();
        FilterChipTokens filterChipTokens4 = FilterChipTokens.INSTANCE;
        float fWakelockPlusApiCompanionExternalSyntheticLambda1 = FilterChipTokens.WakelockPlusApiCompanionExternalSyntheticLambda1();
        FilterChipTokens filterChipTokens5 = FilterChipTokens.INSTANCE;
        float fMessages_gKt = FilterChipTokens.Messages_gKt();
        FilterChipTokens filterChipTokens6 = FilterChipTokens.INSTANCE;
        SelectableChipElevation selectableChipElevation = new SelectableChipElevation(fToggleMessage, fArtificialStackFrames, fToggleMessageCompanion, fWakelockPlusApiCompanionExternalSyntheticLambda1, fMessages_gKt, FilterChipTokens.WakelockPlusApi(), (byte) 0);
        composer.Messages_gKt();
        return selectableChipElevation;
    }

    public static Shape ColorUtils(Composer composer) {
        composer.IsEnabledMessage(-1598643637);
        FilterChipTokens filterChipTokens = FilterChipTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(FilterChipTokens.ColorUtilsCompanion(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static SelectableChipColors ColorUtils(ColorScheme colorScheme) {
        SelectableChipColors selectableChipColors = colorScheme.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (selectableChipColors != null) {
            return selectableChipColors;
        }
        FilterChipTokens filterChipTokens = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.WakelockPlusApiCodec());
        FilterChipTokens filterChipTokens2 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.IEngagementSignalsCallbackStub());
        FilterChipTokens filterChipTokens3 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.ICustomTabsServiceStubProxy());
        FilterChipTokens filterChipTokens4 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.IPostMessageService());
        FilterChipTokens filterChipTokens5 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion5 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.WakelockPlusApiCompanion());
        FilterChipTokens filterChipTokens6 = FilterChipTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.ColorUtils()), 0.38f);
        FilterChipTokens filterChipTokens7 = FilterChipTokens.INSTANCE;
        long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.IsEnabledMessage()), 0.38f);
        FilterChipTokens filterChipTokens8 = FilterChipTokens.INSTANCE;
        long jFlutterError3 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.FlutterError()), 0.38f);
        FilterChipTokens filterChipTokens9 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion6 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.WakelockPlusApiCompanionExternalSyntheticLambda0());
        FilterChipTokens filterChipTokens10 = FilterChipTokens.INSTANCE;
        long jFlutterError4 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.WakelockPlusApiCompanion()), 0.12f);
        FilterChipTokens filterChipTokens11 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion7 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.IEngagementSignalsCallbackDefault());
        FilterChipTokens filterChipTokens12 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion8 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.ICustomTabsService_Parcel());
        FilterChipTokens filterChipTokens13 = FilterChipTokens.INSTANCE;
        SelectableChipColors selectableChipColors2 = new SelectableChipColors(jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, jColorUtilsCompanion4, jColorUtilsCompanion5, jFlutterError, jFlutterError2, jFlutterError3, jColorUtilsCompanion6, jFlutterError4, jColorUtilsCompanion7, jColorUtilsCompanion8, ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.ICustomTabsServiceStub()), null);
        colorScheme.WakelockPlusApiCompanionExternalSyntheticLambda1 = selectableChipColors2;
        return selectableChipColors2;
    }

    public static SelectableChipColors IsEnabledMessageCompanion(ColorScheme colorScheme) {
        SelectableChipColors selectableChipColors = colorScheme.WakelockPlusApiCodec;
        if (selectableChipColors != null) {
            return selectableChipColors;
        }
        Color.Companion companion = Color.INSTANCE;
        long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        FilterChipTokens filterChipTokens = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.IEngagementSignalsCallbackStub());
        FilterChipTokens filterChipTokens2 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.ICustomTabsServiceStubProxy());
        FilterChipTokens filterChipTokens3 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.IPostMessageService());
        Color.Companion companion2 = Color.INSTANCE;
        long jIsEnabledMessage2 = Color.Companion.IsEnabledMessage();
        FilterChipTokens filterChipTokens4 = FilterChipTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.ColorUtils()), 0.38f);
        FilterChipTokens filterChipTokens5 = FilterChipTokens.INSTANCE;
        long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.IsEnabledMessage()), 0.38f);
        FilterChipTokens filterChipTokens6 = FilterChipTokens.INSTANCE;
        long jFlutterError3 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.FlutterError()), 0.38f);
        FilterChipTokens filterChipTokens7 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens._BOUNDARY());
        FilterChipTokens filterChipTokens8 = FilterChipTokens.INSTANCE;
        long jFlutterError4 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.ICustomTabsCallbackDefault()), 0.12f);
        FilterChipTokens filterChipTokens9 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion5 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.IEngagementSignalsCallbackDefault());
        FilterChipTokens filterChipTokens10 = FilterChipTokens.INSTANCE;
        long jColorUtilsCompanion6 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.ICustomTabsService_Parcel());
        FilterChipTokens filterChipTokens11 = FilterChipTokens.INSTANCE;
        SelectableChipColors selectableChipColors2 = new SelectableChipColors(jIsEnabledMessage, jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, jIsEnabledMessage2, jFlutterError, jFlutterError2, jFlutterError3, jColorUtilsCompanion4, jFlutterError4, jColorUtilsCompanion5, jColorUtilsCompanion6, ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilterChipTokens.ICustomTabsServiceStub()), null);
        colorScheme.WakelockPlusApiCodec = selectableChipColors2;
        return selectableChipColors2;
    }

    public static float IsEnabledMessageCompanion() {
        return FlutterError;
    }
}
