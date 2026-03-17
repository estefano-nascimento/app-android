package br.com.xpinc.stock.analysis.watchlist.list.presentation.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.databinding.ViewItemStockWatchlistBinding;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.WatchlistItemView;
import br.com.xpinc.stock.dynamic.domain.ActionControl;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer;
import com.appsamurai.storyly.j;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u000f\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0019\u001a\u00020\u00128\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b\n\u0010 "}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/adapter/WatchlistWithImageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/adapter/WatchlistViewHolder;", "Lbr/com/xpinc/stock/dynamic/domain/ActionControl;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/domain/ActionControl;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/adapter/WatchlistViewHolder;", "getItemCount", "()I", "", "FlutterError", "(Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/adapter/WatchlistViewHolder;I)V", "Landroid/content/Context;", "", "", "(Landroid/content/Context;Ljava/lang/Boolean;)Ljava/lang/String;", "", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/ExchangeItemVO;", "IsEnabledMessage", "(Ljava/util/List;)V", "IsEnabledMessageCompanion", "()V", "Lbr/com/xpinc/stock/dynamic/domain/ActionControl;", "Landroidx/recyclerview/widget/AsyncListDiffer;", "ColorUtilsCompanion", "Landroidx/recyclerview/widget/AsyncListDiffer;", "Z", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistWithImageAdapter extends RecyclerView.Adapter<WatchlistViewHolder> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final AsyncListDiffer<ExchangeItemVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ActionControl FlutterError;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = ~i6;
        int i10 = (~(i7 | i9)) | i8;
        int i11 = ~(i9 | i8 | i7);
        int i12 = i4 + i + i3 + ((-112346298) * i2) + (505796074 * i5);
        int i13 = i12 * i12;
        int i14 = ((1543607772 * i4) - 1525940224) + (1734765094 * i) + (i7 * 95578661) + ((-95578661) * i10) + (95578661 * i11) + (1639186432 * i3) + (859308032 * i2) + (310902784 * i5) + (417529856 * i13);
        int i15 = (i4 * (-1233303660)) + 1670658458 + (i * (-1233302158)) + (i7 * 751) + (i10 * (-751)) + (i11 * 751) + (i3 * (-1233302909)) + (i2 * 1075253458) + (i5 * 745806526) + (i13 * 1512636416);
        return i14 + ((i15 * i15) * (-1737162752)) != 1 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public WatchlistWithImageAdapter(ActionControl actionControl) {
        this.FlutterError = actionControl;
        this.ColorUtilsCompanion = new AsyncListDiffer<>(this, ExchangeItemItemCallback.INSTANCE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WatchlistWithImageAdapter(ActionControl actionControl, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 69;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 7;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            actionControl = null;
        }
        this(actionControl);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((WatchlistViewHolder) viewHolder, i);
        int i5 = ColorUtils + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 3;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        WatchlistViewHolder watchlistViewHolderColorUtils = ColorUtils(viewGroup);
        int i5 = FlutterError + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return watchlistViewHolderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static WatchlistViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        WatchlistViewHolder watchlistViewHolder = new WatchlistViewHolder(new WatchlistItemView(context, null, 2, null));
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 7 / 0;
        }
        return watchlistViewHolder;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        WatchlistWithImageAdapter watchlistWithImageAdapter = (WatchlistWithImageAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            watchlistWithImageAdapter.ColorUtilsCompanion.Messages_gKt.size();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int size = watchlistWithImageAdapter.ColorUtilsCompanion.Messages_gKt.size();
        int i3 = FlutterError + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return Integer.valueOf(size);
    }

    private static final void IsEnabledMessage(ExchangeItemVO exchangeItemVO, WatchlistWithImageAdapter watchlistWithImageAdapter) {
        ActionControl actionControl;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistWithImageAdapter, "");
        if (exchangeItemVO != null) {
            int i2 = FlutterError + 13;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                exchangeItemVO.getText();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String text = exchangeItemVO.getText();
            if (text == null || (actionControl = watchlistWithImageAdapter.FlutterError) == null) {
                return;
            }
            actionControl.FlutterError(text, false);
            int i3 = FlutterError + 67;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private void FlutterError(WatchlistViewHolder p0, int p1) {
        Double valueOriginal;
        Boolean boolIsSale;
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final ExchangeItemVO exchangeItemVO = this.ColorUtilsCompanion.Messages_gKt.get(p1);
        p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().ColorUtils(exchangeItemVO);
        p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().FlutterError(this.FlutterError);
        Context context = p0.itemView.getContext();
        if (this.IsEnabledMessageCompanion) {
            int i3 = FlutterError + 107;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().ColorUtils.setVisibility(0);
                p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().IsEnabledMessageCompanion.setVisibility(1);
            } else {
                p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().ColorUtils.setVisibility(0);
                p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().IsEnabledMessageCompanion.setVisibility(0);
            }
        } else {
            p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().ColorUtils.setVisibility(8);
            p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().IsEnabledMessageCompanion.setVisibility(8);
            p0.IsEnabledMessageCompanion().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.adapter.WatchlistWithImageAdapter$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 81;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        WatchlistWithImageAdapter.FlutterError(exchangeItemVO, this, view);
                        throw null;
                    }
                    WatchlistWithImageAdapter.FlutterError(exchangeItemVO, this, view);
                    int i6 = IsEnabledMessageCompanion + 73;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 81 / 0;
                    }
                }
            });
        }
        ExchangeItemVO exchangeItemVOFlutterError = p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().FlutterError();
        Double oldValueOriginal = exchangeItemVOFlutterError != null ? exchangeItemVOFlutterError.getOldValueOriginal() : null;
        ExchangeItemVO exchangeItemVOFlutterError2 = p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().FlutterError();
        if (exchangeItemVOFlutterError2 != null) {
            int i4 = FlutterError + 123;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                exchangeItemVOFlutterError2.getValueOriginal();
                bool.hashCode();
                throw null;
            }
            valueOriginal = exchangeItemVOFlutterError2.getValueOriginal();
        } else {
            valueOriginal = null;
        }
        if (!Intrinsics.areEqual(oldValueOriginal, valueOriginal)) {
            int i5 = FlutterError + 113;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().FlutterError();
                bool.hashCode();
                throw null;
            }
            ExchangeItemVO exchangeItemVOFlutterError3 = p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().FlutterError();
            if (exchangeItemVOFlutterError3 == null || !exchangeItemVOFlutterError3.newValueIsBiggerThanLastValue()) {
                i = R.attr.ColorUtils;
            } else {
                int i6 = ColorUtils + 5;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                i = R.attr.ColorUtilsCompanion;
            }
            WatchlistItemView watchlistItemViewIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
            Shimmer.ColorHighlightBuilder colorHighlightBuilder = new Shimmer.ColorHighlightBuilder();
            Context context2 = p0.IsEnabledMessageCompanion().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            watchlistItemViewIsEnabledMessageCompanion.setShimmer(((Shimmer.ColorHighlightBuilder) ((Shimmer.Builder) Shimmer.Builder.FlutterError(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -285969165, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{colorHighlightBuilder.ColorUtilsCompanion(ContextExtensionKt.IsEnabledMessageCompanion(context2, i)).FlutterError(0).ColorUtilsCompanion(0.0f).IsEnabledMessageCompanion(800L).IsEnabledMessageCompanion(0.1f).IsEnabledMessage(0.6f), 0}, 285969165, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()))).IsEnabledMessageCompanion(0).FlutterError());
            p0.IsEnabledMessageCompanion().IsEnabledMessage();
        }
        ExchangeItemVO exchangeItemVOFlutterError4 = p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().FlutterError();
        if (exchangeItemVOFlutterError4 != null && (boolIsSale = exchangeItemVOFlutterError4.isSale()) != null) {
            if (boolIsSale.booleanValue()) {
                p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().ToggleMessage.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.Messages_gKt));
                FrameLayout frameLayout = p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().IsEnabledMessage;
                Intrinsics.checkNotNull(context);
                frameLayout.setBackgroundColor(ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.FlutterError));
            } else {
                FrameLayout frameLayout2 = p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion().IsEnabledMessage;
                Intrinsics.checkNotNull(context);
                frameLayout2.setBackgroundColor(ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.IsEnabledMessageCompanion));
            }
        }
        ViewItemStockWatchlistBinding viewItemStockWatchlistBindingIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion();
        FrameLayout frameLayout3 = viewItemStockWatchlistBindingIsEnabledMessageCompanion.IsEnabledMessage;
        CharSequence text = viewItemStockWatchlistBindingIsEnabledMessageCompanion.WakelockPlusApiCodec.getText();
        CharSequence contentDescription = viewItemStockWatchlistBindingIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1.getContentDescription();
        CharSequence text2 = viewItemStockWatchlistBindingIsEnabledMessageCompanion.ArtificialStackFrames.getText();
        CharSequence text3 = viewItemStockWatchlistBindingIsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2.getText();
        CharSequence text4 = viewItemStockWatchlistBindingIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0.getText();
        Intrinsics.checkNotNull(context);
        String strFlutterError = FlutterError(context, exchangeItemVO != null ? exchangeItemVO.isSale() : null);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) text);
        sb.append(" ");
        sb.append((Object) contentDescription);
        sb.append(" ");
        sb.append((Object) text2);
        sb.append(" ");
        sb.append((Object) text3);
        sb.append(" ");
        sb.append((Object) text4);
        sb.append(strFlutterError);
        frameLayout3.setContentDescription(sb.toString());
    }

    private static String FlutterError(Context p0, Boolean p1) {
        String string;
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (!Intrinsics.areEqual(p1, Boolean.TRUE)) {
            int i4 = ColorUtils + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            string = "";
        } else {
            int i6 = ColorUtils + 41;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            string = p0.getString(R.string.CoroutineDebuggingKt);
        }
        Intrinsics.checkNotNull(string);
        int i8 = FlutterError + 27;
        ColorUtils = i8 % 128;
        if (i8 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final void IsEnabledMessage(List<ExchangeItemVO> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.IsEnabledMessage(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage(p0);
        int i3 = ColorUtils + 93;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 86 / 0;
        }
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = !this.IsEnabledMessageCompanion;
        notifyDataSetChanged();
        int i4 = ColorUtils + 71;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        WatchlistWithImageAdapter watchlistWithImageAdapter = (WatchlistWithImageAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = watchlistWithImageAdapter.IsEnabledMessageCompanion;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 123;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return Boolean.valueOf(z);
    }

    public final boolean ColorUtils() {
        return ((Boolean) FlutterError(-1797254534, new Object[]{this}, j.ColorUtils(), j.ColorUtils(), 1797254534, j.ColorUtils(), j.ColorUtils())).booleanValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((Integer) FlutterError(-2130467615, new Object[]{this}, j.ColorUtils(), j.ColorUtils(), 2130467616, j.ColorUtils(), j.ColorUtils())).intValue();
    }

    private static /* synthetic */ void ColorUtilsCompanion(ExchangeItemVO exchangeItemVO, WatchlistWithImageAdapter watchlistWithImageAdapter, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(exchangeItemVO, watchlistWithImageAdapter);
                Callback.onClick_exit();
            } else {
                IsEnabledMessage(exchangeItemVO, watchlistWithImageAdapter);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public WatchlistWithImageAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void FlutterError(ExchangeItemVO exchangeItemVO, WatchlistWithImageAdapter watchlistWithImageAdapter, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(exchangeItemVO, watchlistWithImageAdapter, view);
        if (i3 == 0) {
            throw null;
        }
    }
}
