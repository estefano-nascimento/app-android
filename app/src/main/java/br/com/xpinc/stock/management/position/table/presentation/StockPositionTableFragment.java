package br.com.xpinc.stock.management.position.table.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.databinding.FragmentStockPositionTableBinding;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import br.com.xpinc.stock.management.position.table.domain.model.TableVO;
import br.com.xpinc.stock.management.position.table.presentation.adapter.XPTableViewAdapter;
import com.evrencoskun.tableview.TableView;
import com.evrencoskun.tableview.adapter.AbstractTableAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003R\u001b\u0010\u0018\u001a\u00020\u00148CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0016\u0010\u0012\u001a\u00020\u00198\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0016\u0010\u0015\u001a\u00020\u001b8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0013\u0010\u001c"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragmentViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragmentViewModel;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/management/databinding/FragmentStockPositionTableBinding;", "Lbr/com/xpinc/stock/management/databinding/FragmentStockPositionTableBinding;", "Lbr/com/xpinc/stock/management/position/table/presentation/adapter/XPTableViewAdapter;", "Lbr/com/xpinc/stock/management/position/table/presentation/adapter/XPTableViewAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionTableFragment extends BaseMvvmFragment {
    private static int ColorUtils = 0;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(StockPositionTableFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragmentViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private FragmentStockPositionTableBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private XPTableViewAdapter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtilsCompanion;

    public StockPositionTableFragment() {
        final StockPositionTableFragment stockPositionTableFragment = this;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockPositionTableFragmentViewModel.class), stockPositionTableFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragment$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 61;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stockPositionTableFragment.getFactory();
                int i4 = FlutterError + 53;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 17;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessage();
                }
                IsEnabledMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        int i = WakelockPlusApiCompanion + 111;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final StockPositionTableFragmentViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel = (StockPositionTableFragmentViewModel) this.ColorUtilsCompanion.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = ToggleMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionTableFragmentViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate(p0);
            getLifecycle().addObserver(IsEnabledMessageCompanion());
            FlutterError();
            int i3 = ToggleMessageCompanion + 85;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onCreate(p0);
        getLifecycle().addObserver(IsEnabledMessageCompanion());
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding = (FragmentStockPositionTableBinding) ContextExtensionKt.IsEnabledMessage(contextRequireContext, R.layout.ToggleMessage, p1, false);
        this.FlutterError = fragmentStockPositionTableBinding;
        if (fragmentStockPositionTableBinding == null) {
            int i2 = ToggleMessageCompanion + 33;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionTableBinding = null;
        }
        fragmentStockPositionTableBinding.setLifecycleOwner(this);
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding2 = this.FlutterError;
        if (fragmentStockPositionTableBinding2 == null) {
            int i3 = ColorUtils + 5;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 89 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            fragmentStockPositionTableBinding2 = null;
        }
        fragmentStockPositionTableBinding2.FlutterError(IsEnabledMessageCompanion());
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding3 = this.FlutterError;
        if (fragmentStockPositionTableBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionTableBinding3 = null;
        }
        View root = fragmentStockPositionTableBinding3.getRoot();
        int i5 = ToggleMessageCompanion + 27;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return root;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            IsEnabledMessage();
            int i3 = 2 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            IsEnabledMessage();
        }
        int i4 = ToggleMessageCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().IsEnabledMessageCompanion().observe(this, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockPositionTableFragment.ColorUtilsCompanion(this.ColorUtils, (TableVO) obj);
                int i5 = IsEnabledMessageCompanion + 117;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = ToggleMessageCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 61 / 0;
        }
    }

    private static final Unit FlutterError(StockPositionTableFragment stockPositionTableFragment, TableVO tableVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        ColorUtils = i2 % 128;
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionTableFragment, "");
            FragmentStockPositionTableBinding fragmentStockPositionTableBinding2 = stockPositionTableFragment.FlutterError;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockPositionTableFragment, "");
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding3 = stockPositionTableFragment.FlutterError;
        if (fragmentStockPositionTableBinding3 == null) {
            int i3 = ToggleMessageCompanion + 73;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentStockPositionTableBinding = fragmentStockPositionTableBinding3;
        }
        AbstractTableAdapter abstractTableAdapterIsEnabledMessageCompanion = fragmentStockPositionTableBinding.FlutterError.IsEnabledMessageCompanion();
        Intrinsics.checkNotNull(abstractTableAdapterIsEnabledMessageCompanion);
        abstractTableAdapterIsEnabledMessageCompanion.FlutterError(CollectionsKt.toList(tableVO.getColumnHeader()), CollectionsKt.toList(tableVO.getRowHeader()), CollectionsKt.toList(tableVO.getCell()));
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        StockPositionTableFragmentViewModel stockPositionTableFragmentViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        this.IsEnabledMessageCompanion = new XPTableViewAdapter(stockPositionTableFragmentViewModelIsEnabledMessageCompanion, contextRequireContext);
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding = this.FlutterError;
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding2 = null;
        if (fragmentStockPositionTableBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionTableBinding = null;
        }
        TableView tableView = fragmentStockPositionTableBinding.FlutterError;
        XPTableViewAdapter xPTableViewAdapter = this.IsEnabledMessageCompanion;
        if (xPTableViewAdapter == null) {
            int i2 = ColorUtils + 113;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            xPTableViewAdapter = null;
        }
        tableView.setAdapter(xPTableViewAdapter);
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding3 = this.FlutterError;
        if (fragmentStockPositionTableBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionTableBinding3 = null;
        }
        fragmentStockPositionTableBinding3.FlutterError.setRowHeaderWidth(320);
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding4 = this.FlutterError;
        if (fragmentStockPositionTableBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionTableBinding4 = null;
        }
        fragmentStockPositionTableBinding4.FlutterError.setShowHorizontalSeparators(false);
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding5 = this.FlutterError;
        if (fragmentStockPositionTableBinding5 == null) {
            int i4 = ToggleMessageCompanion + 83;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionTableBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionTableBinding5 = null;
        }
        fragmentStockPositionTableBinding5.FlutterError.setShowVerticalSeparators(false);
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding6 = this.FlutterError;
        if (fragmentStockPositionTableBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionTableBinding6 = null;
        }
        CellRecyclerView cellRecyclerViewWakelockPlusApiCompanion = fragmentStockPositionTableBinding6.FlutterError.WakelockPlusApiCompanion();
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding7 = this.FlutterError;
        if (fragmentStockPositionTableBinding7 == null) {
            int i5 = ColorUtils + 31;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionTableBinding7 = null;
        }
        cellRecyclerViewWakelockPlusApiCompanion.removeItemDecoration(fragmentStockPositionTableBinding7.FlutterError.WakelockPlusApiCompanion().getItemDecorationAt(0));
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding8 = this.FlutterError;
        if (fragmentStockPositionTableBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ToggleMessageCompanion + 1;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            fragmentStockPositionTableBinding8 = null;
        }
        CellRecyclerView cellRecyclerViewColorUtilsCompanion = fragmentStockPositionTableBinding8.FlutterError.ColorUtilsCompanion();
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding9 = this.FlutterError;
        if (fragmentStockPositionTableBinding9 == null) {
            int i8 = ColorUtils + 53;
            ToggleMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionTableBinding9 = null;
        }
        cellRecyclerViewColorUtilsCompanion.removeItemDecoration(fragmentStockPositionTableBinding9.FlutterError.ColorUtilsCompanion().getItemDecorationAt(0));
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding10 = this.FlutterError;
        if (fragmentStockPositionTableBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionTableBinding10 = null;
        }
        CellRecyclerView cellRecyclerViewColorUtils = fragmentStockPositionTableBinding10.FlutterError.ColorUtils();
        FragmentStockPositionTableBinding fragmentStockPositionTableBinding11 = this.FlutterError;
        if (fragmentStockPositionTableBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentStockPositionTableBinding2 = fragmentStockPositionTableBinding11;
        }
        cellRecyclerViewColorUtils.removeItemDecoration(fragmentStockPositionTableBinding2.FlutterError.ColorUtils().getItemDecorationAt(0));
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragment$Companion;", "", "<init>", "()V", "", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "p0", "Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragment;", "FlutterError", "(Ljava/util/List;)Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public static StockPositionTableFragment FlutterError(List<? extends StockPositionTypeColumnEnum> p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StockPositionTableFragment stockPositionTableFragment = new StockPositionTableFragment();
            Bundle bundle = new Bundle();
            List<? extends StockPositionTypeColumnEnum> list = p0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i2 = ColorUtils + 53;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                arrayList.add(((StockPositionTypeColumnEnum) it.next()).name());
            }
            bundle.putStringArrayList("ARRAY_COLUMN", new ArrayList<>(arrayList));
            stockPositionTableFragment.setArguments(bundle);
            int i4 = ColorUtilsCompanion + 25;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return stockPositionTableFragment;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockPositionTableFragment stockPositionTableFragment, TableVO tableVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockPositionTableFragment, tableVO);
        int i4 = ColorUtils + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }
}
