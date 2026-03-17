package androidx.view;

import androidx.view.NavOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Function1;", "Landroidx/navigation/NavOptionsBuilder;", "", "Lkotlin/ExtensionFunctionType;", "p0", "Landroidx/navigation/NavOptions;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)Landroidx/navigation/NavOptions;"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class NavOptionsBuilderKt {
    public static final NavOptions ColorUtilsCompanion(Function1<? super NavOptionsBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        NavOptionsBuilder navOptionsBuilder = new NavOptionsBuilder();
        function1.invoke(navOptionsBuilder);
        NavOptions.Builder builder = navOptionsBuilder.FlutterError;
        builder.WakelockPlusApiCompanion = navOptionsBuilder.ColorUtilsCompanion;
        builder.WakelockPlusApi = navOptionsBuilder.ToggleMessage;
        String str = navOptionsBuilder.IsEnabledMessageCompanion;
        if (str == null) {
            int i = navOptionsBuilder.ColorUtils;
            boolean z = navOptionsBuilder.IsEnabledMessage;
            boolean z2 = navOptionsBuilder.Messages_gKt;
            builder.ColorUtilsCompanion = i;
            builder.ToggleMessage = null;
            builder.Messages_gKt = z;
            builder.ToggleMessageCompanion = z2;
        } else {
            boolean z3 = navOptionsBuilder.IsEnabledMessage;
            boolean z4 = navOptionsBuilder.Messages_gKt;
            builder.ToggleMessage = str;
            builder.ColorUtilsCompanion = -1;
            builder.Messages_gKt = z3;
            builder.ToggleMessageCompanion = z4;
        }
        return builder.FlutterError();
    }
}
