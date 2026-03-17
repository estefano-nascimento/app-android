package androidx.compose.material;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001aS\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0007¢\u0006\u0002\u0010\"\u001a?\u0010#\u001a\u00020\u0016*\u00020$2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020&2\u0006\u0010\u001e\u001a\u00020'H\u0003¢\u0006\u0002\u0010(\u001a.\u0010)\u001a\u00020\u0016*\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010\u0007\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0016\u0010\u000b\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\f\u0010\r\"\u0010\u0010\u000e\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0010\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0016\u0010\u0011\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0012\u0010\r\"\u0016\u0010\u0013\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0014\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00061²\u0006\n\u00102\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\u0018\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001aX\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u00020,X\u008a\u0084\u0002²\u0006\n\u00106\u001a\u00020,X\u008a\u0084\u0002"}, d2 = {"AnimationSpec", "Landroidx/compose/animation/core/TweenSpec;", "", "DefaultSwitchPadding", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "SwitchHeight", "SwitchPositionalThreshold", "SwitchVelocityThreshold", "SwitchWidth", "ThumbDefaultElevation", "ThumbDiameter", "getThumbDiameter", "()F", "ThumbPathLength", "ThumbPressedElevation", "ThumbRippleRadius", "TrackStrokeWidth", "getTrackStrokeWidth", "TrackWidth", "getTrackWidth", "Switch", "", "checked", "", "onCheckedChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "colors", "Landroidx/compose/material/SwitchColors;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/SwitchColors;Landroidx/compose/runtime/Composer;II)V", "SwitchImpl", "Landroidx/compose/foundation/layout/BoxScope;", "thumbValue", "Lkotlin/Function0;", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/layout/BoxScope;ZZLandroidx/compose/material/SwitchColors;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)V", "drawTrack", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "trackColor", "Landroidx/compose/ui/graphics/Color;", "trackWidth", "strokeWidth", "drawTrack-RPmYEkk", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFF)V", "material_release", "forceAnimationCheck", "currentOnCheckedChange", "currentChecked", "thumbColor", "resolvedThumbColor"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwitchKt {
    private static final float ArtificialStackFrames;
    private static final float ColorUtils;
    private static final TweenSpec<Float> ColorUtilsCompanion;
    private static final float FlutterError;
    private static final float IsEnabledMessage;
    private static final float IsEnabledMessageCompanion;
    private static final float Messages_gKt;
    private static final float ToggleMessage;
    private static final float ToggleMessageCompanion;
    private static final float WakelockPlusApi;
    private static final float WakelockPlusApiCompanion;
    private static final float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessage(final boolean r31, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r32, androidx.compose.ui.Modifier r33, boolean r34, androidx.compose.foundation.interaction.MutableInteractionSource r35, androidx.compose.material.SwitchColors r36, androidx.compose.runtime.Composer r37, final int r38, final int r39) {
        /*
            Method dump skipped, instruction units count: 1018
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SwitchKt.IsEnabledMessage(boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.material.SwitchColors, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ColorUtils(final BoxScope boxScope, final boolean z, final boolean z2, final SwitchColors switchColors, final Function0<Float> function0, final InteractionSource interactionSource, Composer composer, final int i) {
        int i2;
        long jColorUtils;
        Composer composerFlutterError = composer.FlutterError(70908914);
        if ((i & 14) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(boxScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerFlutterError.FlutterError(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerFlutterError.FlutterError(z2) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(switchColors) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage((Object) function0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(interactionSource) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i2 & 374491) != 74898 || !composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = SnapshotStateKt.FlutterError();
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            SnapshotStateList snapshotStateList = (SnapshotStateList) objICustomTabsCallback_Parcel;
            composerFlutterError.IsEnabledMessage(-1650291661);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(interactionSource);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(snapshotStateList);
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = (Function2) new SwitchKt$SwitchImpl$1$1(interactionSource, snapshotStateList, null);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            }
            composerFlutterError.Messages_gKt();
            EffectsKt.FlutterError(interactionSource, (Function2) objICustomTabsCallback_Parcel2, composerFlutterError);
            float f = snapshotStateList.isEmpty() ^ true ? WakelockPlusApi : ToggleMessage;
            final State<Color> stateFlutterError = switchColors.FlutterError(z2, z, composerFlutterError);
            Modifier.Companion companion = Modifier.INSTANCE;
            Alignment.Companion companion2 = Alignment.INSTANCE;
            Modifier modifierFlutterError = boxScope.ColorUtils(companion, Alignment.Companion.IsEnabledMessageCompanion()).FlutterError(SizeKt.IsEnabledMessageCompanion);
            composerFlutterError.IsEnabledMessage(-1650290721);
            boolean zIsEnabledMessageCompanion3 = composerFlutterError.IsEnabledMessageCompanion(stateFlutterError);
            Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion3 || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel3 = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.SwitchKt$SwitchImpl$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(DrawScope drawScope) {
                        ColorUtilsCompanion(drawScope);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion(DrawScope drawScope) {
                        SwitchKt.IsEnabledMessageCompanion(drawScope, ((Color) stateFlutterError.getIsEnabledMessage()).Messages_gKt, drawScope.IsEnabledMessageCompanion(SwitchKt.ColorUtils()), drawScope.IsEnabledMessageCompanion(SwitchKt.FlutterError()));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
            }
            composerFlutterError.Messages_gKt();
            CanvasKt.ColorUtilsCompanion(modifierFlutterError, (Function1) objICustomTabsCallback_Parcel3, composerFlutterError, 0);
            State<Color> stateColorUtilsCompanion = switchColors.ColorUtilsCompanion(z2, z, composerFlutterError);
            ElevationOverlay elevationOverlay = (ElevationOverlay) composerFlutterError.IsEnabledMessage((CompositionLocal) ElevationOverlayKt.FlutterError());
            float fFlutterError = Dp.FlutterError(((Dp) composerFlutterError.IsEnabledMessage((CompositionLocal) ElevationOverlayKt.ColorUtils())).FlutterError + f);
            composerFlutterError.IsEnabledMessage(-539243554);
            long j = stateColorUtilsCompanion.getIsEnabledMessage().Messages_gKt;
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            if (Color.ColorUtils(j, MaterialTheme.FlutterError(composerFlutterError).WakelockPlusApiCodec()) && elevationOverlay != null) {
                jColorUtils = elevationOverlay.ColorUtils(stateColorUtilsCompanion.getIsEnabledMessage().Messages_gKt, fFlutterError, composerFlutterError, 0);
            } else {
                jColorUtils = stateColorUtilsCompanion.getIsEnabledMessage().Messages_gKt;
            }
            composerFlutterError.Messages_gKt();
            State<Color> stateColorUtilsCompanion2 = SingleValueAnimationKt.ColorUtilsCompanion(jColorUtils, null, null, composerFlutterError, 0, 14);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Alignment.Companion companion4 = Alignment.INSTANCE;
            Modifier modifierColorUtils = boxScope.ColorUtils(companion3, Alignment.Companion.WakelockPlusApi());
            composerFlutterError.IsEnabledMessage(-1650290103);
            boolean zIsEnabledMessage = composerFlutterError.IsEnabledMessage((Object) function0);
            Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessage || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel4 = (Function1) new Function1<Density, IntOffset>() { // from class: androidx.compose.material.SwitchKt$SwitchImpl$3$1
                    public final long ColorUtils(Density density) {
                        return IntOffsetKt.ColorUtilsCompanion(MathKt.roundToInt(function0.invoke().floatValue()), 0);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ IntOffset invoke(Density density) {
                        return IntOffset.IsEnabledMessage(ColorUtils(density));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel4);
            }
            composerFlutterError.Messages_gKt();
            SpacerKt.IsEnabledMessageCompanion(BackgroundKt.IsEnabledMessage(ShadowKt.FlutterError(SizeKt.IsEnabledMessage(IndicationKt.ColorUtilsCompanion(OffsetKt.ColorUtils(modifierColorUtils, (Function1) objICustomTabsCallback_Parcel4), interactionSource, RippleKt.IsEnabledMessageCompanion(false, ToggleMessageCompanion, 0L, composerFlutterError, 54, 4)), WakelockPlusApiCompanion), f, RoundedCornerShapeKt.ColorUtils(), false), stateColorUtilsCompanion2.getIsEnabledMessage().Messages_gKt, RoundedCornerShapeKt.ColorUtils()), composerFlutterError);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SwitchKt$SwitchImpl$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    SwitchKt.ColorUtils(boxScope, z, z2, switchColors, function0, interactionSource, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    static {
        float fFlutterError = Dp.FlutterError(34.0f);
        ArtificialStackFrames = fFlutterError;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = Dp.FlutterError(14.0f);
        float fFlutterError2 = Dp.FlutterError(20.0f);
        WakelockPlusApiCompanion = fFlutterError2;
        ToggleMessageCompanion = Dp.FlutterError(24.0f);
        IsEnabledMessage = Dp.FlutterError(2.0f);
        ColorUtils = fFlutterError;
        FlutterError = fFlutterError2;
        Messages_gKt = Dp.FlutterError(fFlutterError - fFlutterError2);
        ColorUtilsCompanion = new TweenSpec<>(100, 0, null, 6, null);
        ToggleMessage = Dp.FlutterError(1.0f);
        WakelockPlusApi = Dp.FlutterError(6.0f);
        IsEnabledMessageCompanion = Dp.FlutterError(125.0f);
    }

    public static final /* synthetic */ Function1 ColorUtils(State state) {
        return (Function1) state.getIsEnabledMessage();
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(DrawScope drawScope, long j, float f, float f2) {
        float f3 = f2 / 2.0f;
        long jColorUtils = androidx.compose.ui.geometry.OffsetKt.ColorUtils(f3, Offset.Messages_gKt(drawScope.IsEnabledMessage()));
        long jColorUtils2 = androidx.compose.ui.geometry.OffsetKt.ColorUtils(f - f3, Offset.Messages_gKt(drawScope.IsEnabledMessage()));
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        DrawScope.CC.IsEnabledMessageCompanion(drawScope, j, jColorUtils, jColorUtils2, f2, StrokeCap.Companion.FlutterError(), 0.0f, 0, 480);
    }

    public static final float ColorUtils() {
        return ArtificialStackFrames;
    }

    public static final float FlutterError() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }
}
