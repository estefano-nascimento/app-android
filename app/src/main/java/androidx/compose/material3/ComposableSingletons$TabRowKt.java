package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$TabRowKt {
    public static final ComposableSingletons$TabRowKt FlutterError = new ComposableSingletons$TabRowKt();
    public static Function2<Composer, Integer, Unit> IsEnabledMessage = ComposableLambdaKt.FlutterError(-932273607, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$TabRowKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            ColorUtils(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void ColorUtils(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                DividerKt.IsEnabledMessage(null, 0.0f, 0L, composer, 0, 7);
            }
        }
    });
    public static Function2<Composer, Integer, Unit> ColorUtils = ComposableLambdaKt.FlutterError(-1371931157, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$TabRowKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            ColorUtilsCompanion(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void ColorUtilsCompanion(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                DividerKt.IsEnabledMessage(null, 0.0f, 0L, composer, 0, 7);
            }
        }
    });
    public static Function2<Composer, Integer, Unit> IsEnabledMessageCompanion = ComposableLambdaKt.FlutterError(-711844679, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$TabRowKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            IsEnabledMessage(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessage(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                DividerKt.IsEnabledMessage(null, 0.0f, 0L, composer, 0, 7);
            }
        }
    });
    public static Function2<Composer, Integer, Unit> ColorUtilsCompanion = ComposableLambdaKt.FlutterError(-764008582, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$TabRowKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            ColorUtilsCompanion(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void ColorUtilsCompanion(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                DividerKt.IsEnabledMessage(null, 0.0f, 0L, composer, 0, 7);
            }
        }
    });
    public static Function2<Composer, Integer, Unit> WakelockPlusApiCompanion = ComposableLambdaKt.FlutterError(11728904, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$TabRowKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            ColorUtils(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void ColorUtils(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                DividerKt.IsEnabledMessage(null, 0.0f, 0L, composer, 0, 7);
            }
        }
    });
    public static Function2<Composer, Integer, Unit> ToggleMessageCompanion = ComposableLambdaKt.FlutterError(-713969278, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$TabRowKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            FlutterError(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void FlutterError(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                DividerKt.IsEnabledMessage(null, 0.0f, 0L, composer, 0, 7);
            }
        }
    });
    public static Function2<Composer, Integer, Unit> Messages_gKt = ComposableLambdaKt.FlutterError(-76503784, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$TabRowKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            ColorUtils(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void ColorUtils(Composer composer, int i) {
            if ((i & 3) == 2 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                DividerKt.IsEnabledMessage(null, 0.0f, 0L, composer, 0, 7);
            }
        }
    });

    public static Function2<Composer, Integer, Unit> WakelockPlusApiCompanion() {
        return Messages_gKt;
    }

    public static Function2<Composer, Integer, Unit> WakelockPlusApi() {
        return ToggleMessageCompanion;
    }

    public static Function2<Composer, Integer, Unit> FlutterError() {
        return WakelockPlusApiCompanion;
    }

    public static Function2<Composer, Integer, Unit> ColorUtils() {
        return ColorUtilsCompanion;
    }

    public static Function2<Composer, Integer, Unit> ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static Function2<Composer, Integer, Unit> IsEnabledMessageCompanion() {
        return ColorUtils;
    }

    public static Function2<Composer, Integer, Unit> IsEnabledMessage() {
        return IsEnabledMessage;
    }
}
