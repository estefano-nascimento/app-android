package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$BottomSheetScaffoldKt {
    public static final ComposableSingletons$BottomSheetScaffoldKt IsEnabledMessageCompanion = new ComposableSingletons$BottomSheetScaffoldKt();
    public static Function3<SnackbarHostState, Composer, Integer, Unit> FlutterError = ComposableLambdaKt.FlutterError(239945703, false, new Function3<SnackbarHostState, Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt$lambda-1$1
        public final void ColorUtils(SnackbarHostState snackbarHostState, Composer composer, int i) {
            if ((i & 14) == 0) {
                i |= composer.IsEnabledMessageCompanion(snackbarHostState) ? 4 : 2;
            }
            if ((i & 91) == 18 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                SnackbarHostKt.FlutterError(snackbarHostState, (Modifier) null, (Function3<? super SnackbarData, ? super Composer, ? super Integer, Unit>) null, composer, i & 14, 6);
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Unit invoke(SnackbarHostState snackbarHostState, Composer composer, Integer num) {
            ColorUtils(snackbarHostState, composer, num.intValue());
            return Unit.INSTANCE;
        }
    });
    public static Function3<SnackbarHostState, Composer, Integer, Unit> IsEnabledMessage = ComposableLambdaKt.FlutterError(895288908, false, new Function3<SnackbarHostState, Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt$lambda-2$1
        public final void IsEnabledMessageCompanion(SnackbarHostState snackbarHostState, Composer composer, int i) {
            if ((i & 14) == 0) {
                i |= composer.IsEnabledMessageCompanion(snackbarHostState) ? 4 : 2;
            }
            if ((i & 91) == 18 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                SnackbarHostKt.FlutterError(snackbarHostState, (Modifier) null, (Function3<? super SnackbarData, ? super Composer, ? super Integer, Unit>) null, composer, i & 14, 6);
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Unit invoke(SnackbarHostState snackbarHostState, Composer composer, Integer num) {
            IsEnabledMessageCompanion(snackbarHostState, composer, num.intValue());
            return Unit.INSTANCE;
        }
    });

    public static Function3<SnackbarHostState, Composer, Integer, Unit> ColorUtils() {
        return FlutterError;
    }
}
