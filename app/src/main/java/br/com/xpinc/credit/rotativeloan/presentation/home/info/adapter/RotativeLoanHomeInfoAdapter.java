package br.com.xpinc.credit.rotativeloan.presentation.home.info.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanHomeInfoItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/info/adapter/RotativeLoanHomeInfoAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO$InfoDescriptionItem;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/info/adapter/RotativeLoanHomeInfoAdapter$RotativeLoanHomeInfoViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/rotativeloan/presentation/home/info/adapter/RotativeLoanHomeInfoAdapter$RotativeLoanHomeInfoViewHolder;", "", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/presentation/home/info/adapter/RotativeLoanHomeInfoAdapter$RotativeLoanHomeInfoViewHolder;I)V", "RotativeLoanHomeInfoViewHolder", "ItemDiff"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanHomeInfoAdapter extends ListAdapter<RotativeLoanHomeInfoVO.InfoDescriptionItem, RotativeLoanHomeInfoViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((RotativeLoanHomeInfoViewHolder) viewHolder, i);
        int i5 = IsEnabledMessage + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanHomeInfoViewHolder rotativeLoanHomeInfoViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        if (i4 != 0) {
            throw null;
        }
        int i5 = FlutterError + 55;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 88 / 0;
        }
        return rotativeLoanHomeInfoViewHolderIsEnabledMessageCompanion;
    }

    public RotativeLoanHomeInfoAdapter() {
        super(new ItemDiff());
    }

    private static RotativeLoanHomeInfoViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RotativeLoanHomeInfoItemBinding rotativeLoanHomeInfoItemBindingIsEnabledMessage = RotativeLoanHomeInfoItemBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(rotativeLoanHomeInfoItemBindingIsEnabledMessage, "");
        RotativeLoanHomeInfoViewHolder rotativeLoanHomeInfoViewHolder = new RotativeLoanHomeInfoViewHolder(rotativeLoanHomeInfoItemBindingIsEnabledMessage);
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanHomeInfoViewHolder;
    }

    private void FlutterError(RotativeLoanHomeInfoViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            p0.IsEnabledMessage((RotativeLoanHomeInfoVO.InfoDescriptionItem) obj);
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj2 = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNullExpressionValue(obj2, "");
            p0.IsEnabledMessage((RotativeLoanHomeInfoVO.InfoDescriptionItem) obj2);
        }
        int i4 = IsEnabledMessage + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/info/adapter/RotativeLoanHomeInfoAdapter$RotativeLoanHomeInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanHomeInfoItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanHomeInfoItemBinding;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO$InfoDescriptionItem;", "", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO$InfoDescriptionItem;)V", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanHomeInfoItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RotativeLoanHomeInfoViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final RotativeLoanHomeInfoItemBinding FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RotativeLoanHomeInfoViewHolder(RotativeLoanHomeInfoItemBinding rotativeLoanHomeInfoItemBinding) {
            super(rotativeLoanHomeInfoItemBinding.ColorUtilsCompanion());
            Intrinsics.checkNotNullParameter(rotativeLoanHomeInfoItemBinding, "");
            this.FlutterError = rotativeLoanHomeInfoItemBinding;
        }

        public final void IsEnabledMessage(RotativeLoanHomeInfoVO.InfoDescriptionItem p0) {
            SomaTextView somaTextView;
            String accessibilityLabel;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                somaTextView = this.FlutterError.IsEnabledMessageCompanion;
                somaTextView.setText(StyleTextExtensionKt.IsEnabledMessage(p0.getLabel(), new Style[1]));
                accessibilityLabel = p0.getAccessibilityLabel();
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                somaTextView = this.FlutterError.IsEnabledMessageCompanion;
                somaTextView.setText(StyleTextExtensionKt.IsEnabledMessage(p0.getLabel(), new Style[0]));
                accessibilityLabel = p0.getAccessibilityLabel();
            }
            somaTextView.setContentDescription(accessibilityLabel);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/info/adapter/RotativeLoanHomeInfoAdapter$ItemDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO$InfoDescriptionItem;", "<init>", "()V", "p0", "p1", "", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO$InfoDescriptionItem;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO$InfoDescriptionItem;)Z", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemDiff extends DiffUtil.ItemCallback<RotativeLoanHomeInfoVO.InfoDescriptionItem> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(RotativeLoanHomeInfoVO.InfoDescriptionItem infoDescriptionItem, RotativeLoanHomeInfoVO.InfoDescriptionItem infoDescriptionItem2) {
            int i = 2 % 2;
            int i2 = FlutterError + 25;
            IsEnabledMessage = i2 % 128;
            RotativeLoanHomeInfoVO.InfoDescriptionItem infoDescriptionItem3 = infoDescriptionItem;
            RotativeLoanHomeInfoVO.InfoDescriptionItem infoDescriptionItem4 = infoDescriptionItem2;
            if (i2 % 2 == 0) {
                FlutterError(infoDescriptionItem3, infoDescriptionItem4);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            boolean zFlutterError = FlutterError(infoDescriptionItem3, infoDescriptionItem4);
            int i3 = IsEnabledMessage + 1;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return zFlutterError;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(RotativeLoanHomeInfoVO.InfoDescriptionItem infoDescriptionItem, RotativeLoanHomeInfoVO.InfoDescriptionItem infoDescriptionItem2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 61;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean zColorUtils = ColorUtils(infoDescriptionItem, infoDescriptionItem2);
            int i4 = IsEnabledMessage + 23;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return zColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static boolean ColorUtils(RotativeLoanHomeInfoVO.InfoDescriptionItem p0, RotativeLoanHomeInfoVO.InfoDescriptionItem p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean z = false;
            if (p0.hashCode() == p1.hashCode()) {
                int i2 = IsEnabledMessage + 35;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    z = true;
                }
            }
            int i3 = IsEnabledMessage + 107;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return z;
        }

        private static boolean FlutterError(RotativeLoanHomeInfoVO.InfoDescriptionItem p0, RotativeLoanHomeInfoVO.InfoDescriptionItem p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0, p1);
            int i4 = IsEnabledMessage + 59;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return zAreEqual;
        }
    }
}
