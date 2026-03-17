package androidx.compose.material;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$AppBarKt {
    public static final ComposableSingletons$AppBarKt IsEnabledMessageCompanion = new ComposableSingletons$AppBarKt();
    public static Function3<RowScope, Composer, Integer, Unit> ColorUtilsCompanion = ComposableLambdaKt.FlutterError(-636475396, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$AppBarKt$lambda-1$1
        public final void ColorUtils(RowScope rowScope, Composer composer, int i) {
            if ((i & 81) == 16 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            ColorUtils(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }
    });
    public static Function3<RowScope, Composer, Integer, Unit> ColorUtils = ComposableLambdaKt.FlutterError(-771938130, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$AppBarKt$lambda-2$1
        public final void ColorUtilsCompanion(RowScope rowScope, Composer composer, int i) {
            if ((i & 81) == 16 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            ColorUtilsCompanion(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }
    });

    public static Function3<RowScope, Composer, Integer, Unit> ColorUtils() {
        return ColorUtils;
    }

    public static Function3<RowScope, Composer, Integer, Unit> FlutterError() {
        return ColorUtilsCompanion;
    }
}
