package androidx.compose.material3;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.Strings;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$SnackbarKt {
    public static final ComposableSingletons$SnackbarKt FlutterError = new ComposableSingletons$SnackbarKt();
    public static Function2<Composer, Integer, Unit> IsEnabledMessageCompanion = ComposableLambdaKt.FlutterError(-505750804, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$SnackbarKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            ColorUtils(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void ColorUtils(Composer composer, int i) {
            if ((i & 3) != 2 || !composer.ICustomTabsServiceDefault()) {
                Icons.Filled filled = Icons.Filled.INSTANCE;
                ImageVector imageVectorFlutterError = CloseKt.FlutterError();
                Strings.Companion companion = Strings.INSTANCE;
                IconKt.IsEnabledMessage(imageVectorFlutterError, Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.ITrustedWebActivityService), composer), null, 0L, composer, 0, 12);
                return;
            }
            composer.ICustomTabsCallbackStub();
        }
    });

    public static Function2<Composer, Integer, Unit> ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }
}
