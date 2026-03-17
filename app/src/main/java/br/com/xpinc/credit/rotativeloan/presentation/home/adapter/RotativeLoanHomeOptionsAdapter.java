package br.com.xpinc.credit.rotativeloan.presentation.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanHomeOptionsItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel;
import br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeOptionsAdapter;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.SomaCardProduct;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R&\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeOptionsAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$OptionsItem;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeOptionsAdapter$RotativeLoanHomeOptionsViewHolder;", "Lkotlin/Function2;", "", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeOptionsAdapter$RotativeLoanHomeOptionsViewHolder;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeOptionsAdapter$RotativeLoanHomeOptionsViewHolder;I)V", "FlutterError", "Lkotlin/jvm/functions/Function2;", "RotativeLoanHomeOptionsViewHolder", "ItemDiff"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanHomeOptionsAdapter extends ListAdapter<RotativeLoanHomeModel.OptionsItem, RotativeLoanHomeOptionsViewHolder> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function2<String, String, Unit> ColorUtils;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage((RotativeLoanHomeOptionsViewHolder) viewHolder, i);
        int i5 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanHomeOptionsViewHolder rotativeLoanHomeOptionsViewHolderColorUtils = ColorUtils(viewGroup);
        int i5 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return rotativeLoanHomeOptionsViewHolderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RotativeLoanHomeOptionsAdapter(Function2<? super String, ? super String, Unit> function2) {
        super(new ItemDiff());
        Intrinsics.checkNotNullParameter(function2, "");
        this.ColorUtils = function2;
    }

    private static RotativeLoanHomeOptionsViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RotativeLoanHomeOptionsItemBinding rotativeLoanHomeOptionsItemBindingColorUtilsCompanion = RotativeLoanHomeOptionsItemBinding.ColorUtilsCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(rotativeLoanHomeOptionsItemBindingColorUtilsCompanion, "");
        RotativeLoanHomeOptionsViewHolder rotativeLoanHomeOptionsViewHolder = new RotativeLoanHomeOptionsViewHolder(rotativeLoanHomeOptionsItemBindingColorUtilsCompanion);
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanHomeOptionsViewHolder;
    }

    private void IsEnabledMessage(RotativeLoanHomeOptionsViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj2 = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNullExpressionValue(obj2, "");
            p0.ColorUtils((RotativeLoanHomeModel.OptionsItem) obj2, this.ColorUtils);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj3 = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj3, "");
        p0.ColorUtils((RotativeLoanHomeModel.OptionsItem) obj3, this.ColorUtils);
        int i3 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeOptionsAdapter$RotativeLoanHomeOptionsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanHomeOptionsItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanHomeOptionsItemBinding;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$OptionsItem;", "Lkotlin/Function2;", "", "", "p1", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$OptionsItem;Lkotlin/jvm/functions/Function2;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanHomeOptionsItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RotativeLoanHomeOptionsViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final RotativeLoanHomeOptionsItemBinding ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RotativeLoanHomeOptionsViewHolder(RotativeLoanHomeOptionsItemBinding rotativeLoanHomeOptionsItemBinding) {
            super(rotativeLoanHomeOptionsItemBinding.ColorUtilsCompanion());
            Intrinsics.checkNotNullParameter(rotativeLoanHomeOptionsItemBinding, "");
            this.ColorUtilsCompanion = rotativeLoanHomeOptionsItemBinding;
        }

        private static final void FlutterError(Function2 function2, RotativeLoanHomeModel.OptionsItem optionsItem) {
            int i = 2 % 2;
            int i2 = ColorUtils + 45;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(function2, "");
                Intrinsics.checkNotNullParameter(optionsItem, "");
                function2.invoke(optionsItem.getAction(), optionsItem.getTitle());
            } else {
                Intrinsics.checkNotNullParameter(function2, "");
                Intrinsics.checkNotNullParameter(optionsItem, "");
                function2.invoke(optionsItem.getAction(), optionsItem.getTitle());
                throw null;
            }
        }

        public final void ColorUtils(final RotativeLoanHomeModel.OptionsItem p0, final Function2<? super String, ? super String, Unit> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            SomaCardProduct somaCardProduct = this.ColorUtilsCompanion.ColorUtilsCompanion;
            Context context = somaCardProduct.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, p0.getIcon());
            somaCardProduct.setTitle(p0.getTitle());
            somaCardProduct.setDescription(p0.getDescription());
            if (iIsEnabledMessageCompanion != 0) {
                int i2 = ColorUtils + 121;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    somaCardProduct.setIconResource(iIsEnabledMessageCompanion);
                    int i3 = 90 / 0;
                } else {
                    somaCardProduct.setIconResource(iIsEnabledMessageCompanion);
                }
            }
            somaCardProduct.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeOptionsAdapter$RotativeLoanHomeOptionsViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 95;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    Function2 function2 = p1;
                    if (i6 == 0) {
                        RotativeLoanHomeOptionsAdapter.RotativeLoanHomeOptionsViewHolder.IsEnabledMessageCompanion(function2, p0, view);
                        return;
                    }
                    RotativeLoanHomeOptionsAdapter.RotativeLoanHomeOptionsViewHolder.IsEnabledMessageCompanion(function2, p0, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            Intrinsics.checkNotNull(somaCardProduct);
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaCardProduct, false, true, null, 5);
            int i4 = ColorUtils + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        private static /* synthetic */ void FlutterError(Function2 function2, RotativeLoanHomeModel.OptionsItem optionsItem, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                FlutterError(function2, optionsItem);
                Callback.onClick_exit();
                int i4 = IsEnabledMessageCompanion + 53;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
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

        public static /* synthetic */ void IsEnabledMessageCompanion(Function2 function2, RotativeLoanHomeModel.OptionsItem optionsItem, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 99;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(function2, optionsItem, view);
            if (i3 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeOptionsAdapter$ItemDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$OptionsItem;", "<init>", "()V", "p0", "p1", "", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$OptionsItem;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$OptionsItem;)Z", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemDiff extends DiffUtil.ItemCallback<RotativeLoanHomeModel.OptionsItem> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(RotativeLoanHomeModel.OptionsItem optionsItem, RotativeLoanHomeModel.OptionsItem optionsItem2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            IsEnabledMessage = i2 % 128;
            RotativeLoanHomeModel.OptionsItem optionsItem3 = optionsItem;
            RotativeLoanHomeModel.OptionsItem optionsItem4 = optionsItem2;
            if (i2 % 2 == 0) {
                return ColorUtilsCompanion(optionsItem3, optionsItem4);
            }
            ColorUtilsCompanion(optionsItem3, optionsItem4);
            throw null;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(RotativeLoanHomeModel.OptionsItem optionsItem, RotativeLoanHomeModel.OptionsItem optionsItem2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            boolean zColorUtils = ColorUtils(optionsItem, optionsItem2);
            int i4 = IsEnabledMessage + 51;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return zColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static boolean ColorUtils(RotativeLoanHomeModel.OptionsItem p0, RotativeLoanHomeModel.OptionsItem p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 33;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                p0.hashCode();
                p1.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0.hashCode() != p1.hashCode()) {
                return false;
            }
            int i3 = IsEnabledMessage + 25;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return true;
        }

        private static boolean ColorUtilsCompanion(RotativeLoanHomeModel.OptionsItem p0, RotativeLoanHomeModel.OptionsItem p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 23;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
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
