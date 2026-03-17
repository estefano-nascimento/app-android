package androidx.compose.ui.modifier;

import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectorValueInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\u0004\u001a\u00028\u00008WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n"}, d2 = {"Landroidx/compose/ui/modifier/ModifierLocalProviderKt$modifierLocalProvider$1;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "ColorUtils", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "ColorUtilsCompanion", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "IsEnabledMessage", "Landroidx/compose/runtime/State;", "()Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ModifierLocalProviderKt$modifierLocalProvider$1<T> extends InspectorValueInfo implements ModifierLocalProvider<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ProvidableModifierLocal<T> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final State ColorUtils;

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public final T IsEnabledMessage() {
        return (T) this.ColorUtils.getIsEnabledMessage();
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Modifier FlutterError(Modifier modifier) {
        return Modifier.CC.FlutterError(this, modifier);
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public final ProvidableModifierLocal<T> ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Object ColorUtils(Object obj, Function2 function2) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, obj, function2);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, function1);
    }
}
