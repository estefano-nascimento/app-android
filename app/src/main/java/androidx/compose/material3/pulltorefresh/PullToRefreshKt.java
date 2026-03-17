package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0002H\u0002\u001a(\u0010\u0018\u001a\u00020\u00192\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a]\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\u0019\b\u0002\u0010$\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00190%¢\u0006\u0002\b&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020\u001c2\b\b\u0002\u0010*\u001a\u00020\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a*\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020\u00022\b\b\u0002\u0010/\u001a\u0002002\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001aH\u0007\u001a,\u00102\u001a\u00020!2\b\b\u0002\u00103\u001a\u00020\u00042\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001aF\u00106\u001a\u00020\u0019*\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@\u001a>\u0010A\u001a\u00020\u0019*\u0002072\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u00162\u0006\u0010B\u001a\u00020;2\u0006\u0010>\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\bC\u0010D\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010\f\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u000f\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0010\u0010\u0011\"\u0016\u0010\u0012\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0013\u0010\u0011\"\u0010\u0010\u0014\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006E²\u0006\n\u0010F\u001a\u00020\u0002X\u008a\u0084\u0002"}, d2 = {"AlphaTween", "Landroidx/compose/animation/core/TweenSpec;", "", "ArcRadius", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "ArrowHeight", "ArrowWidth", "CrossfadeDurationMs", "", "DragMultiplier", "Elevation", "MaxAlpha", "MaxProgressArc", "MinAlpha", "SpinnerContainerSize", "getSpinnerContainerSize", "()F", "SpinnerSize", "getSpinnerSize", "StrokeWidth", "ArrowValues", "Landroidx/compose/material3/pulltorefresh/ArrowValues;", "progress", "CircularArrowProgressIndicator", "", "Lkotlin/Function0;", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "CircularArrowProgressIndicator-RPmYEkk", "(Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/Composer;I)V", "PullToRefreshContainer", "state", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "modifier", "Landroidx/compose/ui/Modifier;", "indicator", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "contentColor", "PullToRefreshContainer-wBJOh4Y", "(Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/runtime/Composer;II)V", "PullToRefreshState", "positionalThresholdPx", "initialRefreshing", "", "enabled", "rememberPullToRefreshState", "positionalThreshold", "rememberPullToRefreshState--orJrPs", "(FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "drawArrow", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "arrow", "Landroidx/compose/ui/graphics/Path;", "bounds", "Landroidx/compose/ui/geometry/Rect;", "alpha", "values", "strokeWidth", "drawArrow-uDrxG_w", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/geometry/Rect;JFLandroidx/compose/material3/pulltorefresh/ArrowValues;F)V", "drawCircularIndicator", "arcBounds", "drawCircularIndicator-KzyDr3Q", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFLandroidx/compose/material3/pulltorefresh/ArrowValues;Landroidx/compose/ui/geometry/Rect;F)V", "material3_release", "targetAlpha"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PullToRefreshKt {
    private static final float ColorUtils;
    private static final float FlutterError;
    private static final float IsEnabledMessage;
    private static final TweenSpec<Float> IsEnabledMessageCompanion;
    private static final float WakelockPlusApi = Dp.FlutterError(2.5f);
    private static final float ColorUtilsCompanion = Dp.FlutterError(5.5f);
    private static final float ToggleMessage = Dp.FlutterError(16.0f);
    private static final float WakelockPlusApiCompanion = Dp.FlutterError(40.0f);

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessageCompanion(final androidx.compose.material3.pulltorefresh.PullToRefreshState r15, androidx.compose.ui.Modifier r16, kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.ui.graphics.Shape r18, long r19, long r21, androidx.compose.runtime.Composer r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.pulltorefresh.PullToRefreshKt.IsEnabledMessageCompanion(androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.ui.graphics.Shape, long, long, androidx.compose.runtime.Composer, int, int):void");
    }

    static {
        ElevationTokens elevationTokens = ElevationTokens.INSTANCE;
        ColorUtils = ElevationTokens.FlutterError();
        FlutterError = Dp.FlutterError(10.0f);
        IsEnabledMessage = Dp.FlutterError(5.0f);
        IsEnabledMessageCompanion = AnimationSpecKt.ColorUtilsCompanion(300, 0, EasingKt.FlutterError(), 2);
    }

    public static final /* synthetic */ ArrowValues IsEnabledMessage(float f) {
        float fMax = (Math.max(Math.min(1.0f, f) - 0.4f, 0.0f) * 5.0f) / 3.0f;
        float fCoerceIn = RangesKt.coerceIn(Math.abs(f) - 1.0f, 0.0f, 2.0f);
        float fPow = (((0.4f * fMax) - 0.25f) + (fCoerceIn - (((float) Math.pow(fCoerceIn, 2.0d)) / 4.0f))) * 0.5f;
        return new ArrowValues(fPow, fPow * 360.0f, ((fMax * 0.8f) + fPow) * 360.0f, Math.min(1.0f, fMax));
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(final Function0 function0, final long j, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-569718810);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessage((Object) function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(j) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            composerFlutterError.IsEnabledMessage(-656076138);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            Object obj = objICustomTabsCallback_Parcel;
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                Path pathColorUtilsCompanion = AndroidPath_androidKt.ColorUtilsCompanion();
                PathFillType.Companion companion = PathFillType.INSTANCE;
                pathColorUtilsCompanion.ColorUtilsCompanion(PathFillType.Companion.IsEnabledMessageCompanion());
                composerFlutterError.FlutterError(pathColorUtilsCompanion);
                obj = pathColorUtilsCompanion;
            }
            final Path path = (Path) obj;
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(-656075976);
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Float>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$targetAlpha$2$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(function0.invoke().floatValue() < 1.0f ? 0.3f : 1.0f);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            }
            composerFlutterError.Messages_gKt();
            final State<Float> stateColorUtils = AnimateAsStateKt.ColorUtils(((Number) ((State) objICustomTabsCallback_Parcel2).getIsEnabledMessage()).floatValue(), IsEnabledMessageCompanion, composerFlutterError, 48);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            composerFlutterError.IsEnabledMessage(-656075714);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (z || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel3 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ColorUtilsCompanion(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, new ProgressBarRangeInfo(function0.invoke().floatValue(), RangesKt.rangeTo(0.0f, 1.0f), 0));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierToggleMessageCompanion = SizeKt.ToggleMessageCompanion(SemanticsModifierKt.IsEnabledMessage(companion2, true, (Function1) objICustomTabsCallback_Parcel3), ToggleMessage);
            composerFlutterError.IsEnabledMessage(-656075558);
            boolean z2 = i3 == 4;
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(stateColorUtils);
            boolean z3 = (i2 & 112) == 32;
            boolean zIsEnabledMessage = composerFlutterError.IsEnabledMessage(path);
            Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessage | z2 | zIsEnabledMessageCompanion | z3) || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel4 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(DrawScope drawScope) {
                        ColorUtilsCompanion(drawScope);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion(DrawScope drawScope) {
                        ArrowValues arrowValuesIsEnabledMessage = PullToRefreshKt.IsEnabledMessage(function0.invoke().floatValue());
                        float fFloatValue = stateColorUtils.getIsEnabledMessage().floatValue();
                        float flutterError = arrowValuesIsEnabledMessage.getFlutterError();
                        long j2 = j;
                        Path path2 = path;
                        long jIsEnabledMessage = drawScope.IsEnabledMessage();
                        DrawContext flutterError2 = drawScope.getFlutterError();
                        long jColorUtils = flutterError2.ColorUtils();
                        flutterError2.IsEnabledMessageCompanion().IsEnabledMessage();
                        flutterError2.getColorUtils().IsEnabledMessage(flutterError, jIsEnabledMessage);
                        Rect rectColorUtils = RectKt.ColorUtils(androidx.compose.ui.geometry.SizeKt.IsEnabledMessageCompanion(drawScope.ToggleMessageCompanion()), drawScope.IsEnabledMessageCompanion(PullToRefreshKt.ColorUtilsCompanion) + (drawScope.IsEnabledMessageCompanion(PullToRefreshKt.WakelockPlusApi) / 2.0f));
                        PullToRefreshKt.ColorUtils(drawScope, j2, fFloatValue, arrowValuesIsEnabledMessage, rectColorUtils, PullToRefreshKt.WakelockPlusApi);
                        PullToRefreshKt.IsEnabledMessage(drawScope, path2, rectColorUtils, j2, fFloatValue, arrowValuesIsEnabledMessage, PullToRefreshKt.WakelockPlusApi);
                        flutterError2.IsEnabledMessageCompanion().ColorUtilsCompanion();
                        flutterError2.FlutterError(jColorUtils);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel4);
            }
            composerFlutterError.Messages_gKt();
            CanvasKt.ColorUtilsCompanion(modifierToggleMessageCompanion, (Function1) objICustomTabsCallback_Parcel4, composerFlutterError, 0);
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    PullToRefreshKt.IsEnabledMessageCompanion(function0, j, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(DrawScope drawScope, Path path, Rect rect, long j, float f, ArrowValues arrowValues, float f2) {
        path.WakelockPlusApi();
        path.IsEnabledMessage(0.0f, 0.0f);
        float f3 = FlutterError;
        path.ColorUtilsCompanion((drawScope.IsEnabledMessageCompanion(f3) * arrowValues.getIsEnabledMessageCompanion()) / 2.0f, drawScope.IsEnabledMessageCompanion(IsEnabledMessage) * arrowValues.getIsEnabledMessageCompanion());
        path.ColorUtilsCompanion(drawScope.IsEnabledMessageCompanion(f3) * arrowValues.getIsEnabledMessageCompanion(), 0.0f);
        float fMin = Math.min(rect.IsEnabledMessageCompanion - rect.ColorUtils, rect.IsEnabledMessage - rect.FlutterError) / 2.0f;
        path.IsEnabledMessageCompanion(OffsetKt.ColorUtils((fMin + Offset.ToggleMessage(OffsetKt.ColorUtils(rect.ColorUtils + ((rect.IsEnabledMessageCompanion - rect.ColorUtils) / 2.0f), rect.FlutterError + ((rect.IsEnabledMessage - rect.FlutterError) / 2.0f)))) - ((drawScope.IsEnabledMessageCompanion(f3) * arrowValues.getIsEnabledMessageCompanion()) / 2.0f), Offset.Messages_gKt(OffsetKt.ColorUtils(rect.ColorUtils + ((rect.IsEnabledMessageCompanion - rect.ColorUtils) / 2.0f), rect.FlutterError + ((rect.IsEnabledMessage - rect.FlutterError) / 2.0f))) - drawScope.IsEnabledMessageCompanion(f2)));
        float colorUtils = arrowValues.getColorUtils();
        float fIsEnabledMessageCompanion = drawScope.IsEnabledMessageCompanion(f2);
        long jIsEnabledMessage = drawScope.IsEnabledMessage();
        DrawContext flutterError = drawScope.getFlutterError();
        long jColorUtils = flutterError.ColorUtils();
        flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
        flutterError.getColorUtils().IsEnabledMessage(colorUtils - fIsEnabledMessageCompanion, jIsEnabledMessage);
        DrawScope.CC.ColorUtils(drawScope, path, j, f, new Stroke(drawScope.IsEnabledMessageCompanion(f2), 0.0f, 0, 0, null, 30, null), 0, 48);
        flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
        flutterError.FlutterError(jColorUtils);
    }

    public static final /* synthetic */ void ColorUtils(DrawScope drawScope, long j, float f, ArrowValues arrowValues, Rect rect, float f2) {
        float colorUtilsCompanion = arrowValues.getColorUtilsCompanion();
        float colorUtils = arrowValues.getColorUtils();
        float colorUtilsCompanion2 = arrowValues.getColorUtilsCompanion();
        long jColorUtils = OffsetKt.ColorUtils(rect.ColorUtils, rect.FlutterError);
        long jColorUtils2 = androidx.compose.ui.geometry.SizeKt.ColorUtils(rect.IsEnabledMessageCompanion - rect.ColorUtils, rect.IsEnabledMessage - rect.FlutterError);
        float fIsEnabledMessageCompanion = drawScope.IsEnabledMessageCompanion(f2);
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        DrawScope.CC.ColorUtilsCompanion(drawScope, j, colorUtilsCompanion, colorUtils - colorUtilsCompanion2, jColorUtils, jColorUtils2, f, new Stroke(fIsEnabledMessageCompanion, 0.0f, StrokeCap.Companion.IsEnabledMessageCompanion(), 0, null, 26, null), 0, 768);
    }

    public static final float IsEnabledMessageCompanion() {
        return ToggleMessage;
    }

    public static final float FlutterError() {
        return WakelockPlusApiCompanion;
    }
}
