package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$SnackbarHostKt {
    public static final ComposableSingletons$SnackbarHostKt ColorUtils = new ComposableSingletons$SnackbarHostKt();
    public static Function3<SnackbarData, Composer, Integer, Unit> FlutterError = ComposableLambdaKt.FlutterError(818736383, false, new Function3<SnackbarData, Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$SnackbarHostKt$lambda-1$1
        public final void FlutterError(SnackbarData snackbarData, Composer composer, int i) {
            int i2;
            if ((i & 6) == 0) {
                i2 = i | (composer.IsEnabledMessageCompanion(snackbarData) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                SnackbarKt.ColorUtilsCompanion(snackbarData, null, false, null, 0L, 0L, 0L, 0L, 0L, composer, i2 & 14, 510);
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Unit invoke(SnackbarData snackbarData, Composer composer, Integer num) {
            FlutterError(snackbarData, composer, num.intValue());
            return Unit.INSTANCE;
        }
    });

    public static Function3<SnackbarData, Composer, Integer, Unit> ColorUtils() {
        return FlutterError;
    }
}
