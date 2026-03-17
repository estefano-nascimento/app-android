package androidx.compose.ui.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$SubcomposeLayoutKt {
    public static final ComposableSingletons$SubcomposeLayoutKt ColorUtils = new ComposableSingletons$SubcomposeLayoutKt();
    public static Function2<Composer, Integer, Unit> FlutterError = ComposableLambdaKt.FlutterError(-1741544742, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.ComposableSingletons$SubcomposeLayoutKt$lambda-1$1
        public final void IsEnabledMessageCompanion(Composer composer, int i) {
            if ((i & 11) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            IsEnabledMessageCompanion(composer, num.intValue());
            return Unit.INSTANCE;
        }
    });

    public static Function2<Composer, Integer, Unit> ColorUtilsCompanion() {
        return FlutterError;
    }
}
