package br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.decoration;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.activation.R;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionListElementVOIdentifier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/recycler/decoration/MarginItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Rect;", "Landroid/view/View;", "p1", "Landroidx/recyclerview/widget/RecyclerView;", "p2", "Landroidx/recyclerview/widget/RecyclerView$State;", "p3", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "FlutterError", "Landroid/content/Context;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MarginItemDecoration extends RecyclerView.ItemDecoration {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;

    public MarginItemDecoration(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect p0, View p1, RecyclerView p2, RecyclerView.State p3) throws Exception {
        Pair pair;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        super.getItemOffsets(p0, p1, p2, p3);
        RecyclerView.Adapter adapter = p2.getAdapter();
        if (adapter == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = p1.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        int itemViewType = adapter.getItemViewType(((RecyclerView.LayoutParams) layoutParams).getViewAdapterPosition());
        TermAndConditionListElementVOIdentifier.Companion companion = TermAndConditionListElementVOIdentifier.INSTANCE;
        int i2 = WhenMappings.$EnumSwitchMapping$0[TermAndConditionListElementVOIdentifier.Companion.IsEnabledMessage(itemViewType).ordinal()];
        if (i2 != 1) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 119;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0 ? i2 != 2 : i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = i3 + 107;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            pair = TuplesKt.to(0, Integer.valueOf(this.IsEnabledMessageCompanion.getResources().getDimensionPixelOffset(R.dimen.ColorUtils)));
        } else {
            pair = TuplesKt.to(Integer.valueOf(this.IsEnabledMessageCompanion.getResources().getDimensionPixelSize(R.dimen.ColorUtilsCompanion)), Integer.valueOf(this.IsEnabledMessageCompanion.getResources().getDimensionPixelOffset(R.dimen.ColorUtils)));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        p0.left = iIntValue;
        p0.right = iIntValue;
        p0.top = iIntValue2;
        int i7 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[TermAndConditionListElementVOIdentifier.values().length];
            try {
                iArr[TermAndConditionListElementVOIdentifier.TITLE.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TermAndConditionListElementVOIdentifier.CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }
}
