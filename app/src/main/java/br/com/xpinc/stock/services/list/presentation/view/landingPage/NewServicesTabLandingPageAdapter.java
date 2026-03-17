package br.com.xpinc.stock.services.list.presentation.view.landingPage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageItemBinding;
import br.com.xpinc.stock.services.list.data.model.ItemLandingPage;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\f\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\f\u0010\u0013R7\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148W@WX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\f\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPage;", "Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageListener;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageViewHolder;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageViewHolder;I)V", "getItemCount", "()I", "Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageListener;", "", "IsEnabledMessage", "Lkotlin/properties/ReadWriteProperty;", "ColorUtils", "()Ljava/util/List;", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabLandingPageAdapter extends RecyclerView.Adapter<NewServicesTabLandingPageViewHolder> implements DiffUtilDelegate<ItemLandingPage> {
    private static int ColorUtils = 0;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(NewServicesTabLandingPageAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final NewServicesTabLandingPageListener ColorUtilsCompanion;
    private final ReadWriteProperty IsEnabledMessage;

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        DiffUtilDelegate.DefaultImpls.IsEnabledMessage(adapter, list, list2, function2);
        int i4 = WakelockPlusApi + 105;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 65;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((NewServicesTabLandingPageViewHolder) viewHolder, i);
        if (i4 != 0) {
            int i5 = 68 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 1;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        NewServicesTabLandingPageViewHolder newServicesTabLandingPageViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        int i5 = WakelockPlusApi + 93;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return newServicesTabLandingPageViewHolderColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public NewServicesTabLandingPageAdapter(NewServicesTabLandingPageListener newServicesTabLandingPageListener) {
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageListener, "");
        this.ColorUtilsCompanion = newServicesTabLandingPageListener;
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.IsEnabledMessage = new ObservableProperty<List<? extends ItemLandingPage>>(listEmptyList) { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageAdapter$special$$inlined$observable$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends ItemLandingPage> p1, List<? extends ItemLandingPage> p2) {
                int i = 2 % 2;
                int i2 = ColorUtils + 3;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                NewServicesTabLandingPageAdapter newServicesTabLandingPageAdapter = this;
                NewServicesTabLandingPageAdapter newServicesTabLandingPageAdapter2 = newServicesTabLandingPageAdapter;
                newServicesTabLandingPageAdapter.FlutterError(newServicesTabLandingPageAdapter2, p1, p2, new Function2<ItemLandingPage, ItemLandingPage, Boolean>() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageAdapter$items$2$1
                    private static int ColorUtils = 0;
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError = 1;
                    private static int IsEnabledMessageCompanion;

                    private static Boolean IsEnabledMessage(ItemLandingPage itemLandingPage, ItemLandingPage itemLandingPage2) {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessageCompanion + 43;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        Intrinsics.checkNotNullParameter(itemLandingPage, "");
                        Intrinsics.checkNotNullParameter(itemLandingPage2, "");
                        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(itemLandingPage.getTitle(), itemLandingPage2.getTitle()));
                        int i7 = IsEnabledMessageCompanion + 25;
                        FlutterError = i7 % 128;
                        if (i7 % 2 == 0) {
                            int i8 = 0 / 0;
                        }
                        return boolValueOf;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Boolean invoke(ItemLandingPage itemLandingPage, ItemLandingPage itemLandingPage2) {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessageCompanion + 95;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        Boolean boolIsEnabledMessage = IsEnabledMessage(itemLandingPage, itemLandingPage2);
                        int i7 = IsEnabledMessageCompanion + 19;
                        FlutterError = i7 % 128;
                        int i8 = i7 % 2;
                        return boolIsEnabledMessage;
                    }

                    static {
                        int i4 = ColorUtilsCompanion + 105;
                        ColorUtils = i4 % 128;
                        int i5 = i4 % 2;
                    }
                });
                int i4 = ColorUtilsCompanion + 111;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 27 / 0;
                }
            }
        };
    }

    private static NewServicesTabLandingPageViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        NewServicesTabLandingPageItemBinding newServicesTabLandingPageItemBindingIsEnabledMessageCompanion = NewServicesTabLandingPageItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(newServicesTabLandingPageItemBindingIsEnabledMessageCompanion, "");
        NewServicesTabLandingPageViewHolder newServicesTabLandingPageViewHolder = new NewServicesTabLandingPageViewHolder(newServicesTabLandingPageItemBindingIsEnabledMessageCompanion);
        int i2 = WakelockPlusApi + 121;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return newServicesTabLandingPageViewHolder;
        }
        throw null;
    }

    private void IsEnabledMessageCompanion(NewServicesTabLandingPageViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtilsCompanion(ColorUtils().get(p1), this.ColorUtilsCompanion);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtilsCompanion(ColorUtils().get(p1), this.ColorUtilsCompanion);
        int i3 = ToggleMessageCompanion + 93;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 55 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<ItemLandingPage> listColorUtils = ColorUtils();
        if (i3 == 0) {
            return listColorUtils.size();
        }
        listColorUtils.size();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 57;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private List<ItemLandingPage> ColorUtils() {
        ReadWriteProperty readWriteProperty;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            readWriteProperty = this.IsEnabledMessage;
            kProperty = FlutterError[1];
        } else {
            readWriteProperty = this.IsEnabledMessage;
            kProperty = FlutterError[0];
        }
        List<ItemLandingPage> list = (List) readWriteProperty.getValue(this, kProperty);
        int i3 = WakelockPlusApi + 51;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends ItemLandingPage> list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage.setValue(this, FlutterError[0], list);
        int i4 = ToggleMessageCompanion + 77;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
    }
}
