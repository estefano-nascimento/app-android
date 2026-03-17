package androidx.compose.material.pullrefresh;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ColorsKt;
import androidx.compose.material.ElevationOverlay;
import androidx.compose.material.ElevationOverlayKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0002\u001a*\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001aJ\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\"\u001a\u00020\u001a2\b\b\u0002\u0010#\u001a\u00020\u001a2\b\b\u0002\u0010$\u001a\u00020!H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a>\u0010'\u001a\u00020\u0016*\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0013H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010\f\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0011\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00061²\u0006\n\u00102\u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u00103\u001a\u00020\u0002X\u008a\u0084\u0002"}, d2 = {"AlphaTween", "Landroidx/compose/animation/core/TweenSpec;", "", "ArcRadius", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "ArrowHeight", "ArrowWidth", "CrossfadeDurationMs", "", "Elevation", "IndicatorSize", "MaxAlpha", "MaxProgressArc", "MinAlpha", "SpinnerShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "StrokeWidth", "ArrowValues", "Landroidx/compose/material/pullrefresh/ArrowValues;", "progress", "CircularArrowIndicator", "", "state", "Landroidx/compose/material/pullrefresh/PullRefreshState;", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "modifier", "Landroidx/compose/ui/Modifier;", "CircularArrowIndicator-iJQMabo", "(Landroidx/compose/material/pullrefresh/PullRefreshState;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "PullRefreshIndicator", "refreshing", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "scale", "PullRefreshIndicator-jB83MbM", "(ZLandroidx/compose/material/pullrefresh/PullRefreshState;Landroidx/compose/ui/Modifier;JJZLandroidx/compose/runtime/Composer;II)V", "drawArrow", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "arrow", "Landroidx/compose/ui/graphics/Path;", "bounds", "Landroidx/compose/ui/geometry/Rect;", "alpha", "values", "drawArrow-Bx497Mc", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/geometry/Rect;JFLandroidx/compose/material/pullrefresh/ArrowValues;)V", "material_release", "showElevation", "targetAlpha"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PullRefreshIndicatorKt {
    private static final float WakelockPlusApi = Dp.FlutterError(40.0f);
    private static final RoundedCornerShape Messages_gKt = RoundedCornerShapeKt.ColorUtils();
    private static final float ColorUtilsCompanion = Dp.FlutterError(7.5f);
    private static final float WakelockPlusApiCompanion = Dp.FlutterError(2.5f);
    private static final float FlutterError = Dp.FlutterError(10.0f);
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(5.0f);
    private static final float IsEnabledMessage = Dp.FlutterError(6.0f);
    private static final TweenSpec<Float> ColorUtils = AnimationSpecKt.ColorUtilsCompanion(300, 0, EasingKt.FlutterError(), 2);

    public static final void IsEnabledMessageCompanion(final boolean z, final PullRefreshState pullRefreshState, Modifier modifier, long j, long j2, boolean z2, Composer composer, final int i, final int i2) {
        long jWakelockPlusApiCodec;
        int i3;
        final long jIsEnabledMessage;
        float fFlutterError;
        Composer composerFlutterError = composer.FlutterError(308716636);
        Modifier modifier2 = (i2 & 4) != 0 ? Modifier.INSTANCE : modifier;
        if ((i2 & 8) != 0) {
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            i3 = i & (-7169);
            jWakelockPlusApiCodec = MaterialTheme.FlutterError(composerFlutterError).WakelockPlusApiCodec();
        } else {
            jWakelockPlusApiCodec = j;
            i3 = i;
        }
        if ((i2 & 16) != 0) {
            i3 &= -57345;
            jIsEnabledMessage = ColorsKt.IsEnabledMessage(jWakelockPlusApiCodec, composerFlutterError);
        } else {
            jIsEnabledMessage = j2;
        }
        boolean z3 = (i2 & 32) != 0 ? false : z2;
        int i4 = i3 & 14;
        composerFlutterError.IsEnabledMessage(511388516);
        boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(Boolean.valueOf(z));
        boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(pullRefreshState);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Boolean>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$showElevation$2$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke() {
                    return Boolean.valueOf(z || pullRefreshState.IsEnabledMessage() > 0.5f);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        State state = (State) objICustomTabsCallback_Parcel;
        ElevationOverlay elevationOverlay = (ElevationOverlay) composerFlutterError.IsEnabledMessage((CompositionLocal) ElevationOverlayKt.FlutterError());
        composerFlutterError.IsEnabledMessage(52228748);
        Color colorColorUtilsCompanion = elevationOverlay == null ? null : Color.ColorUtilsCompanion(elevationOverlay.ColorUtils(jWakelockPlusApiCodec, IsEnabledMessage, composerFlutterError, ((i3 >> 9) & 14) | 48));
        composerFlutterError.Messages_gKt();
        long j3 = colorColorUtilsCompanion != null ? colorColorUtilsCompanion.Messages_gKt : jWakelockPlusApiCodec;
        Modifier modifierColorUtils = PullRefreshIndicatorTransformKt.ColorUtils(SizeKt.ToggleMessageCompanion(modifier2, WakelockPlusApi), pullRefreshState, z3);
        if (((Boolean) state.getIsEnabledMessage()).booleanValue()) {
            fFlutterError = IsEnabledMessage;
        } else {
            fFlutterError = Dp.FlutterError(0.0f);
        }
        RoundedCornerShape roundedCornerShape = Messages_gKt;
        Modifier modifierIsEnabledMessage = BackgroundKt.IsEnabledMessage(ShadowKt.FlutterError(modifierColorUtils, fFlutterError, roundedCornerShape, true), j3, roundedCornerShape);
        composerFlutterError.IsEnabledMessage(733328855);
        Alignment.Companion companion = Alignment.INSTANCE;
        MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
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
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        final long j4 = jIsEnabledMessage;
        CrossfadeKt.IsEnabledMessage(Boolean.valueOf(z), null, AnimationSpecKt.ColorUtilsCompanion(100, 0, (Easing) null, 6), null, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 1853731063, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Unit invoke(Boolean bool, Composer composer2, Integer num) {
                ColorUtils(bool.booleanValue(), composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void ColorUtils(boolean z4, Composer composer2, int i5) {
                if ((i5 & 14) == 0) {
                    i5 |= composer2.FlutterError(z4) ? 4 : 2;
                }
                if ((i5 & 91) == 18 && composer2.ICustomTabsServiceDefault()) {
                    composer2.ICustomTabsCallbackStub();
                    return;
                }
                Modifier modifierFlutterError = Modifier.INSTANCE.FlutterError(SizeKt.IsEnabledMessageCompanion);
                Alignment.Companion companion6 = Alignment.INSTANCE;
                Alignment alignmentIsEnabledMessageCompanion = Alignment.Companion.IsEnabledMessageCompanion();
                long j5 = jIsEnabledMessage;
                PullRefreshState pullRefreshState2 = pullRefreshState;
                composer2.IsEnabledMessage(733328855);
                MeasurePolicy measurePolicyColorUtilsCompanion2 = BoxKt.ColorUtilsCompanion(alignmentIsEnabledMessageCompanion, false, composer2);
                composer2.IsEnabledMessage(-1323940314);
                int iFlutterError2 = ComposablesKt.FlutterError(composer2);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composer2.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(modifierFlutterError);
                if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composer2.ICustomTabsServiceStubProxy();
                if (composer2.getICustomTabsCallbackStub()) {
                    composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
                } else {
                    composer2.IEngagementSignalsCallback();
                }
                Composer composerColorUtils2 = Updater.ColorUtils(composer2);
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
                function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                composer2.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                float fFlutterError2 = Dp.FlutterError(Dp.FlutterError(PullRefreshIndicatorKt.ColorUtilsCompanion + PullRefreshIndicatorKt.WakelockPlusApiCompanion) * 2.0f);
                if (z4) {
                    composer2.IsEnabledMessage(-2035147035);
                    ProgressIndicatorKt.ColorUtils(SizeKt.ToggleMessageCompanion(Modifier.INSTANCE, fFlutterError2), j5, PullRefreshIndicatorKt.WakelockPlusApiCompanion, 0L, 0, composer2, 390, 24);
                    composer2.Messages_gKt();
                } else {
                    composer2.IsEnabledMessage(-2035146781);
                    PullRefreshIndicatorKt.FlutterError(pullRefreshState2, j5, SizeKt.ToggleMessageCompanion(Modifier.INSTANCE, fFlutterError2), composer2, 392);
                    composer2.Messages_gKt();
                }
                composer2.Messages_gKt();
                composer2.ToggleMessageCompanion();
                composer2.Messages_gKt();
                composer2.Messages_gKt();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        }), composerFlutterError, i4 | 24960, 10);
        composerFlutterError.Messages_gKt();
        composerFlutterError.ToggleMessageCompanion();
        composerFlutterError.Messages_gKt();
        composerFlutterError.Messages_gKt();
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            final Modifier modifier3 = modifier2;
            final long j5 = jWakelockPlusApiCodec;
            final boolean z4 = z3;
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    PullRefreshIndicatorKt.IsEnabledMessageCompanion(z, pullRefreshState, modifier3, j5, j4, z4, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final /* synthetic */ ArrowValues IsEnabledMessageCompanion(float f) {
        float fMax = (Math.max(Math.min(1.0f, f) - 0.4f, 0.0f) * 5.0f) / 3.0f;
        float fCoerceIn = RangesKt.coerceIn(Math.abs(f) - 1.0f, 0.0f, 2.0f);
        float fPow = (((0.4f * fMax) - 0.25f) + (fCoerceIn - (((float) Math.pow(fCoerceIn, 2.0d)) / 4.0f))) * 0.5f;
        return new ArrowValues(fPow, fPow * 360.0f, ((fMax * 0.8f) + fPow) * 360.0f, Math.min(1.0f, fMax));
    }

    public static final /* synthetic */ void FlutterError(final PullRefreshState pullRefreshState, final long j, final Modifier modifier, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-486016981);
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        Object obj = objICustomTabsCallback_Parcel;
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            Path pathColorUtilsCompanion = AndroidPath_androidKt.ColorUtilsCompanion();
            PathFillType.Companion companion = PathFillType.INSTANCE;
            pathColorUtilsCompanion.ColorUtilsCompanion(PathFillType.Companion.IsEnabledMessageCompanion());
            composerFlutterError.FlutterError(pathColorUtilsCompanion);
            obj = pathColorUtilsCompanion;
        }
        composerFlutterError.Messages_gKt();
        final Path path = (Path) obj;
        composerFlutterError.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(pullRefreshState);
        Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Float>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$CircularArrowIndicator$targetAlpha$2$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final Float invoke() {
                    PullRefreshState pullRefreshState2 = pullRefreshState;
                    return Float.valueOf(pullRefreshState2.ColorUtilsCompanion() / pullRefreshState2.ToggleMessageCompanion() < 1.0f ? 0.3f : 1.0f);
                }

                {
                    super(0);
                }
            });
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composerFlutterError.Messages_gKt();
        final State<Float> stateColorUtils = AnimateAsStateKt.ColorUtils(((Number) ((State) objICustomTabsCallback_Parcel2).getIsEnabledMessage()).floatValue(), ColorUtils, composerFlutterError, 48);
        CanvasKt.ColorUtilsCompanion(modifier.FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$CircularArrowIndicator$1
            public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                ColorUtilsCompanion(semanticsPropertyReceiver);
                return Unit.INSTANCE;
            }
        })), new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$CircularArrowIndicator$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(DrawScope drawScope) {
                FlutterError(drawScope);
                return Unit.INSTANCE;
            }

            public final void FlutterError(DrawScope drawScope) {
                PullRefreshState pullRefreshState2 = pullRefreshState;
                ArrowValues arrowValuesIsEnabledMessageCompanion = PullRefreshIndicatorKt.IsEnabledMessageCompanion(pullRefreshState2.ColorUtilsCompanion() / pullRefreshState2.ToggleMessageCompanion());
                float fFloatValue = stateColorUtils.getIsEnabledMessage().floatValue();
                float isEnabledMessage = arrowValuesIsEnabledMessageCompanion.getIsEnabledMessage();
                long j2 = j;
                Path path2 = path;
                long jIsEnabledMessage = drawScope.IsEnabledMessage();
                DrawContext flutterError = drawScope.getFlutterError();
                long jColorUtils = flutterError.ColorUtils();
                flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
                flutterError.getColorUtils().IsEnabledMessage(isEnabledMessage, jIsEnabledMessage);
                float fIsEnabledMessageCompanion = drawScope.IsEnabledMessageCompanion(PullRefreshIndicatorKt.ColorUtilsCompanion) + (drawScope.IsEnabledMessageCompanion(PullRefreshIndicatorKt.WakelockPlusApiCompanion) / 2.0f);
                Rect rect = new Rect(Offset.ToggleMessage(androidx.compose.ui.geometry.SizeKt.IsEnabledMessageCompanion(drawScope.ToggleMessageCompanion())) - fIsEnabledMessageCompanion, Offset.Messages_gKt(androidx.compose.ui.geometry.SizeKt.IsEnabledMessageCompanion(drawScope.ToggleMessageCompanion())) - fIsEnabledMessageCompanion, Offset.ToggleMessage(androidx.compose.ui.geometry.SizeKt.IsEnabledMessageCompanion(drawScope.ToggleMessageCompanion())) + fIsEnabledMessageCompanion, Offset.Messages_gKt(androidx.compose.ui.geometry.SizeKt.IsEnabledMessageCompanion(drawScope.ToggleMessageCompanion())) + fIsEnabledMessageCompanion);
                float isEnabledMessageCompanion = arrowValuesIsEnabledMessageCompanion.getIsEnabledMessageCompanion();
                float flutterError2 = arrowValuesIsEnabledMessageCompanion.getFlutterError();
                float isEnabledMessageCompanion2 = arrowValuesIsEnabledMessageCompanion.getIsEnabledMessageCompanion();
                long jColorUtils2 = OffsetKt.ColorUtils(rect.ColorUtils, rect.FlutterError);
                long jColorUtils3 = androidx.compose.ui.geometry.SizeKt.ColorUtils(rect.IsEnabledMessageCompanion - rect.ColorUtils, rect.IsEnabledMessage - rect.FlutterError);
                float fIsEnabledMessageCompanion2 = drawScope.IsEnabledMessageCompanion(PullRefreshIndicatorKt.WakelockPlusApiCompanion);
                StrokeCap.Companion companion2 = StrokeCap.INSTANCE;
                DrawScope.CC.ColorUtilsCompanion(drawScope, j2, isEnabledMessageCompanion, flutterError2 - isEnabledMessageCompanion2, jColorUtils2, jColorUtils3, fFloatValue, new Stroke(fIsEnabledMessageCompanion2, 0.0f, StrokeCap.Companion.ColorUtils(), 0, null, 26, null), 0, 768);
                PullRefreshIndicatorKt.IsEnabledMessageCompanion(drawScope, path2, rect, j2, fFloatValue, arrowValuesIsEnabledMessageCompanion);
                flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
                flutterError.FlutterError(jColorUtils);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, composerFlutterError, 0);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$CircularArrowIndicator$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    PullRefreshIndicatorKt.FlutterError(pullRefreshState, j, modifier, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(DrawScope drawScope, Path path, Rect rect, long j, float f, ArrowValues arrowValues) {
        path.WakelockPlusApi();
        path.IsEnabledMessage(0.0f, 0.0f);
        float f2 = FlutterError;
        path.ColorUtilsCompanion(drawScope.IsEnabledMessageCompanion(f2) * arrowValues.getColorUtilsCompanion(), 0.0f);
        path.ColorUtilsCompanion((drawScope.IsEnabledMessageCompanion(f2) * arrowValues.getColorUtilsCompanion()) / 2.0f, drawScope.IsEnabledMessageCompanion(IsEnabledMessageCompanion) * arrowValues.getColorUtilsCompanion());
        float fMin = Math.min(rect.IsEnabledMessageCompanion - rect.ColorUtils, rect.IsEnabledMessage - rect.FlutterError) / 2.0f;
        path.IsEnabledMessageCompanion(OffsetKt.ColorUtils((fMin + Offset.ToggleMessage(OffsetKt.ColorUtils(rect.ColorUtils + ((rect.IsEnabledMessageCompanion - rect.ColorUtils) / 2.0f), rect.FlutterError + ((rect.IsEnabledMessage - rect.FlutterError) / 2.0f)))) - ((drawScope.IsEnabledMessageCompanion(f2) * arrowValues.getColorUtilsCompanion()) / 2.0f), Offset.Messages_gKt(OffsetKt.ColorUtils(rect.ColorUtils + ((rect.IsEnabledMessageCompanion - rect.ColorUtils) / 2.0f), rect.FlutterError + ((rect.IsEnabledMessage - rect.FlutterError) / 2.0f))) + (drawScope.IsEnabledMessageCompanion(WakelockPlusApiCompanion) / 2.0f)));
        path.ColorUtilsCompanion();
        float flutterError = arrowValues.getFlutterError();
        long jIsEnabledMessage = drawScope.IsEnabledMessage();
        DrawContext flutterError2 = drawScope.getFlutterError();
        long jColorUtils = flutterError2.ColorUtils();
        flutterError2.IsEnabledMessageCompanion().IsEnabledMessage();
        flutterError2.getColorUtils().IsEnabledMessage(flutterError, jIsEnabledMessage);
        DrawScope.CC.ColorUtils(drawScope, path, j, f, null, 0, 56);
        flutterError2.IsEnabledMessageCompanion().ColorUtilsCompanion();
        flutterError2.FlutterError(jColorUtils);
    }
}
