package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AccessibilityManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import com.google.android.recaptcha.RecaptchaDefinitions;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a:\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\fH\u0003¢\u0006\u0002\u0010\r\u001a:\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\b\u001a\u00020\t2\u0019\b\u0002\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\u0012\u001a9\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bH\u0003¢\u0006\u0002\u0010\u001c\u001a)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0003¢\u0006\u0002\u0010\u001e\u001a\u001e\u0010\u001f\u001a\u00020 *\u00020!2\u0006\u0010\"\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010$H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000*b\b\u0002\u0010%\"-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\u0002\b\f¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\f2-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\u0002\b\f¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\f¨\u0006("}, d2 = {"SnackbarFadeInMillis", "", "SnackbarFadeOutMillis", "SnackbarInBetweenDelayMillis", "FadeInFadeOutWithScale", "", "current", "Landroidx/compose/material3/SnackbarData;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/material3/SnackbarData;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SnackbarHost", "hostState", "Landroidx/compose/material3/SnackbarHostState;", "snackbar", "(Landroidx/compose/material3/SnackbarHostState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "animatedOpacity", "Landroidx/compose/runtime/State;", "", "animation", "Landroidx/compose/animation/core/AnimationSpec;", "visible", "", "onAnimationFinish", "Lkotlin/Function0;", "(Landroidx/compose/animation/core/AnimationSpec;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animatedScale", "(Landroidx/compose/animation/core/AnimationSpec;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "toMillis", "", "Landroidx/compose/material3/SnackbarDuration;", "hasAction", "accessibilityManager", "Landroidx/compose/ui/platform/AccessibilityManager;", "FadeInFadeOutTransition", "Lkotlin/ParameterName;", "name", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SnackbarHostKt {
    public static final /* synthetic */ State IsEnabledMessage(AnimationSpec animationSpec, boolean z, Function0 function0, Composer composer) {
        composer.IsEnabledMessage(1431889134);
        composer.IsEnabledMessage(1730440772);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = AnimatableKt.FlutterError(!z ? 1.0f : 0.0f);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        Animatable animatable = (Animatable) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        composer.IsEnabledMessage(1730440850);
        boolean zIsEnabledMessage = composer.IsEnabledMessage(animatable);
        boolean zFlutterError = composer.FlutterError(z);
        boolean zIsEnabledMessage2 = composer.IsEnabledMessage(animationSpec);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(function0);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessage | zFlutterError | zIsEnabledMessage2 | zIsEnabledMessageCompanion) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function2) new SnackbarHostKt$animatedOpacity$2$1(animatable, z, animationSpec, function0, null);
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        EffectsKt.FlutterError(Boolean.valueOf(z), (Function2) objICustomTabsCallback_Parcel2, composer);
        State state = animatable.ColorUtils;
        composer.Messages_gKt();
        return state;
    }

    public static final /* synthetic */ State IsEnabledMessageCompanion(AnimationSpec animationSpec, boolean z, Composer composer) {
        composer.IsEnabledMessage(1966809761);
        composer.IsEnabledMessage(-92311588);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = AnimatableKt.FlutterError(!z ? 1.0f : 0.8f);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        Animatable animatable = (Animatable) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        composer.IsEnabledMessage(-92311508);
        boolean zIsEnabledMessage = composer.IsEnabledMessage(animatable);
        boolean zFlutterError = composer.FlutterError(z);
        boolean zIsEnabledMessage2 = composer.IsEnabledMessage(animationSpec);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessage | zFlutterError | zIsEnabledMessage2) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function2) new SnackbarHostKt$animatedScale$1$1(animatable, z, animationSpec, null);
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        EffectsKt.FlutterError(Boolean.valueOf(z), (Function2) objICustomTabsCallback_Parcel2, composer);
        State state = animatable.ColorUtils;
        composer.Messages_gKt();
        return state;
    }

    public static final void ColorUtilsCompanion(final SnackbarHostState snackbarHostState, Modifier modifier, Function3<? super SnackbarData, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerFlutterError = composer.FlutterError(464178177);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(snackbarHostState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function3) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i5 != 0) {
                ComposableSingletons$SnackbarHostKt composableSingletons$SnackbarHostKt = ComposableSingletons$SnackbarHostKt.ColorUtils;
                function3 = ComposableSingletons$SnackbarHostKt.ColorUtils();
            }
            SnackbarData snackbarDataColorUtilsCompanion = snackbarHostState.ColorUtilsCompanion();
            AccessibilityManager accessibilityManager = (AccessibilityManager) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessageCompanion());
            composerFlutterError.IsEnabledMessage(-1401194142);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(snackbarDataColorUtilsCompanion);
            boolean zIsEnabledMessage = composerFlutterError.IsEnabledMessage(accessibilityManager);
            SnackbarHostKt$SnackbarHost$1$1 snackbarHostKt$SnackbarHost$1$1ICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessage) || snackbarHostKt$SnackbarHost$1$1ICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                snackbarHostKt$SnackbarHost$1$1ICustomTabsCallback_Parcel = new SnackbarHostKt$SnackbarHost$1$1(snackbarDataColorUtilsCompanion, accessibilityManager, null);
                composerFlutterError.FlutterError(snackbarHostKt$SnackbarHost$1$1ICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            EffectsKt.FlutterError(snackbarDataColorUtilsCompanion, (Function2) snackbarHostKt$SnackbarHost$1$1ICustomTabsCallback_Parcel, composerFlutterError);
            ColorUtils(snackbarHostState.ColorUtilsCompanion(), modifier, function3, composerFlutterError, (i3 & 112) | (i3 & 896), 0);
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        final Modifier modifier2 = modifier;
        final Function3<? super SnackbarData, ? super Composer, ? super Integer, Unit> function32 = function3;
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$SnackbarHost$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    SnackbarHostKt.ColorUtilsCompanion(snackbarHostState, modifier2, function32, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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

    public static final long ColorUtilsCompanion(SnackbarDuration snackbarDuration, boolean z, AccessibilityManager accessibilityManager) {
        long j;
        int i = WhenMappings.$EnumSwitchMapping$0[snackbarDuration.ordinal()];
        if (i == 1) {
            j = Long.MAX_VALUE;
        } else if (i == 2) {
            j = RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            j = 4000;
        }
        return accessibilityManager == null ? j : accessibilityManager.ColorUtils(j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b0 A[LOOP:2: B:69:0x01ae->B:70:0x01b0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(final androidx.compose.material3.SnackbarData r16, androidx.compose.ui.Modifier r17, final kotlin.jvm.functions.Function3<? super androidx.compose.material3.SnackbarData, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r18, androidx.compose.runtime.Composer r19, final int r20, final int r21) {
        /*
            Method dump skipped, instruction units count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnackbarHostKt.ColorUtils(androidx.compose.material3.SnackbarData, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SnackbarDuration.values().length];
            try {
                iArr[SnackbarDuration.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SnackbarDuration.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SnackbarDuration.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
