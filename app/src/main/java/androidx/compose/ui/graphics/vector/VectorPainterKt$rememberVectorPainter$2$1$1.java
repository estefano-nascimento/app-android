package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.geometry.Size;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class VectorPainterKt$rememberVectorPainter$2$1$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Function4<Float, Float, Composer, Integer, Unit> $FlutterError;
    final /* synthetic */ long $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
        IsEnabledMessageCompanion(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion(Composer composer, int i) {
        if ((i & 11) == 2 && composer.ICustomTabsServiceDefault()) {
            composer.ICustomTabsCallbackStub();
        } else {
            this.$FlutterError.invoke(Float.valueOf(Size.IsEnabledMessage(this.$IsEnabledMessageCompanion)), Float.valueOf(Size.FlutterError(this.$IsEnabledMessageCompanion)), composer, 0);
        }
    }
}
