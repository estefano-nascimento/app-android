package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$CoreTextFieldKt {
    public static final ComposableSingletons$CoreTextFieldKt IsEnabledMessageCompanion = new ComposableSingletons$CoreTextFieldKt();
    public static Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> FlutterError = ComposableLambdaKt.FlutterError(671295101, false, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt$lambda-1$1
        public final void FlutterError(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i) {
            if ((i & 14) == 0) {
                i |= composer.IsEnabledMessage(function2) ? 4 : 2;
            }
            if ((i & 91) == 18 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                function2.invoke(composer, Integer.valueOf(i & 14));
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function2, Composer composer, Integer num) {
            FlutterError(function2, composer, num.intValue());
            return Unit.INSTANCE;
        }
    });

    public static Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> IsEnabledMessageCompanion() {
        return FlutterError;
    }
}
