package br.com.xpinc.stock.analysis.watchlist.ordination.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.model.SymbolArgs;
import br.com.xpinc.stock.widget.xpviewcomponents.touchhelper.ItemTouchHelperListener;
import com.dynatrace.android.callback.Callback;
import io.reactivex.internal.operators.observable.ObservableMap;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B)\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u0014J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0015R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/adapter/WatchlistOrdinationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/adapter/OrdinationViewHolder;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/touchhelper/ItemTouchHelperListener;", "", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/model/SymbolArgs;", "p0", "Landroidx/lifecycle/MutableLiveData;", "p1", "<init>", "(Ljava/util/List;Landroidx/lifecycle/MutableLiveData;)V", "", "", "IsEnabledMessageCompanion", "(II)V", "Landroid/view/ViewGroup;", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/adapter/OrdinationViewHolder;", "getItemCount", "()I", "(Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/adapter/OrdinationViewHolder;I)V", "(Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/adapter/OrdinationViewHolder;)V", "ColorUtils", "Ljava/util/List;", "ColorUtilsCompanion", "Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistOrdinationAdapter extends RecyclerView.Adapter<OrdinationViewHolder> implements ItemTouchHelperListener {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<SymbolArgs> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<List<SymbolArgs>> ColorUtils;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i);
        int i9 = ~i4;
        int i10 = ~i;
        int i11 = (~(i10 | i7)) | i9;
        int i12 = (~(i6 | i)) | (~(i7 | i9 | i10));
        int i13 = i4 + i + i2 + ((-1136091917) * i5) + (376669458 * i3);
        int i14 = i13 * i13;
        int i15 = ((-905468225) * i4) + 1718550528 + ((-1748215485) * i) + (i8 * (-421373630)) + (421373630 * i11) + ((-421373630) * i12) + ((-1326841856) * i2) + ((-2044854272) * i5) + (41156608 * i3) + (1721171968 * i14);
        int i16 = ((i4 * (-924404593)) - 1636593565) + (i * (-924403757)) + (i8 * 418) + (i11 * (-418)) + (i12 * 418) + (i2 * (-924404175)) + (i5 * (-2083730301)) + (i3 * 182666354) + (i14 * (-51970048));
        return i15 + ((i16 * i16) * (-653721600)) != 1 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(viewGroup);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OrdinationViewHolder ordinationViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        int i3 = IsEnabledMessage + 27;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return ordinationViewHolderIsEnabledMessage;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((OrdinationViewHolder) viewHolder, i);
        if (i4 == 0) {
            throw null;
        }
    }

    public WatchlistOrdinationAdapter(List<SymbolArgs> list, MutableLiveData<List<SymbolArgs>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        this.IsEnabledMessage = list;
        this.ColorUtils = mutableLiveData;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.touchhelper.ItemTouchHelperListener
    public final void IsEnabledMessageCompanion(int p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Collections.swap(this.IsEnabledMessage, p0, p1);
        this.ColorUtils.setValue(this.IsEnabledMessage);
        notifyItemMoved(p0, p1);
        int i4 = IsEnabledMessage + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static OrdinationViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        OrdinationViewHolder ordinationViewHolder = new OrdinationViewHolder(viewInflate);
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 60 / 0;
        }
        return ordinationViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessage.size();
        int i4 = IsEnabledMessage + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
        return size;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        WatchlistOrdinationAdapter watchlistOrdinationAdapter = (WatchlistOrdinationAdapter) objArr[0];
        OrdinationViewHolder ordinationViewHolder = (OrdinationViewHolder) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistOrdinationAdapter, "");
        Intrinsics.checkNotNullParameter(ordinationViewHolder, "");
        watchlistOrdinationAdapter.IsEnabledMessageCompanion(ordinationViewHolder);
        int i4 = IsEnabledMessage + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void FlutterError(WatchlistOrdinationAdapter watchlistOrdinationAdapter, OrdinationViewHolder ordinationViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistOrdinationAdapter, "");
        Intrinsics.checkNotNullParameter(ordinationViewHolder, "");
        watchlistOrdinationAdapter.IsEnabledMessageCompanion(ordinationViewHolder);
        int i4 = FlutterError + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private void IsEnabledMessageCompanion(final OrdinationViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtils().setText(this.IsEnabledMessage.get(p1).getSymbol());
        p0.FlutterError().setText(this.IsEnabledMessage.get(p1).getCompanyName());
        p0.IsEnabledMessageCompanion().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.adapter.WatchlistOrdinationAdapter$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 95;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WatchlistOrdinationAdapter watchlistOrdinationAdapter = this.FlutterError;
                if (i4 != 0) {
                    WatchlistOrdinationAdapter.ColorUtilsCompanion(watchlistOrdinationAdapter, p0, view);
                } else {
                    WatchlistOrdinationAdapter.ColorUtilsCompanion(watchlistOrdinationAdapter, p0, view);
                    throw null;
                }
            }
        });
        p0.ColorUtilsCompanion().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.adapter.WatchlistOrdinationAdapter$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 99;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistOrdinationAdapter.IsEnabledMessageCompanion(this.ColorUtilsCompanion, p0, view);
                int i5 = IsEnabledMessage + 57;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(OrdinationViewHolder p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            p0.IsEnabledMessage().ColorUtils();
            this.IsEnabledMessage.remove(p0.getAdapterPosition());
            notifyItemRemoved(p0.getAdapterPosition());
            this.ColorUtils.setValue(this.IsEnabledMessage);
            int i3 = 20 / 0;
        } else {
            p0.IsEnabledMessage().ColorUtils();
            this.IsEnabledMessage.remove(p0.getAdapterPosition());
            notifyItemRemoved(p0.getAdapterPosition());
            this.ColorUtils.setValue(this.IsEnabledMessage);
        }
        int i4 = FlutterError + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ColorUtils(-618134248, ObservableMap.ColorUtils(), new Object[]{this, viewGroup, Integer.valueOf(i)}, ObservableMap.ColorUtils(), 618134249, ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
    }

    private static final void IsEnabledMessageCompanion(WatchlistOrdinationAdapter watchlistOrdinationAdapter, OrdinationViewHolder ordinationViewHolder) {
        int iColorUtils = ObservableMap.ColorUtils();
        ColorUtils(-534886642, ObservableMap.ColorUtils(), new Object[]{watchlistOrdinationAdapter, ordinationViewHolder}, ObservableMap.ColorUtils(), 534886642, ObservableMap.ColorUtils(), iColorUtils);
    }

    private static /* synthetic */ void ColorUtils(WatchlistOrdinationAdapter watchlistOrdinationAdapter, OrdinationViewHolder ordinationViewHolder, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(watchlistOrdinationAdapter, ordinationViewHolder);
            Callback.onClick_exit();
            int i4 = FlutterError + 59;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(WatchlistOrdinationAdapter watchlistOrdinationAdapter, OrdinationViewHolder ordinationViewHolder, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            int iColorUtils = ObservableMap.ColorUtils();
            ColorUtils(-534886642, ObservableMap.ColorUtils(), new Object[]{watchlistOrdinationAdapter, ordinationViewHolder}, ObservableMap.ColorUtils(), 534886642, ObservableMap.ColorUtils(), iColorUtils);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 81;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(WatchlistOrdinationAdapter watchlistOrdinationAdapter, OrdinationViewHolder ordinationViewHolder, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(watchlistOrdinationAdapter, ordinationViewHolder, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(WatchlistOrdinationAdapter watchlistOrdinationAdapter, OrdinationViewHolder ordinationViewHolder, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(watchlistOrdinationAdapter, ordinationViewHolder, view);
        if (i3 == 0) {
            int i4 = 0 / 0;
        }
    }
}
