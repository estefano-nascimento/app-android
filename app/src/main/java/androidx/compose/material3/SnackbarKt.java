package androidx.compose.material3;

import androidx.compose.foundation.layout.AlignmentLineKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.SnackbarTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001ae\u0010\n\u001a\u00020\u000b2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000e2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000e2\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001ag\u0010\u0018\u001a\u00020\u000b2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000e2\u0013\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0003ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0017\u001aj\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u00142\b\b\u0002\u0010&\u001a\u00020\u00142\b\b\u0002\u0010'\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a\u0099\u0001\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020 2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u00142\b\b\u0002\u0010&\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0011\u0010*\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, d2 = {"ContainerMaxWidth", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "HeightToFirstLine", "HorizontalSpacing", "HorizontalSpacingButtonSide", "LongButtonVerticalOffset", "SeparateButtonExtraY", "SnackbarVerticalPadding", "TextEndExtraSpacing", "NewLineButtonSnackbar", "", "text", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "action", "dismissAction", "actionTextStyle", "Landroidx/compose/ui/text/TextStyle;", "actionContentColor", "Landroidx/compose/ui/graphics/Color;", "dismissActionContentColor", "NewLineButtonSnackbar-kKq0p4A", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;JJLandroidx/compose/runtime/Composer;I)V", "OneRowSnackbar", "actionTextColor", "dismissActionColor", "OneRowSnackbar-kKq0p4A", "Snackbar", "snackbarData", "Landroidx/compose/material3/SnackbarData;", "modifier", "Landroidx/compose/ui/Modifier;", "actionOnNewLine", "", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "contentColor", "actionColor", "Snackbar-sDKtq54", "(Landroidx/compose/material3/SnackbarData;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJJJJLandroidx/compose/runtime/Composer;II)V", "content", "Snackbar-eQBnUkQ", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/Shape;JJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SnackbarKt {
    private static final float IsEnabledMessage = Dp.FlutterError(600.0f);
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(30.0f);
    private static final float FlutterError = Dp.FlutterError(16.0f);
    private static final float ColorUtilsCompanion = Dp.FlutterError(8.0f);
    private static final float Messages_gKt = Dp.FlutterError(2.0f);
    private static final float ToggleMessage = Dp.FlutterError(6.0f);
    private static final float WakelockPlusApiCompanion = Dp.FlutterError(8.0f);
    private static final float ColorUtils = Dp.FlutterError(12.0f);

    /* JADX WARN: Removed duplicated region for block: B:100:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessageCompanion(androidx.compose.ui.Modifier r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r26, boolean r27, androidx.compose.ui.graphics.Shape r28, long r29, long r31, long r33, long r35, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, androidx.compose.runtime.Composer r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 633
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnackbarKt.IsEnabledMessageCompanion(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.ui.graphics.Shape, long, long, long, long, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtilsCompanion(final androidx.compose.material3.SnackbarData r44, androidx.compose.ui.Modifier r45, boolean r46, androidx.compose.ui.graphics.Shape r47, long r48, long r50, long r52, long r54, long r56, androidx.compose.runtime.Composer r58, final int r59, final int r60) {
        /*
            Method dump skipped, instruction units count: 652
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnackbarKt.ColorUtilsCompanion(androidx.compose.material3.SnackbarData, androidx.compose.ui.Modifier, boolean, androidx.compose.ui.graphics.Shape, long, long, long, long, long, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(final Function2 function2, final Function2 function22, final Function2 function23, final TextStyle textStyle, final long j, final long j2, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-1332496681);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessage(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function22) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function23) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(textStyle) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(j2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i2) != 74898 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Modifier modifierIsEnabledMessage = PaddingKt.IsEnabledMessage(SizeKt.IsEnabledMessage(Modifier.INSTANCE, 0.0f, IsEnabledMessage, 1).FlutterError(SizeKt.ColorUtils), FlutterError, 0.0f, 0.0f, Messages_gKt, 6);
            composerFlutterError.IsEnabledMessage(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical verticalWakelockPlusApi = Arrangement.WakelockPlusApi();
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion = ColumnKt.ColorUtilsCompanion(verticalWakelockPlusApi, Alignment.Companion.ArtificialStackFrames(), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessage);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierIsEnabledMessage2 = AlignmentLineKt.IsEnabledMessage(Modifier.INSTANCE, IsEnabledMessageCompanion, ColorUtils);
            float f = ColorUtilsCompanion;
            Modifier modifierIsEnabledMessage3 = PaddingKt.IsEnabledMessage(modifierIsEnabledMessage2, 0.0f, 0.0f, f, 0.0f, 11);
            composerFlutterError.IsEnabledMessage(733328855);
            Alignment.Companion companion6 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion2 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError2 = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(modifierIsEnabledMessage3);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils2 = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtilsCompanion2, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils2, compositionLocalMapCoroutineDebuggingKt2, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError2 = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils2.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils2.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                composerColorUtils2.FlutterError(Integer.valueOf(iFlutterError2));
                composerColorUtils2.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError2);
            }
            function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            function2.invoke(composerFlutterError, Integer.valueOf(i2 & 14));
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            Modifier.Companion companion11 = Modifier.INSTANCE;
            Alignment.Companion companion12 = Alignment.INSTANCE;
            Modifier modifierIsEnabledMessage4 = PaddingKt.IsEnabledMessage(columnScopeInstance.FlutterError(companion11, Alignment.Companion.Messages_gKt()), 0.0f, 0.0f, function23 != null ? Dp.FlutterError(0.0f) : f, 0.0f, 11);
            composerFlutterError.IsEnabledMessage(733328855);
            Alignment.Companion companion13 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion3 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError3 = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt3 = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion14 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion3 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils3 = LayoutKt.ColorUtils(modifierIsEnabledMessage4);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion3);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils3 = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion15 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils3, measurePolicyColorUtilsCompanion3, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion16 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils3, compositionLocalMapCoroutineDebuggingKt3, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion17 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError3 = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils3.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils3.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError3))) {
                composerColorUtils3.FlutterError(Integer.valueOf(iFlutterError3));
                composerColorUtils3.ColorUtilsCompanion(Integer.valueOf(iFlutterError3), function2FlutterError3);
            }
            function3ColorUtils3.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            composerFlutterError.IsEnabledMessage(693286680);
            Modifier.Companion companion18 = Modifier.INSTANCE;
            Arrangement arrangement2 = Arrangement.INSTANCE;
            Arrangement.Horizontal horizontalToggleMessage = Arrangement.ToggleMessage();
            Alignment.Companion companion19 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtils = RowKt.ColorUtils(horizontalToggleMessage, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1(), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError4 = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt4 = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion20 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion4 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils4 = LayoutKt.ColorUtils(companion18);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion4);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils4 = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion21 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils4, measurePolicyColorUtils, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion22 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils4, compositionLocalMapCoroutineDebuggingKt4, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion23 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError4 = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils4.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils4.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError4))) {
                composerColorUtils4.FlutterError(Integer.valueOf(iFlutterError4));
                composerColorUtils4.ColorUtilsCompanion(Integer.valueOf(iFlutterError4), function2FlutterError4);
            }
            function3ColorUtils4.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            CompositionLocalKt.IsEnabledMessageCompanion((ProvidedValue<?>[]) new ProvidedValue[]{new ProvidedValue(ContentColorKt.ColorUtils(), Color.ColorUtilsCompanion(j), true), new ProvidedValue(TextKt.ColorUtils(), textStyle, true)}, (Function2<? super Composer, ? super Integer, Unit>) function22, composerFlutterError, i2 & 112);
            composerFlutterError.IsEnabledMessage(302367084);
            if (function23 != null) {
                CompositionLocalKt.ColorUtilsCompanion(new ProvidedValue(ContentColorKt.ColorUtils(), Color.ColorUtilsCompanion(j2), true), function23, composerFlutterError, ((i2 >> 3) & 112) | ProvidedValue.ColorUtils);
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$NewLineButtonSnackbar$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    SnackbarKt.IsEnabledMessageCompanion(function2, function22, function23, textStyle, j, j2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }

    public static final /* synthetic */ void ColorUtils(final Function2 function2, final Function2 function22, final Function2 function23, final TextStyle textStyle, final long j, final long j2, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-903235475);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessage(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function22) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function23) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(textStyle) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(j2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i2) != 74898 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Modifier modifierIsEnabledMessage = PaddingKt.IsEnabledMessage(Modifier.INSTANCE, FlutterError, 0.0f, function23 == null ? ColorUtilsCompanion : Dp.FlutterError(0.0f), 0.0f, 10);
            composerFlutterError.IsEnabledMessage(44739392);
            MeasurePolicy measurePolicyICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            final String str = "text";
            final String str2 = "dismissAction";
            final String str3 = "action";
            if (measurePolicyICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                measurePolicyICustomTabsCallback_Parcel = new MeasurePolicy() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$2$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, List<? extends Measurable> list, long j3) {
                        Measurable measurable;
                        Measurable measurable2;
                        final int i3;
                        final int i4;
                        int iMax;
                        int iIsEnabledMessageCompanion;
                        int iMin = Math.min(Constraints.WakelockPlusApiCompanion(j3), measureScope.ColorUtils(SnackbarKt.IsEnabledMessage));
                        String str4 = str3;
                        int size = list.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size) {
                                measurable = null;
                                break;
                            }
                            measurable = list.get(i5);
                            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable), str4)) {
                                break;
                            }
                            i5++;
                        }
                        Measurable measurable3 = measurable;
                        Placeable placeableColorUtilsCompanion = measurable3 != null ? measurable3.ColorUtilsCompanion(j3) : null;
                        String str5 = str2;
                        int size2 = list.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                measurable2 = null;
                                break;
                            }
                            measurable2 = list.get(i6);
                            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable2), str5)) {
                                break;
                            }
                            i6++;
                        }
                        Measurable measurable4 = measurable2;
                        final Placeable placeableColorUtilsCompanion2 = measurable4 != null ? measurable4.ColorUtilsCompanion(j3) : null;
                        int i7 = placeableColorUtilsCompanion != null ? placeableColorUtilsCompanion.Messages_gKt : 0;
                        int i8 = placeableColorUtilsCompanion != null ? placeableColorUtilsCompanion.IsEnabledMessage : 0;
                        int i9 = placeableColorUtilsCompanion2 != null ? placeableColorUtilsCompanion2.Messages_gKt : 0;
                        int i10 = placeableColorUtilsCompanion2 != null ? placeableColorUtilsCompanion2.IsEnabledMessage : 0;
                        int iCoerceAtLeast = RangesKt.coerceAtLeast(((iMin - i7) - i9) - (i9 == 0 ? measureScope.ColorUtils(SnackbarKt.WakelockPlusApiCompanion) : 0), Constraints.WakelockPlusApi(j3));
                        String str6 = str;
                        int size3 = list.size();
                        int i11 = 0;
                        while (i11 < size3) {
                            int i12 = i10;
                            Measurable measurable5 = list.get(i11);
                            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable5), str6)) {
                                int i13 = i7;
                                final Placeable placeableColorUtilsCompanion3 = measurable5.ColorUtilsCompanion(Constraints.IsEnabledMessageCompanion(j3, 0, iCoerceAtLeast, 0, 0, 9));
                                int iIsEnabledMessageCompanion2 = placeableColorUtilsCompanion3.IsEnabledMessageCompanion(androidx.compose.ui.layout.AlignmentLineKt.IsEnabledMessage());
                                if (iIsEnabledMessageCompanion2 == Integer.MIN_VALUE) {
                                    throw new IllegalArgumentException("No baselines for text".toString());
                                }
                                int iIsEnabledMessageCompanion3 = placeableColorUtilsCompanion3.IsEnabledMessageCompanion(androidx.compose.ui.layout.AlignmentLineKt.ColorUtilsCompanion());
                                if (iIsEnabledMessageCompanion3 == Integer.MIN_VALUE) {
                                    throw new IllegalArgumentException("No baselines for text".toString());
                                }
                                boolean z = iIsEnabledMessageCompanion2 == iIsEnabledMessageCompanion3;
                                final int i14 = iMin - i9;
                                if (z) {
                                    SnackbarTokens snackbarTokens = SnackbarTokens.INSTANCE;
                                    iMax = Math.max(measureScope.ColorUtils(SnackbarTokens.WakelockPlusApiCompanion()), Math.max(i8, i12));
                                    int i15 = (iMax - placeableColorUtilsCompanion3.IsEnabledMessage) / 2;
                                    i4 = (placeableColorUtilsCompanion == null || (iIsEnabledMessageCompanion = placeableColorUtilsCompanion.IsEnabledMessageCompanion(androidx.compose.ui.layout.AlignmentLineKt.IsEnabledMessage())) == Integer.MIN_VALUE) ? 0 : (iIsEnabledMessageCompanion2 + i15) - iIsEnabledMessageCompanion;
                                    i3 = i15;
                                } else {
                                    int iColorUtils = measureScope.ColorUtils(SnackbarKt.IsEnabledMessageCompanion) - iIsEnabledMessageCompanion2;
                                    SnackbarTokens snackbarTokens2 = SnackbarTokens.INSTANCE;
                                    int iMax2 = Math.max(measureScope.ColorUtils(SnackbarTokens.WakelockPlusApi()), placeableColorUtilsCompanion3.IsEnabledMessage + iColorUtils);
                                    i3 = iColorUtils;
                                    i4 = placeableColorUtilsCompanion != null ? (iMax2 - placeableColorUtilsCompanion.IsEnabledMessage) / 2 : 0;
                                    iMax = iMax2;
                                }
                                final int i16 = placeableColorUtilsCompanion2 != null ? (iMax - placeableColorUtilsCompanion2.IsEnabledMessage) / 2 : 0;
                                final int i17 = i14 - i13;
                                final Placeable placeable = placeableColorUtilsCompanion;
                                return measureScope.IsEnabledMessage(iMin, iMax, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$2$1.4
                                    @Override // kotlin.jvm.functions.Function1
                                    public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        FlutterError(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    public final void FlutterError(Placeable.PlacementScope placementScope) {
                                        Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion3, 0, i3);
                                        Placeable placeable2 = placeableColorUtilsCompanion2;
                                        if (placeable2 != null) {
                                            Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable2, i14, i16);
                                        }
                                        Placeable placeable3 = placeable;
                                        if (placeable3 != null) {
                                            Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable3, i17, i4);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }
                                });
                            }
                            i11++;
                            i10 = i12;
                            i7 = i7;
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.FlutterError(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.IsEnabledMessage(this, intrinsicMeasureScope, list, i3);
                    }
                };
                composerFlutterError.FlutterError(measurePolicyICustomTabsCallback_Parcel);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) measurePolicyICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessage);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicy, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            Modifier modifierIsEnabledMessageCompanion = PaddingKt.IsEnabledMessageCompanion(LayoutIdKt.IsEnabledMessage(Modifier.INSTANCE, "text"), 0.0f, ToggleMessage, 1);
            composerFlutterError.IsEnabledMessage(733328855);
            Alignment.Companion companion5 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError2 = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(modifierIsEnabledMessageCompanion);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils2 = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils2, compositionLocalMapCoroutineDebuggingKt2, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError2 = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils2.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils2.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                composerColorUtils2.FlutterError(Integer.valueOf(iFlutterError2));
                composerColorUtils2.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError2);
            }
            function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            function2.invoke(composerFlutterError, Integer.valueOf(i2 & 14));
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(-167734260);
            if (function22 != null) {
                Modifier modifierIsEnabledMessage2 = LayoutIdKt.IsEnabledMessage(Modifier.INSTANCE, "action");
                composerFlutterError.IsEnabledMessage(733328855);
                Alignment.Companion companion10 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColorUtilsCompanion2 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
                composerFlutterError.IsEnabledMessage(-1323940314);
                int iFlutterError3 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt3 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion11 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion3 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils3 = LayoutKt.ColorUtils(modifierIsEnabledMessage2);
                if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composerFlutterError.ICustomTabsServiceStubProxy();
                if (composerFlutterError.getICustomTabsCallbackStub()) {
                    composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion3);
                } else {
                    composerFlutterError.IEngagementSignalsCallback();
                }
                Composer composerColorUtils3 = Updater.ColorUtils(composerFlutterError);
                ComposeUiNode.Companion companion12 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils3, measurePolicyColorUtilsCompanion2, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion13 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils3, compositionLocalMapCoroutineDebuggingKt3, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion14 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError3 = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils3.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils3.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError3))) {
                    composerColorUtils3.FlutterError(Integer.valueOf(iFlutterError3));
                    composerColorUtils3.ColorUtilsCompanion(Integer.valueOf(iFlutterError3), function2FlutterError3);
                }
                function3ColorUtils3.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
                composerFlutterError.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                CompositionLocalKt.IsEnabledMessageCompanion((ProvidedValue<?>[]) new ProvidedValue[]{new ProvidedValue(ContentColorKt.ColorUtils(), Color.ColorUtilsCompanion(j), true), new ProvidedValue(TextKt.ColorUtils(), textStyle, true)}, (Function2<? super Composer, ? super Integer, Unit>) function22, composerFlutterError, i2 & 112);
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(44738899);
            if (function23 != null) {
                Modifier modifierIsEnabledMessage3 = LayoutIdKt.IsEnabledMessage(Modifier.INSTANCE, "dismissAction");
                composerFlutterError.IsEnabledMessage(733328855);
                Alignment.Companion companion15 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColorUtilsCompanion3 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
                composerFlutterError.IsEnabledMessage(-1323940314);
                int iFlutterError4 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt4 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion16 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion4 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils4 = LayoutKt.ColorUtils(modifierIsEnabledMessage3);
                if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composerFlutterError.ICustomTabsServiceStubProxy();
                if (composerFlutterError.getICustomTabsCallbackStub()) {
                    composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion4);
                } else {
                    composerFlutterError.IEngagementSignalsCallback();
                }
                Composer composerColorUtils4 = Updater.ColorUtils(composerFlutterError);
                ComposeUiNode.Companion companion17 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils4, measurePolicyColorUtilsCompanion3, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion18 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils4, compositionLocalMapCoroutineDebuggingKt4, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion19 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError4 = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils4.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils4.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError4))) {
                    composerColorUtils4.FlutterError(Integer.valueOf(iFlutterError4));
                    composerColorUtils4.ColorUtilsCompanion(Integer.valueOf(iFlutterError4), function2FlutterError4);
                }
                function3ColorUtils4.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
                composerFlutterError.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                CompositionLocalKt.ColorUtilsCompanion(new ProvidedValue(ContentColorKt.ColorUtils(), Color.ColorUtilsCompanion(j2), true), function23, composerFlutterError, ((i2 >> 3) & 112) | ProvidedValue.ColorUtils);
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    SnackbarKt.ColorUtils(function2, function22, function23, textStyle, j, j2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }
}
