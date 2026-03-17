package br.com.xp.dynamic.component;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.OptionFilterVO;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.extensions.LayoutContainer;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\b2\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R4\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00198\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xp/dynamic/component/SelectableSimpleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/dynamic/component/SelectableSimpleAdapter$ViewHolder;", "<init>", "()V", "", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", FirebaseAnalytics.Param.ITEMS, "", "setItems", "(Ljava/util/List;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lbr/com/xp/dynamic/component/SelectableSimpleAdapter$ViewHolder;", "holder", "position", "onBindViewHolder", "(Lbr/com/xp/dynamic/component/SelectableSimpleAdapter$ViewHolder;I)V", "", "Ljava/util/List;", "Lkotlin/Function2;", "onItemClick", "Lkotlin/jvm/functions/Function2;", "getOnItemClick", "()Lkotlin/jvm/functions/Function2;", "setOnItemClick", "(Lkotlin/jvm/functions/Function2;)V", "ViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectableSimpleAdapter extends RecyclerView.Adapter<ViewHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final List<OptionFilterVO> items = new ArrayList();
    private Function2<? super Integer, ? super OptionFilterVO, Unit> onItemClick = new Function2() { // from class: br.com.xp.dynamic.component.SelectableSimpleAdapter$$ExternalSyntheticLambda1
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unit$r8$lambda$YcSNjPOeXWTZtDJvuuJlPTYC1B4 = SelectableSimpleAdapter.$r8$lambda$YcSNjPOeXWTZtDJvuuJlPTYC1B4(((Integer) obj).intValue(), (OptionFilterVO) obj2);
            int i4 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return unit$r8$lambda$YcSNjPOeXWTZtDJvuuJlPTYC1B4;
            }
            throw null;
        }
    };

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        onBindViewHolder((ViewHolder) viewHolder, i);
        int i5 = IsEnabledMessageCompanion + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ViewHolder viewHolderOnCreateViewHolder = onCreateViewHolder(viewGroup, i);
        if (i4 == 0) {
            int i5 = 36 / 0;
        }
        int i6 = ColorUtils + 69;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return viewHolderOnCreateViewHolder;
    }

    private static final Unit onItemClick$lambda$0(int i, OptionFilterVO optionFilterVO) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 61;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(optionFilterVO, "");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(optionFilterVO, "");
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    public final void setItems(List<OptionFilterVO> items) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(items, "");
            this.items.clear();
            this.items.addAll(items);
            notifyDataSetChanged();
            return;
        }
        Intrinsics.checkNotNullParameter(items, "");
        this.items.clear();
        this.items.addAll(items);
        notifyDataSetChanged();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.items.size();
            throw null;
        }
        int size = this.items.size();
        int i3 = IsEnabledMessageCompanion + 27;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return size;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewHolder viewHolder = new ViewHolder(this, new XPDynamicSelectableTextView(context, null));
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return viewHolder;
    }

    private static final void onBindViewHolder$lambda$3$lambda$2$lambda$1(SelectableSimpleAdapter selectableSimpleAdapter, int i, OptionFilterVO optionFilterVO, XPDynamicSelectableTextView xPDynamicSelectableTextView, View view) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(selectableSimpleAdapter, "");
            Intrinsics.checkNotNullParameter(optionFilterVO, "");
            Intrinsics.checkNotNullParameter(xPDynamicSelectableTextView, "");
            selectableSimpleAdapter.onItemClick.invoke(Integer.valueOf(i), optionFilterVO);
            z = false;
        } else {
            Intrinsics.checkNotNullParameter(selectableSimpleAdapter, "");
            Intrinsics.checkNotNullParameter(optionFilterVO, "");
            Intrinsics.checkNotNullParameter(xPDynamicSelectableTextView, "");
            selectableSimpleAdapter.onItemClick.invoke(Integer.valueOf(i), optionFilterVO);
            z = true;
        }
        xPDynamicSelectableTextView.setLoading(z);
        xPDynamicSelectableTextView.showProgress();
        int i4 = ColorUtils + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBindViewHolder(br.com.xp.dynamic.component.SelectableSimpleAdapter.ViewHolder r5, final int r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.util.List<br.com.xp.dynamic.data.model.OptionFilterVO> r2 = r4.items
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r2, r6)
            br.com.xp.dynamic.data.model.OptionFilterVO r2 = (br.com.xp.dynamic.data.model.OptionFilterVO) r2
            if (r2 == 0) goto L67
            br.com.xp.dynamic.component.XPDynamicSelectableTextView r5 = r5.m134getContainerView()
            java.lang.String r3 = r2.getTitle()
            if (r3 != 0) goto L1d
            goto L1e
        L1d:
            r1 = r3
        L1e:
            r5.setText(r1)
            java.lang.Boolean r1 = r2.getSelected()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L35
            br.com.xp.dynamic.component.SelectableSimpleAdapter$$ExternalSyntheticLambda0 r1 = new br.com.xp.dynamic.component.SelectableSimpleAdapter$$ExternalSyntheticLambda0
            r1.<init>()
            r5.setOnClickListener(r1)
        L35:
            java.lang.Boolean r6 = r2.getSelected()
            r1 = 0
            if (r6 == 0) goto L64
            int r6 = br.com.xp.dynamic.component.SelectableSimpleAdapter.IsEnabledMessageCompanion
            int r6 = r6 + 21
            int r3 = r6 % 128
            br.com.xp.dynamic.component.SelectableSimpleAdapter.ColorUtils = r3
            int r6 = r6 % r0
            r3 = 1
            if (r6 != 0) goto L56
            java.lang.Boolean r6 = r2.getSelected()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            boolean r6 = r6.booleanValue()
            if (r6 == r3) goto L63
            goto L64
        L56:
            java.lang.Boolean r6 = r2.getSelected()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L64
        L63:
            r1 = r3
        L64:
            r5.setSelected(r1)
        L67:
            int r5 = br.com.xp.dynamic.component.SelectableSimpleAdapter.ColorUtils
            int r5 = r5 + 59
            int r6 = r5 % 128
            br.com.xp.dynamic.component.SelectableSimpleAdapter.IsEnabledMessageCompanion = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L73
            return
        L73:
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.SelectableSimpleAdapter.onBindViewHolder(br.com.xp.dynamic.component.SelectableSimpleAdapter$ViewHolder, int):void");
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/dynamic/component/SelectableSimpleAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkotlinx/android/extensions/LayoutContainer;", "Lbr/com/xp/dynamic/component/XPDynamicSelectableTextView;", "containerView", "<init>", "(Lbr/com/xp/dynamic/component/SelectableSimpleAdapter;Lbr/com/xp/dynamic/component/XPDynamicSelectableTextView;)V", "Lbr/com/xp/dynamic/component/XPDynamicSelectableTextView;", "getContainerView", "()Lbr/com/xp/dynamic/component/XPDynamicSelectableTextView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder implements LayoutContainer {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final XPDynamicSelectableTextView containerView;
        final /* synthetic */ SelectableSimpleAdapter this$0;

        public final /* bridge */ /* synthetic */ View getContainerView() {
            int i = 2 % 2;
            int i2 = FlutterError + 5;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            XPDynamicSelectableTextView xPDynamicSelectableTextViewM134getContainerView = m134getContainerView();
            if (i3 != 0) {
                return xPDynamicSelectableTextViewM134getContainerView;
            }
            throw null;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SelectableSimpleAdapter selectableSimpleAdapter, XPDynamicSelectableTextView xPDynamicSelectableTextView) {
            super(xPDynamicSelectableTextView);
            Intrinsics.checkNotNullParameter(xPDynamicSelectableTextView, "");
            this.this$0 = selectableSimpleAdapter;
            this.containerView = xPDynamicSelectableTextView;
        }

        /* JADX INFO: renamed from: getContainerView, reason: collision with other method in class */
        public final XPDynamicSelectableTextView m134getContainerView() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 79;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            XPDynamicSelectableTextView xPDynamicSelectableTextView = this.containerView;
            int i4 = i2 + 55;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 0 / 0;
            }
            return xPDynamicSelectableTextView;
        }
    }

    public final void setOnItemClick(Function2<? super Integer, ? super OptionFilterVO, Unit> function2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function2, "");
        this.onItemClick = function2;
        int i4 = IsEnabledMessageCompanion + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 28 / 0;
        }
    }

    public final Function2<Integer, OptionFilterVO, Unit> getOnItemClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Function2 function2 = this.onItemClick;
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        return function2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: instrumented$0$onBindViewHolder$-Lbr-com-xp-dynamic-component-SelectableSimpleAdapter$ViewHolder-I-V, reason: not valid java name */
    private static /* synthetic */ void m133x19ffe121(SelectableSimpleAdapter selectableSimpleAdapter, int i, OptionFilterVO optionFilterVO, XPDynamicSelectableTextView xPDynamicSelectableTextView, View view) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i4 == 0) {
                onBindViewHolder$lambda$3$lambda$2$lambda$1(selectableSimpleAdapter, i, optionFilterVO, xPDynamicSelectableTextView, view);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            onBindViewHolder$lambda$3$lambda$2$lambda$1(selectableSimpleAdapter, i, optionFilterVO, xPDynamicSelectableTextView, view);
            Callback.onClick_exit();
            int i5 = ColorUtils + 11;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$YcSNjPOeXWTZtDJvuuJlPTYC1B4(int i, OptionFilterVO optionFilterVO) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Unit unitOnItemClick$lambda$0 = onItemClick$lambda$0(i, optionFilterVO);
        if (i4 == 0) {
            int i5 = 63 / 0;
        }
        return unitOnItemClick$lambda$0;
    }

    public static /* synthetic */ void $r8$lambda$8ZK9kzjyZZj4dKwFmc_BhAljTKU(SelectableSimpleAdapter selectableSimpleAdapter, int i, OptionFilterVO optionFilterVO, XPDynamicSelectableTextView xPDynamicSelectableTextView, View view) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        m133x19ffe121(selectableSimpleAdapter, i, optionFilterVO, xPDynamicSelectableTextView, view);
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
