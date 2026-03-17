package br.com.xpinc.credit.rotativeloan.presentation.contracts.home.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsHomeModel;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.home.adapter.RotativeLoanContractsHomeAdapter;
import br.com.xpinc.soma.assetcard.SomaAssetWalletCardView;
import br.com.xpinc.soma.assetcard.components.vo.CardButtonStyle;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardBodyItemVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardButtonVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardSimpleHeaderVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardTitleVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetWalletCardVO;
import com.xpinc.soma.view.StateComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/adapter/RotativeLoanContractsHomeAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Contract;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/adapter/RotativeLoanContractsHomeAdapter$RotativeLoanContractsHomeViewHolder;", "Lkotlin/Function1;", "", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/adapter/RotativeLoanContractsHomeAdapter$RotativeLoanContractsHomeViewHolder;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/adapter/RotativeLoanContractsHomeAdapter$RotativeLoanContractsHomeViewHolder;I)V", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion", "RotativeLoanContractsHomeViewHolder", "ItemDiff"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsHomeAdapter extends ListAdapter<RotativeLoanContractsHomeModel.Contract, RotativeLoanContractsHomeViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function1<String, Unit> ColorUtilsCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((RotativeLoanContractsHomeViewHolder) viewHolder, i);
        int i5 = FlutterError + 33;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanContractsHomeViewHolder rotativeLoanContractsHomeViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        if (i4 != 0) {
            int i5 = 9 / 0;
        }
        int i6 = FlutterError + 7;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return rotativeLoanContractsHomeViewHolderIsEnabledMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RotativeLoanContractsHomeAdapter(Function1<? super String, Unit> function1) {
        super(new ItemDiff());
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
    }

    private static RotativeLoanContractsHomeViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RotativeLoanContractsHomeItemBinding rotativeLoanContractsHomeItemBindingIsEnabledMessageCompanion = RotativeLoanContractsHomeItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(rotativeLoanContractsHomeItemBindingIsEnabledMessageCompanion, "");
        RotativeLoanContractsHomeViewHolder rotativeLoanContractsHomeViewHolder = new RotativeLoanContractsHomeViewHolder(rotativeLoanContractsHomeItemBindingIsEnabledMessageCompanion);
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanContractsHomeViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ColorUtils(RotativeLoanContractsHomeViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj, "");
        p0.ColorUtilsCompanion((RotativeLoanContractsHomeModel.Contract) obj, this.ColorUtilsCompanion);
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/adapter/RotativeLoanContractsHomeAdapter$RotativeLoanContractsHomeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanContractsHomeItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanContractsHomeItemBinding;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Contract;", "Lkotlin/Function1;", "", "", "p1", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Contract;Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanContractsHomeItemBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RotativeLoanContractsHomeViewHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final RotativeLoanContractsHomeItemBinding IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RotativeLoanContractsHomeViewHolder(RotativeLoanContractsHomeItemBinding rotativeLoanContractsHomeItemBinding) {
            super(rotativeLoanContractsHomeItemBinding.ColorUtils());
            Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeItemBinding, "");
            this.IsEnabledMessage = rotativeLoanContractsHomeItemBinding;
        }

        private static final Unit ColorUtilsCompanion(Function1 function1, String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(str, "");
            function1.invoke(str);
            Unit unit = Unit.INSTANCE;
            int i4 = IsEnabledMessage + 79;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 96 / 0;
            }
            return unit;
        }

        public final void ColorUtilsCompanion(RotativeLoanContractsHomeModel.Contract p0, final Function1<? super String, Unit> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            SomaAssetWalletCardView somaAssetWalletCardView = this.IsEnabledMessage.ColorUtilsCompanion;
            somaAssetWalletCardView.setOnButtonClick(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.adapter.RotativeLoanContractsHomeAdapter$RotativeLoanContractsHomeViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 29;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Function1 function1 = p1;
                    String str = (String) obj;
                    if (i4 != 0) {
                        return RotativeLoanContractsHomeAdapter.RotativeLoanContractsHomeViewHolder.FlutterError(function1, str);
                    }
                    RotativeLoanContractsHomeAdapter.RotativeLoanContractsHomeViewHolder.FlutterError(function1, str);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            StateComponent.State state = StateComponent.State.ColorUtilsCompanion;
            SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO = new SomaAssetCardSimpleHeaderVO(null, null, new SomaAssetCardTitleVO(p0.getTitle(), p0.getSubtitle(), null, null, null, null, null, null, null, null, 1020, null), false, 11, null);
            List<RotativeLoanContractsHomeModel.Item> items = p0.getItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            int i2 = IsEnabledMessage + 23;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 4;
            }
            for (RotativeLoanContractsHomeModel.Item item : items) {
                arrayList.add(new SomaAssertCardBodyItemVO(item.getLabel(), item.getValue(), null, null, null, null, null, null, null, null, 1020, null));
            }
            ArrayList arrayList2 = arrayList;
            SomaAssertCardButtonVO[] somaAssertCardButtonVOArr = new SomaAssertCardButtonVO[2];
            RotativeLoanContractsHomeModel.Button secondaryButton = p0.getSecondaryButton();
            Object obj = null;
            somaAssertCardButtonVOArr[0] = secondaryButton != null ? new SomaAssertCardButtonVO(secondaryButton.getTitle(), secondaryButton.getAction(), true, CardButtonStyle.ColorUtilsCompanion) : null;
            somaAssertCardButtonVOArr[1] = new SomaAssertCardButtonVO(p0.getPrimaryButton().getTitle(), p0.getPrimaryButton().getAction(), true, CardButtonStyle.IsEnabledMessage);
            somaAssetWalletCardView.setContent(new SomaAssetWalletCardVO(state, somaAssetCardSimpleHeaderVO, arrayList2, CollectionsKt.listOfNotNull((Object[]) somaAssertCardButtonVOArr), null, null));
            int i4 = IsEnabledMessage + 19;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Unit FlutterError(Function1 function1, String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 27;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return ColorUtilsCompanion(function1, str);
            }
            ColorUtilsCompanion(function1, str);
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/adapter/RotativeLoanContractsHomeAdapter$ItemDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Contract;", "<init>", "()V", "p0", "p1", "", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Contract;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Contract;)Z", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemDiff extends DiffUtil.ItemCallback<RotativeLoanContractsHomeModel.Contract> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(RotativeLoanContractsHomeModel.Contract contract, RotativeLoanContractsHomeModel.Contract contract2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            IsEnabledMessageCompanion = i2 % 128;
            RotativeLoanContractsHomeModel.Contract contract3 = contract;
            RotativeLoanContractsHomeModel.Contract contract4 = contract2;
            if (i2 % 2 == 0) {
                return ColorUtilsCompanion(contract3, contract4);
            }
            ColorUtilsCompanion(contract3, contract4);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(RotativeLoanContractsHomeModel.Contract contract, RotativeLoanContractsHomeModel.Contract contract2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            ColorUtils = i2 % 128;
            RotativeLoanContractsHomeModel.Contract contract3 = contract;
            RotativeLoanContractsHomeModel.Contract contract4 = contract2;
            if (i2 % 2 == 0) {
                FlutterError(contract3, contract4);
                throw null;
            }
            boolean zFlutterError = FlutterError(contract3, contract4);
            int i3 = IsEnabledMessageCompanion + 101;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return zFlutterError;
            }
            throw null;
        }

        private static boolean FlutterError(RotativeLoanContractsHomeModel.Contract p0, RotativeLoanContractsHomeModel.Contract p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean z = p0.hashCode() == p1.hashCode();
            int i4 = ColorUtils + 91;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        private static boolean ColorUtilsCompanion(RotativeLoanContractsHomeModel.Contract p0, RotativeLoanContractsHomeModel.Contract p1) {
            boolean zAreEqual;
            int i = 2 % 2;
            int i2 = ColorUtils + 69;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                zAreEqual = Intrinsics.areEqual(p0, p1);
                int i3 = 91 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                zAreEqual = Intrinsics.areEqual(p0, p1);
            }
            int i4 = IsEnabledMessageCompanion + 51;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return zAreEqual;
        }
    }
}
