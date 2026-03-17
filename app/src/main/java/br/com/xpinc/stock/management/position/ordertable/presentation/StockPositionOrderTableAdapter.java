package br.com.xpinc.stock.management.position.ordertable.presentation;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xpinc.stock.management.databinding.ViewPositionOrdertableItemBinding;
import br.com.xpinc.stock.management.position.ordertable.domain.model.OrderTableItems;
import br.com.xpinc.stock.widget.xpviewcomponents.ItemTouchHelperListener;
import com.xpinc.soma.toggles.SomaCheckBox;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001eB#\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u00122\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0015\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/OrdinationViewHolder;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/ItemTouchHelperListener;", "Landroidx/lifecycle/MutableLiveData;", "", "Lbr/com/xpinc/stock/management/position/ordertable/domain/model/OrderTableItems;", "p0", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderAction;", "p1", "<init>", "(Landroidx/lifecycle/MutableLiveData;Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderAction;)V", "Landroid/view/ViewGroup;", "", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/management/position/ordertable/presentation/OrdinationViewHolder;", "getItemCount", "()I", "", "ColorUtils", "(Lbr/com/xpinc/stock/management/position/ordertable/presentation/OrdinationViewHolder;I)V", "IsEnabledMessage", "(II)V", "FlutterError", "(Ljava/util/List;)V", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderAction;", "IsEnabledMessageCompanion", "Ljava/util/List;", "I", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionOrderTableAdapter extends RecyclerView.Adapter<OrdinationViewHolder> implements ItemTouchHelperListener {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final MutableLiveData<List<OrderTableItems>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockPositionOrderAction IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private List<OrderTableItems> FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 3;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((OrdinationViewHolder) viewHolder, i);
        int i5 = WakelockPlusApiCompanion + 109;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        OrdinationViewHolder ordinationViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = WakelockPlusApiCompanion + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return ordinationViewHolderColorUtilsCompanion;
        }
        throw null;
    }

    public StockPositionOrderTableAdapter(MutableLiveData<List<OrderTableItems>> mutableLiveData, StockPositionOrderAction stockPositionOrderAction) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        Intrinsics.checkNotNullParameter(stockPositionOrderAction, "");
        this.ColorUtilsCompanion = mutableLiveData;
        this.IsEnabledMessageCompanion = stockPositionOrderAction;
        this.FlutterError = new ArrayList();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static OrdinationViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ViewPositionOrdertableItemBinding viewPositionOrdertableItemBindingFlutterError = ViewPositionOrdertableItemBinding.FlutterError(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewPositionOrdertableItemBindingFlutterError, "");
        OrdinationViewHolder ordinationViewHolder = new OrdinationViewHolder(viewPositionOrdertableItemBindingFlutterError);
        int i2 = ColorUtils + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return ordinationViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int size = this.FlutterError.size();
        int i4 = WakelockPlusApiCompanion + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return size;
    }

    private void ColorUtils(OrdinationViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final OrderTableItems orderTableItems = this.FlutterError.get(p1);
        SomaCheckBox somaCheckBox = p0.IsEnabledMessageCompanion().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaCheckBox, "");
        somaCheckBox.setOnCheckedChangeListener(null);
        p0.IsEnabledMessageCompanion().ColorUtils.setText(orderTableItems.getTitle());
        somaCheckBox.setChecked(orderTableItems.isChecked());
        somaCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableAdapter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 45;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionOrderTableAdapter.IsEnabledMessageCompanion(this.ColorUtils, orderTableItems, z);
                    throw null;
                }
                StockPositionOrderTableAdapter.IsEnabledMessageCompanion(this.ColorUtils, orderTableItems, z);
                int i4 = IsEnabledMessageCompanion + 47;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = ColorUtils + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtils(br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableAdapter r4, br.com.xpinc.stock.management.position.ordertable.domain.model.OrderTableItems r5, boolean r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableAdapter.WakelockPlusApiCompanion
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableAdapter.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L4e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r1 = 1
            if (r6 == r1) goto L1f
            int r2 = r4.IsEnabledMessage
            int r2 = r2 - r1
            r4.IsEnabledMessage = r2
            goto L33
        L1f:
            int r2 = br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableAdapter.ColorUtils
            int r2 = r2 + 57
            int r3 = r2 % 128
            br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableAdapter.WakelockPlusApiCompanion = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L2e
            int r2 = r4.IsEnabledMessage
            int r2 = r2 % r1
            goto L31
        L2e:
            int r2 = r4.IsEnabledMessage
            int r2 = r2 + r1
        L31:
            r4.IsEnabledMessage = r2
        L33:
            r5.setChecked(r6)
            br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderAction r5 = r4.IsEnabledMessageCompanion
            int r4 = r4.IsEnabledMessage
            r6 = 3
            r2 = 0
            if (r4 < r6) goto L49
            int r4 = br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableAdapter.ColorUtils
            int r4 = r4 + 81
            int r6 = r4 % 128
            br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableAdapter.WakelockPlusApiCompanion = r6
            int r4 = r4 % r0
            if (r4 != 0) goto L4a
        L49:
            r1 = r2
        L4a:
            r5.IsEnabledMessage(r1)
            return
        L4e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r4 = 0
            r4.hashCode()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableAdapter.ColorUtils(br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableAdapter, br.com.xpinc.stock.management.position.ordertable.domain.model.OrderTableItems, boolean):void");
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.ItemTouchHelperListener
    public final void IsEnabledMessage(int p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Collections.swap(this.FlutterError, p0, p1);
        this.ColorUtilsCompanion.setValue(this.FlutterError);
        notifyItemMoved(p0, p1);
        int i4 = WakelockPlusApiCompanion + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(List<OrderTableItems> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0;
        this.ColorUtilsCompanion.setValue(p0);
        List<OrderTableItems> list = this.FlutterError;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                this.IsEnabledMessage = arrayList.size();
                notifyDataSetChanged();
                int i2 = WakelockPlusApiCompanion + 77;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
            int i3 = ColorUtils + 1;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                ((OrderTableItems) it.next()).isChecked();
                obj.hashCode();
                throw null;
            }
            Object next = it.next();
            if (((OrderTableItems) next).isChecked()) {
                arrayList.add(next);
            }
        }
    }

    static {
        int i = ToggleMessage + 113;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(StockPositionOrderTableAdapter stockPositionOrderTableAdapter, OrderTableItems orderTableItems, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(stockPositionOrderTableAdapter, orderTableItems, z);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
