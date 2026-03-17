package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.databinding.FragmentWatchlistsBottomSheetListButtonBinding;
import br.com.xpinc.stock.analysis.databinding.ViewWatchlistsBottomSheetBinding;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.internal.location.zzct;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001e\u001fB=\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R0\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@GX\u0087\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\"\u0004\b\u0015\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter$WatchlistBottomSheetViewHolder;", "", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "p0", "Lkotlin/Function1;", "", "p1", "Lkotlin/Function0;", "p2", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;I)Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter$WatchlistBottomSheetViewHolder;", "getItemCount", "()I", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter$WatchlistBottomSheetViewHolder;I)V", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function0;", "FlutterError", "IsEnabledMessage", "Ljava/util/List;", "(Ljava/util/List;)V", "Companion", "WatchlistBottomSheetViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistBottomSheetAdapter extends RecyclerView.Adapter<WatchlistBottomSheetViewHolder> {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<WatchlistVO, Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private List<WatchlistVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<Unit> FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = i7 | i3;
        int i9 = (~i8) | (~(i7 | i6));
        int i10 = (~((~i6) | i7 | (~i3))) | (~(i4 | i3));
        int i11 = i4 + i3 + i + ((-540997959) * i5) + (162607451 * i2);
        int i12 = i11 * i11;
        int i13 = ((-612843245) * i4) + 1723858944 + (1667710703 * i3) + (i9 * (-1007206674)) + (1007206674 * i8) + ((-1007206674) * i10) + ((-1620049920) * i) + ((-672137216) * i5) + (483393536 * i2) + (377683968 * i12);
        int i14 = (i4 * 228155117) + 240245784 + (i3 * 228155665) + (i9 * 274) + (i8 * (-274)) + (i10 * 274) + (i * 228155391) + (i5 * (-329950905)) + (i2 * (-2026639707)) + (i12 * 159186944);
        int i15 = i13 + (i14 * i14 * (-1451425792));
        int i16 = 1;
        if (i15 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i15 != 2) {
            WatchlistBottomSheetAdapter watchlistBottomSheetAdapter = (WatchlistBottomSheetAdapter) objArr[0];
            int i17 = 2 % 2;
            int i18 = ColorUtils + 105;
            FlutterError = i18 % 128;
            return Integer.valueOf(i18 % 2 != 0 ? watchlistBottomSheetAdapter.ColorUtilsCompanion.size() << 1 : 1 + watchlistBottomSheetAdapter.ColorUtilsCompanion.size());
        }
        WatchlistBottomSheetAdapter watchlistBottomSheetAdapter2 = (WatchlistBottomSheetAdapter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i19 = 2 % 2;
        if (iIntValue == watchlistBottomSheetAdapter2.ColorUtilsCompanion.size()) {
            int i20 = FlutterError + 113;
            int i21 = i20 % 128;
            ColorUtils = i21;
            i16 = i20 % 2 == 0 ? 4 : 2;
            int i22 = i21 + 41;
            FlutterError = i22 % 128;
            int i23 = i22 % 2;
        }
        return Integer.valueOf(i16);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((WatchlistBottomSheetViewHolder) viewHolder, i);
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = ColorUtils + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        WatchlistBottomSheetViewHolder watchlistBottomSheetViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup, i);
        int i5 = FlutterError + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return watchlistBottomSheetViewHolderColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WatchlistBottomSheetAdapter(List list, Function1 function1, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
            int i2 = FlutterError + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 49;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            function1 = null;
        }
        this(list, function1, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private WatchlistBottomSheetAdapter(List<WatchlistVO> list, Function1<? super WatchlistVO, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(function0, "");
        this.ColorUtils = function1;
        this.FlutterError = function0;
        this.ColorUtilsCompanion = list;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void ColorUtils(List<WatchlistVO> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtilsCompanion = list;
            notifyDataSetChanged();
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtilsCompanion = list;
            notifyDataSetChanged();
            int i3 = 96 / 0;
        }
    }

    private static WatchlistBottomSheetViewHolder ColorUtilsCompanion(ViewGroup p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(p0.getContext());
        if (p1 == 2) {
            FragmentWatchlistsBottomSheetListButtonBinding fragmentWatchlistsBottomSheetListButtonBindingIsEnabledMessage = FragmentWatchlistsBottomSheetListButtonBinding.IsEnabledMessage(layoutInflaterFrom, p0);
            Intrinsics.checkNotNullExpressionValue(fragmentWatchlistsBottomSheetListButtonBindingIsEnabledMessage, "");
            return new WatchlistBottomSheetViewHolder.ButtonViewHolder(fragmentWatchlistsBottomSheetListButtonBindingIsEnabledMessage);
        }
        ViewWatchlistsBottomSheetBinding viewWatchlistsBottomSheetBindingIsEnabledMessage = ViewWatchlistsBottomSheetBinding.IsEnabledMessage(layoutInflaterFrom, p0);
        Intrinsics.checkNotNullExpressionValue(viewWatchlistsBottomSheetBindingIsEnabledMessage, "");
        WatchlistBottomSheetViewHolder.WatchlistViewHolder watchlistViewHolder = new WatchlistBottomSheetViewHolder.WatchlistViewHolder(viewWatchlistsBottomSheetBindingIsEnabledMessage);
        int i4 = ColorUtils + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return watchlistViewHolder;
    }

    private void ColorUtils(WatchlistBottomSheetViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof WatchlistBottomSheetViewHolder.WatchlistViewHolder;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(p0 instanceof WatchlistBottomSheetViewHolder.WatchlistViewHolder)) {
            if (!(p0 instanceof WatchlistBottomSheetViewHolder.ButtonViewHolder)) {
                throw new NoWhenBranchMatchedException();
            }
            ((WatchlistBottomSheetViewHolder.ButtonViewHolder) p0).IsEnabledMessageCompanion().IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetAdapter$$ExternalSyntheticLambda2
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtils + 117;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    WatchlistBottomSheetAdapter.FlutterError(this.IsEnabledMessageCompanion, view);
                    int i6 = ColorUtils + 5;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
            });
            return;
        }
        final WatchlistVO watchlistVO = this.ColorUtilsCompanion.get(p1);
        WatchlistBottomSheetViewHolder.WatchlistViewHolder watchlistViewHolder = (WatchlistBottomSheetViewHolder.WatchlistViewHolder) p0;
        watchlistViewHolder.IsEnabledMessageCompanion().ColorUtilsCompanion.setText(watchlistVO.getName());
        watchlistViewHolder.IsEnabledMessageCompanion().ColorUtils.setText(watchlistVO.getValue());
        if (watchlistVO.getValue().length() > 0) {
            int i3 = FlutterError + 21;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            SomaTextView somaTextView = watchlistViewHolder.IsEnabledMessageCompanion().ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ViewExtentionKt.FlutterError(somaTextView);
        } else {
            SomaTextView somaTextView2 = watchlistViewHolder.IsEnabledMessageCompanion().ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaTextView2);
        }
        watchlistViewHolder.IsEnabledMessageCompanion().FlutterError.setChecked(watchlistVO.getSelected());
        watchlistViewHolder.IsEnabledMessageCompanion().IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetAdapter$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 53;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                WatchlistBottomSheetAdapter.ColorUtils(this.IsEnabledMessage, watchlistVO, view);
                int i8 = ColorUtils + 5;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        watchlistViewHolder.IsEnabledMessageCompanion().FlutterError.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetAdapter$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    WatchlistBottomSheetAdapter.ColorUtils(this.ColorUtils, watchlistVO, z2);
                    int i7 = 49 / 0;
                } else {
                    WatchlistBottomSheetAdapter.ColorUtils(this.ColorUtils, watchlistVO, z2);
                }
                int i8 = IsEnabledMessageCompanion + 79;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 41 / 0;
                }
            }
        });
        int i5 = FlutterError + 77;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private static final void ColorUtils(WatchlistBottomSheetAdapter watchlistBottomSheetAdapter, WatchlistVO watchlistVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistBottomSheetAdapter, "");
            Intrinsics.checkNotNullParameter(watchlistVO, "");
            Function1<WatchlistVO, Unit> function1 = watchlistBottomSheetAdapter.ColorUtils;
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistBottomSheetAdapter, "");
        Intrinsics.checkNotNullParameter(watchlistVO, "");
        Function1<WatchlistVO, Unit> function12 = watchlistBottomSheetAdapter.ColorUtils;
        if (function12 != null) {
            int i3 = ColorUtils + 43;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            function12.invoke(watchlistVO);
            if (i4 != 0) {
                throw null;
            }
        }
        int i5 = FlutterError + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 53 / 0;
        }
    }

    private static final void FlutterError(WatchlistBottomSheetAdapter watchlistBottomSheetAdapter, WatchlistVO watchlistVO, boolean z) {
        Function1<WatchlistVO, Unit> function1;
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistBottomSheetAdapter, "");
        Intrinsics.checkNotNullParameter(watchlistVO, "");
        if (!z || (function1 = watchlistBottomSheetAdapter.ColorUtils) == null) {
            return;
        }
        function1.invoke(watchlistVO);
        int i4 = ColorUtils + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 % 4;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        WatchlistBottomSheetAdapter watchlistBottomSheetAdapter = (WatchlistBottomSheetAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistBottomSheetAdapter, "");
        watchlistBottomSheetAdapter.FlutterError.invoke();
        int i4 = FlutterError + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return null;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u000b\f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter$WatchlistBottomSheetViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "ColorUtilsCompanion", "Landroid/view/View;", "FlutterError", "WatchlistViewHolder", "ButtonViewHolder", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter$WatchlistBottomSheetViewHolder$ButtonViewHolder;", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter$WatchlistBottomSheetViewHolder$WatchlistViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class WatchlistBottomSheetViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final View FlutterError;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter$WatchlistBottomSheetViewHolder$WatchlistViewHolder;", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter$WatchlistBottomSheetViewHolder;", "Lbr/com/xpinc/stock/analysis/databinding/ViewWatchlistsBottomSheetBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/databinding/ViewWatchlistsBottomSheetBinding;)V", "ColorUtils", "Lbr/com/xpinc/stock/analysis/databinding/ViewWatchlistsBottomSheetBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/analysis/databinding/ViewWatchlistsBottomSheetBinding;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class WatchlistViewHolder extends WatchlistBottomSheetViewHolder {
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final ViewWatchlistsBottomSheetBinding ColorUtilsCompanion;

            /* JADX WARN: Illegal instructions before constructor call */
            public WatchlistViewHolder(ViewWatchlistsBottomSheetBinding viewWatchlistsBottomSheetBinding) {
                Intrinsics.checkNotNullParameter(viewWatchlistsBottomSheetBinding, "");
                View root = viewWatchlistsBottomSheetBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "");
                super(root, null);
                this.ColorUtilsCompanion = viewWatchlistsBottomSheetBinding;
            }

            public final ViewWatchlistsBottomSheetBinding IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 61;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ViewWatchlistsBottomSheetBinding viewWatchlistsBottomSheetBinding = this.ColorUtilsCompanion;
                if (i3 != 0) {
                    int i4 = 35 / 0;
                }
                return viewWatchlistsBottomSheetBinding;
            }
        }

        private WatchlistBottomSheetViewHolder(View view) {
            super(view);
            this.FlutterError = view;
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter$WatchlistBottomSheetViewHolder$ButtonViewHolder;", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetAdapter$WatchlistBottomSheetViewHolder;", "Lbr/com/xpinc/stock/analysis/databinding/FragmentWatchlistsBottomSheetListButtonBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/databinding/FragmentWatchlistsBottomSheetListButtonBinding;)V", "ColorUtils", "Lbr/com/xpinc/stock/analysis/databinding/FragmentWatchlistsBottomSheetListButtonBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/analysis/databinding/FragmentWatchlistsBottomSheetListButtonBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ButtonViewHolder extends WatchlistBottomSheetViewHolder {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final FragmentWatchlistsBottomSheetListButtonBinding IsEnabledMessageCompanion;

            /* JADX WARN: Illegal instructions before constructor call */
            public ButtonViewHolder(FragmentWatchlistsBottomSheetListButtonBinding fragmentWatchlistsBottomSheetListButtonBinding) {
                Intrinsics.checkNotNullParameter(fragmentWatchlistsBottomSheetListButtonBinding, "");
                View root = fragmentWatchlistsBottomSheetListButtonBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "");
                super(root, null);
                this.IsEnabledMessageCompanion = fragmentWatchlistsBottomSheetListButtonBinding;
            }

            public final FragmentWatchlistsBottomSheetListButtonBinding IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 21;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                int i4 = i2 % 2;
                FragmentWatchlistsBottomSheetListButtonBinding fragmentWatchlistsBottomSheetListButtonBinding = this.IsEnabledMessageCompanion;
                int i5 = i3 + 51;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 78 / 0;
                }
                return fragmentWatchlistsBottomSheetListButtonBinding;
            }
        }

        public /* synthetic */ WatchlistBottomSheetViewHolder(View view, DefaultConstructorMarker defaultConstructorMarker) {
            this(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        return ((Integer) ColorUtils(zzct.ColorUtils(), zzct.ColorUtils(), 545518529, -545518527, new Object[]{this, Integer.valueOf(p0)}, zzct.ColorUtils(), zzct.ColorUtils())).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((Integer) ColorUtils(zzct.ColorUtils(), zzct.ColorUtils(), 1514059126, -1514059126, new Object[]{this}, zzct.ColorUtils(), zzct.ColorUtils())).intValue();
    }

    private static final void IsEnabledMessage(WatchlistBottomSheetAdapter watchlistBottomSheetAdapter) {
        int iColorUtils = zzct.ColorUtils();
        ColorUtils(zzct.ColorUtils(), zzct.ColorUtils(), -1848089343, 1848089344, new Object[]{watchlistBottomSheetAdapter}, zzct.ColorUtils(), iColorUtils);
    }

    private static /* synthetic */ void ColorUtils(WatchlistBottomSheetAdapter watchlistBottomSheetAdapter, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                int iColorUtils = zzct.ColorUtils();
                ColorUtils(zzct.ColorUtils(), zzct.ColorUtils(), -1848089343, 1848089344, new Object[]{watchlistBottomSheetAdapter}, zzct.ColorUtils(), iColorUtils);
                Callback.onClick_exit();
                int i4 = 57 / 0;
            } else {
                int iColorUtils2 = zzct.ColorUtils();
                ColorUtils(zzct.ColorUtils(), zzct.ColorUtils(), -1848089343, 1848089344, new Object[]{watchlistBottomSheetAdapter}, zzct.ColorUtils(), iColorUtils2);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(WatchlistBottomSheetAdapter watchlistBottomSheetAdapter, WatchlistVO watchlistVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(watchlistBottomSheetAdapter, watchlistVO);
            Callback.onClick_exit();
            int i4 = FlutterError + 73;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = WakelockPlusApi + 67;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void FlutterError(WatchlistBottomSheetAdapter watchlistBottomSheetAdapter, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(watchlistBottomSheetAdapter, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(WatchlistBottomSheetAdapter watchlistBottomSheetAdapter, WatchlistVO watchlistVO, boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(watchlistBottomSheetAdapter, watchlistVO, z);
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(WatchlistBottomSheetAdapter watchlistBottomSheetAdapter, WatchlistVO watchlistVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(watchlistBottomSheetAdapter, watchlistVO, view);
        int i4 = FlutterError + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
