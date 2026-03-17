package br.com.xpinc.stock.services.serviceswidget.presentation.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetItemBinding;
import br.com.xpinc.stock.services.serviceswidget.data.model.ServicesWidgetItem;
import br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetAdapter;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.cards.SomaCardService;
import com.xpinc.soma.cards.services.vo.SomaCardServiceVO;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001aB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158W@WX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\f\u0010\u0018\"\u0004\b\u000f\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetAdapter$ServicesWidgetViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidgetItem;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/OnServicesWidgetItemClicked;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/OnServicesWidgetItemClicked;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetAdapter$ServicesWidgetViewHolder;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetAdapter$ServicesWidgetViewHolder;I)V", "getItemCount", "()I", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/OnServicesWidgetItemClicked;", "IsEnabledMessageCompanion", "", "FlutterError", "Lkotlin/properties/ReadWriteProperty;", "()Ljava/util/List;", "(Ljava/util/List;)V", "ServicesWidgetViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServicesWidgetAdapter extends RecyclerView.Adapter<ServicesWidgetViewHolder> implements DiffUtilDelegate<ServicesWidgetItem> {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ServicesWidgetAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final OnServicesWidgetItemClicked IsEnabledMessageCompanion;
    private final ReadWriteProperty FlutterError;

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i2 % 128;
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
        int i3 = WakelockPlusApiCompanion + 121;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((ServicesWidgetViewHolder) viewHolder, i);
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ServicesWidgetViewHolder servicesWidgetViewHolderColorUtils = ColorUtils(viewGroup);
        int i5 = WakelockPlusApi + 65;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return servicesWidgetViewHolderColorUtils;
    }

    public ServicesWidgetAdapter(OnServicesWidgetItemClicked onServicesWidgetItemClicked) {
        Intrinsics.checkNotNullParameter(onServicesWidgetItemClicked, "");
        this.IsEnabledMessageCompanion = onServicesWidgetItemClicked;
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.FlutterError = new ObservableProperty<List<? extends ServicesWidgetItem>>(listEmptyList) { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetAdapter$special$$inlined$observable$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends ServicesWidgetItem> p1, List<? extends ServicesWidgetItem> p2) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 25;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                ServicesWidgetAdapter servicesWidgetAdapter = this;
                ServicesWidgetAdapter servicesWidgetAdapter2 = servicesWidgetAdapter;
                servicesWidgetAdapter.FlutterError(servicesWidgetAdapter2, p1, p2, new Function2<ServicesWidgetItem, ServicesWidgetItem, Boolean>() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetAdapter$items$2$1
                    private static int ColorUtils = 0;
                    private static int FlutterError = 0;
                    private static int IsEnabledMessage = 1;
                    private static int IsEnabledMessageCompanion = 1;

                    private static Boolean ColorUtilsCompanion(ServicesWidgetItem servicesWidgetItem, ServicesWidgetItem servicesWidgetItem2) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtils + 9;
                        IsEnabledMessageCompanion = i5 % 128;
                        Object obj = null;
                        if (i5 % 2 == 0) {
                            Intrinsics.checkNotNullParameter(servicesWidgetItem, "");
                            Intrinsics.checkNotNullParameter(servicesWidgetItem2, "");
                            Boolean.valueOf(Intrinsics.areEqual(servicesWidgetItem, servicesWidgetItem2));
                            throw null;
                        }
                        Intrinsics.checkNotNullParameter(servicesWidgetItem, "");
                        Intrinsics.checkNotNullParameter(servicesWidgetItem2, "");
                        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(servicesWidgetItem, servicesWidgetItem2));
                        int i6 = ColorUtils + 45;
                        IsEnabledMessageCompanion = i6 % 128;
                        if (i6 % 2 != 0) {
                            return boolValueOf;
                        }
                        obj.hashCode();
                        throw null;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Boolean invoke(ServicesWidgetItem servicesWidgetItem, ServicesWidgetItem servicesWidgetItem2) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtils + 45;
                        IsEnabledMessageCompanion = i5 % 128;
                        ServicesWidgetItem servicesWidgetItem3 = servicesWidgetItem;
                        ServicesWidgetItem servicesWidgetItem4 = servicesWidgetItem2;
                        if (i5 % 2 != 0) {
                            return ColorUtilsCompanion(servicesWidgetItem3, servicesWidgetItem4);
                        }
                        ColorUtilsCompanion(servicesWidgetItem3, servicesWidgetItem4);
                        throw null;
                    }

                    static {
                        int i4 = FlutterError + 35;
                        IsEnabledMessage = i4 % 128;
                        if (i4 % 2 == 0) {
                            throw null;
                        }
                    }
                });
                int i4 = IsEnabledMessage + 19;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 12 / 0;
                }
            }
        };
    }

    private ServicesWidgetViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ServicesWidgetItemBinding servicesWidgetItemBindingColorUtils = ServicesWidgetItemBinding.ColorUtils(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(servicesWidgetItemBindingColorUtils, "");
        ServicesWidgetViewHolder servicesWidgetViewHolder = new ServicesWidgetViewHolder(servicesWidgetItemBindingColorUtils, this.IsEnabledMessageCompanion);
        int i2 = WakelockPlusApi + 51;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return servicesWidgetViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ColorUtilsCompanion(ServicesWidgetViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtils(ColorUtils().get(p1));
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtils(ColorUtils().get(p1));
            int i3 = 39 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils().size();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int size = ColorUtils().size();
        int i3 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return size;
    }

    static {
        int i = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private List<ServicesWidgetItem> ColorUtils() {
        ReadWriteProperty readWriteProperty;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            readWriteProperty = this.FlutterError;
            kProperty = ColorUtils[0];
        } else {
            readWriteProperty = this.FlutterError;
            kProperty = ColorUtils[0];
        }
        List<ServicesWidgetItem> list = (List) readWriteProperty.getValue(this, kProperty);
        int i3 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends ServicesWidgetItem> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.FlutterError.setValue(this, ColorUtils[0], list);
        int i4 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetAdapter$ServicesWidgetViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/home/serviceswidget/databinding/ServicesWidgetItemBinding;", "p0", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/OnServicesWidgetItemClicked;", "p1", "<init>", "(Lbr/com/xpinc/stock/home/serviceswidget/databinding/ServicesWidgetItemBinding;Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/OnServicesWidgetItemClicked;)V", "Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidgetItem;", "", "ColorUtils", "(Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidgetItem;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/home/serviceswidget/databinding/ServicesWidgetItemBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/OnServicesWidgetItemClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ServicesWidgetViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final ServicesWidgetItemBinding IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final OnServicesWidgetItemClicked ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServicesWidgetViewHolder(ServicesWidgetItemBinding servicesWidgetItemBinding, OnServicesWidgetItemClicked onServicesWidgetItemClicked) {
            super(servicesWidgetItemBinding.ColorUtilsCompanion());
            Intrinsics.checkNotNullParameter(servicesWidgetItemBinding, "");
            Intrinsics.checkNotNullParameter(onServicesWidgetItemClicked, "");
            this.IsEnabledMessage = servicesWidgetItemBinding;
            this.ColorUtils = onServicesWidgetItemClicked;
        }

        private static final void FlutterError(ServicesWidgetViewHolder servicesWidgetViewHolder, ServicesWidgetItem servicesWidgetItem) {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(servicesWidgetViewHolder, "");
                Intrinsics.checkNotNullParameter(servicesWidgetItem, "");
                servicesWidgetViewHolder.ColorUtils.FlutterError(servicesWidgetItem.getUrl());
            } else {
                Intrinsics.checkNotNullParameter(servicesWidgetViewHolder, "");
                Intrinsics.checkNotNullParameter(servicesWidgetItem, "");
                servicesWidgetViewHolder.ColorUtils.FlutterError(servicesWidgetItem.getUrl());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        private static final Unit ColorUtilsCompanion(ServicesWidgetViewHolder servicesWidgetViewHolder) {
            int i = 2 % 2;
            int i2 = ColorUtils + 123;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(servicesWidgetViewHolder, "");
            servicesWidgetViewHolder.ColorUtils.IsEnabledMessageCompanion();
            Unit unit = Unit.INSTANCE;
            int i4 = ColorUtilsCompanion + 71;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return unit;
            }
            throw null;
        }

        public final void ColorUtils(final ServicesWidgetItem p0) {
            StateComponent.State state;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaCardService somaCardService = this.IsEnabledMessage.FlutterError;
            String tag = p0.getTag();
            somaCardService.setContent(new SomaCardServiceVO(p0.getTitle(), p0.getText(), tag, null, p0.getIconRef(), null, p0.getError(), 32, null));
            somaCardService.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetAdapter$ServicesWidgetViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 91;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 != 0) {
                        ServicesWidgetAdapter.ServicesWidgetViewHolder.ColorUtils(this.IsEnabledMessageCompanion, p0, view);
                        throw null;
                    }
                    ServicesWidgetAdapter.ServicesWidgetViewHolder.ColorUtils(this.IsEnabledMessageCompanion, p0, view);
                    int i4 = ColorUtilsCompanion + 25;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                }
            });
            somaCardService.setOnCardErrorClicked(new Function0() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetAdapter$ServicesWidgetViewHolder$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 1;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitFlutterError = ServicesWidgetAdapter.ServicesWidgetViewHolder.FlutterError(this.IsEnabledMessageCompanion);
                    if (i4 == 0) {
                        int i5 = 96 / 0;
                    }
                    return unitFlutterError;
                }
            });
            SomaCardService somaCardService2 = this.IsEnabledMessage.FlutterError;
            if (p0.getError() == null) {
                int i2 = ColorUtils + 89;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    StateComponent.State state2 = StateComponent.State.ColorUtilsCompanion;
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                state = StateComponent.State.ColorUtilsCompanion;
            } else {
                state = StateComponent.State.ColorUtils;
            }
            somaCardService2.setCurrentState(state);
            int i3 = ColorUtils + 31;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }

        private static /* synthetic */ void IsEnabledMessage(ServicesWidgetViewHolder servicesWidgetViewHolder, ServicesWidgetItem servicesWidgetItem, View view) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                FlutterError(servicesWidgetViewHolder, servicesWidgetItem);
                Callback.onClick_exit();
                int i4 = ColorUtils + 43;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 41 / 0;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ Unit FlutterError(ServicesWidgetViewHolder servicesWidgetViewHolder) {
            int i = 2 % 2;
            int i2 = ColorUtils + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitColorUtilsCompanion = ColorUtilsCompanion(servicesWidgetViewHolder);
            if (i3 != 0) {
                int i4 = 36 / 0;
            }
            int i5 = ColorUtils + 9;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return unitColorUtilsCompanion;
            }
            throw null;
        }

        public static /* synthetic */ void ColorUtils(ServicesWidgetViewHolder servicesWidgetViewHolder, ServicesWidgetItem servicesWidgetItem, View view) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage(servicesWidgetViewHolder, servicesWidgetItem, view);
            if (i3 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
