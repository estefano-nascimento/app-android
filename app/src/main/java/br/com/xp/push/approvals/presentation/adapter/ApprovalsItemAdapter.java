package br.com.xp.push.approvals.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.push.R;
import br.com.xp.push.approvals.presentation.adapter.ApprovalsItemAdapter;
import br.com.xp.push.summary.domain.model.PendingItem;
import com.dynatrace.android.callback.Callback;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\f\u0012\b\u0012\u0006*\u00020\f0\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\r\u001a\u00020\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u0014¢\u0006\u0004\b\r\u0010\u0015R\u001e\u0010\u0010\u001a\f\u0012\b\u0012\u0006*\u00020\f0\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter$MyViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter$MyViewHolder;", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "ColorUtils", "()Lio/reactivex/subjects/PublishSubject;", "", "ColorUtilsCompanion", "(Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter$MyViewHolder;I)V", "getItemCount", "()I", "", "(Ljava/util/List;)V", "Lio/reactivex/subjects/PublishSubject;", "IsEnabledMessage", "Ljava/util/List;", "IsEnabledMessageCompanion", "MyViewHolder", "ItemViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApprovalsItemAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final PublishSubject<PendingItem> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private List<PendingItem> IsEnabledMessageCompanion;

    public static final /* synthetic */ PublishSubject access$getPublish$p(ApprovalsItemAdapter approvalsItemAdapter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PublishSubject<PendingItem> publishSubject = approvalsItemAdapter.ColorUtilsCompanion;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return publishSubject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((MyViewHolder) viewHolder, i);
        int i5 = FlutterError + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        MyViewHolder myViewHolderFlutterError = FlutterError(viewGroup);
        int i5 = FlutterError + 51;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return myViewHolderFlutterError;
    }

    public ApprovalsItemAdapter() {
        PublishSubject<PendingItem> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.ColorUtilsCompanion = publishSubjectIsEnabledMessage;
        this.IsEnabledMessageCompanion = new ArrayList();
    }

    private MyViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout._BOUNDARY, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        ItemViewHolder itemViewHolder = new ItemViewHolder(this, viewInflate);
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return itemViewHolder;
        }
        throw null;
    }

    private void ColorUtilsCompanion(MyViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtils(p0, this.IsEnabledMessageCompanion.get(p1));
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtils(p0, this.IsEnabledMessageCompanion.get(p1));
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            size = this.IsEnabledMessageCompanion.size();
            int i3 = 65 / 0;
        } else {
            size = this.IsEnabledMessageCompanion.size();
        }
        int i4 = IsEnabledMessageCompanion + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    public final void ColorUtils(List<PendingItem> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion = p0;
            notifyDataSetChanged();
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion = p0;
            notifyDataSetChanged();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0096\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\n\u0010\u0003\u001a\u00060\u0000R\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter;Landroid/view/View;)V", "Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p1", "", "ColorUtils", "(Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter$MyViewHolder;Lbr/com/xp/push/summary/domain/model/PendingItem;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public class MyViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        final /* synthetic */ ApprovalsItemAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyViewHolder(ApprovalsItemAdapter approvalsItemAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.IsEnabledMessageCompanion = approvalsItemAdapter;
        }

        public void ColorUtils(final MyViewHolder p0, final PendingItem p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            View view = p0.itemView;
            final ApprovalsItemAdapter approvalsItemAdapter = this.IsEnabledMessageCompanion;
            view.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.approvals.presentation.adapter.ApprovalsItemAdapter$MyViewHolder$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 107;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    ApprovalsItemAdapter.MyViewHolder.$r8$lambda$Jt1i0obP_6AqcXx_FQlxcCu0qeA(this.IsEnabledMessageCompanion, p1, approvalsItemAdapter, view2);
                    int i5 = FlutterError + 85;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            int i2 = ColorUtilsCompanion + 87;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }

        private static final void FlutterError(MyViewHolder myViewHolder, PendingItem pendingItem, ApprovalsItemAdapter approvalsItemAdapter) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(myViewHolder, "");
                Intrinsics.checkNotNullParameter(pendingItem, "");
                Intrinsics.checkNotNullParameter(approvalsItemAdapter, "");
                int i3 = 86 / 0;
                if (!(myViewHolder instanceof ItemViewHolder)) {
                    return;
                }
            } else {
                Intrinsics.checkNotNullParameter(myViewHolder, "");
                Intrinsics.checkNotNullParameter(pendingItem, "");
                Intrinsics.checkNotNullParameter(approvalsItemAdapter, "");
                if (!(myViewHolder instanceof ItemViewHolder)) {
                    return;
                }
            }
            if ((pendingItem.getStatus() == 2 || pendingItem.getStatus() == 3) && pendingItem.getCategory() != 7) {
                return;
            }
            ApprovalsItemAdapter.access$getPublish$p(approvalsItemAdapter).onNext(pendingItem);
            int i4 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        private static /* synthetic */ void IsEnabledMessage(MyViewHolder myViewHolder, PendingItem pendingItem, ApprovalsItemAdapter approvalsItemAdapter, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    FlutterError(myViewHolder, pendingItem, approvalsItemAdapter);
                    Callback.onClick_exit();
                    int i4 = 85 / 0;
                } else {
                    FlutterError(myViewHolder, pendingItem, approvalsItemAdapter);
                    Callback.onClick_exit();
                }
                int i5 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void $r8$lambda$Jt1i0obP_6AqcXx_FQlxcCu0qeA(MyViewHolder myViewHolder, PendingItem pendingItem, ApprovalsItemAdapter approvalsItemAdapter, View view) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage(myViewHolder, pendingItem, approvalsItemAdapter, view);
            if (i3 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0001R\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter$ItemViewHolder;", "Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter$MyViewHolder;", "Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter;", "Landroid/view/View;", "p0", "<init>", "(Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter;Landroid/view/View;)V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p1", "", "ColorUtils", "(Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter$MyViewHolder;Lbr/com/xp/push/summary/domain/model/PendingItem;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ItemViewHolder extends MyViewHolder {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        final /* synthetic */ ApprovalsItemAdapter IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(ApprovalsItemAdapter approvalsItemAdapter, View view) {
            super(approvalsItemAdapter, view);
            Intrinsics.checkNotNullParameter(view, "");
            this.IsEnabledMessage = approvalsItemAdapter;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
        @Override // br.com.xp.push.approvals.presentation.adapter.ApprovalsItemAdapter.MyViewHolder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void ColorUtils(br.com.xp.push.approvals.presentation.adapter.ApprovalsItemAdapter.MyViewHolder r5, br.com.xp.push.summary.domain.model.PendingItem r6) {
            /*
                r4 = this;
                java.lang.String r0 = ""
                r1 = 2
                int r2 = r1 % r1
                int r2 = br.com.xp.push.approvals.presentation.adapter.ApprovalsItemAdapter.ItemViewHolder.FlutterError
                int r2 = r2 + 13
                int r3 = r2 % 128
                br.com.xp.push.approvals.presentation.adapter.ApprovalsItemAdapter.ItemViewHolder.ColorUtilsCompanion = r3
                int r2 = r2 % r1
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                android.view.View r0 = r5.itemView
                int r2 = br.com.xp.push.R.id.IPostMessageService_Parcel
                android.view.View r0 = r0.findViewById(r2)
                android.widget.TextView r0 = (android.widget.TextView) r0
                br.com.xp.push.summary.domain.model.PendingItemContent r2 = r6.getContent()
                java.lang.String r2 = r2.getHeader()
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                r0.setText(r2)
                android.view.View r0 = r5.itemView
                int r2 = br.com.xp.push.R.id.IPostMessageServiceStubProxy
                android.view.View r0 = r0.findViewById(r2)
                android.widget.TextView r0 = (android.widget.TextView) r0
                br.com.xp.push.summary.domain.model.PendingItemContent r2 = r6.getContent()
                java.lang.String r2 = r2.getTitle()
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                r0.setText(r2)
                int r0 = r6.getStatus()
                if (r0 == r1) goto L70
                int r0 = br.com.xp.push.approvals.presentation.adapter.ApprovalsItemAdapter.ItemViewHolder.FlutterError
                int r0 = r0 + 79
                int r2 = r0 % 128
                br.com.xp.push.approvals.presentation.adapter.ApprovalsItemAdapter.ItemViewHolder.ColorUtilsCompanion = r2
                int r0 = r0 % r1
                r1 = 3
                if (r0 == 0) goto L5b
                int r0 = r6.getStatus()
                if (r0 == r1) goto L70
                goto L61
            L5b:
                int r0 = r6.getStatus()
                if (r0 == r1) goto L70
            L61:
                android.view.View r0 = r5.itemView
                int r1 = br.com.xp.push.R.id.ICustomTabsCallback
                android.view.View r0 = r0.findViewById(r1)
                android.widget.ImageView r0 = (android.widget.ImageView) r0
                r1 = 0
                r0.setVisibility(r1)
                goto L7f
            L70:
                android.view.View r0 = r5.itemView
                int r1 = br.com.xp.push.R.id.ICustomTabsCallback
                android.view.View r0 = r0.findViewById(r1)
                android.widget.ImageView r0 = (android.widget.ImageView) r0
                r1 = 8
                r0.setVisibility(r1)
            L7f:
                super.ColorUtils(r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.approvals.presentation.adapter.ApprovalsItemAdapter.ItemViewHolder.ColorUtils(br.com.xp.push.approvals.presentation.adapter.ApprovalsItemAdapter$MyViewHolder, br.com.xp.push.summary.domain.model.PendingItem):void");
        }
    }

    public final PublishSubject<PendingItem> ColorUtils() {
        PublishSubject<PendingItem> publishSubject;
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            publishSubject = this.ColorUtilsCompanion;
            int i4 = 33 / 0;
        } else {
            publishSubject = this.ColorUtilsCompanion;
        }
        int i5 = i3 + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return publishSubject;
    }
}
