package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusProperties;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/focus/FocusProperties;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class FocusOrderModifierKt$focusOrder$2 extends Lambda implements Function1<FocusProperties, Unit> {
    final /* synthetic */ FocusOrderToProperties $ColorUtils;

    public final void IsEnabledMessageCompanion(FocusProperties focusProperties) {
        this.$ColorUtils.IsEnabledMessageCompanion.invoke(new FocusOrder(focusProperties));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FocusProperties focusProperties) {
        IsEnabledMessageCompanion(focusProperties);
        return Unit.INSTANCE;
    }
}
