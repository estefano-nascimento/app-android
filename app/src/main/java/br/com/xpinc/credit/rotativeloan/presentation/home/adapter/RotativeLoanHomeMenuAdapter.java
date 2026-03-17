package br.com.xpinc.credit.rotativeloan.presentation.home.adapter;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanHomeMenuItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel;
import br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeMenuAdapter;
import com.xpinc.soma.cells.cell.SomaCell;
import com.xpinc.soma.cells.cell.SomaCellControlType;
import com.xpinc.soma.cells.cell.SomaCellImageType;
import com.xpinc.soma.cells.cell.SomaCellVO;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B'\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R,\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeMenuAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItem;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeMenuAdapter$RotativeLoanHomeMenuViewHolder;", "Lkotlin/Function3;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;", "", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeMenuAdapter$RotativeLoanHomeMenuViewHolder;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeMenuAdapter$RotativeLoanHomeMenuViewHolder;I)V", "IsEnabledMessage", "Lkotlin/jvm/functions/Function3;", "FlutterError", "RotativeLoanHomeMenuViewHolder", "ItemDiff"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanHomeMenuAdapter extends ListAdapter<RotativeLoanHomeModel.MenuItem, RotativeLoanHomeMenuViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function3<RotativeLoanHomeModel.MenuItemAction, String, String, Unit> FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((RotativeLoanHomeMenuViewHolder) viewHolder, i);
        if (i4 == 0) {
            int i5 = 35 / 0;
        }
        int i6 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanHomeMenuViewHolder rotativeLoanHomeMenuViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        if (i4 != 0) {
            return rotativeLoanHomeMenuViewHolderColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RotativeLoanHomeMenuAdapter(Function3<? super RotativeLoanHomeModel.MenuItemAction, ? super String, ? super String, Unit> function3) {
        super(new ItemDiff());
        Intrinsics.checkNotNullParameter(function3, "");
        this.FlutterError = function3;
    }

    private static RotativeLoanHomeMenuViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RotativeLoanHomeMenuItemBinding rotativeLoanHomeMenuItemBindingIsEnabledMessage = RotativeLoanHomeMenuItemBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(rotativeLoanHomeMenuItemBindingIsEnabledMessage, "");
        RotativeLoanHomeMenuViewHolder rotativeLoanHomeMenuViewHolder = new RotativeLoanHomeMenuViewHolder(rotativeLoanHomeMenuItemBindingIsEnabledMessage);
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanHomeMenuViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessageCompanion(RotativeLoanHomeMenuViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            p0.IsEnabledMessageCompanion((RotativeLoanHomeModel.MenuItem) obj, this.FlutterError);
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj2 = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj2, "");
        p0.IsEnabledMessageCompanion((RotativeLoanHomeModel.MenuItem) obj2, this.FlutterError);
        throw null;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeMenuAdapter$RotativeLoanHomeMenuViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanHomeMenuItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanHomeMenuItemBinding;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItem;", "Lkotlin/Function3;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;", "", "", "p1", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItem;Lkotlin/jvm/functions/Function3;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanHomeMenuItemBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RotativeLoanHomeMenuViewHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final RotativeLoanHomeMenuItemBinding IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RotativeLoanHomeMenuViewHolder(RotativeLoanHomeMenuItemBinding rotativeLoanHomeMenuItemBinding) {
            super(rotativeLoanHomeMenuItemBinding.ColorUtilsCompanion());
            Intrinsics.checkNotNullParameter(rotativeLoanHomeMenuItemBinding, "");
            this.IsEnabledMessage = rotativeLoanHomeMenuItemBinding;
        }

        private static final Unit ColorUtils(Function3 function3, RotativeLoanHomeModel.MenuItem menuItem) {
            int i = 2 % 2;
            int i2 = FlutterError + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(function3, "");
            Intrinsics.checkNotNullParameter(menuItem, "");
            function3.invoke(menuItem.getAction(), menuItem.getAnalyticsItemId(), menuItem.getDescription());
            Unit unit = Unit.INSTANCE;
            int i4 = FlutterError + 37;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        public final void IsEnabledMessageCompanion(final RotativeLoanHomeModel.MenuItem p0, final Function3<? super RotativeLoanHomeModel.MenuItemAction, ? super String, ? super String, Unit> p1) {
            SomaCellImageType.TextOnly icon;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            SomaCell somaCell = this.IsEnabledMessage.ColorUtilsCompanion;
            Intrinsics.checkNotNull(somaCell);
            Object obj = null;
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaCell, false, true, null, 5);
            Context context = somaCell.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, p0.getIcon());
            SpannableStringBuilder spannableStringBuilderIsEnabledMessage = StyleTextExtensionKt.IsEnabledMessage(p0.getDescription(), new Style[0]);
            if (iIsEnabledMessageCompanion != 0) {
                icon = new SomaCellImageType.Icon(iIsEnabledMessageCompanion, 0, null, 6, null);
            } else {
                icon = SomaCellImageType.TextOnly.INSTANCE;
                int i2 = FlutterError + 105;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
            }
            somaCell.setSomaCellVO(new SomaCellVO(spannableStringBuilderIsEnabledMessage, null, null, true, new SomaCellControlType.ChevronRight(null, 1, null), icon, new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeMenuAdapter$RotativeLoanHomeMenuViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 91;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitColorUtilsCompanion = RotativeLoanHomeMenuAdapter.RotativeLoanHomeMenuViewHolder.ColorUtilsCompanion(p1, p0);
                    int i7 = IsEnabledMessageCompanion + 63;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    return unitColorUtilsCompanion;
                }
            }, 6, null));
            somaCell.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            somaCell.IsEnabledMessageCompanion();
            int i4 = FlutterError + 105;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Unit ColorUtilsCompanion(Function3 function3, RotativeLoanHomeModel.MenuItem menuItem) {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitColorUtils = ColorUtils(function3, menuItem);
            int i4 = FlutterError + 87;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return unitColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeMenuAdapter$ItemDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItem;", "<init>", "()V", "p0", "p1", "", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItem;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItem;)Z", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemDiff extends DiffUtil.ItemCallback<RotativeLoanHomeModel.MenuItem> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(RotativeLoanHomeModel.MenuItem menuItem, RotativeLoanHomeModel.MenuItem menuItem2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(menuItem, menuItem2);
            int i4 = FlutterError + 83;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return zIsEnabledMessageCompanion;
            }
            throw null;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(RotativeLoanHomeModel.MenuItem menuItem, RotativeLoanHomeModel.MenuItem menuItem2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean zColorUtils = ColorUtils(menuItem, menuItem2);
            int i4 = FlutterError + 99;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return zColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
        
            r4 = br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeMenuAdapter.ItemDiff.FlutterError + 41;
            br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeMenuAdapter.ItemDiff.IsEnabledMessage = r4 % 128;
            r4 = r4 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0022, code lost:
        
            if (r4.hashCode() == r5.hashCode()) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:
        
            if (r4.hashCode() == r5.hashCode()) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static boolean ColorUtils(br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.MenuItem r4, br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.MenuItem r5) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeMenuAdapter.ItemDiff.IsEnabledMessage
                int r1 = r1 + 123
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeMenuAdapter.ItemDiff.FlutterError = r2
                int r1 = r1 % r0
                r2 = 0
                java.lang.String r3 = ""
                if (r1 != 0) goto L25
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                int r4 = r4.hashCode()
                int r5 = r5.hashCode()
                r1 = 97
                int r1 = r1 / r2
                if (r4 != r5) goto L37
                goto L35
            L25:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                int r4 = r4.hashCode()
                int r5 = r5.hashCode()
                if (r4 != r5) goto L37
            L35:
                r2 = 1
                goto L40
            L37:
                int r4 = br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeMenuAdapter.ItemDiff.FlutterError
                int r4 = r4 + 41
                int r5 = r4 % 128
                br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeMenuAdapter.ItemDiff.IsEnabledMessage = r5
                int r4 = r4 % r0
            L40:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeMenuAdapter.ItemDiff.ColorUtils(br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel$MenuItem, br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel$MenuItem):boolean");
        }

        private static boolean IsEnabledMessageCompanion(RotativeLoanHomeModel.MenuItem p0, RotativeLoanHomeModel.MenuItem p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0, p1);
            int i4 = IsEnabledMessage + 99;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return zAreEqual;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
