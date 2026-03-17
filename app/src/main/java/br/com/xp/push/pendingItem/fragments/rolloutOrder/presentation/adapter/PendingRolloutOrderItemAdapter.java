package br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.SimpleAdditionalDataAdapter;
import br.com.xp.push.R;
import br.com.xp.push.summary.domain.model.OperationRolloutItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0014B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u00020\r2\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/adapter/PendingRolloutOrderItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/adapter/PendingRolloutOrderItemAdapter$MyViewHolder;", "", "Lbr/com/xp/push/summary/domain/model/OperationRolloutItem;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/adapter/PendingRolloutOrderItemAdapter$MyViewHolder;", "", "ColorUtils", "(Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/adapter/PendingRolloutOrderItemAdapter$MyViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;", "FlutterError", "MyViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PendingRolloutOrderItemAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<OperationRolloutItem> FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((MyViewHolder) viewHolder, i);
        int i5 = FlutterError + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 69 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        MyViewHolder myViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        if (i4 != 0) {
            int i5 = 28 / 0;
        }
        int i6 = IsEnabledMessage + 83;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return myViewHolderColorUtilsCompanion;
    }

    public PendingRolloutOrderItemAdapter(List<OperationRolloutItem> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.FlutterError = list;
    }

    private MyViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.CoroutineDebuggingKt, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        MyViewHolder myViewHolder = new MyViewHolder(this, viewInflate);
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return myViewHolder;
    }

    private void ColorUtils(MyViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            MyViewHolder.IsEnabledMessageCompanion(p0, this.FlutterError.get(p1));
            int i3 = 29 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            MyViewHolder.IsEnabledMessageCompanion(p0, this.FlutterError.get(p1));
        }
        int i4 = IsEnabledMessage + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int size = this.FlutterError.size();
        int i4 = FlutterError + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\n\u0010\u0003\u001a\u00060\u0000R\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/adapter/PendingRolloutOrderItemAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/adapter/PendingRolloutOrderItemAdapter;Landroid/view/View;)V", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/adapter/PendingRolloutOrderItemAdapter;", "Lbr/com/xp/push/summary/domain/model/OperationRolloutItem;", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/adapter/PendingRolloutOrderItemAdapter$MyViewHolder;Lbr/com/xp/push/summary/domain/model/OperationRolloutItem;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class MyViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        final /* synthetic */ PendingRolloutOrderItemAdapter ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyViewHolder(PendingRolloutOrderItemAdapter pendingRolloutOrderItemAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.ColorUtilsCompanion = pendingRolloutOrderItemAdapter;
        }

        public static void IsEnabledMessageCompanion(MyViewHolder p0, OperationRolloutItem p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ((TextView) p0.itemView.findViewById(R.id.INotificationSideChannel)).setText(p1.getSummaryTitle());
            SimpleAdditionalDataAdapter simpleAdditionalDataAdapter = new SimpleAdditionalDataAdapter(p1.getAdditionalData(), 1);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(p0.itemView.getContext());
            RecyclerView recyclerView = (RecyclerView) p0.itemView.findViewById(R.id.ICustomTabsCallback_Parcel);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(simpleAdditionalDataAdapter);
            int i2 = IsEnabledMessage + 49;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
