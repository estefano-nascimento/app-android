package br.com.xpinc.financecomponenents.bottomsheet.filter.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterChipModel;
import br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem;
import br.com.xpinc.financecomponenents.databinding.FinanceViewChipFilterBinding;
import com.google.common.primitives.ImmutableDoubleArray;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/filter/view/FilterChipView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/fragment/app/FragmentManager;", "p0", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/view/FilterChip;", "p1", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterChipModel;", "p2", "", "IsEnabledMessageCompanion", "(Landroidx/fragment/app/FragmentManager;Lbr/com/xpinc/financecomponenents/bottomsheet/filter/view/FilterChip;Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterChipModel;)V", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewChipFilterBinding;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewChipFilterBinding;", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItem;", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItem;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/view/IFilterActionListener;", "FlutterError", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/view/IFilterActionListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FilterChipView extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private FinanceViewChipFilterBinding ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private IFilterActionListener IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FilterItem IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FilterChipView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtilsCompanion + 103;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 61;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i9 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    public static final /* synthetic */ IFilterActionListener IsEnabledMessage(FilterChipView filterChipView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        IFilterActionListener iFilterActionListener = filterChipView.IsEnabledMessageCompanion;
        int i5 = i2 + 35;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 73 / 0;
        }
        return iFilterActionListener;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(FilterChipView filterChipView, FilterItem filterItem) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        filterChipView.IsEnabledMessage = filterItem;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterChipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        FinanceViewChipFilterBinding financeViewChipFilterBindingFlutterError = FinanceViewChipFilterBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(financeViewChipFilterBindingFlutterError, "");
        this.ColorUtils = financeViewChipFilterBindingFlutterError;
    }

    private static final Unit IsEnabledMessage(FilterChipView filterChipView, FragmentManager fragmentManager, FilterChip filterChip, FilterChipModel filterChipModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(filterChipView, "");
            Intrinsics.checkNotNullParameter(fragmentManager, "");
            Intrinsics.checkNotNullParameter(filterChip, "");
            Intrinsics.checkNotNullParameter(filterChipModel, "");
            filterChipView.IsEnabledMessageCompanion(fragmentManager, filterChip, filterChipModel);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(filterChipView, "");
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(filterChip, "");
        Intrinsics.checkNotNullParameter(filterChipModel, "");
        filterChipView.IsEnabledMessageCompanion(fragmentManager, filterChip, filterChipModel);
        int i3 = 95 / 0;
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion(FragmentManager p0, final FilterChip p1, FilterChipModel p2) {
        int i = 2 % 2;
        Object[] objArr = {new FilterBottomSheetFragment(), p0, new IFilterActionListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.filter.view.FilterChipView$onChipClicked$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.view.IFilterActionListener
            public final void FlutterError(FilterItem p02) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                FilterChipView.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, p02);
                p1.IsEnabledMessageCompanion(p02.getText());
                IFilterActionListener iFilterActionListenerIsEnabledMessage = FilterChipView.IsEnabledMessage(this.IsEnabledMessageCompanion);
                if (iFilterActionListenerIsEnabledMessage != null) {
                    int i5 = FlutterError + 5;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    iFilterActionListenerIsEnabledMessage.FlutterError(p02);
                    int i7 = FlutterError + 65;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }
            }
        }, p2.getFilterItemModel()};
        FilterBottomSheetFragment.ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), objArr, ImmutableDoubleArray.Builder.IsEnabledMessage(), 107289735, -107289735, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage());
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterChipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterChipView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FilterChipView filterChipView, FragmentManager fragmentManager, FilterChip filterChip, FilterChipModel filterChipModel) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(filterChipView, fragmentManager, filterChip, filterChipModel);
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return unitIsEnabledMessage;
    }
}
