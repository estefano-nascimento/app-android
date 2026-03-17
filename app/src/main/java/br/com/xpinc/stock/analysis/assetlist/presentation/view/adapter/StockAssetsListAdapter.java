package br.com.xpinc.stock.analysis.assetlist.presentation.view.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO;
import br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListItemView;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer;
import br.com.xpinc.widgets.tabbar.R;
import com.dynatrace.android.callback.Callback;
import com.squareup.picasso.Picasso;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/adapter/StockAssetsListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/adapter/StockAssetsListViewHolder;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/adapter/OnStockAssetsListListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/adapter/OnStockAssetsListListener;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/adapter/StockAssetsListViewHolder;", "", "(Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/adapter/StockAssetsListViewHolder;I)V", "getItemCount", "()I", "", "Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "ColorUtils", "(Ljava/util/List;)V", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/adapter/OnStockAssetsListListener;", "", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAssetsListAdapter extends RecyclerView.Adapter<StockAssetsListViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private List<StockAssetItemVO> IsEnabledMessageCompanion;
    private final OnStockAssetsListListener IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~((~i) | i3);
        int i11 = i9 | i10 | (~(i3 | i4));
        int i12 = (~(i4 | i)) | (~(i7 | i));
        int i13 = i8 | i10;
        int i14 = i + i3 + i2 + (793188503 * i6) + (2090109681 * i5);
        int i15 = i14 * i14;
        int i16 = (837707615 * i) + 1286602752 + ((-1676358574) * i3) + (i11 * (-838022063)) + (1676044126 * i12) + ((-838022063) * i13) + ((-838336512) * i2) + (1186463744 * i6) + (1166540800 * i5) + ((-1956446208) * i15);
        int i17 = ((i * 1389925299) - 652765764) + (i3 * 1389927018) + (i11 * 573) + (i12 * (-1146)) + (i13 * 573) + (i2 * 1389926445) + (i6 * (-1551828341)) + (i5 * (-2047638435)) + (i15 * 1214709760);
        return i16 + ((i17 * i17) * 445972480) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(viewGroup);
        }
        IsEnabledMessageCompanion(viewGroup);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockAssetsListViewHolder stockAssetsListViewHolder = (StockAssetsListViewHolder) viewHolder;
        Integer numValueOf = Integer.valueOf(i);
        Object[] objArr = new Object[3];
        if (i4 == 0) {
            objArr[0] = this;
            objArr[1] = stockAssetsListViewHolder;
            objArr[2] = numValueOf;
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            ColorUtilsCompanion(919648537, R.string.IsEnabledMessage(), -919648537, iIsEnabledMessage, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage());
            throw null;
        }
        objArr[0] = this;
        objArr[1] = stockAssetsListViewHolder;
        objArr[2] = numValueOf;
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(919648537, R.string.IsEnabledMessage(), -919648537, iIsEnabledMessage2, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage());
        int i5 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
    }

    public StockAssetsListAdapter(OnStockAssetsListListener onStockAssetsListListener) {
        Intrinsics.checkNotNullParameter(onStockAssetsListListener, "");
        this.IsEnabledMessage = onStockAssetsListListener;
        this.IsEnabledMessageCompanion = new ArrayList();
    }

    private static StockAssetsListViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        StockAssetsListViewHolder stockAssetsListViewHolder = new StockAssetsListViewHolder(new StockAssetsListItemView(context, null, 2, 0 == true ? 1 : 0));
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
        return stockAssetsListViewHolder;
    }

    private static final void FlutterError(StockAssetItemVO stockAssetItemVO, StockAssetsListAdapter stockAssetsListAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockAssetItemVO, "");
        Intrinsics.checkNotNullParameter(stockAssetsListAdapter, "");
        String text = stockAssetItemVO.getText();
        if (text != null) {
            int i4 = ColorUtilsCompanion + 41;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            stockAssetsListAdapter.IsEnabledMessage.IsEnabledMessage(text);
        }
        int i6 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i;
        final StockAssetsListAdapter stockAssetsListAdapter = (StockAssetsListAdapter) objArr[0];
        StockAssetsListViewHolder stockAssetsListViewHolder = (StockAssetsListViewHolder) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAssetsListViewHolder, "");
        final StockAssetItemVO stockAssetItemVO = stockAssetsListAdapter.IsEnabledMessageCompanion.get(iIntValue);
        Context context = stockAssetsListViewHolder.ColorUtilsCompanion().getContext();
        stockAssetsListViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().ToggleMessage.setText(stockAssetItemVO.getText());
        stockAssetsListViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().Messages_gKt.setText(stockAssetItemVO.getTime());
        stockAssetsListViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().WakelockPlusApiCompanion.setText(stockAssetItemVO.getSymbolName());
        stockAssetsListViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().ToggleMessageCompanion.setText(stockAssetItemVO.getPercentage());
        stockAssetsListViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().WakelockPlusApi.setText(stockAssetItemVO.getPrice());
        AppCompatImageView appCompatImageView = stockAssetsListViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        KotlinExtensionsKt.IsEnabledMessageCompanion(appCompatImageView, stockAssetItemVO.isSale());
        if (((Boolean) KotlinExtensionsKt.ColorUtils(-391017433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 391017434, new Object[]{stockAssetItemVO.getAssetImageUrl()}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue()) {
            Picasso.IsEnabledMessage().ColorUtils(stockAssetItemVO.getAssetImageUrl()).ColorUtils(br.com.xpinc.stock.analysis.assetlist.R.drawable.FlutterError).IsEnabledMessage(br.com.xpinc.stock.analysis.assetlist.R.drawable.FlutterError).IsEnabledMessage(stockAssetsListViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().FlutterError, null);
        }
        int i3 = stockAssetItemVO.isPositive() ? br.com.xpinc.stock.analysis.assetlist.R.attr.ColorUtilsCompanion : br.com.xpinc.stock.analysis.assetlist.R.attr.IsEnabledMessageCompanion;
        SomaTextView somaTextView = stockAssetsListViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().ToggleMessageCompanion;
        Intrinsics.checkNotNull(context);
        somaTextView.setTextColor(ContextExtensionKt.IsEnabledMessageCompanion(context, i3));
        stockAssetsListViewHolder.ColorUtilsCompanion().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.view.adapter.StockAssetsListAdapter$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 95;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                StockAssetItemVO stockAssetItemVO2 = stockAssetItemVO;
                if (i6 == 0) {
                    StockAssetsListAdapter.ColorUtilsCompanion(stockAssetItemVO2, stockAssetsListAdapter, view);
                } else {
                    StockAssetsListAdapter.ColorUtilsCompanion(stockAssetItemVO2, stockAssetsListAdapter, view);
                    int i7 = 47 / 0;
                }
            }
        });
        if (stockAssetItemVO.shouldUpdate()) {
            if (stockAssetItemVO.newValueIsBiggerOrEqualThanLastValue()) {
                int i4 = ColorUtilsCompanion + 65;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                i = br.com.xpinc.stock.analysis.assetlist.R.attr.ColorUtilsCompanion;
            } else {
                i = br.com.xpinc.stock.analysis.assetlist.R.attr.IsEnabledMessageCompanion;
            }
            StockAssetsListItemView stockAssetsListItemViewColorUtilsCompanion = stockAssetsListViewHolder.ColorUtilsCompanion();
            Shimmer.ColorHighlightBuilder colorHighlightBuilder = new Shimmer.ColorHighlightBuilder();
            Context context2 = stockAssetsListViewHolder.ColorUtilsCompanion().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            stockAssetsListItemViewColorUtilsCompanion.setShimmer(((Shimmer.ColorHighlightBuilder) ((Shimmer.Builder) Shimmer.Builder.FlutterError(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -285969165, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{colorHighlightBuilder.ColorUtilsCompanion(ContextExtensionKt.IsEnabledMessageCompanion(context2, i)).FlutterError(0).ColorUtilsCompanion(0.0f).IsEnabledMessageCompanion(800L).IsEnabledMessageCompanion(0.1f).IsEnabledMessage(0.6f), 0}, 285969165, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()))).IsEnabledMessageCompanion(0).FlutterError());
            stockAssetsListViewHolder.ColorUtilsCompanion().FlutterError();
            int i6 = IsEnabledMessageCompanion + 61;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion.size();
        }
        this.IsEnabledMessageCompanion.size();
        throw null;
    }

    public final void ColorUtils(List<StockAssetItemVO> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.clear();
        this.IsEnabledMessageCompanion = CollectionsKt.toMutableList((Collection) p0);
        notifyDataSetChanged();
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion(StockAssetItemVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Iterator<StockAssetItemVO> it = this.IsEnabledMessageCompanion.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else {
                if (Intrinsics.areEqual(it.next().getText(), p0.getText())) {
                    break;
                }
                int i3 = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                i2++;
            }
        }
        if (i2 >= 0) {
            int i5 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            this.IsEnabledMessageCompanion.set(i2, p0);
            notifyItemChanged(i2);
        }
        int i7 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Object[] objArr = {this, viewGroup, Integer.valueOf(i)};
        return (RecyclerView.ViewHolder) ColorUtilsCompanion(1347081180, R.string.IsEnabledMessage(), -1347081179, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage());
    }

    private void IsEnabledMessageCompanion(StockAssetsListViewHolder p0, int p1) {
        Object[] objArr = {this, p0, Integer.valueOf(p1)};
        ColorUtilsCompanion(919648537, R.string.IsEnabledMessage(), -919648537, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage());
    }

    private static /* synthetic */ void ColorUtils(StockAssetItemVO stockAssetItemVO, StockAssetsListAdapter stockAssetsListAdapter, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(stockAssetItemVO, stockAssetsListAdapter);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockAssetItemVO stockAssetItemVO, StockAssetsListAdapter stockAssetsListAdapter, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(stockAssetItemVO, stockAssetsListAdapter, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
    }
}
