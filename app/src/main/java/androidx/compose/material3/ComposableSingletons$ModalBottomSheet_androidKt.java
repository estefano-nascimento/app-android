package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$ModalBottomSheet_androidKt {
    public static final ComposableSingletons$ModalBottomSheet_androidKt FlutterError = new ComposableSingletons$ModalBottomSheet_androidKt();
    public static Function2<Composer, Integer, Unit> ColorUtilsCompanion = ComposableLambdaKt.FlutterError(-1187811352, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$ModalBottomSheet_androidKt$lambda-1$1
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
    public static Function2<Composer, Integer, Unit> IsEnabledMessageCompanion = ComposableLambdaKt.FlutterError(163832305, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$ModalBottomSheet_androidKt$lambda-2$1
        public final void IsEnabledMessageCompanion(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            IsEnabledMessageCompanion(composer, num.intValue());
            return Unit.INSTANCE;
        }
    });

    public static Function2<Composer, Integer, Unit> IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }

    public static Function2<Composer, Integer, Unit> ColorUtils() {
        return ColorUtilsCompanion;
    }
}
