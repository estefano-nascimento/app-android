package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$TabRowKt {
    public static final ComposableSingletons$TabRowKt ColorUtilsCompanion = new ComposableSingletons$TabRowKt();
    public static Function2<Composer, Integer, Unit> ColorUtils = ComposableLambdaKt.FlutterError(182187156, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$TabRowKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            ColorUtils(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void ColorUtils(Composer composer, int i) {
            if ((i & 11) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                TabRowDefaults.ColorUtilsCompanion.ColorUtilsCompanion(null, 0.0f, 0L, composer, 3072, 7);
            }
        }
    });
    public static Function2<Composer, Integer, Unit> IsEnabledMessage = ComposableLambdaKt.FlutterError(-1480449365, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$TabRowKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            IsEnabledMessageCompanion(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessageCompanion(Composer composer, int i) {
            if ((i & 11) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                TabRowDefaults.ColorUtilsCompanion.ColorUtilsCompanion(null, 0.0f, 0L, composer, 3072, 7);
            }
        }
    });

    public static Function2<Composer, Integer, Unit> ColorUtils() {
        return IsEnabledMessage;
    }

    public static Function2<Composer, Integer, Unit> ColorUtilsCompanion() {
        return ColorUtils;
    }
}
