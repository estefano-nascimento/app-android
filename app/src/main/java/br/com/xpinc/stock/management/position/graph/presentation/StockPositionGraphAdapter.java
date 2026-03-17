package br.com.xpinc.stock.management.position.graph.presentation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding;
import br.com.xpinc.stock.management.databinding.ItemPositionGraphHeaderBinding;
import br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph;
import br.com.xpinc.stock.management.position.graph.domain.model.StockPositionMaxMinGraph;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.gms.internal.location.zzct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.extensions.LayoutContainer;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*+)B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001d\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010!R\u0016\u0010\u000f\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010$\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010(\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010'"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "p0", "", "Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionGraph;", "p1", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "", "Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;", "", "p2", "", "IsEnabledMessage", "(Ljava/util/List;Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;Z)V", "", "getItemCount", "()I", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Landroid/content/Context;", "FlutterError", "ColorUtilsCompanion", "Ljava/util/List;", "ColorUtils", "", CoreConstants.Wrapper.Type.FLUTTER, "Messages_gKt", "I", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "ToggleMessage", "Z", "WakelockPlusApiCompanion", "Companion", "ItemViewHolder", "HeaderViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionGraphAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<StockPositionGraph> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Context FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int ToggleMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i4;
        int i9 = (~i6) | i8;
        int i10 = ~(i6 | i8);
        int i11 = i4 + i2 + i3 + ((-714989572) * i5) + (1142003473 * i);
        int i12 = i11 * i11;
        int i13 = (i4 * (-1158907614)) + 1427560840 + (i2 * (-1158905656)) + (i7 * 979) + (i9 * (-979)) + (i10 * 979) + ((-1158906635) * i3) + (1387703340 * i5) + (1202573125 * i) + (i12 * (-451215360));
        if ((((-190873766) * i4) - 1983905792) + (1136689320 * i2) + (i7 * (-1483702105)) + (1483702105 * i9) + ((-1483702105) * i10) + ((-1674575872) * i3) + ((-1891631104) * i5) + ((-1355808768) * i) + ((-1882259456) * i12) + (i13 * i13 * (-310837248)) != 1) {
            return IsEnabledMessage(objArr);
        }
        StockPositionGraphAdapter stockPositionGraphAdapter = (StockPositionGraphAdapter) objArr[0];
        List list = (List) objArr[1];
        StockPositionMaxMinGraph stockPositionMaxMinGraph = (StockPositionMaxMinGraph) objArr[2];
        boolean zBooleanValue = ((Boolean) objArr[3]).booleanValue();
        int i14 = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(stockPositionMaxMinGraph, "");
        stockPositionGraphAdapter.ColorUtilsCompanion = (float) stockPositionMaxMinGraph.getMaxValue();
        stockPositionGraphAdapter.IsEnabledMessage = (float) stockPositionMaxMinGraph.getMinValue();
        stockPositionGraphAdapter.ColorUtils.clear();
        stockPositionGraphAdapter.ColorUtils.add(new StockPositionGraph(null, null, null, null, null, false, 2, null, null, 447, null));
        stockPositionGraphAdapter.ColorUtils.addAll(list);
        stockPositionGraphAdapter.WakelockPlusApiCompanion = zBooleanValue;
        stockPositionGraphAdapter.notifyDataSetChanged();
        int i15 = WakelockPlusApiCompanion + 41;
        WakelockPlusApiCodec = i15 % 128;
        int i16 = i15 % 2;
        return null;
    }

    public static final /* synthetic */ float ColorUtils(StockPositionGraphAdapter stockPositionGraphAdapter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 105;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        float f = stockPositionGraphAdapter.ColorUtilsCompanion;
        int i5 = i2 + 63;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        throw null;
    }

    public static final /* synthetic */ int ColorUtilsCompanion(StockPositionGraphAdapter stockPositionGraphAdapter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        int i5 = stockPositionGraphAdapter.IsEnabledMessageCompanion;
        int i6 = i3 + 115;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static final /* synthetic */ int FlutterError(StockPositionGraphAdapter stockPositionGraphAdapter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 25;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        int i5 = stockPositionGraphAdapter.ToggleMessage;
        int i6 = i3 + 49;
        WakelockPlusApiCodec = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockPositionGraphAdapter stockPositionGraphAdapter = (StockPositionGraphAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 83;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Context context = stockPositionGraphAdapter.FlutterError;
        int i5 = i2 + 97;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 17 / 0;
        }
        return context;
    }

    public static final /* synthetic */ float IsEnabledMessageCompanion(StockPositionGraphAdapter stockPositionGraphAdapter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        float f = stockPositionGraphAdapter.IsEnabledMessage;
        if (i3 == 0) {
            return f;
        }
        throw null;
    }

    public /* synthetic */ StockPositionGraphAdapter(Context context, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            list = new ArrayList();
            int i2 = WakelockPlusApiCompanion + 123;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        }
        this(context, list);
    }

    private StockPositionGraphAdapter(Context context, List<StockPositionGraph> list) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.FlutterError = context;
        this.ColorUtils = list;
        this.IsEnabledMessageCompanion = ContextCompat.getColor(context, R.color.FlutterError);
        this.ToggleMessage = ContextCompat.getColor(context, R.color.IsEnabledMessageCompanion);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtils.size();
        int i4 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int viewType = this.ColorUtils.get(p0).getViewType();
        int i4 = WakelockPlusApiCompanion + 11;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return viewType;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == 1) {
            ItemPositionGraphBinding itemPositionGraphBindingColorUtilsCompanion = ItemPositionGraphBinding.ColorUtilsCompanion(LayoutInflater.from(p0.getContext()), p0);
            Intrinsics.checkNotNullExpressionValue(itemPositionGraphBindingColorUtilsCompanion, "");
            return new ItemViewHolder(this, itemPositionGraphBindingColorUtilsCompanion);
        }
        ItemPositionGraphHeaderBinding itemPositionGraphHeaderBindingIsEnabledMessage = ItemPositionGraphHeaderBinding.IsEnabledMessage(LayoutInflater.from(p0.getContext()), p0);
        Intrinsics.checkNotNullExpressionValue(itemPositionGraphHeaderBindingIsEnabledMessage, "");
        HeaderViewHolder headerViewHolder = new HeaderViewHolder(this, itemPositionGraphHeaderBindingIsEnabledMessage);
        int i4 = WakelockPlusApiCompanion + 121;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return headerViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockPositionGraph stockPositionGraph = this.ColorUtils.get(p1);
        if (p0 instanceof HeaderViewHolder) {
            int i2 = WakelockPlusApiCodec + 79;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            ((HeaderViewHolder) p0).IsEnabledMessage(this.WakelockPlusApiCompanion);
            return;
        }
        if (p0 instanceof ItemViewHolder) {
            int i4 = WakelockPlusApiCompanion + 35;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            ((ItemViewHolder) p0).IsEnabledMessageCompanion(stockPositionGraph);
            if (i5 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\t\u0010\fR\u0011\u0010\t\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkotlinx/android/extensions/LayoutContainer;", "Lbr/com/xpinc/stock/management/databinding/ItemPositionGraphBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphAdapter;Lbr/com/xpinc/stock/management/databinding/ItemPositionGraphBinding;)V", "Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionGraph;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionGraph;)V", "", "(Ljava/lang/String;)V", "ColorUtils", "Lbr/com/xpinc/stock/management/databinding/ItemPositionGraphBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ItemViewHolder extends RecyclerView.ViewHolder implements LayoutContainer {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final ItemPositionGraphBinding IsEnabledMessageCompanion;
        final /* synthetic */ StockPositionGraphAdapter FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(StockPositionGraphAdapter stockPositionGraphAdapter, ItemPositionGraphBinding itemPositionGraphBinding) {
            super(itemPositionGraphBinding.FlutterError());
            Intrinsics.checkNotNullParameter(itemPositionGraphBinding, "");
            this.FlutterError = stockPositionGraphAdapter;
            this.IsEnabledMessageCompanion = itemPositionGraphBinding;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0024 A[PHI: r4
          0x0024: PHI (r4v10 java.lang.Double) = (r4v9 java.lang.Double), (r4v14 java.lang.Double) binds: [B:10:0x0022, B:7:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void IsEnabledMessageCompanion(br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph r20) {
            /*
                Method dump skipped, instruction units count: 550
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphAdapter.ItemViewHolder.IsEnabledMessageCompanion(br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph):void");
        }

        private final void IsEnabledMessageCompanion(String p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                this.IsEnabledMessageCompanion.WakelockPlusApi.setTextColor(ViewExtensionsKt.FlutterError((Context) StockPositionGraphAdapter.FlutterError(zzct.ColorUtils(), -910496339, new Object[]{this.FlutterError}, zzct.ColorUtils(), 910496339, zzct.ColorUtils(), zzct.ColorUtils()), android.R.attr.textColorPrimary));
                this.IsEnabledMessageCompanion.WakelockPlusApi.setText(p0);
                return;
            }
            this.IsEnabledMessageCompanion.WakelockPlusApi.setTextColor(ViewExtensionsKt.FlutterError((Context) StockPositionGraphAdapter.FlutterError(zzct.ColorUtils(), -910496339, new Object[]{this.FlutterError}, zzct.ColorUtils(), 910496339, zzct.ColorUtils(), zzct.ColorUtils()), android.R.attr.textColorPrimary));
            this.IsEnabledMessageCompanion.WakelockPlusApi.setText(p0);
            int i3 = 68 / 0;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            static {
                int[] iArr = new int[AveragePriceStatusEnum.values().length];
                try {
                    iArr[AveragePriceStatusEnum.UNDEFINED.ordinal()] = 1;
                } catch (Exception e) {
                    throw e;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AveragePriceStatusEnum.PROCESSED.ordinal()] = 2;
                    int i = ColorUtils + 9;
                    IsEnabledMessageCompanion = i % 128;
                    int i2 = i % 2;
                    int i3 = 2 % 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int i4 = IsEnabledMessageCompanion + 69;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphAdapter$HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkotlinx/android/extensions/LayoutContainer;", "Lbr/com/xpinc/stock/management/databinding/ItemPositionGraphHeaderBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphAdapter;Lbr/com/xpinc/stock/management/databinding/ItemPositionGraphHeaderBinding;)V", "", "", "IsEnabledMessage", "(Z)V", "ColorUtils", "Lbr/com/xpinc/stock/management/databinding/ItemPositionGraphHeaderBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class HeaderViewHolder extends RecyclerView.ViewHolder implements LayoutContainer {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final ItemPositionGraphHeaderBinding ColorUtils;
        final /* synthetic */ StockPositionGraphAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderViewHolder(StockPositionGraphAdapter stockPositionGraphAdapter, ItemPositionGraphHeaderBinding itemPositionGraphHeaderBinding) {
            super(itemPositionGraphHeaderBinding.ColorUtils());
            Intrinsics.checkNotNullParameter(itemPositionGraphHeaderBinding, "");
            this.IsEnabledMessageCompanion = stockPositionGraphAdapter;
            this.ColorUtils = itemPositionGraphHeaderBinding;
        }

        public final void IsEnabledMessage(boolean p0) {
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError + 65;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            View view = this.ColorUtils.ColorUtils;
            if (p0) {
                int i5 = FlutterError + 51;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
            int i7 = FlutterError + 91;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void IsEnabledMessage(List<StockPositionGraph> p0, StockPositionMaxMinGraph p1, boolean p2) {
        FlutterError(zzct.ColorUtils(), -2023031320, new Object[]{this, p0, p1, Boolean.valueOf(p2)}, zzct.ColorUtils(), 2023031321, zzct.ColorUtils(), zzct.ColorUtils());
    }

    public static final /* synthetic */ Context IsEnabledMessage(StockPositionGraphAdapter stockPositionGraphAdapter) {
        return (Context) FlutterError(zzct.ColorUtils(), -910496339, new Object[]{stockPositionGraphAdapter}, zzct.ColorUtils(), 910496339, zzct.ColorUtils(), zzct.ColorUtils());
    }

    static {
        int i = ToggleMessage + 1;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }
}
