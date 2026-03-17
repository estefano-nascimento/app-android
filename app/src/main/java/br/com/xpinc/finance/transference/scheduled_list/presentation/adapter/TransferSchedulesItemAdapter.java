package br.com.xpinc.finance.transference.scheduled_list.presentation.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.finance.transference.scheduled_list.R;
import br.com.xpinc.finance.transference.scheduled_list.databinding.ItemTransferenceScheduledListBinding;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.Withdrawal;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.WithdrawalDateHeader;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.WithdrawalListable;
import br.com.xpinc.finance.transference.scheduled_list.presentation.adapter.TransferSchedulesItemAdapter;
import br.com.xpinc.financecomponenents.databinding.ItemCellHeaderBinding;
import br.com.xpinc.financecomponenents.recycler.RemoveState;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004$%&'B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0019\u001a\u0013\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\u00060\u00038\u0007¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u001b\u0010!\u001a\u00020 8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/TransferSchedulesItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkotlin/Function1;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;", "Lkotlin/ParameterName;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "FlutterError", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;)V", "", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/WithdrawalListable;", "IsEnabledMessage", "(Ljava/util/List;)V", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "", "Ljava/util/List;", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/RemoveHelperImpl;", "ColorUtils", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/RemoveHelperImpl;", "Companion", "EmptyViewHolder", "ScheduleWithdrawalItemViewHolder", "HeaderViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferSchedulesItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<Withdrawal, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<WithdrawalListable> ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = (~(i7 | i4)) | i;
        int i9 = i4 | i | i7;
        int i10 = i + i3 + i6 + (1159740906 * i5) + ((-617157175) * i2);
        int i11 = i10 * i10;
        int i12 = ((i * 934236018) - 2089811968) + (934236018 * i3) + (i8 * (-953110385)) + ((-953110385) * i9) + (953110385 * i7) + ((-18874368) * i6) + (1488977920 * i5) + (2111832064 * i2) + (2070937600 * i11);
        int i13 = (i * (-824977050)) + 1921657099 + (i3 * (-824977050)) + (i8 * (-923)) + (i9 * (-923)) + (i7 * 923) + (i6 * (-824977973)) + (i5 * (-135083378)) + (i2 * 1125239651) + (i11 * 298844160);
        return i12 + ((i13 * i13) * 2098200576) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TransferSchedulesItemAdapter(Function1<? super Withdrawal, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = function1;
        this.ColorUtilsCompanion = new ArrayList();
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.adapter.TransferSchedulesItemAdapter$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 23;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                RemoveHelperImpl removeHelperImplColorUtilsCompanion = TransferSchedulesItemAdapter.ColorUtilsCompanion();
                int i4 = ColorUtils + 107;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return removeHelperImplColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/TransferSchedulesItemAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final RemoveHelperImpl IsEnabledMessage() {
        int i = 2 % 2;
        RemoveHelperImpl removeHelperImpl = new RemoveHelperImpl();
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return removeHelperImpl;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TransferSchedulesItemAdapter transferSchedulesItemAdapter = (TransferSchedulesItemAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RemoveHelperImpl removeHelperImpl = (RemoveHelperImpl) transferSchedulesItemAdapter.ColorUtils.getValue();
        int i4 = IsEnabledMessageCompanion + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return removeHelperImpl;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == 0) {
            ItemCellHeaderBinding itemCellHeaderBindingIsEnabledMessageCompanion = ItemCellHeaderBinding.IsEnabledMessageCompanion(LayoutInflater.from(p0.getContext()), p0);
            Intrinsics.checkNotNullExpressionValue(itemCellHeaderBindingIsEnabledMessageCompanion, "");
            return new HeaderViewHolder(this, itemCellHeaderBindingIsEnabledMessageCompanion);
        }
        int i2 = FlutterError;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p1 == 1) {
            ItemTransferenceScheduledListBinding itemTransferenceScheduledListBindingColorUtilsCompanion = ItemTransferenceScheduledListBinding.ColorUtilsCompanion(LayoutInflater.from(p0.getContext()), p0);
            Intrinsics.checkNotNullExpressionValue(itemTransferenceScheduledListBindingColorUtilsCompanion, "");
            return new ScheduleWithdrawalItemViewHolder(this, itemTransferenceScheduledListBindingColorUtilsCompanion);
        }
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (p1 != 2) {
            throw new RuntimeException();
        }
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaXpFeedbackMessageView somaXpFeedbackMessageView = new SomaXpFeedbackMessageView(context, null, 0, 0, 14, null);
        somaXpFeedbackMessageView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        return new EmptyViewHolder(this, somaXpFeedbackMessageView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.isEmpty();
            throw null;
        }
        if (!this.ColorUtilsCompanion.isEmpty()) {
            return this.ColorUtilsCompanion.size();
        }
        int i3 = FlutterError + 17;
        IsEnabledMessageCompanion = i3 % 128;
        return i3 % 2 != 0 ? 0 : 1;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TransferSchedulesItemAdapter transferSchedulesItemAdapter = (TransferSchedulesItemAdapter) objArr[0];
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewHolder, "");
        if (viewHolder instanceof HeaderViewHolder) {
            WithdrawalListable withdrawalListable = transferSchedulesItemAdapter.ColorUtilsCompanion.get(iIntValue);
            Intrinsics.checkNotNull(withdrawalListable, "");
            HeaderViewHolder.ColorUtils((HeaderViewHolder) viewHolder, ((WithdrawalDateHeader) withdrawalListable).getDate(), "");
            return null;
        }
        if (!(true ^ (viewHolder instanceof ScheduleWithdrawalItemViewHolder))) {
            ((ScheduleWithdrawalItemViewHolder) viewHolder).IsEnabledMessageCompanion(transferSchedulesItemAdapter.ColorUtilsCompanion.get(iIntValue));
            return null;
        }
        if (!(viewHolder instanceof EmptyViewHolder)) {
            StringBuilder sb = new StringBuilder("Unknown view holder type at transference scheduled list -> ");
            sb.append(viewHolder);
            throw new IllegalArgumentException(sb.toString());
        }
        int i4 = FlutterError + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        ((EmptyViewHolder) viewHolder).FlutterError();
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.isEmpty();
            throw null;
        }
        if (!(!this.ColorUtilsCompanion.isEmpty())) {
            return 2;
        }
        if (this.ColorUtilsCompanion.get(p0) instanceof Withdrawal) {
            int i3 = IsEnabledMessageCompanion + 107;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return 1;
        }
        if (!(r4 instanceof WithdrawalDateHeader)) {
            throw new RuntimeException();
        }
        int i5 = FlutterError + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final void FlutterError(Withdrawal p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final int iIndexOf = this.ColorUtilsCompanion.indexOf(p0);
        RemoveHelperImpl.ColorUtils(this.ColorUtilsCompanion, iIndexOf, new Function1() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.adapter.TransferSchedulesItemAdapter$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = TransferSchedulesItemAdapter.ColorUtils(this.IsEnabledMessageCompanion, iIndexOf, (RemoveState) obj);
                int i5 = ColorUtils + 9;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(TransferSchedulesItemAdapter transferSchedulesItemAdapter, int i, RemoveState removeState) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(transferSchedulesItemAdapter, "");
        Intrinsics.checkNotNullParameter(removeState, "");
        if (removeState instanceof RemoveState.OnlyItemRemoved) {
            int i3 = FlutterError + 91;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                transferSchedulesItemAdapter.notifyItemRemoved(i);
                int i4 = 38 / 0;
            } else {
                transferSchedulesItemAdapter.notifyItemRemoved(i);
            }
        } else {
            if (!(removeState instanceof RemoveState.HeaderAndItemRemoved)) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = IsEnabledMessageCompanion + 13;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                transferSchedulesItemAdapter.notifyItemRangeRemoved(((RemoveState.HeaderAndItemRemoved) removeState).IsEnabledMessageCompanion(), 3);
            } else {
                transferSchedulesItemAdapter.notifyItemRangeRemoved(((RemoveState.HeaderAndItemRemoved) removeState).IsEnabledMessageCompanion(), 2);
            }
        }
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage(List<? extends WithdrawalListable> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.clear();
            this.ColorUtilsCompanion.addAll(p0);
            notifyDataSetChanged();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.clear();
        this.ColorUtilsCompanion.addAll(p0);
        notifyDataSetChanged();
        int i3 = IsEnabledMessageCompanion + 73;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 6 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/TransferSchedulesItemAdapter$EmptyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/TransferSchedulesItemAdapter;Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView;)V", "", "FlutterError", "()V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class EmptyViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        final /* synthetic */ TransferSchedulesItemAdapter IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final SomaXpFeedbackMessageView ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyViewHolder(TransferSchedulesItemAdapter transferSchedulesItemAdapter, SomaXpFeedbackMessageView somaXpFeedbackMessageView) {
            super(somaXpFeedbackMessageView);
            Intrinsics.checkNotNullParameter(somaXpFeedbackMessageView, "");
            this.IsEnabledMessage = transferSchedulesItemAdapter;
            this.ColorUtilsCompanion = somaXpFeedbackMessageView;
        }

        public final void FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils + 37;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SomaXpFeedbackMessageView somaXpFeedbackMessageView = this.ColorUtilsCompanion;
            somaXpFeedbackMessageView.setFeedbackMessageState(SomaXpFeedbackMessageView.State.ColorUtils);
            somaXpFeedbackMessageView.setFeedbackMessageTitle(somaXpFeedbackMessageView.getResources().getString(R.string.ToggleMessage));
            int i4 = ColorUtils + 79;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/TransferSchedulesItemAdapter$ScheduleWithdrawalItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/finance/transference/scheduled_list/databinding/ItemTransferenceScheduledListBinding;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/TransferSchedulesItemAdapter;Lbr/com/xpinc/finance/transference/scheduled_list/databinding/ItemTransferenceScheduledListBinding;)V", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/WithdrawalListable;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/WithdrawalListable;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/scheduled_list/databinding/ItemTransferenceScheduledListBinding;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class ScheduleWithdrawalItemViewHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final ItemTransferenceScheduledListBinding FlutterError;
        final /* synthetic */ TransferSchedulesItemAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScheduleWithdrawalItemViewHolder(TransferSchedulesItemAdapter transferSchedulesItemAdapter, ItemTransferenceScheduledListBinding itemTransferenceScheduledListBinding) {
            super(itemTransferenceScheduledListBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemTransferenceScheduledListBinding, "");
            this.IsEnabledMessageCompanion = transferSchedulesItemAdapter;
            this.FlutterError = itemTransferenceScheduledListBinding;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static final void IsEnabledMessage(TransferSchedulesItemAdapter transferSchedulesItemAdapter, WithdrawalListable withdrawalListable) {
            int i = 2 % 2;
            int i2 = FlutterError + 5;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(transferSchedulesItemAdapter, "");
                Intrinsics.checkNotNullParameter(withdrawalListable, "");
                transferSchedulesItemAdapter.FlutterError().invoke(withdrawalListable);
                throw null;
            }
            Intrinsics.checkNotNullParameter(transferSchedulesItemAdapter, "");
            Intrinsics.checkNotNullParameter(withdrawalListable, "");
            transferSchedulesItemAdapter.FlutterError().invoke(withdrawalListable);
            int i3 = IsEnabledMessage + 3;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }

        public final void IsEnabledMessageCompanion(final WithdrawalListable p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Withdrawal withdrawal = (Withdrawal) p0;
            ItemTransferenceScheduledListBinding itemTransferenceScheduledListBinding = this.FlutterError;
            final TransferSchedulesItemAdapter transferSchedulesItemAdapter = this.IsEnabledMessageCompanion;
            itemTransferenceScheduledListBinding.IsEnabledMessage.setValue(withdrawal.getRequestDate());
            itemTransferenceScheduledListBinding.IsEnabledMessageCompanion.setValue(withdrawal.getAmount());
            itemTransferenceScheduledListBinding.ColorUtils.setValue(withdrawal.getBankName());
            itemTransferenceScheduledListBinding.FlutterError.setValue(withdrawal.getBankInfo());
            itemTransferenceScheduledListBinding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.adapter.TransferSchedulesItemAdapter$ScheduleWithdrawalItemViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 99;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    TransferSchedulesItemAdapter transferSchedulesItemAdapter2 = transferSchedulesItemAdapter;
                    if (i4 != 0) {
                        TransferSchedulesItemAdapter.ScheduleWithdrawalItemViewHolder.ColorUtilsCompanion(transferSchedulesItemAdapter2, p0, view);
                        return;
                    }
                    TransferSchedulesItemAdapter.ScheduleWithdrawalItemViewHolder.ColorUtilsCompanion(transferSchedulesItemAdapter2, p0, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            int i2 = FlutterError + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }

        private static /* synthetic */ void ColorUtils(TransferSchedulesItemAdapter transferSchedulesItemAdapter, WithdrawalListable withdrawalListable, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    IsEnabledMessage(transferSchedulesItemAdapter, withdrawalListable);
                    Callback.onClick_exit();
                } else {
                    IsEnabledMessage(transferSchedulesItemAdapter, withdrawalListable);
                    Callback.onClick_exit();
                    throw null;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void ColorUtilsCompanion(TransferSchedulesItemAdapter transferSchedulesItemAdapter, WithdrawalListable withdrawalListable, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils(transferSchedulesItemAdapter, withdrawalListable, view);
            if (i3 != 0) {
                int i4 = 45 / 0;
            }
            int i5 = IsEnabledMessage + 27;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/TransferSchedulesItemAdapter$HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lbr/com/xpinc/financecomponenents/databinding/ItemCellHeaderBinding;", "<init>", "(Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/TransferSchedulesItemAdapter;Lbr/com/xpinc/financecomponenents/databinding/ItemCellHeaderBinding;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "getContext", "()Landroid/content/Context;", "context$delegate", "Lkotlin/Lazy;", "bind", "", "date", "", "balance", "showBalance", "", "hasTopMargin", "scheduled-list_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class HeaderViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final Lazy ColorUtilsCompanion;
        final /* synthetic */ TransferSchedulesItemAdapter IsEnabledMessage;
        private final ItemCellHeaderBinding IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderViewHolder(TransferSchedulesItemAdapter transferSchedulesItemAdapter, ItemCellHeaderBinding itemCellHeaderBinding) {
            super(itemCellHeaderBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemCellHeaderBinding, "");
            this.IsEnabledMessage = transferSchedulesItemAdapter;
            this.IsEnabledMessageCompanion = itemCellHeaderBinding;
            this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.adapter.TransferSchedulesItemAdapter$HeaderViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 81;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Context contextFlutterError = TransferSchedulesItemAdapter.HeaderViewHolder.FlutterError(this.FlutterError);
                    int i4 = IsEnabledMessageCompanion + 97;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 != 0) {
                        return contextFlutterError;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
        }

        private final Context ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 69;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Context context = (Context) this.ColorUtilsCompanion.getValue();
            int i4 = ColorUtils + 1;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return context;
        }

        private static final Context ColorUtilsCompanion(HeaderViewHolder headerViewHolder) {
            int i = 2 % 2;
            int i2 = ColorUtils + 73;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(headerViewHolder, "");
                return headerViewHolder.IsEnabledMessageCompanion.getRoot().getContext();
            }
            Intrinsics.checkNotNullParameter(headerViewHolder, "");
            headerViewHolder.IsEnabledMessageCompanion.getRoot().getContext();
            throw null;
        }

        public static /* synthetic */ void ColorUtils(HeaderViewHolder headerViewHolder, String str, String str2) {
            int i = 2 % 2;
            int i2 = FlutterError + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            headerViewHolder.ColorUtils(str, str2, false, false);
            int i4 = FlutterError + 27;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 46 / 0;
            }
        }

        private void ColorUtils(String str, String str2, boolean z, boolean z2) {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            ItemCellHeaderBinding itemCellHeaderBinding = this.IsEnabledMessageCompanion;
            itemCellHeaderBinding.ColorUtilsCompanion.setText(str);
            itemCellHeaderBinding.IsEnabledMessageCompanion.setVisibility(8);
            itemCellHeaderBinding.IsEnabledMessageCompanion.setText(ColorUtilsCompanion().getString(R.string.FlutterError, str2));
            int i4 = FlutterError + 23;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public static /* synthetic */ Context FlutterError(HeaderViewHolder headerViewHolder) {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Context contextColorUtilsCompanion = ColorUtilsCompanion(headerViewHolder);
            int i4 = ColorUtils + 9;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return contextColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        Object[] objArr = {this, p0, Integer.valueOf(p1)};
        FlutterError(-1666877735, SafeObserver.ColorUtils(), 1666877736, SafeObserver.ColorUtils(), objArr, SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
    }

    public final Function1<Withdrawal, Unit> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Function1<Withdrawal, Unit> function1 = this.IsEnabledMessage;
        int i5 = i3 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    private final RemoveHelperImpl ColorUtils() {
        Object[] objArr = {this};
        return (RemoveHelperImpl) FlutterError(1688022299, SafeObserver.ColorUtils(), -1688022299, SafeObserver.ColorUtils(), objArr, SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
    }

    static {
        int i = WakelockPlusApiCompanion + 71;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ RemoveHelperImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(TransferSchedulesItemAdapter transferSchedulesItemAdapter, int i, RemoveState removeState) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(transferSchedulesItemAdapter, i, removeState);
        if (i4 != 0) {
            int i5 = 95 / 0;
        }
        return unitIsEnabledMessage;
    }
}
