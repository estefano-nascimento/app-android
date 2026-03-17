package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$BottomSheetScaffoldKt {
    public static final ComposableSingletons$BottomSheetScaffoldKt FlutterError = new ComposableSingletons$BottomSheetScaffoldKt();
    public static Function2<Composer, Integer, Unit> ColorUtilsCompanion = ComposableLambdaKt.FlutterError(-927355320, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt$lambda-1$1
        public final void ColorUtils(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                BottomSheetDefaults.IsEnabledMessageCompanion.ColorUtilsCompanion(null, 0.0f, 0.0f, null, 0L, composer, 196608, 31);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            ColorUtils(composer, num.intValue());
            return Unit.INSTANCE;
        }
    });
    public static Function3<SnackbarHostState, Composer, Integer, Unit> ColorUtils = ComposableLambdaKt.FlutterError(923568898, false, new Function3<SnackbarHostState, Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt$lambda-2$1
        public final void FlutterError(SnackbarHostState snackbarHostState, Composer composer, int i) {
            if ((i & 6) == 0) {
                i |= composer.IsEnabledMessageCompanion(snackbarHostState) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                SnackbarHostKt.ColorUtilsCompanion(snackbarHostState, null, null, composer, i & 14, 6);
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Unit invoke(SnackbarHostState snackbarHostState, Composer composer, Integer num) {
            FlutterError(snackbarHostState, composer, num.intValue());
            return Unit.INSTANCE;
        }
    });

    public static Function3<SnackbarHostState, Composer, Integer, Unit> IsEnabledMessageCompanion() {
        return ColorUtils;
    }

    public static Function2<Composer, Integer, Unit> FlutterError() {
        return ColorUtilsCompanion;
    }
}
