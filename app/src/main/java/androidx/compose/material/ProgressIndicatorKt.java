package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.KeyframeBaseEntity;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\u001a0\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001aD\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020)H\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a8\u0010\u001e\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u00012\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001aN\u0010\u001e\u001a\u00020\u001f2\b\b\u0001\u0010,\u001a\u00020\u00012\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020)H\u0007ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a0\u00101\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010'\u001a\u00020#H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a:\u00101\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010'\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020)H\u0007ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a8\u00101\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u00012\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010'\u001a\u00020#H\u0007ø\u0001\u0000¢\u0006\u0004\b6\u00107\u001aD\u00101\u001a\u00020\u001f2\b\b\u0001\u0010,\u001a\u00020\u00012\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010'\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020)H\u0007ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a6\u0010:\u001a\u00020\u001f*\u00020;2\u0006\u0010<\u001a\u00020\u00012\u0006\u0010=\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010>\u001a\u00020?H\u0002ø\u0001\u0000¢\u0006\u0004\b@\u0010A\u001a&\u0010B\u001a\u00020\u001f*\u00020;2\u0006\u0010\"\u001a\u00020#2\u0006\u0010>\u001a\u00020?H\u0002ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001a6\u0010E\u001a\u00020\u001f*\u00020;2\u0006\u0010<\u001a\u00020\u00012\u0006\u0010=\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010>\u001a\u00020?H\u0002ø\u0001\u0000¢\u0006\u0004\bF\u0010A\u001a>\u0010G\u001a\u00020\u001f*\u00020;2\u0006\u0010<\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010>\u001a\u00020?H\u0002ø\u0001\u0000¢\u0006\u0004\bH\u0010I\u001a>\u0010J\u001a\u00020\u001f*\u00020;2\u0006\u0010K\u001a\u00020\u00012\u0006\u0010L\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010(\u001a\u00020)H\u0002ø\u0001\u0000¢\u0006\u0004\bM\u0010N\u001a.\u0010O\u001a\u00020\u001f*\u00020;2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010(\u001a\u00020)H\u0002ø\u0001\u0000¢\u0006\u0004\bP\u0010Q\u001a\f\u0010R\u001a\u00020!*\u00020!H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0012\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u0010\u0010\u0013\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006S²\u0006\n\u0010T\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010U\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010V\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010W\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010X\u001a\u00020\bX\u008a\u0084\u0002²\u0006\n\u0010Y\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010Z\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010<\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2 = {"BaseRotationAngle", "", "CircularEasing", "Landroidx/compose/animation/core/CubicBezierEasing;", "CircularIndicatorDiameter", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "FirstLineHeadDelay", "", "FirstLineHeadDuration", "FirstLineHeadEasing", "FirstLineTailDelay", "FirstLineTailDuration", "FirstLineTailEasing", "HeadAndTailAnimationDuration", "HeadAndTailDelayDuration", "JumpRotationAngle", "LinearAnimationDuration", "LinearIndicatorHeight", "LinearIndicatorWidth", "RotationAngleOffset", "RotationDuration", "RotationsPerCycle", "SecondLineHeadDelay", "SecondLineHeadDuration", "SecondLineHeadEasing", "SecondLineTailDelay", "SecondLineTailDuration", "SecondLineTailEasing", "StartAngleOffset", "CircularProgressIndicator", "", "modifier", "Landroidx/compose/ui/Modifier;", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "strokeWidth", "CircularProgressIndicator-aM-cp0Q", "(Landroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "strokeCap", "Landroidx/compose/ui/graphics/StrokeCap;", "CircularProgressIndicator-LxG7B9w", "(Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "progress", "CircularProgressIndicator-MBs18nI", "(FLandroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "CircularProgressIndicator-DUhRLBM", "(FLandroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator", "LinearProgressIndicator-RIQooxk", "(Landroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-2cYBFYY", "(Landroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-eaDK9VM", "(FLandroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-_5eSR-E", "(FLandroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "drawCircularIndicator", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "startAngle", "sweep", "stroke", "Landroidx/compose/ui/graphics/drawscope/Stroke;", "drawCircularIndicator-42QJj7c", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "drawCircularIndicatorBackground", "drawCircularIndicatorBackground-bw27NRU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "drawDeterminateCircularIndicator", "drawDeterminateCircularIndicator-42QJj7c", "drawIndeterminateCircularIndicator", "drawIndeterminateCircularIndicator-hrjfTZI", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "drawLinearIndicator", "startFraction", "endFraction", "drawLinearIndicator-qYKTg0g", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJFI)V", "drawLinearIndicatorBackground", "drawLinearIndicatorBackground-AZGd3zU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFI)V", "increaseSemanticsBounds", "material_release", "firstLineHead", "firstLineTail", "secondLineHead", "secondLineTail", "currentRotation", "baseRotation", "endAngle"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ProgressIndicatorKt {
    private static final CubicBezierEasing ColorUtils;
    private static final float ColorUtilsCompanion;
    private static final float FlutterError;
    private static final CubicBezierEasing IsEnabledMessage;
    private static final CubicBezierEasing IsEnabledMessageCompanion;
    private static final CubicBezierEasing Messages_gKt;
    private static final CubicBezierEasing WakelockPlusApi;
    private static final float WakelockPlusApiCompanion;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessage(final float r16, androidx.compose.ui.Modifier r17, long r18, long r20, int r22, androidx.compose.runtime.Composer r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ProgressIndicatorKt.IsEnabledMessage(float, androidx.compose.ui.Modifier, long, long, int, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ColorUtilsCompanion(Modifier modifier, long j, long j2, int i, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        long j3;
        long jFlutterError;
        final int iIsEnabledMessageCompanion;
        Modifier.Companion companion;
        long jToggleMessageCompanion;
        final long j4;
        long j5;
        final Modifier modifier3;
        final long j6;
        Composer composerFlutterError = composer.FlutterError(1501635280);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 14) == 0) {
            modifier2 = modifier;
            i4 = (composerFlutterError.IsEnabledMessageCompanion(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            if ((i3 & 2) == 0) {
                j3 = j;
                int i6 = composerFlutterError.IsEnabledMessageCompanion(j3) ? 32 : 16;
                i4 |= i6;
            } else {
                j3 = j;
            }
            i4 |= i6;
        } else {
            j3 = j;
        }
        if ((i2 & 896) == 0) {
            jFlutterError = j2;
            i4 |= ((i3 & 4) == 0 && composerFlutterError.IsEnabledMessageCompanion(jFlutterError)) ? 256 : 128;
        } else {
            jFlutterError = j2;
        }
        if ((i2 & 7168) == 0) {
            if ((i3 & 8) == 0) {
                iIsEnabledMessageCompanion = i;
                int i7 = composerFlutterError.IsEnabledMessageCompanion(iIsEnabledMessageCompanion) ? 2048 : 1024;
                i4 |= i7;
            } else {
                iIsEnabledMessageCompanion = i;
            }
            i4 |= i7;
        } else {
            iIsEnabledMessageCompanion = i;
        }
        if ((i4 & 5851) != 1170 || !composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((i2 & 1) == 0 || composerFlutterError._CREATION()) {
                companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i3 & 2) != 0) {
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    jToggleMessageCompanion = MaterialTheme.FlutterError(composerFlutterError).ToggleMessageCompanion();
                } else {
                    jToggleMessageCompanion = j3;
                }
                if ((i3 & 4) != 0) {
                    jFlutterError = Color.FlutterError(jToggleMessageCompanion, 0.24f);
                }
                if ((i3 & 8) != 0) {
                    StrokeCap.Companion companion2 = StrokeCap.INSTANCE;
                    iIsEnabledMessageCompanion = StrokeCap.Companion.IsEnabledMessageCompanion();
                }
            } else {
                composerFlutterError.ICustomTabsCallbackStub();
                companion = modifier2;
                jToggleMessageCompanion = j3;
            }
            j4 = jFlutterError;
            composerFlutterError.ColorUtilsCompanion();
            InfiniteTransition infiniteTransitionColorUtilsCompanion = InfiniteTransitionKt.ColorUtilsCompanion(composerFlutterError);
            final State<Float> stateColorUtils = InfiniteTransitionKt.ColorUtils(infiniteTransitionColorUtilsCompanion, 1.0f, AnimationSpecKt.ColorUtilsCompanion(AnimationSpecKt.ColorUtilsCompanion(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
                    ColorUtilsCompanion(keyframesSpecConfig);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final void ColorUtilsCompanion(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
                    keyframesSpecConfig.ColorUtils = 1800;
                    KeyframeBaseEntity keyframeBaseEntityFlutterError = keyframesSpecConfig.FlutterError(Float.valueOf(0.0f));
                    keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(0, keyframeBaseEntityFlutterError);
                    KeyframesSpec.KeyframesSpecConfig.IsEnabledMessage(keyframeBaseEntityFlutterError, ProgressIndicatorKt.IsEnabledMessageCompanion);
                    keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(750, keyframesSpecConfig.FlutterError(Float.valueOf(1.0f)));
                }
            }), (RepeatMode) null, 0L, 6), composerFlutterError, InfiniteTransition.ColorUtils | 432 | (InfiniteRepeatableSpec.IsEnabledMessageCompanion << 9));
            final State<Float> stateColorUtils2 = InfiniteTransitionKt.ColorUtils(infiniteTransitionColorUtilsCompanion, 1.0f, AnimationSpecKt.ColorUtilsCompanion(AnimationSpecKt.ColorUtilsCompanion(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
                    ColorUtilsCompanion(keyframesSpecConfig);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final void ColorUtilsCompanion(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
                    keyframesSpecConfig.ColorUtils = 1800;
                    KeyframeBaseEntity keyframeBaseEntityFlutterError = keyframesSpecConfig.FlutterError(Float.valueOf(0.0f));
                    keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(333, keyframeBaseEntityFlutterError);
                    KeyframesSpec.KeyframesSpecConfig.IsEnabledMessage(keyframeBaseEntityFlutterError, ProgressIndicatorKt.IsEnabledMessage);
                    keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(1183, keyframesSpecConfig.FlutterError(Float.valueOf(1.0f)));
                }
            }), (RepeatMode) null, 0L, 6), composerFlutterError, InfiniteTransition.ColorUtils | 432 | (InfiniteRepeatableSpec.IsEnabledMessageCompanion << 9));
            final State<Float> stateColorUtils3 = InfiniteTransitionKt.ColorUtils(infiniteTransitionColorUtilsCompanion, 1.0f, AnimationSpecKt.ColorUtilsCompanion(AnimationSpecKt.ColorUtilsCompanion(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
                    ColorUtilsCompanion(keyframesSpecConfig);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final void ColorUtilsCompanion(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
                    keyframesSpecConfig.ColorUtils = 1800;
                    KeyframeBaseEntity keyframeBaseEntityFlutterError = keyframesSpecConfig.FlutterError(Float.valueOf(0.0f));
                    keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(1000, keyframeBaseEntityFlutterError);
                    KeyframesSpec.KeyframesSpecConfig.IsEnabledMessage(keyframeBaseEntityFlutterError, ProgressIndicatorKt.Messages_gKt);
                    keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(1567, keyframesSpecConfig.FlutterError(Float.valueOf(1.0f)));
                }
            }), (RepeatMode) null, 0L, 6), composerFlutterError, InfiniteTransition.ColorUtils | 432 | (InfiniteRepeatableSpec.IsEnabledMessageCompanion << 9));
            final long j7 = jToggleMessageCompanion;
            final State<Float> stateColorUtils4 = InfiniteTransitionKt.ColorUtils(infiniteTransitionColorUtilsCompanion, 1.0f, AnimationSpecKt.ColorUtilsCompanion(AnimationSpecKt.ColorUtilsCompanion(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
                    IsEnabledMessage(keyframesSpecConfig);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final void IsEnabledMessage(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
                    keyframesSpecConfig.ColorUtils = 1800;
                    KeyframeBaseEntity keyframeBaseEntityFlutterError = keyframesSpecConfig.FlutterError(Float.valueOf(0.0f));
                    keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(1267, keyframeBaseEntityFlutterError);
                    KeyframesSpec.KeyframesSpecConfig.IsEnabledMessage(keyframeBaseEntityFlutterError, ProgressIndicatorKt.WakelockPlusApi);
                    keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(1800, keyframesSpecConfig.FlutterError(Float.valueOf(1.0f)));
                }
            }), (RepeatMode) null, 0L, 6), composerFlutterError, InfiniteTransition.ColorUtils | 432 | (InfiniteRepeatableSpec.IsEnabledMessageCompanion << 9));
            Modifier modifierIsEnabledMessage = SizeKt.IsEnabledMessage(ProgressSemanticsKt.ColorUtils(IsEnabledMessageCompanion(companion)), WakelockPlusApiCompanion, FlutterError);
            composerFlutterError.IsEnabledMessage(1842406165);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(j4);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(iIsEnabledMessageCompanion);
            boolean zIsEnabledMessageCompanion3 = composerFlutterError.IsEnabledMessageCompanion(stateColorUtils);
            boolean zIsEnabledMessageCompanion4 = composerFlutterError.IsEnabledMessageCompanion(stateColorUtils2);
            boolean zIsEnabledMessageCompanion5 = composerFlutterError.IsEnabledMessageCompanion(j7);
            boolean zIsEnabledMessageCompanion6 = composerFlutterError.IsEnabledMessageCompanion(stateColorUtils3);
            boolean zIsEnabledMessageCompanion7 = composerFlutterError.IsEnabledMessageCompanion(stateColorUtils4);
            Modifier modifier4 = companion;
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3 | zIsEnabledMessageCompanion4 | zIsEnabledMessageCompanion5 | zIsEnabledMessageCompanion6) || zIsEnabledMessageCompanion7) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                final int i8 = iIsEnabledMessageCompanion;
                j5 = j7;
                objICustomTabsCallback_Parcel = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$3$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(DrawScope drawScope) {
                        IsEnabledMessage(drawScope);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage(DrawScope drawScope) {
                        float fFlutterError = Size.FlutterError(drawScope.ToggleMessageCompanion());
                        ProgressIndicatorKt.ColorUtilsCompanion(drawScope, 0.0f, 1.0f, j4, fFlutterError, i8);
                        if (((Number) stateColorUtils.getIsEnabledMessage()).floatValue() - ((Number) stateColorUtils2.getIsEnabledMessage()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.ColorUtilsCompanion(drawScope, ((Number) stateColorUtils.getIsEnabledMessage()).floatValue(), ((Number) stateColorUtils2.getIsEnabledMessage()).floatValue(), j7, fFlutterError, i8);
                        }
                        if (((Number) stateColorUtils3.getIsEnabledMessage()).floatValue() - ((Number) stateColorUtils4.getIsEnabledMessage()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.ColorUtilsCompanion(drawScope, ((Number) stateColorUtils3.getIsEnabledMessage()).floatValue(), ((Number) stateColorUtils4.getIsEnabledMessage()).floatValue(), j7, fFlutterError, i8);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            } else {
                j5 = j7;
            }
            composerFlutterError.Messages_gKt();
            CanvasKt.ColorUtilsCompanion(modifierIsEnabledMessage, (Function1) objICustomTabsCallback_Parcel, composerFlutterError, 0);
            modifier3 = modifier4;
            j6 = j5;
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            modifier3 = modifier2;
            j6 = j3;
            j4 = jFlutterError;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ProgressIndicatorKt.ColorUtilsCompanion(modifier3, j6, j4, iIsEnabledMessageCompanion, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i2 | 1), i3);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ void FlutterError(final float r20, androidx.compose.ui.Modifier r21, long r22, long r24, androidx.compose.runtime.Composer r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ProgressIndicatorKt.FlutterError(float, androidx.compose.ui.Modifier, long, long, androidx.compose.runtime.Composer, int, int):void");
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final /* synthetic */ void ColorUtilsCompanion(Modifier modifier, long j, long j2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        long jToggleMessageCompanion;
        long jFlutterError;
        final Modifier.Companion companion;
        final long j3;
        final long j4;
        Composer composerFlutterError = composer.FlutterError(-819397058);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 14) == 0) {
            modifier2 = modifier;
            i3 = (composerFlutterError.IsEnabledMessageCompanion(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 112) == 0) {
            if ((i2 & 2) == 0) {
                jToggleMessageCompanion = j;
                int i5 = composerFlutterError.IsEnabledMessageCompanion(jToggleMessageCompanion) ? 32 : 16;
                i3 |= i5;
            } else {
                jToggleMessageCompanion = j;
            }
            i3 |= i5;
        } else {
            jToggleMessageCompanion = j;
        }
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                jFlutterError = j2;
                int i6 = composerFlutterError.IsEnabledMessageCompanion(jFlutterError) ? 256 : 128;
                i3 |= i6;
            } else {
                jFlutterError = j2;
            }
            i3 |= i6;
        } else {
            jFlutterError = j2;
        }
        if ((i3 & 731) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((i & 1) == 0 || composerFlutterError._CREATION()) {
                companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i2 & 2) != 0) {
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    jToggleMessageCompanion = MaterialTheme.FlutterError(composerFlutterError).ToggleMessageCompanion();
                    i3 &= PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT;
                }
                if ((i2 & 4) != 0) {
                    jFlutterError = Color.FlutterError(jToggleMessageCompanion, 0.24f);
                    i3 &= -897;
                }
            } else {
                composerFlutterError.ICustomTabsCallbackStub();
                if ((i2 & 2) != 0) {
                    i3 &= PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                companion = modifier2;
            }
            long j5 = jFlutterError;
            int i7 = i3;
            composerFlutterError.ColorUtilsCompanion();
            StrokeCap.Companion companion2 = StrokeCap.INSTANCE;
            ColorUtilsCompanion(companion, jToggleMessageCompanion, j5, StrokeCap.Companion.IsEnabledMessageCompanion(), composerFlutterError, (i7 & 14) | (i7 & 112) | (i7 & 896), 0);
            j3 = jToggleMessageCompanion;
            j4 = j5;
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            companion = modifier2;
            j3 = jToggleMessageCompanion;
            j4 = jFlutterError;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$LinearProgressIndicator$6
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ProgressIndicatorKt.ColorUtilsCompanion(companion, j3, j4, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ColorUtilsCompanion(DrawScope drawScope, float f, float f2, long j, float f3, int i) {
        float fIsEnabledMessage = Size.IsEnabledMessage(drawScope.ToggleMessageCompanion());
        float fFlutterError = Size.FlutterError(drawScope.ToggleMessageCompanion());
        float f4 = fFlutterError / 2.0f;
        boolean z = drawScope.ToggleMessage() == LayoutDirection.Ltr;
        float f5 = (z ? f : 1.0f - f2) * fIsEnabledMessage;
        float f6 = (z ? f2 : 1.0f - f) * fIsEnabledMessage;
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        if (StrokeCap.FlutterError(i, StrokeCap.Companion.IsEnabledMessageCompanion()) || fFlutterError > fIsEnabledMessage) {
            DrawScope.CC.IsEnabledMessageCompanion(drawScope, j, OffsetKt.ColorUtils(f5, f4), OffsetKt.ColorUtils(f6, f4), f3, 0, 0.0f, 0, 496);
            return;
        }
        float f7 = f3 / 2.0f;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(f7, fIsEnabledMessage - f7);
        float fFloatValue = ((Number) RangesKt.coerceIn(Float.valueOf(f5), closedFloatingPointRangeRangeTo)).floatValue();
        float fFloatValue2 = ((Number) RangesKt.coerceIn(Float.valueOf(f6), closedFloatingPointRangeRangeTo)).floatValue();
        if (Math.abs(f2 - f) > 0.0f) {
            DrawScope.CC.IsEnabledMessageCompanion(drawScope, j, OffsetKt.ColorUtils(fFloatValue, f4), OffsetKt.ColorUtils(fFloatValue2, f4), f3, i, 0.0f, 0, 480);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(final float r18, androidx.compose.ui.Modifier r19, long r20, float r22, long r23, int r25, androidx.compose.runtime.Composer r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ProgressIndicatorKt.ColorUtils(float, androidx.compose.ui.Modifier, long, float, long, int, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(androidx.compose.ui.Modifier r23, long r24, float r26, long r27, int r29, androidx.compose.runtime.Composer r30, final int r31, final int r32) {
        /*
            Method dump skipped, instruction units count: 517
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ProgressIndicatorKt.ColorUtils(androidx.compose.ui.Modifier, long, float, long, int, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ void ColorUtils(final float r20, androidx.compose.ui.Modifier r21, long r22, float r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ProgressIndicatorKt.ColorUtils(float, androidx.compose.ui.Modifier, long, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ void ColorUtils(androidx.compose.ui.Modifier r18, long r19, float r21, androidx.compose.runtime.Composer r22, final int r23, final int r24) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ProgressIndicatorKt.ColorUtils(androidx.compose.ui.Modifier, long, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IsEnabledMessage(DrawScope drawScope, float f, float f2, long j, Stroke stroke) {
        float colorUtilsCompanion = stroke.getColorUtilsCompanion() / 2.0f;
        float fIsEnabledMessage = Size.IsEnabledMessage(drawScope.ToggleMessageCompanion()) - (2.0f * colorUtilsCompanion);
        DrawScope.CC.ColorUtilsCompanion(drawScope, j, f, f2, OffsetKt.ColorUtils(colorUtilsCompanion, colorUtilsCompanion), androidx.compose.ui.geometry.SizeKt.ColorUtils(fIsEnabledMessage, fIsEnabledMessage), 0.0f, stroke, 0, 832);
    }

    static {
        ProgressIndicatorDefaults progressIndicatorDefaults = ProgressIndicatorDefaults.INSTANCE;
        FlutterError = ProgressIndicatorDefaults.IsEnabledMessageCompanion();
        WakelockPlusApiCompanion = Dp.FlutterError(240.0f);
        ColorUtilsCompanion = Dp.FlutterError(40.0f);
        IsEnabledMessageCompanion = new CubicBezierEasing(0.2f, 0.0f, 0.8f, 1.0f);
        IsEnabledMessage = new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);
        Messages_gKt = new CubicBezierEasing(0.0f, 0.0f, 0.65f, 1.0f);
        WakelockPlusApi = new CubicBezierEasing(0.1f, 0.0f, 0.45f, 1.0f);
        ColorUtils = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);
    }

    private static Modifier IsEnabledMessageCompanion(Modifier modifier) {
        final float fFlutterError = Dp.FlutterError(10.0f);
        return PaddingKt.IsEnabledMessageCompanion(SemanticsModifierKt.IsEnabledMessage(LayoutModifierKt.IsEnabledMessage(modifier, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material.ProgressIndicatorKt$increaseSemanticsBounds$1
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ MeasureResult invoke(MeasureScope measureScope, Measurable measurable, Constraints constraints) {
                return FlutterError(measureScope, measurable, constraints.IsEnabledMessage);
            }

            public final MeasureResult FlutterError(MeasureScope measureScope, Measurable measurable, long j) {
                final int iColorUtils = measureScope.ColorUtils(fFlutterError);
                int i = iColorUtils * 2;
                final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(ConstraintsKt.FlutterError(j, 0, i));
                return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage - i, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$increaseSemanticsBounds$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                        IsEnabledMessageCompanion(placementScope);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion(Placeable.PlacementScope placementScope) {
                        Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, 0, -iColorUtils, 0.0f);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        }), true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$increaseSemanticsBounds$2
            public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                IsEnabledMessageCompanion(semanticsPropertyReceiver);
                return Unit.INSTANCE;
            }
        }), 0.0f, fFlutterError, 1);
    }

    public static final /* synthetic */ void FlutterError(DrawScope drawScope, float f, float f2, float f3, long j, Stroke stroke) {
        int isEnabledMessageCompanion = stroke.getIsEnabledMessageCompanion();
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        IsEnabledMessage(drawScope, f + (StrokeCap.FlutterError(isEnabledMessageCompanion, StrokeCap.Companion.IsEnabledMessageCompanion()) ? 0.0f : ((f2 / Dp.FlutterError(ColorUtilsCompanion / 2.0f)) * 57.29578f) / 2.0f), Math.max(f3, 0.1f), j, stroke);
    }
}
