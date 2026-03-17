package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class WindowInsetsPadding_androidKt$windowInsetsPadding$1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    final /* synthetic */ Function1<WindowInsetsHolder, WindowInsets> $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
        return IsEnabledMessageCompanion(modifier, composer, num.intValue());
    }

    public final Modifier IsEnabledMessageCompanion(Modifier modifier, Composer composer, int i) {
        composer.IsEnabledMessage(359872873);
        WindowInsetsHolder.Companion companion = WindowInsetsHolder.INSTANCE;
        WindowInsetsHolder windowInsetsHolderColorUtilsCompanion = WindowInsetsHolder.Companion.ColorUtilsCompanion(composer);
        Function1<WindowInsetsHolder, WindowInsets> function1 = this.$IsEnabledMessageCompanion;
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(windowInsetsHolderColorUtilsCompanion);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new InsetsPaddingModifier(function1.invoke(windowInsetsHolderColorUtilsCompanion));
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (InsetsPaddingModifier) objICustomTabsCallback_Parcel;
    }
}
