package br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.adapter;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationLandingPageMenuItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.adapter.RotativeLoanActivationLandingPageMenuAdapter;
import com.xpinc.soma.cells.cell.SomaCell;
import com.xpinc.soma.cells.cell.SomaCellControlType;
import com.xpinc.soma.cells.cell.SomaCellImageType;
import com.xpinc.soma.cells.cell.SomaCellVO;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B'\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R,\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageMenuAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Menu;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageMenuAdapter$RotativeLoanActivationLandingPageMenuViewHolder;", "Lkotlin/Function3;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;", "", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageMenuAdapter$RotativeLoanActivationLandingPageMenuViewHolder;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageMenuAdapter$RotativeLoanActivationLandingPageMenuViewHolder;I)V", "FlutterError", "Lkotlin/jvm/functions/Function3;", "RotativeLoanActivationLandingPageMenuViewHolder", "ItemDiff"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationLandingPageMenuAdapter extends ListAdapter<RotativeLoanActivationLandingPageModel.Menu, RotativeLoanActivationLandingPageMenuViewHolder> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function3<RotativeLoanActivationLandingPageModel.Action, String, String, Unit> IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((RotativeLoanActivationLandingPageMenuViewHolder) viewHolder, i);
        int i5 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanActivationLandingPageMenuViewHolder rotativeLoanActivationLandingPageMenuViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        int i5 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return rotativeLoanActivationLandingPageMenuViewHolderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RotativeLoanActivationLandingPageMenuAdapter(Function3<? super RotativeLoanActivationLandingPageModel.Action, ? super String, ? super String, Unit> function3) {
        super(new ItemDiff());
        Intrinsics.checkNotNullParameter(function3, "");
        this.IsEnabledMessageCompanion = function3;
    }

    private static RotativeLoanActivationLandingPageMenuViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RotativeLoanActivationLandingPageMenuItemBinding rotativeLoanActivationLandingPageMenuItemBindingFlutterError = RotativeLoanActivationLandingPageMenuItemBinding.FlutterError(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(rotativeLoanActivationLandingPageMenuItemBindingFlutterError, "");
        RotativeLoanActivationLandingPageMenuViewHolder rotativeLoanActivationLandingPageMenuViewHolder = new RotativeLoanActivationLandingPageMenuViewHolder(rotativeLoanActivationLandingPageMenuItemBindingFlutterError);
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanActivationLandingPageMenuViewHolder;
        }
        throw null;
    }

    private void ColorUtilsCompanion(RotativeLoanActivationLandingPageMenuViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj2 = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNullExpressionValue(obj2, "");
            p0.FlutterError((RotativeLoanActivationLandingPageModel.Menu) obj2, this.IsEnabledMessageCompanion);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj3 = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj3, "");
        p0.FlutterError((RotativeLoanActivationLandingPageModel.Menu) obj3, this.IsEnabledMessageCompanion);
        int i3 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageMenuAdapter$RotativeLoanActivationLandingPageMenuViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanActivationLandingPageMenuItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanActivationLandingPageMenuItemBinding;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Menu;", "Lkotlin/Function3;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;", "", "", "p1", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Menu;Lkotlin/jvm/functions/Function3;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanActivationLandingPageMenuItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RotativeLoanActivationLandingPageMenuViewHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final RotativeLoanActivationLandingPageMenuItemBinding FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RotativeLoanActivationLandingPageMenuViewHolder(RotativeLoanActivationLandingPageMenuItemBinding rotativeLoanActivationLandingPageMenuItemBinding) {
            super(rotativeLoanActivationLandingPageMenuItemBinding.ColorUtilsCompanion());
            Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageMenuItemBinding, "");
            this.FlutterError = rotativeLoanActivationLandingPageMenuItemBinding;
        }

        private static final Unit IsEnabledMessage(Function3 function3, RotativeLoanActivationLandingPageModel.Menu menu) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 11;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(function3, "");
                Intrinsics.checkNotNullParameter(menu, "");
                function3.invoke(menu.getAction(), menu.getAnalyticsItemId(), menu.getDescription());
                Unit unit = Unit.INSTANCE;
                throw null;
            }
            Intrinsics.checkNotNullParameter(function3, "");
            Intrinsics.checkNotNullParameter(menu, "");
            function3.invoke(menu.getAction(), menu.getAnalyticsItemId(), menu.getDescription());
            Unit unit2 = Unit.INSTANCE;
            int i3 = FlutterError + 47;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return unit2;
            }
            obj.hashCode();
            throw null;
        }

        public final void FlutterError(final RotativeLoanActivationLandingPageModel.Menu p0, final Function3<? super RotativeLoanActivationLandingPageModel.Action, ? super String, ? super String, Unit> p1) {
            SomaCellImageType icon;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 99;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            SomaCell somaCell = this.FlutterError.ColorUtilsCompanion;
            Context context = somaCell.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, p0.getIcon());
            SpannableStringBuilder spannableStringBuilderIsEnabledMessage = StyleTextExtensionKt.IsEnabledMessage(p0.getDescription(), new Style[0]);
            if (iIsEnabledMessageCompanion != 0) {
                icon = new SomaCellImageType.Icon(iIsEnabledMessageCompanion, 0, null, 6, null);
            } else {
                SomaCellImageType.TextOnly textOnly = SomaCellImageType.TextOnly.INSTANCE;
                int i4 = FlutterError + 35;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                icon = textOnly;
            }
            somaCell.setSomaCellVO(new SomaCellVO(spannableStringBuilderIsEnabledMessage, null, null, true, new SomaCellControlType.ChevronRight(null, 1, null), icon, new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.adapter.RotativeLoanActivationLandingPageMenuAdapter$RotativeLoanActivationLandingPageMenuViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i6 = 2 % 2;
                    int i7 = ColorUtilsCompanion + 71;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    Unit unitFlutterError = RotativeLoanActivationLandingPageMenuAdapter.RotativeLoanActivationLandingPageMenuViewHolder.FlutterError(p1, p0);
                    int i9 = IsEnabledMessageCompanion + 81;
                    ColorUtilsCompanion = i9 % 128;
                    int i10 = i9 % 2;
                    return unitFlutterError;
                }
            }, 6, null));
            somaCell.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            somaCell.IsEnabledMessageCompanion();
        }

        public static /* synthetic */ Unit FlutterError(Function3 function3, RotativeLoanActivationLandingPageModel.Menu menu) {
            int i = 2 % 2;
            int i2 = FlutterError + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitIsEnabledMessage = IsEnabledMessage(function3, menu);
            if (i3 != 0) {
                int i4 = 91 / 0;
            }
            int i5 = IsEnabledMessageCompanion + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return unitIsEnabledMessage;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageMenuAdapter$ItemDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Menu;", "<init>", "()V", "p0", "p1", "", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Menu;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Menu;)Z", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemDiff extends DiffUtil.ItemCallback<RotativeLoanActivationLandingPageModel.Menu> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(RotativeLoanActivationLandingPageModel.Menu menu, RotativeLoanActivationLandingPageModel.Menu menu2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            FlutterError = i2 % 128;
            Object obj = null;
            RotativeLoanActivationLandingPageModel.Menu menu3 = menu;
            RotativeLoanActivationLandingPageModel.Menu menu4 = menu2;
            if (i2 % 2 != 0) {
                FlutterError(menu3, menu4);
                obj.hashCode();
                throw null;
            }
            boolean zFlutterError = FlutterError(menu3, menu4);
            int i3 = FlutterError + 115;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return zFlutterError;
            }
            throw null;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(RotativeLoanActivationLandingPageModel.Menu menu, RotativeLoanActivationLandingPageModel.Menu menu2) {
            int i = 2 % 2;
            int i2 = FlutterError + 81;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            boolean zIsEnabledMessage = IsEnabledMessage(menu, menu2);
            if (i3 == 0) {
                int i4 = 74 / 0;
            }
            int i5 = FlutterError + 65;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return zIsEnabledMessage;
        }

        private static boolean IsEnabledMessage(RotativeLoanActivationLandingPageModel.Menu p0, RotativeLoanActivationLandingPageModel.Menu p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0.hashCode() != p1.hashCode()) {
                return false;
            }
            int i4 = IsEnabledMessageCompanion + 113;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }

        private static boolean FlutterError(RotativeLoanActivationLandingPageModel.Menu p0, RotativeLoanActivationLandingPageModel.Menu p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                return Intrinsics.areEqual(p0, p1);
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.areEqual(p0, p1);
            throw null;
        }
    }
}
