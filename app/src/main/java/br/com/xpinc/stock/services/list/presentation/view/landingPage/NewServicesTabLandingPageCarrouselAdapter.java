package br.com.xpinc.stock.services.list.presentation.view.landingPage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding;
import br.com.xpinc.stock.services.list.data.model.ItemLandingPageCarroussel;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R7\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128W@WX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000e\u0010\u0015\"\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageCarrouselAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageCarrouselViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPageCarroussel;", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageCarrouselViewHolder;", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageCarrouselViewHolder;I)V", "getItemCount", "()I", "", "FlutterError", "Lkotlin/properties/ReadWriteProperty;", "()Ljava/util/List;", "ColorUtilsCompanion", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabLandingPageCarrouselAdapter extends RecyclerView.Adapter<NewServicesTabLandingPageCarrouselViewHolder> implements DiffUtilDelegate<ItemLandingPageCarroussel> {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(NewServicesTabLandingPageCarrouselAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private final ReadWriteProperty FlutterError;

    public NewServicesTabLandingPageCarrouselAdapter() {
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.FlutterError = new ObservableProperty<List<? extends ItemLandingPageCarroussel>>(listEmptyList) { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageCarrouselAdapter$special$$inlined$observable$1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends ItemLandingPageCarroussel> p1, List<? extends ItemLandingPageCarroussel> p2) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 61;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                NewServicesTabLandingPageCarrouselAdapter newServicesTabLandingPageCarrouselAdapter = this;
                NewServicesTabLandingPageCarrouselAdapter newServicesTabLandingPageCarrouselAdapter2 = newServicesTabLandingPageCarrouselAdapter;
                newServicesTabLandingPageCarrouselAdapter.FlutterError(newServicesTabLandingPageCarrouselAdapter2, p1, p2, new Function2<ItemLandingPageCarroussel, ItemLandingPageCarroussel, Boolean>() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageCarrouselAdapter$items$2$1
                    private static int ColorUtils = 0;
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage = 1;
                    private static int IsEnabledMessageCompanion;

                    private static Boolean IsEnabledMessage(ItemLandingPageCarroussel itemLandingPageCarroussel, ItemLandingPageCarroussel itemLandingPageCarroussel2) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtils + 49;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        Intrinsics.checkNotNullParameter(itemLandingPageCarroussel, "");
                        Intrinsics.checkNotNullParameter(itemLandingPageCarroussel2, "");
                        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(itemLandingPageCarroussel.getTitle(), itemLandingPageCarroussel2.getTitle()));
                        int i7 = ColorUtils + 87;
                        FlutterError = i7 % 128;
                        int i8 = i7 % 2;
                        return boolValueOf;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Boolean invoke(ItemLandingPageCarroussel itemLandingPageCarroussel, ItemLandingPageCarroussel itemLandingPageCarroussel2) {
                        int i4 = 2 % 2;
                        int i5 = FlutterError + 31;
                        ColorUtils = i5 % 128;
                        ItemLandingPageCarroussel itemLandingPageCarroussel3 = itemLandingPageCarroussel;
                        ItemLandingPageCarroussel itemLandingPageCarroussel4 = itemLandingPageCarroussel2;
                        if (i5 % 2 != 0) {
                            IsEnabledMessage(itemLandingPageCarroussel3, itemLandingPageCarroussel4);
                            throw null;
                        }
                        Boolean boolIsEnabledMessage = IsEnabledMessage(itemLandingPageCarroussel3, itemLandingPageCarroussel4);
                        int i6 = FlutterError + 91;
                        ColorUtils = i6 % 128;
                        if (i6 % 2 == 0) {
                            return boolIsEnabledMessage;
                        }
                        throw null;
                    }

                    static {
                        int i4 = IsEnabledMessage + 53;
                        IsEnabledMessageCompanion = i4 % 128;
                        int i5 = i4 % 2;
                    }
                });
                int i4 = IsEnabledMessageCompanion + 105;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        };
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        DiffUtilDelegate.DefaultImpls.IsEnabledMessage(adapter, list, list2, function2);
        int i4 = ColorUtilsCompanion + 3;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage((NewServicesTabLandingPageCarrouselViewHolder) viewHolder, i);
        if (i4 != 0) {
            int i5 = 71 / 0;
        }
        int i6 = ColorUtilsCompanion + 113;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 1;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        NewServicesTabLandingPageCarrouselViewHolder newServicesTabLandingPageCarrouselViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = ToggleMessage + 113;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return newServicesTabLandingPageCarrouselViewHolderIsEnabledMessageCompanion;
    }

    private static NewServicesTabLandingPageCarrouselViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        NewServicesTabLandingPageCarrouselBinding newServicesTabLandingPageCarrouselBindingIsEnabledMessage = NewServicesTabLandingPageCarrouselBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(newServicesTabLandingPageCarrouselBindingIsEnabledMessage, "");
        NewServicesTabLandingPageCarrouselViewHolder newServicesTabLandingPageCarrouselViewHolder = new NewServicesTabLandingPageCarrouselViewHolder(newServicesTabLandingPageCarrouselBindingIsEnabledMessage);
        int i2 = ColorUtilsCompanion + 51;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 88 / 0;
        }
        return newServicesTabLandingPageCarrouselViewHolder;
    }

    private void IsEnabledMessage(NewServicesTabLandingPageCarrouselViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtilsCompanion(IsEnabledMessage().get(p1));
            int i3 = 53 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtilsCompanion(IsEnabledMessage().get(p1));
        }
        int i4 = ColorUtilsCompanion + 63;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 42 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = IsEnabledMessage().size();
        int i4 = ColorUtilsCompanion + 1;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return size;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private List<ItemLandingPageCarroussel> IsEnabledMessage() {
        ReadWriteProperty readWriteProperty;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            readWriteProperty = this.FlutterError;
            kProperty = ColorUtils[1];
        } else {
            readWriteProperty = this.FlutterError;
            kProperty = ColorUtils[0];
        }
        return (List) readWriteProperty.getValue(this, kProperty);
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends ItemLandingPageCarroussel> list) {
        ReadWriteProperty readWriteProperty;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            readWriteProperty = this.FlutterError;
            kProperty = ColorUtils[1];
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            readWriteProperty = this.FlutterError;
            kProperty = ColorUtils[0];
        }
        readWriteProperty.setValue(this, kProperty, list);
        int i3 = ColorUtilsCompanion + 37;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }
}
