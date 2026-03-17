package br.com.xpinc.stock.home.automatedwallet.presentation.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.home.automatedwallet.data.model.AutomatedWalletItem;
import br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletItemBinding;
import br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletAdapter;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.cards.SomaCardService;
import com.xpinc.soma.cards.services.vo.SomaCardServiceVO;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001aB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R7\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148W@WX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletAdapter$AutomatedWalletViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletItem;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/OnAutomatedWalletItemClicked;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/OnAutomatedWalletItemClicked;)V", "Landroid/view/ViewGroup;", "", "p1", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletAdapter$AutomatedWalletViewHolder;", "", "(Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletAdapter$AutomatedWalletViewHolder;I)V", "getItemCount", "()I", "ColorUtils", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/OnAutomatedWalletItemClicked;", "", "Lkotlin/properties/ReadWriteProperty;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "ColorUtilsCompanion", "(Ljava/util/List;)V", "AutomatedWalletViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AutomatedWalletAdapter extends RecyclerView.Adapter<AutomatedWalletViewHolder> implements DiffUtilDelegate<AutomatedWalletItem> {
    private static int ColorUtilsCompanion = 0;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutomatedWalletAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final OnAutomatedWalletItemClicked FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ReadWriteProperty ColorUtils;

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        DiffUtilDelegate.DefaultImpls.IsEnabledMessage(adapter, list, list2, function2);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((AutomatedWalletViewHolder) viewHolder, i);
        if (i4 == 0) {
            int i5 = 40 / 0;
        }
        int i6 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 65;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        AutomatedWalletViewHolder automatedWalletViewHolderFlutterError = FlutterError(viewGroup);
        int i5 = WakelockPlusApiCompanion + 45;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return automatedWalletViewHolderFlutterError;
    }

    public AutomatedWalletAdapter(OnAutomatedWalletItemClicked onAutomatedWalletItemClicked) {
        Intrinsics.checkNotNullParameter(onAutomatedWalletItemClicked, "");
        this.FlutterError = onAutomatedWalletItemClicked;
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.ColorUtils = new ObservableProperty<List<? extends AutomatedWalletItem>>(listEmptyList) { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletAdapter$special$$inlined$observable$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends AutomatedWalletItem> p1, List<? extends AutomatedWalletItem> p2) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 123;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    AutomatedWalletAdapter automatedWalletAdapter = this;
                    AutomatedWalletAdapter automatedWalletAdapter2 = automatedWalletAdapter;
                    automatedWalletAdapter.FlutterError(automatedWalletAdapter2, p1, p2, new Function2<AutomatedWalletItem, AutomatedWalletItem, Boolean>() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletAdapter$items$2$1
                        private static int ColorUtils = 1;
                        private static int ColorUtilsCompanion = 0;
                        private static int FlutterError = 1;
                        private static int IsEnabledMessageCompanion;

                        private static Boolean ColorUtils(AutomatedWalletItem automatedWalletItem, AutomatedWalletItem automatedWalletItem2) {
                            int i3 = 2 % 2;
                            int i4 = ColorUtils + 17;
                            IsEnabledMessageCompanion = i4 % 128;
                            int i5 = i4 % 2;
                            Intrinsics.checkNotNullParameter(automatedWalletItem, "");
                            Intrinsics.checkNotNullParameter(automatedWalletItem2, "");
                            Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(automatedWalletItem, automatedWalletItem2));
                            int i6 = IsEnabledMessageCompanion + 23;
                            ColorUtils = i6 % 128;
                            int i7 = i6 % 2;
                            return boolValueOf;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Boolean invoke(AutomatedWalletItem automatedWalletItem, AutomatedWalletItem automatedWalletItem2) {
                            int i3 = 2 % 2;
                            int i4 = IsEnabledMessageCompanion + 97;
                            ColorUtils = i4 % 128;
                            AutomatedWalletItem automatedWalletItem3 = automatedWalletItem;
                            AutomatedWalletItem automatedWalletItem4 = automatedWalletItem2;
                            if (i4 % 2 != 0) {
                                return ColorUtils(automatedWalletItem3, automatedWalletItem4);
                            }
                            ColorUtils(automatedWalletItem3, automatedWalletItem4);
                            throw null;
                        }

                        static {
                            int i3 = FlutterError + 85;
                            ColorUtilsCompanion = i3 % 128;
                            int i4 = i3 % 2;
                        }
                    });
                    int i3 = 22 / 0;
                } else {
                    Intrinsics.checkNotNullParameter(p0, "");
                    AutomatedWalletAdapter automatedWalletAdapter3 = this;
                    AutomatedWalletAdapter automatedWalletAdapter4 = automatedWalletAdapter3;
                    automatedWalletAdapter3.FlutterError(automatedWalletAdapter4, p1, p2, new Function2<AutomatedWalletItem, AutomatedWalletItem, Boolean>() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletAdapter$items$2$1
                        private static int ColorUtils = 1;
                        private static int ColorUtilsCompanion = 0;
                        private static int FlutterError = 1;
                        private static int IsEnabledMessageCompanion;

                        private static Boolean ColorUtils(AutomatedWalletItem automatedWalletItem, AutomatedWalletItem automatedWalletItem2) {
                            int i32 = 2 % 2;
                            int i4 = ColorUtils + 17;
                            IsEnabledMessageCompanion = i4 % 128;
                            int i5 = i4 % 2;
                            Intrinsics.checkNotNullParameter(automatedWalletItem, "");
                            Intrinsics.checkNotNullParameter(automatedWalletItem2, "");
                            Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(automatedWalletItem, automatedWalletItem2));
                            int i6 = IsEnabledMessageCompanion + 23;
                            ColorUtils = i6 % 128;
                            int i7 = i6 % 2;
                            return boolValueOf;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Boolean invoke(AutomatedWalletItem automatedWalletItem, AutomatedWalletItem automatedWalletItem2) {
                            int i32 = 2 % 2;
                            int i4 = IsEnabledMessageCompanion + 97;
                            ColorUtils = i4 % 128;
                            AutomatedWalletItem automatedWalletItem3 = automatedWalletItem;
                            AutomatedWalletItem automatedWalletItem4 = automatedWalletItem2;
                            if (i4 % 2 != 0) {
                                return ColorUtils(automatedWalletItem3, automatedWalletItem4);
                            }
                            ColorUtils(automatedWalletItem3, automatedWalletItem4);
                            throw null;
                        }

                        static {
                            int i32 = FlutterError + 85;
                            ColorUtilsCompanion = i32 % 128;
                            int i4 = i32 % 2;
                        }
                    });
                }
                int i4 = IsEnabledMessageCompanion + 41;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
    }

    private AutomatedWalletViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        AutomatedWalletItemBinding automatedWalletItemBindingIsEnabledMessage = AutomatedWalletItemBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(automatedWalletItemBindingIsEnabledMessage, "");
        AutomatedWalletViewHolder automatedWalletViewHolder = new AutomatedWalletViewHolder(automatedWalletItemBindingIsEnabledMessage, this.FlutterError);
        int i2 = WakelockPlusApiCompanion + 49;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return automatedWalletViewHolder;
        }
        throw null;
    }

    private void FlutterError(AutomatedWalletViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtils(IsEnabledMessageCompanion().get(p1));
        int i4 = WakelockPlusApiCompanion + 23;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        List<AutomatedWalletItem> listIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            return listIsEnabledMessageCompanion.size();
        }
        listIsEnabledMessageCompanion.size();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private List<AutomatedWalletItem> IsEnabledMessageCompanion() {
        ReadWriteProperty readWriteProperty;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            readWriteProperty = this.ColorUtils;
            kProperty = IsEnabledMessage[1];
        } else {
            readWriteProperty = this.ColorUtils;
            kProperty = IsEnabledMessage[0];
        }
        return (List) readWriteProperty.getValue(this, kProperty);
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends AutomatedWalletItem> list) {
        ReadWriteProperty readWriteProperty;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            readWriteProperty = this.ColorUtils;
            kProperty = IsEnabledMessage[0];
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            readWriteProperty = this.ColorUtils;
            kProperty = IsEnabledMessage[0];
        }
        readWriteProperty.setValue(this, kProperty, list);
        int i3 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletAdapter$AutomatedWalletViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/home/automatedwallet/databinding/AutomatedWalletItemBinding;", "p0", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/OnAutomatedWalletItemClicked;", "p1", "<init>", "(Lbr/com/xpinc/stock/home/automatedwallet/databinding/AutomatedWalletItemBinding;Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/OnAutomatedWalletItemClicked;)V", "Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletItem;", "", "ColorUtils", "(Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletItem;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/home/automatedwallet/databinding/AutomatedWalletItemBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/OnAutomatedWalletItemClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AutomatedWalletViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final AutomatedWalletItemBinding ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final OnAutomatedWalletItemClicked ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AutomatedWalletViewHolder(AutomatedWalletItemBinding automatedWalletItemBinding, OnAutomatedWalletItemClicked onAutomatedWalletItemClicked) {
            super(automatedWalletItemBinding.ColorUtilsCompanion());
            Intrinsics.checkNotNullParameter(automatedWalletItemBinding, "");
            Intrinsics.checkNotNullParameter(onAutomatedWalletItemClicked, "");
            this.ColorUtils = automatedWalletItemBinding;
            this.ColorUtilsCompanion = onAutomatedWalletItemClicked;
        }

        private static final void FlutterError(AutomatedWalletViewHolder automatedWalletViewHolder, AutomatedWalletItem automatedWalletItem) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(automatedWalletViewHolder, "");
                Intrinsics.checkNotNullParameter(automatedWalletItem, "");
                automatedWalletViewHolder.ColorUtilsCompanion.ColorUtilsCompanion(automatedWalletItem.getUrl(), automatedWalletItem.getTitle());
                int i3 = 47 / 0;
            } else {
                Intrinsics.checkNotNullParameter(automatedWalletViewHolder, "");
                Intrinsics.checkNotNullParameter(automatedWalletItem, "");
                automatedWalletViewHolder.ColorUtilsCompanion.ColorUtilsCompanion(automatedWalletItem.getUrl(), automatedWalletItem.getTitle());
            }
            int i4 = ColorUtils + 15;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public final void ColorUtils(final AutomatedWalletItem p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaCardService somaCardService = this.ColorUtils.FlutterError;
            String tag = p0.getTag();
            somaCardService.setContent(new SomaCardServiceVO(p0.getTitle(), p0.getText(), tag, null, p0.getIconRef(), null, null, 96, null));
            somaCardService.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            this.ColorUtils.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletAdapter$AutomatedWalletViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 85;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        AutomatedWalletAdapter.AutomatedWalletViewHolder.ColorUtils(this.FlutterError, p0, view);
                        int i4 = 23 / 0;
                    } else {
                        AutomatedWalletAdapter.AutomatedWalletViewHolder.ColorUtils(this.FlutterError, p0, view);
                    }
                    int i5 = IsEnabledMessage + 27;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            int i2 = ColorUtils + 11;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 86 / 0;
            }
        }

        private static /* synthetic */ void IsEnabledMessage(AutomatedWalletViewHolder automatedWalletViewHolder, AutomatedWalletItem automatedWalletItem, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 97;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    FlutterError(automatedWalletViewHolder, automatedWalletItem);
                    Callback.onClick_exit();
                    int i4 = 57 / 0;
                } else {
                    FlutterError(automatedWalletViewHolder, automatedWalletItem);
                    Callback.onClick_exit();
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void ColorUtils(AutomatedWalletViewHolder automatedWalletViewHolder, AutomatedWalletItem automatedWalletItem, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage(automatedWalletViewHolder, automatedWalletItem, view);
            if (i3 == 0) {
                throw null;
            }
        }
    }
}
