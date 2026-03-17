package br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationLandingPageCarouselCardItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel;
import com.xpinc.soma.cards.SomaCardProduct;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageCarouselAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Item;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageCarouselAdapter$RotativeLoanActivationLandingPageCarouselViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageCarouselAdapter$RotativeLoanActivationLandingPageCarouselViewHolder;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageCarouselAdapter$RotativeLoanActivationLandingPageCarouselViewHolder;I)V", "RotativeLoanActivationLandingPageCarouselViewHolder", "ItemDiff"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationLandingPageCarouselAdapter extends ListAdapter<RotativeLoanActivationLandingPageModel.Item, RotativeLoanActivationLandingPageCarouselViewHolder> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((RotativeLoanActivationLandingPageCarouselViewHolder) viewHolder, i);
        int i5 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanActivationLandingPageCarouselViewHolder rotativeLoanActivationLandingPageCarouselViewHolderFlutterError = FlutterError(viewGroup);
        if (i4 == 0) {
            int i5 = 63 / 0;
        }
        int i6 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 26 / 0;
        }
        return rotativeLoanActivationLandingPageCarouselViewHolderFlutterError;
    }

    public RotativeLoanActivationLandingPageCarouselAdapter() {
        super(new ItemDiff());
    }

    private static RotativeLoanActivationLandingPageCarouselViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RotativeLoanActivationLandingPageCarouselCardItemBinding rotativeLoanActivationLandingPageCarouselCardItemBindingIsEnabledMessage = RotativeLoanActivationLandingPageCarouselCardItemBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(rotativeLoanActivationLandingPageCarouselCardItemBindingIsEnabledMessage, "");
        RotativeLoanActivationLandingPageCarouselViewHolder rotativeLoanActivationLandingPageCarouselViewHolder = new RotativeLoanActivationLandingPageCarouselViewHolder(rotativeLoanActivationLandingPageCarouselCardItemBindingIsEnabledMessage);
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanActivationLandingPageCarouselViewHolder;
    }

    private void IsEnabledMessageCompanion(RotativeLoanActivationLandingPageCarouselViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            p0.ColorUtils((RotativeLoanActivationLandingPageModel.Item) obj);
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj2 = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj2, "");
        p0.ColorUtils((RotativeLoanActivationLandingPageModel.Item) obj2);
        int i3 = 62 / 0;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageCarouselAdapter$RotativeLoanActivationLandingPageCarouselViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanActivationLandingPageCarouselCardItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanActivationLandingPageCarouselCardItemBinding;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Item;", "", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Item;)V", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanActivationLandingPageCarouselCardItemBinding;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RotativeLoanActivationLandingPageCarouselViewHolder extends RecyclerView.ViewHolder {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final RotativeLoanActivationLandingPageCarouselCardItemBinding ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RotativeLoanActivationLandingPageCarouselViewHolder(RotativeLoanActivationLandingPageCarouselCardItemBinding rotativeLoanActivationLandingPageCarouselCardItemBinding) {
            super(rotativeLoanActivationLandingPageCarouselCardItemBinding.FlutterError());
            Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageCarouselCardItemBinding, "");
            this.ColorUtilsCompanion = rotativeLoanActivationLandingPageCarouselCardItemBinding;
        }

        public final void ColorUtils(RotativeLoanActivationLandingPageModel.Item p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaCardProduct somaCardProduct = this.ColorUtilsCompanion.ColorUtilsCompanion;
            Context context = somaCardProduct.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, p0.getIcon());
            if (iIsEnabledMessageCompanion != 0) {
                int i2 = IsEnabledMessageCompanion + 25;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    somaCardProduct.setIconResource(iIsEnabledMessageCompanion);
                    int i3 = 99 / 0;
                } else {
                    somaCardProduct.setIconResource(iIsEnabledMessageCompanion);
                }
                int i4 = IsEnabledMessageCompanion + 121;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
            somaCardProduct.setSubtitle(p0.getTitle());
            somaCardProduct.setDescription(p0.getDescription());
            somaCardProduct.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            somaCardProduct.IsEnabledMessage();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageCarouselAdapter$ItemDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Item;", "<init>", "()V", "p0", "p1", "", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Item;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Item;)Z", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemDiff extends DiffUtil.ItemCallback<RotativeLoanActivationLandingPageModel.Item> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(RotativeLoanActivationLandingPageModel.Item item, RotativeLoanActivationLandingPageModel.Item item2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 17;
            ColorUtilsCompanion = i2 % 128;
            RotativeLoanActivationLandingPageModel.Item item3 = item;
            RotativeLoanActivationLandingPageModel.Item item4 = item2;
            if (i2 % 2 == 0) {
                return IsEnabledMessage(item3, item4);
            }
            boolean zIsEnabledMessage = IsEnabledMessage(item3, item4);
            int i3 = 28 / 0;
            return zIsEnabledMessage;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(RotativeLoanActivationLandingPageModel.Item item, RotativeLoanActivationLandingPageModel.Item item2) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            ColorUtils = i2 % 128;
            RotativeLoanActivationLandingPageModel.Item item3 = item;
            RotativeLoanActivationLandingPageModel.Item item4 = item2;
            if (i2 % 2 == 0) {
                FlutterError(item3, item4);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            boolean zFlutterError = FlutterError(item3, item4);
            int i3 = ColorUtilsCompanion + 49;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return zFlutterError;
        }

        private static boolean FlutterError(RotativeLoanActivationLandingPageModel.Item p0, RotativeLoanActivationLandingPageModel.Item p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0.hashCode() == p1.hashCode()) {
                int i4 = ColorUtilsCompanion + 125;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            int i6 = ColorUtilsCompanion + 25;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        private static boolean IsEnabledMessage(RotativeLoanActivationLandingPageModel.Item p0, RotativeLoanActivationLandingPageModel.Item p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 115;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Intrinsics.areEqual(p0, p1);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0, p1);
            int i3 = ColorUtilsCompanion + 95;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return zAreEqual;
        }
    }
}
