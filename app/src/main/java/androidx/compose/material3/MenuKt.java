package androidx.compose.material3;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.material3.tokens.MenuTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\u001aY\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000e0\u001a¢\u0006\u0002\b\u001c¢\u0006\u0002\b\u001dH\u0001¢\u0006\u0002\u0010\u001e\u001a\u0080\u0001\u0010\u001f\u001a\u00020\u000e2\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\u000e0!¢\u0006\u0002\b\u001c2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0!2\u0006\u0010\u0017\u001a\u00020\u00182\u0013\u0010#\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010!¢\u0006\u0002\b\u001c2\u0013\u0010$\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010!¢\u0006\u0002\b\u001c2\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\u0010,\u001a\u001d\u0010-\u001a\u00020\u00142\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/H\u0000¢\u0006\u0002\u00101\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\n\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\u000b\u0010\u0007\"\u000e\u0010\f\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000¨\u00062²\u0006\n\u00103\u001a\u000204X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u000204X\u008a\u0084\u0002"}, d2 = {"DropdownMenuItemDefaultMaxWidth", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "DropdownMenuItemDefaultMinWidth", "DropdownMenuItemHorizontalPadding", "DropdownMenuVerticalPadding", "getDropdownMenuVerticalPadding", "()F", "InTransitionDuration", "", "MenuVerticalMargin", "getMenuVerticalMargin", "OutTransitionDuration", "DropdownMenuContent", "", "expandedState", "Landroidx/compose/animation/core/MutableTransitionState;", "", "transformOriginState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/graphics/TransformOrigin;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/runtime/MutableState;Landroidx/compose/foundation/ScrollState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DropdownMenuItemContent", "text", "Lkotlin/Function0;", "onClick", "leadingIcon", "trailingIcon", "enabled", "colors", "Landroidx/compose/material3/MenuItemColors;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;I)V", "calculateTransformOrigin", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "menuBounds", "(Landroidx/compose/ui/unit/IntRect;Landroidx/compose/ui/unit/IntRect;)J", "material3_release", "scale", "", "alpha"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MenuKt {
    private static final float FlutterError = Dp.FlutterError(48.0f);
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(12.0f);
    private static final float IsEnabledMessage = Dp.FlutterError(8.0f);
    private static final float ColorUtilsCompanion = Dp.FlutterError(112.0f);
    private static final float ColorUtils = Dp.FlutterError(280.0f);

    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlutterError(final androidx.compose.animation.core.MutableTransitionState<java.lang.Boolean> r21, final androidx.compose.runtime.MutableState<androidx.compose.ui.graphics.TransformOrigin> r22, final androidx.compose.foundation.ScrollState r23, androidx.compose.ui.Modifier r24, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.Composer r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MenuKt.FlutterError(androidx.compose.animation.core.MutableTransitionState, androidx.compose.runtime.MutableState, androidx.compose.foundation.ScrollState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ColorUtilsCompanion(final Function2<? super Composer, ? super Integer, Unit> function2, final Function0<Unit> function0, final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final boolean z, final MenuItemColors menuItemColors, final PaddingValues paddingValues, final MutableInteractionSource mutableInteractionSource, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-1564716777);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessage(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage((Object) function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function22) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function23) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.FlutterError(z) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(menuItemColors) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(paddingValues) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(mutableInteractionSource) ? 67108864 : 33554432;
        }
        if ((i2 & 38347923) == 38347922 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            Modifier modifierFlutterError = ClickableKt.IsEnabledMessage(modifier, mutableInteractionSource, RippleKt.IsEnabledMessageCompanion(true, 0.0f, 0L, composerFlutterError, 6, 6), z, null, function0, 24).FlutterError(SizeKt.ColorUtils);
            float f = ColorUtilsCompanion;
            float f2 = ColorUtils;
            MenuTokens menuTokens = MenuTokens.INSTANCE;
            Modifier modifierIsEnabledMessage = PaddingKt.IsEnabledMessage(SizeKt.IsEnabledMessageCompanion(modifierFlutterError, f, MenuTokens.IsEnabledMessageCompanion(), f2, 0.0f, 8), paddingValues);
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment.Vertical verticalToggleMessage = Alignment.Companion.ToggleMessage();
            composerFlutterError.IsEnabledMessage(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColorUtils = RowKt.ColorUtils(Arrangement.ToggleMessage(), verticalToggleMessage, composerFlutterError);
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
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtils, ComposeUiNode.Companion.ColorUtilsCompanion());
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
            final RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Typography typographyIsEnabledMessageCompanion = MaterialTheme.IsEnabledMessageCompanion(composerFlutterError);
            MenuTokens menuTokens2 = MenuTokens.INSTANCE;
            TextKt.IsEnabledMessageCompanion(TypographyKt.IsEnabledMessage(typographyIsEnabledMessageCompanion, MenuTokens.Messages_gKt()), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 1065051884, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    IsEnabledMessageCompanion(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Composer composer2, int i3) {
                    if ((i3 & 3) != 2 || !composer2.ICustomTabsServiceDefault()) {
                        composer2.IsEnabledMessage(1426260804);
                        if (function22 != null) {
                            ProvidableCompositionLocal<Color> providableCompositionLocalColorUtils = ContentColorKt.ColorUtils();
                            MenuItemColors menuItemColors2 = menuItemColors;
                            boolean z2 = z;
                            composer2.IsEnabledMessage(-395881771);
                            long j = z2 ? menuItemColors2.ColorUtilsCompanion : menuItemColors2.FlutterError;
                            composer2.Messages_gKt();
                            ProvidedValue providedValue = new ProvidedValue(providableCompositionLocalColorUtils, Color.ColorUtilsCompanion(j), true);
                            final Function2<Composer, Integer, Unit> function24 = function22;
                            CompositionLocalKt.ColorUtilsCompanion(providedValue, ComposableLambdaKt.ColorUtilsCompanion(composer2, 2035552199, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1.1
                                @Override // kotlin.jvm.functions.Function2
                                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    ColorUtilsCompanion(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void ColorUtilsCompanion(Composer composer3, int i4) {
                                    if ((i4 & 3) == 2 && composer3.ICustomTabsServiceDefault()) {
                                        composer3.ICustomTabsCallbackStub();
                                        return;
                                    }
                                    Modifier.Companion companion6 = Modifier.INSTANCE;
                                    MenuTokens menuTokens3 = MenuTokens.INSTANCE;
                                    Modifier modifierIsEnabledMessageCompanion = SizeKt.IsEnabledMessageCompanion(companion6, MenuTokens.ArtificialStackFrames(), 0.0f, 2);
                                    Function2<Composer, Integer, Unit> function25 = function24;
                                    composer3.IsEnabledMessage(733328855);
                                    Alignment.Companion companion7 = Alignment.INSTANCE;
                                    MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composer3);
                                    composer3.IsEnabledMessage(-1323940314);
                                    int iFlutterError2 = ComposablesKt.FlutterError(composer3);
                                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composer3.CoroutineDebuggingKt();
                                    ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(modifierIsEnabledMessageCompanion);
                                    if (!(composer3.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                                        ComposablesKt.IsEnabledMessageCompanion();
                                    }
                                    composer3.ICustomTabsServiceStubProxy();
                                    if (composer3.getICustomTabsCallbackStub()) {
                                        composer3.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
                                    } else {
                                        composer3.IEngagementSignalsCallback();
                                    }
                                    Composer composerColorUtils2 = Updater.ColorUtils(composer3);
                                    ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
                                    Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                                    ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
                                    Updater.ColorUtilsCompanion(composerColorUtils2, compositionLocalMapCoroutineDebuggingKt2, ComposeUiNode.Companion.ToggleMessageCompanion());
                                    ComposeUiNode.Companion companion11 = ComposeUiNode.IsEnabledMessage;
                                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError2 = ComposeUiNode.Companion.FlutterError();
                                    if (composerColorUtils2.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils2.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                                        composerColorUtils2.FlutterError(Integer.valueOf(iFlutterError2));
                                        composerColorUtils2.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError2);
                                    }
                                    function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer3)), composer3, 0);
                                    composer3.IsEnabledMessage(2058660585);
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    function25.invoke(composer3, 0);
                                    composer3.Messages_gKt();
                                    composer3.ToggleMessageCompanion();
                                    composer3.Messages_gKt();
                                    composer3.Messages_gKt();
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }
                            }), composer2, ProvidedValue.ColorUtils | 48);
                        }
                        composer2.Messages_gKt();
                        ProvidableCompositionLocal<Color> providableCompositionLocalColorUtils2 = ContentColorKt.ColorUtils();
                        MenuItemColors menuItemColors3 = menuItemColors;
                        boolean z3 = z;
                        composer2.IsEnabledMessage(-1023108655);
                        State stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(z3 ? menuItemColors3.IsEnabledMessage : menuItemColors3.IsEnabledMessageCompanion), composer2, 0);
                        composer2.Messages_gKt();
                        ProvidedValue providedValue2 = new ProvidedValue(providableCompositionLocalColorUtils2, stateIsEnabledMessageCompanion.getIsEnabledMessage(), true);
                        final RowScope rowScope = rowScopeInstance;
                        final Function2<Composer, Integer, Unit> function25 = function22;
                        final Function2<Composer, Integer, Unit> function26 = function23;
                        final Function2<Composer, Integer, Unit> function27 = function2;
                        CompositionLocalKt.ColorUtilsCompanion(providedValue2, ComposableLambdaKt.ColorUtilsCompanion(composer2, -1728894036, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1.2
                            @Override // kotlin.jvm.functions.Function2
                            public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                IsEnabledMessageCompanion(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void IsEnabledMessageCompanion(Composer composer3, int i4) {
                                float fFlutterError;
                                float fFlutterError2;
                                if ((i4 & 3) != 2 || !composer3.ICustomTabsServiceDefault()) {
                                    Modifier modifierIsEnabledMessage2 = rowScope.IsEnabledMessage(Modifier.INSTANCE, 1.0f, true);
                                    if (function25 == null) {
                                        fFlutterError = Dp.FlutterError(0.0f);
                                    } else {
                                        fFlutterError = MenuKt.IsEnabledMessageCompanion;
                                    }
                                    float f3 = fFlutterError;
                                    if (function26 == null) {
                                        fFlutterError2 = Dp.FlutterError(0.0f);
                                    } else {
                                        fFlutterError2 = MenuKt.IsEnabledMessageCompanion;
                                    }
                                    Modifier modifierIsEnabledMessage3 = PaddingKt.IsEnabledMessage(modifierIsEnabledMessage2, f3, 0.0f, fFlutterError2, 0.0f, 10);
                                    Function2<Composer, Integer, Unit> function28 = function27;
                                    composer3.IsEnabledMessage(733328855);
                                    Alignment.Companion companion6 = Alignment.INSTANCE;
                                    MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composer3);
                                    composer3.IsEnabledMessage(-1323940314);
                                    int iFlutterError2 = ComposablesKt.FlutterError(composer3);
                                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composer3.CoroutineDebuggingKt();
                                    ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
                                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(modifierIsEnabledMessage3);
                                    if (!(composer3.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                                        ComposablesKt.IsEnabledMessageCompanion();
                                    }
                                    composer3.ICustomTabsServiceStubProxy();
                                    if (composer3.getICustomTabsCallbackStub()) {
                                        composer3.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
                                    } else {
                                        composer3.IEngagementSignalsCallback();
                                    }
                                    Composer composerColorUtils2 = Updater.ColorUtils(composer3);
                                    ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                                    Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                                    ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
                                    Updater.ColorUtilsCompanion(composerColorUtils2, compositionLocalMapCoroutineDebuggingKt2, ComposeUiNode.Companion.ToggleMessageCompanion());
                                    ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
                                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError2 = ComposeUiNode.Companion.FlutterError();
                                    if (composerColorUtils2.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils2.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                                        composerColorUtils2.FlutterError(Integer.valueOf(iFlutterError2));
                                        composerColorUtils2.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError2);
                                    }
                                    function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer3)), composer3, 0);
                                    composer3.IsEnabledMessage(2058660585);
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    function28.invoke(composer3, 0);
                                    composer3.Messages_gKt();
                                    composer3.ToggleMessageCompanion();
                                    composer3.Messages_gKt();
                                    composer3.Messages_gKt();
                                    return;
                                }
                                composer3.ICustomTabsCallbackStub();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }
                        }), composer2, ProvidedValue.ColorUtils | 48);
                        if (function23 != null) {
                            ProvidableCompositionLocal<Color> providableCompositionLocalColorUtils3 = ContentColorKt.ColorUtils();
                            MenuItemColors menuItemColors4 = menuItemColors;
                            boolean z4 = z;
                            composer2.IsEnabledMessage(-892832569);
                            long j2 = z4 ? menuItemColors4.ToggleMessageCompanion : menuItemColors4.ColorUtils;
                            composer2.Messages_gKt();
                            ProvidedValue providedValue3 = new ProvidedValue(providableCompositionLocalColorUtils3, Color.ColorUtilsCompanion(j2), true);
                            final Function2<Composer, Integer, Unit> function28 = function23;
                            CompositionLocalKt.ColorUtilsCompanion(providedValue3, ComposableLambdaKt.ColorUtilsCompanion(composer2, 580312062, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1.3
                                @Override // kotlin.jvm.functions.Function2
                                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    IsEnabledMessageCompanion(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void IsEnabledMessageCompanion(Composer composer3, int i4) {
                                    if ((i4 & 3) == 2 && composer3.ICustomTabsServiceDefault()) {
                                        composer3.ICustomTabsCallbackStub();
                                        return;
                                    }
                                    Modifier.Companion companion6 = Modifier.INSTANCE;
                                    MenuTokens menuTokens3 = MenuTokens.INSTANCE;
                                    Modifier modifierIsEnabledMessageCompanion = SizeKt.IsEnabledMessageCompanion(companion6, MenuTokens.WakelockPlusApiCompanionExternalSyntheticLambda1(), 0.0f, 2);
                                    Function2<Composer, Integer, Unit> function29 = function28;
                                    composer3.IsEnabledMessage(733328855);
                                    Alignment.Companion companion7 = Alignment.INSTANCE;
                                    MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composer3);
                                    composer3.IsEnabledMessage(-1323940314);
                                    int iFlutterError2 = ComposablesKt.FlutterError(composer3);
                                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composer3.CoroutineDebuggingKt();
                                    ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(modifierIsEnabledMessageCompanion);
                                    if (!(composer3.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                                        ComposablesKt.IsEnabledMessageCompanion();
                                    }
                                    composer3.ICustomTabsServiceStubProxy();
                                    if (composer3.getICustomTabsCallbackStub()) {
                                        composer3.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
                                    } else {
                                        composer3.IEngagementSignalsCallback();
                                    }
                                    Composer composerColorUtils2 = Updater.ColorUtils(composer3);
                                    ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
                                    Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                                    ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
                                    Updater.ColorUtilsCompanion(composerColorUtils2, compositionLocalMapCoroutineDebuggingKt2, ComposeUiNode.Companion.ToggleMessageCompanion());
                                    ComposeUiNode.Companion companion11 = ComposeUiNode.IsEnabledMessage;
                                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError2 = ComposeUiNode.Companion.FlutterError();
                                    if (composerColorUtils2.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils2.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                                        composerColorUtils2.FlutterError(Integer.valueOf(iFlutterError2));
                                        composerColorUtils2.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError2);
                                    }
                                    function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer3)), composer3, 0);
                                    composer3.IsEnabledMessage(2058660585);
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    function29.invoke(composer3, 0);
                                    composer3.Messages_gKt();
                                    composer3.ToggleMessageCompanion();
                                    composer3.Messages_gKt();
                                    composer3.Messages_gKt();
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }
                            }), composer2, ProvidedValue.ColorUtils | 48);
                            return;
                        }
                        return;
                    }
                    composer2.ICustomTabsCallbackStub();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }), composerFlutterError, 48);
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    MenuKt.ColorUtilsCompanion(function2, function0, modifier, function22, function23, z, menuItemColors, paddingValues, mutableInteractionSource, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long IsEnabledMessage(androidx.compose.ui.unit.IntRect r5, androidx.compose.ui.unit.IntRect r6) {
        /*
            int r0 = r6.getColorUtilsCompanion()
            int r1 = r5.getIsEnabledMessage()
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r0 < r1) goto Le
            goto L4a
        Le:
            int r0 = r6.getIsEnabledMessage()
            int r1 = r5.getColorUtilsCompanion()
            if (r0 > r1) goto L1a
            r0 = r3
            goto L4b
        L1a:
            int r0 = r6.IsEnabledMessage
            int r1 = r6.ColorUtilsCompanion
            int r0 = r0 - r1
            if (r0 == 0) goto L4a
            int r0 = r5.getColorUtilsCompanion()
            int r1 = r6.getColorUtilsCompanion()
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r5.getIsEnabledMessage()
            int r4 = r6.getIsEnabledMessage()
            int r1 = java.lang.Math.min(r1, r4)
            int r0 = r0 + r1
            int r0 = r0 / 2
            int r1 = r6.getColorUtilsCompanion()
            int r0 = r0 - r1
            float r0 = (float) r0
            int r1 = r6.IsEnabledMessage
            int r4 = r6.ColorUtilsCompanion
            int r1 = r1 - r4
            float r1 = (float) r1
            float r0 = r0 / r1
            goto L4b
        L4a:
            r0 = r2
        L4b:
            int r1 = r6.getColorUtils()
            int r4 = r5.getIsEnabledMessageCompanion()
            if (r1 < r4) goto L56
            goto L92
        L56:
            int r1 = r6.getIsEnabledMessageCompanion()
            int r4 = r5.getColorUtils()
            if (r1 <= r4) goto L91
            int r1 = r6.IsEnabledMessageCompanion
            int r3 = r6.ColorUtils
            int r1 = r1 - r3
            if (r1 == 0) goto L92
            int r1 = r5.getColorUtils()
            int r2 = r6.getColorUtils()
            int r1 = java.lang.Math.max(r1, r2)
            int r5 = r5.getIsEnabledMessageCompanion()
            int r2 = r6.getIsEnabledMessageCompanion()
            int r5 = java.lang.Math.min(r5, r2)
            int r1 = r1 + r5
            int r1 = r1 / 2
            int r5 = r6.getColorUtils()
            int r1 = r1 - r5
            float r5 = (float) r1
            int r1 = r6.IsEnabledMessageCompanion
            int r6 = r6.ColorUtils
            int r1 = r1 - r6
            float r6 = (float) r1
            float r2 = r5 / r6
            goto L92
        L91:
            r2 = r3
        L92:
            long r5 = androidx.compose.ui.graphics.TransformOriginKt.IsEnabledMessageCompanion(r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MenuKt.IsEnabledMessage(androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect):long");
    }

    public static final float ColorUtils() {
        return FlutterError;
    }

    public static final float IsEnabledMessage() {
        return IsEnabledMessage;
    }
}
