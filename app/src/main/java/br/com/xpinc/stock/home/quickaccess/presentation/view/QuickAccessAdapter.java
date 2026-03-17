package br.com.xpinc.stock.home.quickaccess.presentation.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.home.quickaccess.data.model.QuickAccessItem;
import br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessItemBinding;
import br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessAdapter;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.shortcuts.sm.SomaShortcutSM;
import com.xpinc.soma.shortcuts.sm.SomaShortcutSMVO;
import com.xpinc.soma.view.StateComponent;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001bB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R7\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158W@WX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018\"\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessAdapter$QuickAccessViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccessItem;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/view/OnQuickAccessItemClicked;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/quickaccess/presentation/view/OnQuickAccessItemClicked;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessAdapter$QuickAccessViewHolder;", "", "ColorUtils", "(Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessAdapter$QuickAccessViewHolder;I)V", "getItemCount", "()I", "Lbr/com/xpinc/stock/home/quickaccess/presentation/view/OnQuickAccessItemClicked;", "FlutterError", "", "IsEnabledMessage", "Lkotlin/properties/ReadWriteProperty;", "()Ljava/util/List;", "ColorUtilsCompanion", "(Ljava/util/List;)V", "QuickAccessViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessAdapter extends RecyclerView.Adapter<QuickAccessViewHolder> implements DiffUtilDelegate<QuickAccessItem> {
    private static int ColorUtils = 1;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(QuickAccessAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ReadWriteProperty ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final OnQuickAccessItemClicked FlutterError;

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        DiffUtilDelegate.DefaultImpls.IsEnabledMessage(adapter, list, list2, function2);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 73;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 47;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((QuickAccessViewHolder) viewHolder, i);
        if (i4 == 0) {
            int i5 = 96 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 45;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        QuickAccessViewHolder quickAccessViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        if (i4 != 0) {
            return quickAccessViewHolderIsEnabledMessageCompanion;
        }
        throw null;
    }

    public QuickAccessAdapter(OnQuickAccessItemClicked onQuickAccessItemClicked) {
        Intrinsics.checkNotNullParameter(onQuickAccessItemClicked, "");
        this.FlutterError = onQuickAccessItemClicked;
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.ColorUtilsCompanion = new ObservableProperty<List<? extends QuickAccessItem>>(listEmptyList) { // from class: br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessAdapter$special$$inlined$observable$1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends QuickAccessItem> p1, List<? extends QuickAccessItem> p2) {
                int i = 2 % 2;
                int i2 = FlutterError + 125;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    QuickAccessAdapter quickAccessAdapter = this;
                    QuickAccessAdapter quickAccessAdapter2 = quickAccessAdapter;
                    quickAccessAdapter.FlutterError(quickAccessAdapter2, p1, p2, new Function2<QuickAccessItem, QuickAccessItem, Boolean>() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessAdapter$items$2$1
                        private static int ColorUtils = 0;
                        private static int ColorUtilsCompanion = 1;
                        private static int FlutterError = 0;
                        private static int IsEnabledMessage = 1;

                        private static Boolean IsEnabledMessage(QuickAccessItem quickAccessItem, QuickAccessItem quickAccessItem2) {
                            int i3 = 2 % 2;
                            int i4 = ColorUtils + 11;
                            ColorUtilsCompanion = i4 % 128;
                            int i5 = i4 % 2;
                            Intrinsics.checkNotNullParameter(quickAccessItem, "");
                            Intrinsics.checkNotNullParameter(quickAccessItem2, "");
                            Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(quickAccessItem, quickAccessItem2));
                            int i6 = ColorUtilsCompanion + 37;
                            ColorUtils = i6 % 128;
                            int i7 = i6 % 2;
                            return boolValueOf;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Boolean invoke(QuickAccessItem quickAccessItem, QuickAccessItem quickAccessItem2) {
                            int i3 = 2 % 2;
                            int i4 = ColorUtils + 47;
                            ColorUtilsCompanion = i4 % 128;
                            int i5 = i4 % 2;
                            Boolean boolIsEnabledMessage = IsEnabledMessage(quickAccessItem, quickAccessItem2);
                            int i6 = ColorUtilsCompanion + 41;
                            ColorUtils = i6 % 128;
                            int i7 = i6 % 2;
                            return boolIsEnabledMessage;
                        }

                        static {
                            int i3 = IsEnabledMessage + 9;
                            FlutterError = i3 % 128;
                            int i4 = i3 % 2;
                        }
                    });
                    return;
                }
                Intrinsics.checkNotNullParameter(p0, "");
                QuickAccessAdapter quickAccessAdapter3 = this;
                QuickAccessAdapter quickAccessAdapter4 = quickAccessAdapter3;
                quickAccessAdapter3.FlutterError(quickAccessAdapter4, p1, p2, new Function2<QuickAccessItem, QuickAccessItem, Boolean>() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessAdapter$items$2$1
                    private static int ColorUtils = 0;
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError = 0;
                    private static int IsEnabledMessage = 1;

                    private static Boolean IsEnabledMessage(QuickAccessItem quickAccessItem, QuickAccessItem quickAccessItem2) {
                        int i3 = 2 % 2;
                        int i4 = ColorUtils + 11;
                        ColorUtilsCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        Intrinsics.checkNotNullParameter(quickAccessItem, "");
                        Intrinsics.checkNotNullParameter(quickAccessItem2, "");
                        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(quickAccessItem, quickAccessItem2));
                        int i6 = ColorUtilsCompanion + 37;
                        ColorUtils = i6 % 128;
                        int i7 = i6 % 2;
                        return boolValueOf;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Boolean invoke(QuickAccessItem quickAccessItem, QuickAccessItem quickAccessItem2) {
                        int i3 = 2 % 2;
                        int i4 = ColorUtils + 47;
                        ColorUtilsCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        Boolean boolIsEnabledMessage = IsEnabledMessage(quickAccessItem, quickAccessItem2);
                        int i6 = ColorUtilsCompanion + 41;
                        ColorUtils = i6 % 128;
                        int i7 = i6 % 2;
                        return boolIsEnabledMessage;
                    }

                    static {
                        int i3 = IsEnabledMessage + 9;
                        FlutterError = i3 % 128;
                        int i4 = i3 % 2;
                    }
                });
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
    }

    private QuickAccessViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        QuickAccessItemBinding quickAccessItemBindingIsEnabledMessage = QuickAccessItemBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(quickAccessItemBindingIsEnabledMessage, "");
        QuickAccessViewHolder quickAccessViewHolder = new QuickAccessViewHolder(quickAccessItemBindingIsEnabledMessage, this.FlutterError);
        int i2 = WakelockPlusApi + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 15 / 0;
        }
        return quickAccessViewHolder;
    }

    private void ColorUtils(QuickAccessViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.FlutterError(FlutterError().get(p1));
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.FlutterError(FlutterError().get(p1));
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError().size();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int size = FlutterError().size();
        int i3 = WakelockPlusApi + 71;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 45 / 0;
        }
        return size;
    }

    static {
        int i = FlutterError + 11;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private List<QuickAccessItem> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<QuickAccessItem> list = (List) this.ColorUtilsCompanion.getValue(this, ColorUtilsCompanion[0]);
        int i4 = WakelockPlusApi + 91;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends QuickAccessItem> list) {
        ReadWriteProperty readWriteProperty;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            readWriteProperty = this.ColorUtilsCompanion;
            kProperty = ColorUtilsCompanion[0];
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            readWriteProperty = this.ColorUtilsCompanion;
            kProperty = ColorUtilsCompanion[0];
        }
        readWriteProperty.setValue(this, kProperty, list);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessAdapter$QuickAccessViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/home/quickaccess/databinding/QuickAccessItemBinding;", "p0", "Lbr/com/xpinc/stock/home/quickaccess/presentation/view/OnQuickAccessItemClicked;", "p1", "<init>", "(Lbr/com/xpinc/stock/home/quickaccess/databinding/QuickAccessItemBinding;Lbr/com/xpinc/stock/home/quickaccess/presentation/view/OnQuickAccessItemClicked;)V", "Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccessItem;", "", "FlutterError", "(Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccessItem;)V", "", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;", "ColorUtils", "(Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccessItem;I)Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/quickaccess/databinding/QuickAccessItemBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/home/quickaccess/presentation/view/OnQuickAccessItemClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class QuickAccessViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final OnQuickAccessItemClicked FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final QuickAccessItemBinding ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QuickAccessViewHolder(QuickAccessItemBinding quickAccessItemBinding, OnQuickAccessItemClicked onQuickAccessItemClicked) {
            super(quickAccessItemBinding.FlutterError());
            Intrinsics.checkNotNullParameter(quickAccessItemBinding, "");
            Intrinsics.checkNotNullParameter(onQuickAccessItemClicked, "");
            this.ColorUtilsCompanion = quickAccessItemBinding;
            this.FlutterError = onQuickAccessItemClicked;
        }

        public final void FlutterError(final QuickAccessItem p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Context context = this.ColorUtilsCompanion.FlutterError.getContext();
            int identifier = context.getResources().getIdentifier(p0.getIconRef(), "drawable", context.getPackageName());
            SomaShortcutSM somaShortcutSM = this.ColorUtilsCompanion.FlutterError;
            somaShortcutSM.setShortcutSMVO(ColorUtils(p0, identifier));
            somaShortcutSM.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            this.ColorUtilsCompanion.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessAdapter$QuickAccessViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 89;
                    FlutterError = i3 % 128;
                    if (i3 % 2 == 0) {
                        QuickAccessAdapter.QuickAccessViewHolder.FlutterError(this.ColorUtils, p0, view);
                        throw null;
                    }
                    QuickAccessAdapter.QuickAccessViewHolder.FlutterError(this.ColorUtils, p0, view);
                    int i4 = FlutterError + 105;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 95 / 0;
                    }
                }
            });
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final void FlutterError(QuickAccessViewHolder quickAccessViewHolder, QuickAccessItem quickAccessItem) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(quickAccessViewHolder, "");
                Intrinsics.checkNotNullParameter(quickAccessItem, "");
                quickAccessViewHolder.FlutterError.FlutterError(quickAccessItem.getUrl(), quickAccessItem.getText());
            } else {
                Intrinsics.checkNotNullParameter(quickAccessViewHolder, "");
                Intrinsics.checkNotNullParameter(quickAccessItem, "");
                quickAccessViewHolder.FlutterError.FlutterError(quickAccessItem.getUrl(), quickAccessItem.getText());
                throw null;
            }
        }

        private static SomaShortcutSMVO ColorUtils(QuickAccessItem p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 71;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            if (p0.getTag() != null) {
                return new SomaShortcutSMVO.Badge(p0.getText(), p1, p0.getTag());
            }
            SomaShortcutSMVO.Normal normal = new SomaShortcutSMVO.Normal(p0.getText(), p1);
            int i4 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return normal;
        }

        private static /* synthetic */ void IsEnabledMessageCompanion(QuickAccessViewHolder quickAccessViewHolder, QuickAccessItem quickAccessItem, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                FlutterError(quickAccessViewHolder, quickAccessItem);
                Callback.onClick_exit();
                int i4 = IsEnabledMessage + 73;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void FlutterError(QuickAccessViewHolder quickAccessViewHolder, QuickAccessItem quickAccessItem, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion(quickAccessViewHolder, quickAccessItem, view);
            int i4 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }
}
