package br.com.xpinc.mobile.soma.list.presentation.adapters;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO;
import br.com.xpinc.mobile.soma.list.presentation.SomaXpListHeaderView;
import br.com.xpinc.mobile.soma.list.presentation.SomaXpListItemView;
import br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter;
import br.com.xpinc.mobile.soma.list.util.decorators.StickHeaderItemDecoration;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.internal.gtm.zznx;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0004&'(%B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0014J!\u0010\u0019\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00100\u001e8\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b\u0016\u0010!R\u0014\u0010#\u001a\u00020\"8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/presentation/adapters/SomaXpListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/list/util/decorators/StickHeaderItemDecoration$StickyHeaderInterface;", "", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "", "IsEnabledMessageCompanion", "(I)Z", "ColorUtilsCompanion", "FlutterError", "Landroid/view/View;", "(Landroid/view/View;I)V", "IsEnabledMessage", "Ljava/util/List;", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Item;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Landroidx/recyclerview/widget/RecyclerView$LayoutParams;", "ColorUtils", "()Landroidx/recyclerview/widget/RecyclerView$LayoutParams;", "Companion", "ListHeaderViewHolder", "ListItemViewHolder", "ListEmptyViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements StickHeaderItemDecoration.StickyHeaderInterface {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function1<? super SomaXpListItemVO.Item, Unit> FlutterError;
    private final List<SomaXpListItemVO> IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~((~i) | i2 | i5);
        int i8 = ~((~i2) | i);
        int i9 = ~i5;
        int i10 = i8 | (~(i9 | i));
        int i11 = ~(i9 | i2);
        int i12 = i + i2 + i3 + ((-1568348280) * i4) + (1617068012 * i6);
        int i13 = i12 * i12;
        int i14 = (((-430874860) * i) - 739508224) + (1544986862 * i2) + (i7 * 987930861) + ((-987930861) * i10) + (987930861 * i11) + (557056000 * i3) + ((-1885339648) * i4) + (1743781888 * i6) + (858456064 * i13);
        int i15 = (i * (-973781596)) + 539565670 + (i2 * (-973779706)) + (i7 * 945) + (i10 * (-945)) + (i11 * 945) + (i3 * (-973780651)) + (i4 * 424585256) + (i6 * 537576796) + (i13 * 1078394880);
        if (i14 + (i15 * i15 * 192741376) != 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        int i16 = 2 % 2;
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
        int i17 = FlutterError + 47;
        IsEnabledMessageCompanion = i17 % 128;
        int i18 = i17 % 2;
        return layoutParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SomaXpListAdapter(List<? extends SomaXpListItemVO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage = list;
        this.FlutterError = new Function1() { // from class: br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 25;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Unit unitColorUtils = SomaXpListAdapter.ColorUtils((SomaXpListItemVO.Item) obj);
                if (i3 == 0) {
                    int i4 = 18 / 0;
                }
                int i5 = FlutterError + 53;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        };
    }

    private static final Unit FlutterError(SomaXpListItemVO.Item item) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(item, "");
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(item, "");
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == 0) {
            Context context = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaXpListHeaderView somaXpListHeaderView = new SomaXpListHeaderView(context, null, 0, 6, null);
            int iColorUtils = zznx.ColorUtils();
            somaXpListHeaderView.setLayoutParams((RecyclerView.LayoutParams) IsEnabledMessageCompanion(1984196923, -1984196922, zznx.ColorUtils(), zznx.ColorUtils(), iColorUtils, zznx.ColorUtils(), new Object[0]));
            ListHeaderViewHolder listHeaderViewHolder = new ListHeaderViewHolder(somaXpListHeaderView);
            int i3 = IsEnabledMessageCompanion + 119;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return listHeaderViewHolder;
            }
            int i4 = 4 / 4;
            return listHeaderViewHolder;
        }
        int i5 = FlutterError + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0 ? p1 == 2 : p1 == 2) {
            Context context2 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            SomaXpListItemView somaXpListItemView = new SomaXpListItemView(context2, null, 0, 6, null);
            somaXpListItemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
            return new ListEmptyViewHolder(somaXpListItemView);
        }
        Context context3 = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        SomaXpListItemView somaXpListItemView2 = new SomaXpListItemView(context3, null, 0, 6, null);
        int iColorUtils2 = zznx.ColorUtils();
        somaXpListItemView2.setLayoutParams((RecyclerView.LayoutParams) IsEnabledMessageCompanion(1984196923, -1984196922, zznx.ColorUtils(), zznx.ColorUtils(), iColorUtils2, zznx.ColorUtils(), new Object[0]));
        return new ListItemViewHolder(this, somaXpListItemView2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessage.size();
        int i4 = FlutterError + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return size;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r1
      0x0027: PHI (r1v5 int) = (r1v4 int), (r1v12 int) binds: [B:8:0x0025, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r5, int r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.IsEnabledMessageCompanion
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            int r1 = r6 >> 1
            int r3 = r4.getItemCount()
            if (r3 <= r1) goto L2a
            goto L27
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            int r1 = r6 + 1
            int r3 = r4.getItemCount()
            if (r3 <= r1) goto L2a
        L27:
            r4.getItemViewType(r1)
        L2a:
            java.util.List<br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO> r1 = r4.IsEnabledMessage
            java.lang.Object r6 = r1.get(r6)
            br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO r6 = (br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO) r6
            boolean r1 = r6 instanceof br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO.Header
            if (r1 == 0) goto L3e
            br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter$ListHeaderViewHolder r5 = (br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.ListHeaderViewHolder) r5
            br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO$Header r6 = (br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO.Header) r6
            r5.IsEnabledMessageCompanion(r6)
            return
        L3e:
            boolean r1 = r6 instanceof br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO.Item
            if (r1 == 0) goto L53
            int r1 = br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.FlutterError
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter$ListItemViewHolder r5 = (br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.ListItemViewHolder) r5
            br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO$Item r6 = (br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO.Item) r6
            r5.FlutterError(r6)
            return
        L53:
            boolean r0 = r6 instanceof br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO.Empty
            if (r0 == 0) goto L5f
            br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter$ListEmptyViewHolder r5 = (br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.ListEmptyViewHolder) r5
            br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO$Empty r6 = (br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO.Empty) r6
            r5.ColorUtilsCompanion(r6)
            return
        L5f:
            android.view.View r5 = r5.itemView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            br.com.xpinc.mobile.soma.base.statecomponent.StateComponentKt.IsEnabledMessageCompanion(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int getItemViewType(int r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            java.util.List<br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO> r1 = r3.IsEnabledMessage
            java.lang.Object r4 = r1.get(r4)
            br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO r4 = (br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO) r4
            boolean r1 = r4 instanceof br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO.Header
            if (r1 != 0) goto L31
            int r1 = br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.IsEnabledMessageCompanion
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.FlutterError = r2
            int r1 = r1 % r0
            br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO$HeaderSkeleton r1 = br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO.HeaderSkeleton.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r1 != 0) goto L31
            int r1 = br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.FlutterError
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            boolean r4 = r4 instanceof br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO.Empty
            if (r4 == 0) goto L2f
            r4 = r0
            goto L40
        L2f:
            r4 = 1
            goto L40
        L31:
            int r4 = br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.IsEnabledMessageCompanion
            int r4 = r4 + 115
            int r1 = r4 % 128
            br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.FlutterError = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L3f
            r4 = 4
            int r4 = r4 % 5
        L3f:
            r4 = 0
        L40:
            int r1 = br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.IsEnabledMessageCompanion
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L4c
            return r4
        L4c:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter.getItemViewType(int):int");
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/presentation/adapters/SomaXpListAdapter$ListHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListHeaderView;", "p0", "<init>", "(Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListHeaderView;)V", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Header;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Header;)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListHeaderView;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ListHeaderViewHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final SomaXpListHeaderView ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ListHeaderViewHolder(SomaXpListHeaderView somaXpListHeaderView) {
            super(somaXpListHeaderView);
            Intrinsics.checkNotNullParameter(somaXpListHeaderView, "");
            this.ColorUtilsCompanion = somaXpListHeaderView;
        }

        public final void IsEnabledMessageCompanion(SomaXpListItemVO.Header p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.ColorUtils(p0);
            int i4 = IsEnabledMessageCompanion + 13;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/presentation/adapters/SomaXpListAdapter$ListItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListItemView;", "p0", "<init>", "(Lbr/com/xpinc/mobile/soma/list/presentation/adapters/SomaXpListAdapter;Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListItemView;)V", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Item;", "", "p1", "", "FlutterError", "(Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Item;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListItemView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ListItemViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        final /* synthetic */ SomaXpListAdapter ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final SomaXpListItemView FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ListItemViewHolder(SomaXpListAdapter somaXpListAdapter, SomaXpListItemView somaXpListItemView) {
            super(somaXpListItemView);
            Intrinsics.checkNotNullParameter(somaXpListItemView, "");
            this.ColorUtilsCompanion = somaXpListAdapter;
            this.FlutterError = somaXpListItemView;
        }

        public final void FlutterError(final SomaXpListItemVO.Item item) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(item, "");
            this.FlutterError.ColorUtils(item);
            Context context = this.FlutterError.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            int iColorUtils = (int) ContextExtensionKt.ColorUtils(context, R.attr._BOUNDARY);
            SomaXpListItemView somaXpListItemView = this.FlutterError;
            final SomaXpListAdapter somaXpListAdapter = this.ColorUtilsCompanion;
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(iColorUtils, 0, iColorUtils, 0);
            somaXpListItemView.setLayoutParams(layoutParams);
            somaXpListItemView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter$ListItemViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 75;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    SomaXpListAdapter.ListItemViewHolder.ColorUtils(somaXpListAdapter, item, view);
                    int i5 = FlutterError + 41;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            int i2 = ColorUtils + 125;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final void IsEnabledMessage(SomaXpListAdapter somaXpListAdapter, SomaXpListItemVO.Item item) {
            int i = 2 % 2;
            int i2 = FlutterError + 109;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(somaXpListAdapter, "");
                Intrinsics.checkNotNullParameter(item, "");
                somaXpListAdapter.IsEnabledMessageCompanion().invoke(item);
            } else {
                Intrinsics.checkNotNullParameter(somaXpListAdapter, "");
                Intrinsics.checkNotNullParameter(item, "");
                somaXpListAdapter.IsEnabledMessageCompanion().invoke(item);
                int i3 = 80 / 0;
            }
        }

        private static /* synthetic */ void FlutterError(SomaXpListAdapter somaXpListAdapter, SomaXpListItemVO.Item item, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                IsEnabledMessage(somaXpListAdapter, item);
                Callback.onClick_exit();
                int i4 = FlutterError + 77;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 87 / 0;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void ColorUtils(SomaXpListAdapter somaXpListAdapter, SomaXpListItemVO.Item item, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 25;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(somaXpListAdapter, item, view);
            if (i3 != 0) {
                throw null;
            }
            int i4 = FlutterError + 47;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/presentation/adapters/SomaXpListAdapter$ListEmptyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListItemView;", "p0", "<init>", "(Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListItemView;)V", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Empty;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Empty;)V", "Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListItemView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ListEmptyViewHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final SomaXpListItemView ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ListEmptyViewHolder(SomaXpListItemView somaXpListItemView) {
            super(somaXpListItemView);
            Intrinsics.checkNotNullParameter(somaXpListItemView, "");
            this.ColorUtilsCompanion = somaXpListItemView;
        }

        public final void ColorUtilsCompanion(SomaXpListItemVO.Empty p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 3;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                SomaXpListItemView.IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion, p0}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 194394857, -194394857);
                return;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            SomaXpListItemView.IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion, p0}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 194394857, -194394857);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        boolean z = false;
        SomaXpListAdapter somaXpListAdapter = (SomaXpListAdapter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SomaXpListItemVO somaXpListItemVO = (SomaXpListItemVO) CollectionsKt.getOrNull(somaXpListAdapter.IsEnabledMessage, iIntValue);
        if (somaXpListItemVO != null) {
            int i4 = IsEnabledMessageCompanion;
            int i5 = i4 + 85;
            FlutterError = i5 % 128;
            boolean z2 = somaXpListItemVO instanceof SomaXpListItemVO.Header;
            if (i5 % 2 != 0) {
                throw null;
            }
            int i6 = i4 + 95;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    @Override // br.com.xpinc.mobile.soma.list.util.decorators.StickHeaderItemDecoration.StickyHeaderInterface
    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.layout.IsEnabledMessage;
        if (i3 != 0) {
            return i4;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.soma.list.util.decorators.StickHeaderItemDecoration.StickyHeaderInterface
    public final int FlutterError(int p0) {
        int i = 2 % 2;
        while (p0 >= 0) {
            if (((Boolean) IsEnabledMessageCompanion(-253134093, 253134093, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), new Object[]{this, Integer.valueOf(p0)})).booleanValue()) {
                return p0;
            }
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 21;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            p0--;
            int i5 = i2 + 37;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 4 % 3;
            }
        }
        return 0;
    }

    @Override // br.com.xpinc.mobile.soma.list.util.decorators.StickHeaderItemDecoration.StickyHeaderInterface
    public final void FlutterError(View p0, int p1) {
        int i = 2 % 2;
        if (p0 != null) {
            int i2 = IsEnabledMessageCompanion + 23;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ListAdapterHeaderBinding listAdapterHeaderBindingColorUtils = ListAdapterHeaderBinding.ColorUtils(p0);
            Intrinsics.checkNotNullExpressionValue(listAdapterHeaderBindingColorUtils, "");
            SomaXpListItemVO somaXpListItemVO = this.IsEnabledMessage.get(p1);
            Intrinsics.checkNotNull(somaXpListItemVO, "");
            SomaXpListItemVO.Header header = (SomaXpListItemVO.Header) somaXpListItemVO;
            listAdapterHeaderBindingColorUtils.IsEnabledMessage.setText(header.getTitle());
            listAdapterHeaderBindingColorUtils.ColorUtils.setText(header.getValue());
            int i4 = FlutterError + 23;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/presentation/adapters/SomaXpListAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.soma.list.util.decorators.StickHeaderItemDecoration.StickyHeaderInterface
    public final boolean IsEnabledMessageCompanion(int p0) {
        return ((Boolean) IsEnabledMessageCompanion(-253134093, 253134093, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), new Object[]{this, Integer.valueOf(p0)})).booleanValue();
    }

    public final Function1<SomaXpListItemVO.Item, Unit> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        throw null;
    }

    private static RecyclerView.LayoutParams ColorUtils() {
        int iColorUtils = zznx.ColorUtils();
        return (RecyclerView.LayoutParams) IsEnabledMessageCompanion(1984196923, -1984196922, zznx.ColorUtils(), zznx.ColorUtils(), iColorUtils, zznx.ColorUtils(), new Object[0]);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessage + 91;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(SomaXpListItemVO.Item item) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(item);
        }
        FlutterError(item);
        throw null;
    }
}
