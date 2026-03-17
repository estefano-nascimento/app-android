package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeSections;
import br.com.xpinc.financecomponenents.patterns.IMarginStrategy;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSections;
import br.com.xpinc.financecomponenents.recycler.home.model.OutRectSpacing;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/recycler/VerticalMarginItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Lbr/com/xpinc/financecomponenents/patterns/IMarginStrategy;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IMarginStrategy;)V", "Landroid/graphics/Rect;", "Landroid/view/View;", "p1", "Landroidx/recyclerview/widget/RecyclerView;", "p2", "Landroidx/recyclerview/widget/RecyclerView$State;", "p3", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "IsEnabledMessage", "(ILbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;)Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "IsEnabledMessageCompanion", "(ILbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;)Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VerticalMarginItemDecoration extends RecyclerView.ItemDecoration implements IMarginStrategy {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final /* synthetic */ IMarginStrategy FlutterError;

    public VerticalMarginItemDecoration(IMarginStrategy iMarginStrategy) {
        Intrinsics.checkNotNullParameter(iMarginStrategy, "");
        this.FlutterError = iMarginStrategy;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect p0, View p1, RecyclerView p2, RecyclerView.State p3) {
        Integer numValueOf;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        super.getItemOffsets(p0, p1, p2, p3);
        RecyclerView.Adapter adapter = p2.getAdapter();
        if (adapter == null) {
            throw new RuntimeException();
        }
        ViewGroup.LayoutParams layoutParams = p1.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        int viewAdapterPosition = ((RecyclerView.LayoutParams) layoutParams).getViewAdapterPosition();
        int childAdapterPosition = p2.getChildAdapterPosition(p1);
        if (childAdapterPosition == -1) {
            return;
        }
        RecyclerView.Adapter adapter2 = p2.getAdapter();
        if (adapter2 != null) {
            int i2 = ColorUtilsCompanion + 51;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            numValueOf = Integer.valueOf(adapter2.getItemCount());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || childAdapterPosition < 0 || childAdapterPosition > numValueOf.intValue() - 1) {
            return;
        }
        int itemViewType = adapter.getItemViewType(viewAdapterPosition);
        if (itemViewType == InvestmentAccountHomeSections.TITLE.ordinal()) {
            InvestmentAccountHomeSections.Companion companion = InvestmentAccountHomeSections.INSTANCE;
            OutRectSpacing outRectSpacingIsEnabledMessageCompanion = IsEnabledMessageCompanion(childAdapterPosition, InvestmentAccountHomeSections.TITLE, InvestmentAccountHomeSections.Companion.IsEnabledMessageCompanion(adapter.getItemViewType(childAdapterPosition + 1)));
            p0.bottom = outRectSpacingIsEnabledMessageCompanion.getBottom();
            p0.top = outRectSpacingIsEnabledMessageCompanion.getTop();
            return;
        }
        if (itemViewType == InvestmentAccountHomeSections.SHORTCUT.ordinal()) {
            p0.bottom = IsEnabledMessage(childAdapterPosition, InvestmentAccountHomeSections.SHORTCUT).getBottom();
            return;
        }
        if (itemViewType == InvestmentAccountHomeSections.ASSISTANCE.ordinal()) {
            int i4 = ColorUtilsCompanion + 63;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                OutRectSpacing outRectSpacingIsEnabledMessage = IsEnabledMessage(childAdapterPosition, InvestmentAccountHomeSections.ASSISTANCE);
                p0.bottom = outRectSpacingIsEnabledMessage.getBottom();
                p0.top = outRectSpacingIsEnabledMessage.getTop();
                return;
            } else {
                OutRectSpacing outRectSpacingIsEnabledMessage2 = IsEnabledMessage(childAdapterPosition, InvestmentAccountHomeSections.ASSISTANCE);
                p0.bottom = outRectSpacingIsEnabledMessage2.getBottom();
                p0.top = outRectSpacingIsEnabledMessage2.getTop();
                throw null;
            }
        }
        if (itemViewType == InvestmentAccountHomeSections.BANK_CARD.ordinal()) {
            p0.bottom = IsEnabledMessage(childAdapterPosition, InvestmentAccountHomeSections.BANK_CARD).getBottom();
            return;
        }
        if (itemViewType == InvestmentAccountHomeSections.TRANSACTIONS.ordinal()) {
            int i5 = ColorUtils + 15;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            InvestmentAccountHomeSections.Companion companion2 = InvestmentAccountHomeSections.INSTANCE;
            p0.bottom = IsEnabledMessageCompanion(childAdapterPosition, InvestmentAccountHomeSections.TRANSACTIONS, InvestmentAccountHomeSections.Companion.IsEnabledMessageCompanion(adapter.getItemViewType(childAdapterPosition + 1))).getBottom();
        }
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMarginStrategy
    public final OutRectSpacing IsEnabledMessageCompanion(int p0, IHomeSections p1, IHomeSections p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        OutRectSpacing outRectSpacingIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(p0, p1, p2);
        int i4 = ColorUtilsCompanion + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
        return outRectSpacingIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMarginStrategy
    public final OutRectSpacing IsEnabledMessage(int p0, IHomeSections p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        OutRectSpacing outRectSpacingIsEnabledMessage = this.FlutterError.IsEnabledMessage(p0, p1);
        int i4 = ColorUtilsCompanion + 47;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return outRectSpacingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
