package androidx.compose.foundation;

import androidx.compose.ui.focus.FocusProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusProperties;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/focus/FocusProperties;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class FocusableKt$focusGroup$1 extends Lambda implements Function1<FocusProperties, Unit> {
    public static final FocusableKt$focusGroup$1 IsEnabledMessageCompanion = new FocusableKt$focusGroup$1();

    public final void ColorUtilsCompanion(FocusProperties focusProperties) {
        focusProperties.IsEnabledMessage(false);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FocusProperties focusProperties) {
        ColorUtilsCompanion(focusProperties);
        return Unit.INSTANCE;
    }

    FocusableKt$focusGroup$1() {
        super(1);
    }
}
