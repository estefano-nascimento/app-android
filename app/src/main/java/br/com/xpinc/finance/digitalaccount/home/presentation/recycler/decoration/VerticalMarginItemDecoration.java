package br.com.xpinc.finance.digitalaccount.home.presentation.recycler.decoration;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.ToHomeSectionMapper;
import br.com.xpinc.finance.digitalaccount.home.presentation.recycler.DigitalAccountHomeSections;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.patterns.IMarginStrategy;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSections;
import br.com.xpinc.financecomponenents.recycler.home.model.OutRectSpacing;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/recycler/decoration/VerticalMarginItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Lbr/com/xpinc/financecomponenents/patterns/IMarginStrategy;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IMarginStrategy;)V", "Landroid/graphics/Rect;", "Landroid/view/View;", "p1", "Landroidx/recyclerview/widget/RecyclerView;", "p2", "Landroidx/recyclerview/widget/RecyclerView$State;", "p3", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "IsEnabledMessage", "(ILbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;)Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "IsEnabledMessageCompanion", "(ILbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;)Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/recycler/DigitalAccountHomeSections;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VerticalMarginItemDecoration extends RecyclerView.ItemDecoration implements IMarginStrategy {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final /* synthetic */ IMarginStrategy FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<Integer, DigitalAccountHomeSections> IsEnabledMessage;

    public VerticalMarginItemDecoration(IMarginStrategy iMarginStrategy) {
        Intrinsics.checkNotNullParameter(iMarginStrategy, "");
        this.FlutterError = iMarginStrategy;
        this.IsEnabledMessage = new ToHomeSectionMapper();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect p0, View p1, RecyclerView p2, RecyclerView.State p3) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        super.getItemOffsets(p0, p1, p2, p3);
        RecyclerView.Adapter adapter = p2.getAdapter();
        if (adapter == null) {
            throw new RuntimeException();
        }
        int i4 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            ViewGroup.LayoutParams layoutParams = p1.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "");
            ((RecyclerView.LayoutParams) layoutParams).getViewAdapterPosition();
            p2.getChildAdapterPosition(p1);
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = p1.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "");
        int viewAdapterPosition = ((RecyclerView.LayoutParams) layoutParams2).getViewAdapterPosition();
        int childAdapterPosition = p2.getChildAdapterPosition(p1);
        if (childAdapterPosition == -1) {
            return;
        }
        RecyclerView.Adapter adapter2 = p2.getAdapter();
        if ((adapter2 != null ? Integer.valueOf(adapter2.getItemCount()) : null) == null || childAdapterPosition < 0 || childAdapterPosition > r7.intValue() - 1) {
            return;
        }
        int itemViewType = adapter.getItemViewType(viewAdapterPosition);
        if (itemViewType == DigitalAccountHomeSections.ToggleMessage.ordinal()) {
            int i5 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            OutRectSpacing outRectSpacingIsEnabledMessageCompanion = IsEnabledMessageCompanion(childAdapterPosition, DigitalAccountHomeSections.ToggleMessage, this.IsEnabledMessage.IsEnabledMessageCompanion(Integer.valueOf(adapter.getItemViewType(childAdapterPosition + 1))));
            p0.bottom = outRectSpacingIsEnabledMessageCompanion.getBottom();
            p0.top = outRectSpacingIsEnabledMessageCompanion.getTop();
            return;
        }
        if (itemViewType == DigitalAccountHomeSections.Messages_gKt.ordinal()) {
            int i7 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            OutRectSpacing outRectSpacingIsEnabledMessage = IsEnabledMessage(childAdapterPosition, DigitalAccountHomeSections.Messages_gKt);
            p0.bottom = outRectSpacingIsEnabledMessage.getBottom();
            p0.top = outRectSpacingIsEnabledMessage.getTop();
            return;
        }
        if (itemViewType == DigitalAccountHomeSections.WakelockPlusApiCompanion.ordinal()) {
            p0.bottom = IsEnabledMessageCompanion(childAdapterPosition, DigitalAccountHomeSections.WakelockPlusApiCompanion, this.IsEnabledMessage.IsEnabledMessageCompanion(Integer.valueOf(adapter.getItemViewType(childAdapterPosition + 1)))).getBottom();
            return;
        }
        if (itemViewType == DigitalAccountHomeSections.ColorUtils.ordinal()) {
            p0.bottom = IsEnabledMessage(childAdapterPosition, DigitalAccountHomeSections.ColorUtils).getBottom();
            return;
        }
        if (itemViewType == DigitalAccountHomeSections.IsEnabledMessageCompanion.ordinal()) {
            p0.bottom = IsEnabledMessage(childAdapterPosition, DigitalAccountHomeSections.IsEnabledMessageCompanion).getBottom();
            return;
        }
        if (itemViewType == DigitalAccountHomeSections.FlutterError.ordinal()) {
            int i9 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                p0.bottom = IsEnabledMessage(childAdapterPosition, DigitalAccountHomeSections.FlutterError).getBottom();
                return;
            } else {
                p0.bottom = IsEnabledMessage(childAdapterPosition, DigitalAccountHomeSections.FlutterError).getBottom();
                throw null;
            }
        }
        if (itemViewType == DigitalAccountHomeSections.ColorUtilsCompanion.ordinal()) {
            p0.bottom = IsEnabledMessage(childAdapterPosition, DigitalAccountHomeSections.ColorUtilsCompanion).getBottom();
        } else if (itemViewType == DigitalAccountHomeSections.WakelockPlusApi.ordinal()) {
            int i10 = IsEnabledMessage + 11;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            p0.bottom = IsEnabledMessageCompanion(childAdapterPosition, DigitalAccountHomeSections.WakelockPlusApi, this.IsEnabledMessage.IsEnabledMessageCompanion(Integer.valueOf(adapter.getItemViewType(childAdapterPosition + 1)))).getBottom();
        }
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMarginStrategy
    public final OutRectSpacing IsEnabledMessageCompanion(int p0, IHomeSections p1, IHomeSections p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (i3 == 0) {
            return this.FlutterError.IsEnabledMessageCompanion(p0, p1, p2);
        }
        OutRectSpacing outRectSpacingIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(p0, p1, p2);
        int i4 = 77 / 0;
        return outRectSpacingIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMarginStrategy
    public final OutRectSpacing IsEnabledMessage(int p0, IHomeSections p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        OutRectSpacing outRectSpacingIsEnabledMessage = this.FlutterError.IsEnabledMessage(p0, p1);
        int i4 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return outRectSpacingIsEnabledMessage;
    }
}
