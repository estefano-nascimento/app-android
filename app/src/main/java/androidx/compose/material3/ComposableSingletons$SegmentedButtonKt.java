package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$SegmentedButtonKt {
    public static final ComposableSingletons$SegmentedButtonKt IsEnabledMessageCompanion = new ComposableSingletons$SegmentedButtonKt();
    public static Function2<Composer, Integer, Unit> ColorUtils = ComposableLambdaKt.FlutterError(-860995255, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$SegmentedButtonKt$lambda-1$1
        public final void ColorUtils(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                SegmentedButtonDefaults.ColorUtilsCompanion.IsEnabledMessage(composer, 6);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            ColorUtils(composer, num.intValue());
            return Unit.INSTANCE;
        }
    });

    public static Function2<Composer, Integer, Unit> FlutterError() {
        return ColorUtils;
    }
}
