package br.com.xpinc.mobile.soma.sheetaction.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.sheetaction.ActionCellView;
import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B5\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R(\u0010\u0017\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/adapter/ActionSheetCellAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView$ActionViewVO;", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "", "p1", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "ColorUtils", "Ljava/util/List;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "ActionSheetCellViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActionSheetCellAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<ActionCellView.ActionViewVO<?>> IsEnabledMessage;
    private Function1<? super ActionViewData<?>, Unit> IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public ActionSheetCellAdapter(List<? extends ActionCellView.ActionViewVO<?>> list, Function1<? super ActionViewData<?>, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage = list;
        this.IsEnabledMessageCompanion = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ActionCellView actionCellView = new ActionCellView(context, null, 0, 6, null);
        actionCellView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        ActionSheetCellViewHolder actionSheetCellViewHolder = new ActionSheetCellViewHolder(actionCellView);
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return actionSheetCellViewHolder;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessage.size();
        int i4 = FlutterError + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return size;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!(p0 instanceof ActionSheetCellViewHolder))) {
            int i2 = IsEnabledMessage + 99;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ((ActionSheetCellViewHolder) p0).FlutterError(this.IsEnabledMessage.get(p1), this.IsEnabledMessageCompanion);
        }
        int i4 = IsEnabledMessage + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 68 / 0;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000b\u001a\u00020\t2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00062\u0018\u0010\n\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/adapter/ActionSheetCellAdapter$ActionSheetCellViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView;", "p0", "<init>", "(Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView;)V", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView$ActionViewVO;", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "", "p1", "FlutterError", "(Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView$ActionViewVO;Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ActionSheetCellViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final ActionCellView IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActionSheetCellViewHolder(ActionCellView actionCellView) {
            super(actionCellView);
            Intrinsics.checkNotNullParameter(actionCellView, "");
            this.IsEnabledMessageCompanion = actionCellView;
        }

        public final void FlutterError(ActionCellView.ActionViewVO<?> p0, Function1<? super ActionViewData<?>, Unit> p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.IsEnabledMessageCompanion.ColorUtils(p0);
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion.ColorUtils(p0);
            if (p1 != null) {
                this.IsEnabledMessageCompanion.setOnActionClickListener(p1);
                int i3 = IsEnabledMessageCompanion + 7;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        }
    }
}
