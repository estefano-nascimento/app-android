package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "IsEnabledMessage", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class WindowInsetsConnection_androidKt$imeNestedScroll$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    public static final WindowInsetsConnection_androidKt$imeNestedScroll$2 IsEnabledMessage = new WindowInsetsConnection_androidKt$imeNestedScroll$2();

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
        return IsEnabledMessage(modifier, composer, num.intValue());
    }

    public final Modifier IsEnabledMessage(Modifier modifier, Composer composer, int i) {
        composer.IsEnabledMessage(-369978792);
        WindowInsetsHolder.Companion companion = WindowInsetsHolder.INSTANCE;
        AndroidWindowInsets wakelockPlusApiCompanion = WindowInsetsHolder.Companion.ColorUtilsCompanion(composer).getWakelockPlusApiCompanion();
        WindowInsetsSides.Companion companion2 = WindowInsetsSides.INSTANCE;
        Modifier modifierFlutterError = modifier.FlutterError(new NestedScrollElement(WindowInsetsConnection_androidKt.ColorUtils(wakelockPlusApiCompanion, WindowInsetsSides.Companion.ColorUtilsCompanion(), composer), null));
        composer.Messages_gKt();
        return modifierFlutterError;
    }

    WindowInsetsConnection_androidKt$imeNestedScroll$2() {
        super(3);
    }
}
