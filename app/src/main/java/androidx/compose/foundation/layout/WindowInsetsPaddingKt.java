package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.modifier.ModifierLocalKt;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a*\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0002\u001a\u0013\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u0004\" \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/layout/WindowInsets;", "p0", "ColorUtils", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/WindowInsets;)Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "FlutterError", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "ColorUtilsCompanion", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WindowInsetsPaddingKt {
    private static final ProvidableModifierLocal<WindowInsets> ColorUtilsCompanion = ModifierLocalKt.ColorUtils(new Function0<WindowInsets>() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$ModifierLocalConsumedWindowInsets$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final WindowInsets invoke() {
            return WindowInsetsKt.ColorUtilsCompanion();
        }
    });

    public static final Modifier IsEnabledMessageCompanion(Modifier modifier, final WindowInsets windowInsets) {
        return ComposedModifierKt.ColorUtilsCompanion(modifier, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$windowInsetsPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                FlutterError(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void FlutterError(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "windowInsetsPadding";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("insets", windowInsets));
            }

            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$windowInsetsPadding$2
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return IsEnabledMessageCompanion(modifier2, composer, num.intValue());
            }

            public final Modifier IsEnabledMessageCompanion(Modifier modifier2, Composer composer, int i) {
                composer.IsEnabledMessage(-1415685722);
                WindowInsets windowInsets2 = windowInsets;
                composer.IsEnabledMessage(1157296644);
                boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(windowInsets2);
                Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = new InsetsPaddingModifier(windowInsets2);
                    composer.FlutterError(objICustomTabsCallback_Parcel);
                }
                composer.Messages_gKt();
                composer.Messages_gKt();
                return (InsetsPaddingModifier) objICustomTabsCallback_Parcel;
            }

            {
                super(3);
            }
        });
    }

    public static final Modifier ColorUtils(Modifier modifier, final WindowInsets windowInsets) {
        return ComposedModifierKt.ColorUtilsCompanion(modifier, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                ColorUtilsCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "consumeWindowInsets";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("insets", windowInsets));
            }

            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$2
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return FlutterError(modifier2, composer, num.intValue());
            }

            public final Modifier FlutterError(Modifier modifier2, Composer composer, int i) {
                composer.IsEnabledMessage(788931215);
                WindowInsets windowInsets2 = windowInsets;
                composer.IsEnabledMessage(1157296644);
                boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(windowInsets2);
                Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = new UnionInsetsConsumingModifier(windowInsets2);
                    composer.FlutterError(objICustomTabsCallback_Parcel);
                }
                composer.Messages_gKt();
                composer.Messages_gKt();
                return (UnionInsetsConsumingModifier) objICustomTabsCallback_Parcel;
            }

            {
                super(3);
            }
        });
    }

    public static final Modifier FlutterError(Modifier modifier, final Function1<? super WindowInsets, Unit> function1) {
        return ComposedModifierKt.ColorUtilsCompanion(modifier, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessageCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "onConsumedWindowInsetsChanged";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("block", function1));
            }

            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$2
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return IsEnabledMessageCompanion(modifier2, composer, num.intValue());
            }

            public final Modifier IsEnabledMessageCompanion(Modifier modifier2, Composer composer, int i) {
                composer.IsEnabledMessage(-1608161351);
                Function1<WindowInsets, Unit> function12 = function1;
                composer.IsEnabledMessage(1157296644);
                boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(function12);
                Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = new ConsumedInsetsModifier(function12);
                    composer.FlutterError(objICustomTabsCallback_Parcel);
                }
                composer.Messages_gKt();
                composer.Messages_gKt();
                return (ConsumedInsetsModifier) objICustomTabsCallback_Parcel;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }
        });
    }

    public static final ProvidableModifierLocal<WindowInsets> ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }
}
