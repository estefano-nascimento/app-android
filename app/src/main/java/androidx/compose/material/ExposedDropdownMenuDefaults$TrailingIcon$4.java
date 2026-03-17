package androidx.compose.material;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowDropDownKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ExposedDropdownMenuDefaults$TrailingIcon$4 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ Function0<Unit> ColorUtilsCompanion;
    final /* synthetic */ int FlutterError;
    final /* synthetic */ boolean IsEnabledMessage;
    final /* synthetic */ ExposedDropdownMenuDefaults IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
        int i;
        ExposedDropdownMenuDefaults exposedDropdownMenuDefaults = this.IsEnabledMessageCompanion;
        final boolean z = this.IsEnabledMessage;
        ExposedDropdownMenuDefaults$TrailingIcon$1 exposedDropdownMenuDefaults$TrailingIcon$1 = this.ColorUtilsCompanion;
        int iIsEnabledMessageCompanion = RecomposeScopeImplKt.IsEnabledMessageCompanion(this.FlutterError | 1);
        int i2 = this.ColorUtils;
        Composer composerFlutterError = composer.FlutterError(1752693020);
        if ((i2 & 1) != 0) {
            i = iIsEnabledMessageCompanion | 6;
        } else if ((iIsEnabledMessageCompanion & 14) == 0) {
            i = (composerFlutterError.FlutterError(z) ? 4 : 2) | iIsEnabledMessageCompanion;
        } else {
            i = iIsEnabledMessageCompanion;
        }
        int i3 = i2 & 2;
        if (i3 != 0) {
            i |= 48;
        } else if ((iIsEnabledMessageCompanion & 112) == 0) {
            i |= composerFlutterError.IsEnabledMessage((Object) exposedDropdownMenuDefaults$TrailingIcon$1) ? 32 : 16;
        }
        if ((i & 91) == 18 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            if (i3 != 0) {
                exposedDropdownMenuDefaults$TrailingIcon$1 = new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuDefaults$TrailingIcon$1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Unit invoke() {
                        return Unit.INSTANCE;
                    }
                };
            }
            IconButtonKt.ColorUtilsCompanion(exposedDropdownMenuDefaults$TrailingIcon$1, SemanticsModifierKt.IsEnabledMessage(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuDefaults$TrailingIcon$2
                public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    IsEnabledMessageCompanion(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }
            }), false, null, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -689144648, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuDefaults$TrailingIcon$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num2) {
                    IsEnabledMessageCompanion(composer2, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Composer composer2, int i4) {
                    if ((i4 & 11) != 2 || !composer2.ICustomTabsServiceDefault()) {
                        Icons.Filled filled = Icons.Filled.INSTANCE;
                        IconKt.IsEnabledMessage(ArrowDropDownKt.IsEnabledMessage(), "Trailing icon for exposed dropdown menu", RotateKt.ColorUtilsCompanion(Modifier.INSTANCE, z ? 180.0f : 360.0f), composer2);
                    } else {
                        composer2.ICustomTabsCallbackStub();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            }), composerFlutterError, ((i >> 3) & 14) | 24576, 12);
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        }
        Function0<Unit> function0 = exposedDropdownMenuDefaults$TrailingIcon$1;
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new ExposedDropdownMenuDefaults$TrailingIcon$4(exposedDropdownMenuDefaults, z, function0, iIsEnabledMessageCompanion, i2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ExposedDropdownMenuDefaults$TrailingIcon$4(ExposedDropdownMenuDefaults exposedDropdownMenuDefaults, boolean z, Function0<Unit> function0, int i, int i2) {
        super(2);
        this.IsEnabledMessageCompanion = exposedDropdownMenuDefaults;
        this.IsEnabledMessage = z;
        this.ColorUtilsCompanion = function0;
        this.FlutterError = i;
        this.ColorUtils = i2;
    }
}
