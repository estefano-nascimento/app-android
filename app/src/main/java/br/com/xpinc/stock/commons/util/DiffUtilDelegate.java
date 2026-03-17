package br.com.xpinc.stock.commons.util;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002JL\u0010\t\u001a\u00020\n\"\u0004\b\u0001\u0010\u0001*\u0006\u0012\u0002\b\u00030\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00042\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00100\u000fH\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "T", "", FirebaseAnalytics.Param.ITEMS, "", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "autoNotify", "", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "old", "new", "compare", "Lkotlin/Function2;", "", "commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DiffUtilDelegate<T> {
    void ColorUtilsCompanion(List<? extends T> list);

    <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        public static <T_I1, T> void IsEnabledMessage(RecyclerView.Adapter<?> adapter, final List<? extends T> list, final List<? extends T> list2, final Function2<? super T, ? super T, Boolean> function2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(adapter, "");
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(list2, "");
            Intrinsics.checkNotNullParameter(function2, "");
            DiffUtil.DiffResult diffResultIsEnabledMessageCompanion = DiffUtil.IsEnabledMessageCompanion(new DiffUtil.Callback() { // from class: br.com.xpinc.stock.commons.util.DiffUtilDelegate$autoNotify$diff$1
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int p0, int p1) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 23;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    boolean zBooleanValue = function2.invoke((T) list.get(p0), (T) list2.get(p1)).booleanValue();
                    int i5 = IsEnabledMessageCompanion + 65;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    return zBooleanValue;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int p0, int p1) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 125;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    boolean zAreEqual = Intrinsics.areEqual(list.get(p0), list2.get(p1));
                    int i5 = ColorUtils + 5;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return zAreEqual;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 29;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    int size = list.size();
                    int i5 = ColorUtils + 67;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return size;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 1;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    int size = list2.size();
                    int i5 = IsEnabledMessageCompanion + 67;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    return size;
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultIsEnabledMessageCompanion, "");
            diffResultIsEnabledMessageCompanion.IsEnabledMessage(new AdapterListUpdateCallback(adapter));
            int i2 = FlutterError + 23;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }
    }
}
