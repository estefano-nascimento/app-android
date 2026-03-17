package androidx.compose.material3.carousel;

import androidx.compose.material3.carousel.Strategy;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/material3/carousel/KeylineListScope;", "", "ColorUtilsCompanion", "(Landroidx/compose/material3/carousel/KeylineListScope;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class Strategy$Companion$moveKeylineAndCreateShiftedKeylineList$1 extends Lambda implements Function1<KeylineListScope, Unit> {
    final /* synthetic */ int $ColorUtils;
    final /* synthetic */ KeylineList $FlutterError;
    final /* synthetic */ int $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(KeylineListScope keylineListScope) {
        ColorUtilsCompanion(keylineListScope);
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(KeylineListScope keylineListScope) {
        Strategy.Companion companion = Strategy.INSTANCE;
        List listIsEnabledMessage = Strategy.Companion.IsEnabledMessage(CollectionsKt.toMutableList((Collection) this.$FlutterError), this.$IsEnabledMessageCompanion, this.$ColorUtils);
        int size = listIsEnabledMessage.size();
        for (int i = 0; i < size; i++) {
            Keyline keyline = (Keyline) listIsEnabledMessage.get(i);
            keylineListScope.ColorUtilsCompanion(keyline.getToggleMessage(), keyline.getColorUtils());
        }
    }
}
