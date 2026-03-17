package androidx.compose.material3;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.Strings;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$TimePickerKt {
    public static final ComposableSingletons$TimePickerKt ColorUtilsCompanion = new ComposableSingletons$TimePickerKt();
    public static Function3<RowScope, Composer, Integer, Unit> ColorUtils = ComposableLambdaKt.FlutterError(1425358052, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$TimePickerKt$lambda-1$1
        public final void FlutterError(RowScope rowScope, Composer composer, int i) {
            if ((i & 17) == 16 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                Strings.Companion companion = Strings.INSTANCE;
                TextKt.IsEnabledMessage(Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.ITrustedWebActivityServiceDefault), composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 131070);
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            FlutterError(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }
    });
    public static Function3<RowScope, Composer, Integer, Unit> IsEnabledMessageCompanion = ComposableLambdaKt.FlutterError(-1179219109, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$TimePickerKt$lambda-2$1
        public final void ColorUtilsCompanion(RowScope rowScope, Composer composer, int i) {
            if ((i & 17) == 16 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                Strings.Companion companion = Strings.INSTANCE;
                TextKt.IsEnabledMessage(Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.INotificationSideChannelStubProxy), composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 131070);
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            ColorUtilsCompanion(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }
    });

    public static Function3<RowScope, Composer, Integer, Unit> FlutterError() {
        return IsEnabledMessageCompanion;
    }

    public static Function3<RowScope, Composer, Integer, Unit> IsEnabledMessage() {
        return ColorUtils;
    }
}
