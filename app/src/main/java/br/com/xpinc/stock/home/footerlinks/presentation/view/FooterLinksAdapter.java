package br.com.xpinc.stock.home.footerlinks.presentation.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.home.footerlinks.R;
import br.com.xpinc.stock.home.footerlinks.data.model.FooterLinksItem;
import br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksItemBinding;
import br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksAdapter;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.cells.cell.SomaCellControlType;
import com.xpinc.soma.cells.cell.SomaCellImageType;
import com.xpinc.soma.cells.cell.SomaCellVO;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001aB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R7\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168W@WX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018\"\u0004\b\u000f\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksAdapter$FooterLinksViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinksItem;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/view/OnFooterLinksItemClicked;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/footerlinks/presentation/view/OnFooterLinksItemClicked;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksAdapter$FooterLinksViewHolder;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksAdapter$FooterLinksViewHolder;I)V", "getItemCount", "()I", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/footerlinks/presentation/view/OnFooterLinksItemClicked;", "FlutterError", "", "Lkotlin/properties/ReadWriteProperty;", "()Ljava/util/List;", "(Ljava/util/List;)V", "FooterLinksViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FooterLinksAdapter extends RecyclerView.Adapter<FooterLinksViewHolder> implements DiffUtilDelegate<FooterLinksItem> {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(FooterLinksAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ReadWriteProperty ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final OnFooterLinksItemClicked FlutterError;

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        DiffUtilDelegate.DefaultImpls.IsEnabledMessage(adapter, list, list2, function2);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 49;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((FooterLinksViewHolder) viewHolder, i);
        int i5 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 19;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        FooterLinksViewHolder footerLinksViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        if (i4 != 0) {
            int i5 = 34 / 0;
        }
        int i6 = WakelockPlusApi + 119;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return footerLinksViewHolderIsEnabledMessage;
    }

    public FooterLinksAdapter(OnFooterLinksItemClicked onFooterLinksItemClicked) {
        Intrinsics.checkNotNullParameter(onFooterLinksItemClicked, "");
        this.FlutterError = onFooterLinksItemClicked;
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.ColorUtilsCompanion = new ObservableProperty<List<? extends FooterLinksItem>>(listEmptyList) { // from class: br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksAdapter$special$$inlined$observable$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends FooterLinksItem> p1, List<? extends FooterLinksItem> p2) {
                int i = 2 % 2;
                int i2 = FlutterError + 1;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                FooterLinksAdapter footerLinksAdapter = this;
                FooterLinksAdapter footerLinksAdapter2 = footerLinksAdapter;
                footerLinksAdapter.FlutterError(footerLinksAdapter2, p1, p2, new Function2<FooterLinksItem, FooterLinksItem, Boolean>() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksAdapter$items$2$1
                    private static int ColorUtils = 0;
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError = 1;
                    private static int IsEnabledMessageCompanion;

                    private static Boolean ColorUtilsCompanion(FooterLinksItem footerLinksItem, FooterLinksItem footerLinksItem2) {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessageCompanion + 81;
                        ColorUtilsCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        Intrinsics.checkNotNullParameter(footerLinksItem, "");
                        Intrinsics.checkNotNullParameter(footerLinksItem2, "");
                        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(footerLinksItem, footerLinksItem2));
                        int i7 = ColorUtilsCompanion + 85;
                        IsEnabledMessageCompanion = i7 % 128;
                        int i8 = i7 % 2;
                        return boolValueOf;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Boolean invoke(FooterLinksItem footerLinksItem, FooterLinksItem footerLinksItem2) {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessageCompanion + 51;
                        ColorUtilsCompanion = i5 % 128;
                        FooterLinksItem footerLinksItem3 = footerLinksItem;
                        FooterLinksItem footerLinksItem4 = footerLinksItem2;
                        if (i5 % 2 != 0) {
                            return ColorUtilsCompanion(footerLinksItem3, footerLinksItem4);
                        }
                        ColorUtilsCompanion(footerLinksItem3, footerLinksItem4);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }

                    static {
                        int i4 = ColorUtils + 13;
                        FlutterError = i4 % 128;
                        int i5 = i4 % 2;
                    }
                });
                int i4 = FlutterError + 15;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 75 / 0;
                }
            }
        };
    }

    private FooterLinksViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        FooterLinksItemBinding footerLinksItemBindingIsEnabledMessageCompanion = FooterLinksItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(footerLinksItemBindingIsEnabledMessageCompanion, "");
        FooterLinksViewHolder footerLinksViewHolder = new FooterLinksViewHolder(this, footerLinksItemBindingIsEnabledMessageCompanion, this.FlutterError);
        int i2 = WakelockPlusApi + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return footerLinksViewHolder;
    }

    private void ColorUtilsCompanion(FooterLinksViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtils(IsEnabledMessageCompanion().get(p1));
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtils(IsEnabledMessageCompanion().get(p1));
        int i3 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = IsEnabledMessageCompanion().size();
        int i4 = ToggleMessageCompanion + 117;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return size;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 85;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends FooterLinksItem> list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion.setValue(this, ColorUtils[0], list);
        int i4 = WakelockPlusApi + 7;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final List<FooterLinksItem> IsEnabledMessageCompanion() {
        ReadWriteProperty readWriteProperty;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            readWriteProperty = this.ColorUtilsCompanion;
            kProperty = ColorUtils[0];
        } else {
            readWriteProperty = this.ColorUtilsCompanion;
            kProperty = ColorUtils[0];
        }
        return (List) readWriteProperty.getValue(this, kProperty);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksAdapter$FooterLinksViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/home/footerlinks/databinding/FooterLinksItemBinding;", "p0", "Lbr/com/xpinc/stock/home/footerlinks/presentation/view/OnFooterLinksItemClicked;", "p1", "<init>", "(Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksAdapter;Lbr/com/xpinc/stock/home/footerlinks/databinding/FooterLinksItemBinding;Lbr/com/xpinc/stock/home/footerlinks/presentation/view/OnFooterLinksItemClicked;)V", "Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinksItem;", "", "ColorUtils", "(Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinksItem;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/home/footerlinks/databinding/FooterLinksItemBinding;", "FlutterError", "Lbr/com/xpinc/stock/home/footerlinks/presentation/view/OnFooterLinksItemClicked;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class FooterLinksViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final OnFooterLinksItemClicked ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final FooterLinksItemBinding FlutterError;
        final /* synthetic */ FooterLinksAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FooterLinksViewHolder(FooterLinksAdapter footerLinksAdapter, FooterLinksItemBinding footerLinksItemBinding, OnFooterLinksItemClicked onFooterLinksItemClicked) {
            super(footerLinksItemBinding.FlutterError());
            Intrinsics.checkNotNullParameter(footerLinksItemBinding, "");
            Intrinsics.checkNotNullParameter(onFooterLinksItemClicked, "");
            this.IsEnabledMessageCompanion = footerLinksAdapter;
            this.FlutterError = footerLinksItemBinding;
            this.ColorUtilsCompanion = onFooterLinksItemClicked;
        }

        public final void ColorUtils(final FooterLinksItem p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Context context = this.FlutterError.IsEnabledMessage.getContext();
            Intrinsics.checkNotNull(context);
            int iIsEnabledMessage = ExtentionsKt.IsEnabledMessage(context, p0.getIconRef());
            this.FlutterError.IsEnabledMessage.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            this.FlutterError.IsEnabledMessage.setSomaCellVO(new SomaCellVO(p0.getTitle(), "", "", !Intrinsics.areEqual(p0, CollectionsKt.last((List) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion())), new SomaCellControlType.ChevronRight(context.getString(R.string.ColorUtils)), new SomaCellImageType.Icon(iIsEnabledMessage, 0, null, 6, null), new Function1() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksAdapter$FooterLinksViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 115;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitColorUtils = FooterLinksAdapter.FooterLinksViewHolder.ColorUtils(this.ColorUtilsCompanion, p0);
                    int i5 = ColorUtils + 107;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        return unitColorUtils;
                    }
                    throw null;
                }
            }));
            int i2 = ColorUtils + 15;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }

        private static final Unit FlutterError(FooterLinksViewHolder footerLinksViewHolder, FooterLinksItem footerLinksItem) {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(footerLinksViewHolder, "");
            Intrinsics.checkNotNullParameter(footerLinksItem, "");
            footerLinksViewHolder.ColorUtilsCompanion.ColorUtilsCompanion(footerLinksItem.getUrl(), footerLinksItem.getTitle());
            Unit unit = Unit.INSTANCE;
            int i4 = ColorUtils + 45;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        public static /* synthetic */ Unit ColorUtils(FooterLinksViewHolder footerLinksViewHolder, FooterLinksItem footerLinksItem) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 107;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return FlutterError(footerLinksViewHolder, footerLinksItem);
            }
            FlutterError(footerLinksViewHolder, footerLinksItem);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
