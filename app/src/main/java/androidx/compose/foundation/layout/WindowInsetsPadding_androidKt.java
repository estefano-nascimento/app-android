package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WindowInsetsPadding_androidKt {
    public static final Modifier IsEnabledMessageCompanion(Modifier modifier) {
        return ComposedModifierKt.ColorUtilsCompanion(modifier, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$imePadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessage(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "imePadding";
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return ColorUtils(modifier2, composer, num.intValue());
            }

            public final Modifier ColorUtils(Modifier modifier2, Composer composer, int i) {
                composer.IsEnabledMessage(359872873);
                WindowInsetsHolder.Companion companion = WindowInsetsHolder.INSTANCE;
                WindowInsetsHolder windowInsetsHolderColorUtilsCompanion = WindowInsetsHolder.Companion.ColorUtilsCompanion(composer);
                composer.IsEnabledMessage(1157296644);
                boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(windowInsetsHolderColorUtilsCompanion);
                Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = new InsetsPaddingModifier(windowInsetsHolderColorUtilsCompanion.getWakelockPlusApiCompanion());
                    composer.FlutterError(objICustomTabsCallback_Parcel);
                }
                composer.Messages_gKt();
                composer.Messages_gKt();
                return (InsetsPaddingModifier) objICustomTabsCallback_Parcel;
            }
        });
    }
}
