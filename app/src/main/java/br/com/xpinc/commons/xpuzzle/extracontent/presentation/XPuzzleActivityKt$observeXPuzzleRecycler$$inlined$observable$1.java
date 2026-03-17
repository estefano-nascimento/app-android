package br.com.xpinc.commons.xpuzzle.extracontent.presentation;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¸\u0006\t"}, d2 = {"Lkotlin/properties/Delegates$observable$1;", "Lkotlin/properties/ObservableProperty;", "Lkotlin/reflect/KProperty;", "p0", "p1", "p2", "", "afterChange", "(Lkotlin/reflect/KProperty;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin/properties/Delegates$observable$1"}, k = 1, mv = {2, 0, 0}, xi = 176)
public final class XPuzzleActivityKt$observeXPuzzleRecycler$$inlined$observable$1 extends ObservableProperty<RecyclerView> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    final /* synthetic */ XPuzzleActivity ColorUtils;

    @Override // kotlin.properties.ObservableProperty
    public final void afterChange(KProperty<?> p0, RecyclerView p1, RecyclerView p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (Intrinsics.areEqual(p1, p2)) {
            return;
        }
        this.ColorUtils.ColorUtils();
        int i4 = ColorUtilsCompanion + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
