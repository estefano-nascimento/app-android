package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$ListItemKt {
    public static final ComposableSingletons$ListItemKt IsEnabledMessageCompanion = new ComposableSingletons$ListItemKt();
    public static Function2<Composer, Integer, Unit> IsEnabledMessage = ComposableLambdaKt.FlutterError(-1792460413, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$ListItemKt$lambda-1$1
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
    public static Function2<Composer, Integer, Unit> ColorUtils = ComposableLambdaKt.FlutterError(-1538071006, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$ListItemKt$lambda-2$1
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
    public static Function2<Composer, Integer, Unit> ColorUtilsCompanion = ComposableLambdaKt.FlutterError(-1283681599, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$ListItemKt$lambda-3$1
        public final void ColorUtils(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            ColorUtils(composer, num.intValue());
            return Unit.INSTANCE;
        }
    });
    public static Function2<Composer, Integer, Unit> FlutterError = ComposableLambdaKt.FlutterError(-1029292192, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$ListItemKt$lambda-4$1
        public final void ColorUtilsCompanion(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            ColorUtilsCompanion(composer, num.intValue());
            return Unit.INSTANCE;
        }
    });

    public static Function2<Composer, Integer, Unit> ColorUtils() {
        return FlutterError;
    }

    public static Function2<Composer, Integer, Unit> FlutterError() {
        return ColorUtilsCompanion;
    }

    public static Function2<Composer, Integer, Unit> ColorUtilsCompanion() {
        return ColorUtils;
    }

    public static Function2<Composer, Integer, Unit> IsEnabledMessage() {
        return IsEnabledMessage;
    }
}
