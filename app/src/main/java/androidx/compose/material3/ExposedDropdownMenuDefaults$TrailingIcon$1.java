package androidx.compose.material3;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowDropDownKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ExposedDropdownMenuDefaults$TrailingIcon$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ boolean FlutterError;
    final /* synthetic */ int IsEnabledMessage;
    final /* synthetic */ ExposedDropdownMenuDefaults IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
        int i;
        ExposedDropdownMenuDefaults exposedDropdownMenuDefaults = this.IsEnabledMessageCompanion;
        boolean z = this.FlutterError;
        int iIsEnabledMessageCompanion = RecomposeScopeImplKt.IsEnabledMessageCompanion(this.IsEnabledMessage | 1);
        Composer composerFlutterError = composer.FlutterError(-473088613);
        if ((iIsEnabledMessageCompanion & 6) == 0) {
            i = (composerFlutterError.FlutterError(z) ? 4 : 2) | iIsEnabledMessageCompanion;
        } else {
            i = iIsEnabledMessageCompanion;
        }
        if ((i & 3) == 2 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            Icons.Filled filled = Icons.Filled.INSTANCE;
            IconKt.IsEnabledMessage(ArrowDropDownKt.IsEnabledMessage(), null, RotateKt.ColorUtilsCompanion(Modifier.INSTANCE, z ? 180.0f : 0.0f), 0L, composerFlutterError, 48, 8);
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new ExposedDropdownMenuDefaults$TrailingIcon$1(exposedDropdownMenuDefaults, z, iIsEnabledMessageCompanion));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ExposedDropdownMenuDefaults$TrailingIcon$1(ExposedDropdownMenuDefaults exposedDropdownMenuDefaults, boolean z, int i) {
        super(2);
        this.IsEnabledMessageCompanion = exposedDropdownMenuDefaults;
        this.FlutterError = z;
        this.IsEnabledMessage = i;
    }
}
