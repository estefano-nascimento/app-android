package br.com.xpinc.mobile.filters.category.bottomsheets;

import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a.\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/fragment/app/FragmentManager;", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/filters/category/bottomsheets/SomaXpFilterBottomSheetBuilder;", "", "Lkotlin/ExtensionFunctionType;", "p1", "Lbr/com/xpinc/mobile/filters/category/bottomsheets/SomaXpFilterBottomSheet;", "FlutterError", "(Landroidx/fragment/app/FragmentManager;Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/mobile/filters/category/bottomsheets/SomaXpFilterBottomSheet;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SomaXpFilterBottomSheetBuilderKt {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public static final SomaXpFilterBottomSheet FlutterError(FragmentManager fragmentManager, Function1<? super SomaXpFilterBottomSheetBuilder, Unit> function1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(function1, "");
        SomaXpFilterBottomSheetBuilder somaXpFilterBottomSheetBuilder = new SomaXpFilterBottomSheetBuilder(null, null, null, null, 15, null);
        function1.invoke(somaXpFilterBottomSheetBuilder);
        SomaXpFilterBottomSheet somaXpFilterBottomSheetColorUtilsCompanion = somaXpFilterBottomSheetBuilder.ColorUtilsCompanion();
        somaXpFilterBottomSheetColorUtilsCompanion.show(fragmentManager, "SomaXpFilterBottomSheet");
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return somaXpFilterBottomSheetColorUtilsCompanion;
    }
}
