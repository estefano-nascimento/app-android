package br.com.xpinc.stock.services.list.presentation.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.services.databinding.NewServicesTabItemBinding;
import br.com.xpinc.stock.services.list.data.model.Item;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R7\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148W@WX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u000f\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/services/list/data/model/Item;", "Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabListener;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabViewHolder;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabViewHolder;I)V", "getItemCount", "()I", "Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabListener;", "", "IsEnabledMessage", "Lkotlin/properties/ReadWriteProperty;", "()Ljava/util/List;", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabAdapter extends RecyclerView.Adapter<NewServicesTabViewHolder> implements DiffUtilDelegate<Item> {
    private static int ColorUtils = 1;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(NewServicesTabAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private final ReadWriteProperty IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final NewServicesTabListener ColorUtilsCompanion;

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        DiffUtilDelegate.DefaultImpls.IsEnabledMessage(adapter, list, list2, function2);
        int i4 = Messages_gKt + 3;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 35;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((NewServicesTabViewHolder) viewHolder, i);
        if (i4 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 115;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        NewServicesTabViewHolder newServicesTabViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        int i5 = WakelockPlusApi + 17;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return newServicesTabViewHolderIsEnabledMessageCompanion;
    }

    public NewServicesTabAdapter(NewServicesTabListener newServicesTabListener) {
        Intrinsics.checkNotNullParameter(newServicesTabListener, "");
        this.ColorUtilsCompanion = newServicesTabListener;
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.IsEnabledMessage = new ObservableProperty<List<? extends Item>>(listEmptyList) { // from class: br.com.xpinc.stock.services.list.presentation.view.NewServicesTabAdapter$special$$inlined$observable$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends Item> p1, List<? extends Item> p2) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 37;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    NewServicesTabAdapter newServicesTabAdapter = this;
                    NewServicesTabAdapter newServicesTabAdapter2 = newServicesTabAdapter;
                    newServicesTabAdapter.FlutterError(newServicesTabAdapter2, p1, p2, new Function2<Item, Item, Boolean>() { // from class: br.com.xpinc.stock.services.list.presentation.view.NewServicesTabAdapter$items$2$1
                        private static int ColorUtils = 1;
                        private static int ColorUtilsCompanion = 0;
                        private static int IsEnabledMessage = 0;
                        private static int IsEnabledMessageCompanion = 1;

                        private static Boolean FlutterError(Item item, Item item2) {
                            boolean z;
                            int i3 = 2 % 2;
                            int i4 = ColorUtilsCompanion + 125;
                            IsEnabledMessageCompanion = i4 % 128;
                            if (i4 % 2 == 0) {
                                Intrinsics.checkNotNullParameter(item, "");
                                Intrinsics.checkNotNullParameter(item2, "");
                                item.getId();
                                item2.getId();
                                throw null;
                            }
                            Intrinsics.checkNotNullParameter(item, "");
                            Intrinsics.checkNotNullParameter(item2, "");
                            if (item.getId() == item2.getId()) {
                                int i5 = ColorUtilsCompanion + 5;
                                IsEnabledMessageCompanion = i5 % 128;
                                int i6 = i5 % 2;
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Boolean invoke(Item item, Item item2) {
                            int i3 = 2 % 2;
                            int i4 = IsEnabledMessageCompanion + 97;
                            ColorUtilsCompanion = i4 % 128;
                            int i5 = i4 % 2;
                            Boolean boolFlutterError = FlutterError(item, item2);
                            int i6 = IsEnabledMessageCompanion + 45;
                            ColorUtilsCompanion = i6 % 128;
                            int i7 = i6 % 2;
                            return boolFlutterError;
                        }

                        static {
                            int i3 = IsEnabledMessage + 93;
                            ColorUtils = i3 % 128;
                            if (i3 % 2 != 0) {
                                return;
                            }
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                    });
                    int i3 = 36 / 0;
                } else {
                    Intrinsics.checkNotNullParameter(p0, "");
                    NewServicesTabAdapter newServicesTabAdapter3 = this;
                    NewServicesTabAdapter newServicesTabAdapter4 = newServicesTabAdapter3;
                    newServicesTabAdapter3.FlutterError(newServicesTabAdapter4, p1, p2, new Function2<Item, Item, Boolean>() { // from class: br.com.xpinc.stock.services.list.presentation.view.NewServicesTabAdapter$items$2$1
                        private static int ColorUtils = 1;
                        private static int ColorUtilsCompanion = 0;
                        private static int IsEnabledMessage = 0;
                        private static int IsEnabledMessageCompanion = 1;

                        private static Boolean FlutterError(Item item, Item item2) {
                            boolean z;
                            int i32 = 2 % 2;
                            int i4 = ColorUtilsCompanion + 125;
                            IsEnabledMessageCompanion = i4 % 128;
                            if (i4 % 2 == 0) {
                                Intrinsics.checkNotNullParameter(item, "");
                                Intrinsics.checkNotNullParameter(item2, "");
                                item.getId();
                                item2.getId();
                                throw null;
                            }
                            Intrinsics.checkNotNullParameter(item, "");
                            Intrinsics.checkNotNullParameter(item2, "");
                            if (item.getId() == item2.getId()) {
                                int i5 = ColorUtilsCompanion + 5;
                                IsEnabledMessageCompanion = i5 % 128;
                                int i6 = i5 % 2;
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Boolean invoke(Item item, Item item2) {
                            int i32 = 2 % 2;
                            int i4 = IsEnabledMessageCompanion + 97;
                            ColorUtilsCompanion = i4 % 128;
                            int i5 = i4 % 2;
                            Boolean boolFlutterError = FlutterError(item, item2);
                            int i6 = IsEnabledMessageCompanion + 45;
                            ColorUtilsCompanion = i6 % 128;
                            int i7 = i6 % 2;
                            return boolFlutterError;
                        }

                        static {
                            int i32 = IsEnabledMessage + 93;
                            ColorUtils = i32 % 128;
                            if (i32 % 2 != 0) {
                                return;
                            }
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                    });
                }
                int i4 = FlutterError + 39;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 94 / 0;
                }
            }
        };
    }

    private NewServicesTabViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        NewServicesTabItemBinding newServicesTabItemBindingIsEnabledMessageCompanion = NewServicesTabItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(newServicesTabItemBindingIsEnabledMessageCompanion, "");
        NewServicesTabViewHolder newServicesTabViewHolder = new NewServicesTabViewHolder(newServicesTabItemBindingIsEnabledMessageCompanion, this.ColorUtilsCompanion);
        int i2 = Messages_gKt + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabViewHolder;
    }

    private void ColorUtilsCompanion(NewServicesTabViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessage(IsEnabledMessage().get(p1));
        int i4 = WakelockPlusApi + 7;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int size = IsEnabledMessage().size();
        int i4 = Messages_gKt + 79;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    static {
        int i = ColorUtils + 15;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private List<Item> IsEnabledMessage() {
        ReadWriteProperty readWriteProperty;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            readWriteProperty = this.IsEnabledMessage;
            kProperty = ColorUtilsCompanion[0];
        } else {
            readWriteProperty = this.IsEnabledMessage;
            kProperty = ColorUtilsCompanion[0];
        }
        return (List) readWriteProperty.getValue(this, kProperty);
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends Item> list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage.setValue(this, ColorUtilsCompanion[0], list);
        int i4 = Messages_gKt + 23;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }
}
