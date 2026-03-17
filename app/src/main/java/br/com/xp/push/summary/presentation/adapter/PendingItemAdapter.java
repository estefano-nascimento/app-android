package br.com.xp.push.summary.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xp.components.XPChooseBox;
import br.com.xp.push.R;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.push.summary.presentation.adapter.PendingItemAdapter;
import com.dynatrace.android.callback.Callback;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001e\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\f\u0012\b\u0012\u0006*\u00020\f0\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006*\u00020\u00070\u00070\u000b¢\u0006\u0004\b\u0011\u0010\u000eJ#\u0010\u0010\u001a\u00020\u00122\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0011\u001a\u00020\u00122\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\u001b\u0010\u0010\u001a\u00020\u00122\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u0018¢\u0006\u0004\b\u0010\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0004\b\t\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u0015R\u001e\u0010\t\u001a\f\u0012\b\u0012\u0006*\u00020\f0\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0010\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u001e\u0010\u001b\u001a\f\u0012\b\u0012\u0006*\u00020\u00070\u00070\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001d"}, d2 = {"Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter$MyViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter$MyViewHolder;", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "IsEnabledMessage", "()Lio/reactivex/subjects/PublishSubject;", "", "ColorUtils", "ColorUtilsCompanion", "", "(Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter$MyViewHolder;I)V", "getItemCount", "()I", "", "(Ljava/util/List;)V", "", "ToggleMessageCompanion", "()Ljava/util/List;", "IsEnabledMessageCompanion", "Lio/reactivex/subjects/PublishSubject;", "Ljava/util/List;", "MyViewHolder", "ItemViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PendingItemAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private List<PendingItem> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PublishSubject<Integer> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PublishSubject<Boolean> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PublishSubject<PendingItem> FlutterError;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = i6 | i7;
        int i9 = (~(i | i3)) | i6;
        int i10 = ~i;
        int i11 = (~(i3 | i | i6)) | (~(i7 | i10)) | (~((~i6) | i10));
        int i12 = i + i6 + i4 + (1609234610 * i5) + (1307081305 * i2);
        int i13 = i12 * i12;
        int i14 = (((-490261092) * i) - 1772093440) + (1576585830 * i6) + (i8 * 1033423461) + ((-2066846922) * i9) + (1033423461 * i11) + (543162368 * i4) + ((-2101346304) * i5) + (23068672 * i2) + ((-2103967744) * i13);
        int i15 = (i * 273352028) + 245730370 + (i6 * 273352646) + (i8 * 309) + (i9 * (-618)) + (i11 * 309) + (i4 * 273352337) + (i5 * (-770635566)) + (i2 * (-73506199)) + (i13 * (-2011693056));
        return i14 + ((i15 * i15) * 1080557568) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public static final /* synthetic */ PublishSubject access$getPublish$p(PendingItemAdapter pendingItemAdapter) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        PublishSubject<PendingItem> publishSubject = pendingItemAdapter.FlutterError;
        if (i4 == 0) {
            int i5 = 60 / 0;
        }
        int i6 = i2 + 1;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return publishSubject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ PublishSubject access$getPublishListChange$p(PendingItemAdapter pendingItemAdapter) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        PublishSubject<Integer> publishSubject = pendingItemAdapter.IsEnabledMessageCompanion;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return publishSubject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ PublishSubject access$getPublishNotSelected$p(PendingItemAdapter pendingItemAdapter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PublishSubject<Boolean> publishSubject = pendingItemAdapter.ColorUtils;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return publishSubject;
    }

    public static final /* synthetic */ void access$orderList(PendingItemAdapter pendingItemAdapter) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        pendingItemAdapter.ToggleMessageCompanion();
        if (i3 == 0) {
            int i4 = 24 / 0;
        }
        int i5 = FlutterError + 89;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 98 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((MyViewHolder) viewHolder, i);
        int i5 = ToggleMessageCompanion + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        MyViewHolder myViewHolderFlutterError = FlutterError(viewGroup);
        int i5 = FlutterError + 125;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return myViewHolderFlutterError;
    }

    public PendingItemAdapter() {
        PublishSubject<PendingItem> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.FlutterError = publishSubjectIsEnabledMessage;
        PublishSubject<Boolean> publishSubjectIsEnabledMessage2 = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage2, "");
        this.ColorUtils = publishSubjectIsEnabledMessage2;
        PublishSubject<Integer> publishSubjectIsEnabledMessage3 = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage3, "");
        this.IsEnabledMessageCompanion = publishSubjectIsEnabledMessage3;
        this.ColorUtilsCompanion = new ArrayList();
    }

    private MyViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ICustomTabsCallback, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        ItemViewHolder itemViewHolder = new ItemViewHolder(this, viewInflate);
        int i2 = ToggleMessageCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return itemViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ColorUtils(MyViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PendingItem pendingItem = this.ColorUtilsCompanion.get(p1);
        View viewFindViewById = p0.itemView.findViewById(R.id.ITrustedWebActivityServiceStubProxy);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        TextView textView = (TextView) viewFindViewById;
        if (p1 == 0) {
            textView.setText(pendingItem.categoryStatusName());
            textView.setVisibility(0);
        } else if (this.ColorUtilsCompanion.get(p1 - 1).getStatus() != pendingItem.getStatus()) {
            int i2 = ToggleMessageCompanion + 49;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            textView.setText(pendingItem.categoryStatusName());
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            int i4 = ToggleMessageCompanion + 79;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        p0.ColorUtilsCompanion(p0, this.ColorUtilsCompanion.get(p1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion.size();
        }
        this.ColorUtilsCompanion.size();
        throw null;
    }

    public final void ColorUtilsCompanion(List<PendingItem> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        for (PendingItem pendingItem : p0) {
            if (pendingItem.getStatus() != 2 && pendingItem.getStatus() != 3) {
                int i2 = FlutterError + 51;
                ToggleMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                pendingItem.setStatus(-1);
                int i4 = FlutterError + 95;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 / 5;
                }
            }
        }
        this.ColorUtilsCompanion = p0;
        ToggleMessageCompanion();
        notifyDataSetChanged();
    }

    public final void ColorUtils(List<PendingItem> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i2 = ToggleMessageCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        for (PendingItem pendingItem : p0) {
            int iIndexOf = this.ColorUtilsCompanion.indexOf(pendingItem);
            if (iIndexOf >= 0) {
                int i4 = FlutterError + 47;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    this.ColorUtilsCompanion.set(iIndexOf, pendingItem);
                    throw null;
                }
                this.ColorUtilsCompanion.set(iIndexOf, pendingItem);
            }
        }
        ToggleMessageCompanion();
        notifyDataSetChanged();
        int i5 = ToggleMessageCompanion + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        Object next;
        int i = 2 % 2;
        List<PendingItem> list = this.ColorUtilsCompanion;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((PendingItem) obj).getStatus() == -1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        List<PendingItem> list2 = this.ColorUtilsCompanion;
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (!(!it.hasNext())) {
            Object next2 = it.next();
            if (((PendingItem) next2).getStatus() == 2) {
                arrayList3.add(next2);
                int i2 = ToggleMessageCompanion + 105;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 3 / 3;
                }
            }
        }
        ArrayList arrayList4 = arrayList3;
        List<PendingItem> list3 = this.ColorUtilsCompanion;
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            int i4 = FlutterError + 77;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                next = it2.next();
                if (((PendingItem) next).getStatus() == 4) {
                    arrayList5.add(next);
                }
            } else {
                next = it2.next();
                if (((PendingItem) next).getStatus() == 3) {
                    arrayList5.add(next);
                }
            }
        }
        this.ColorUtilsCompanion.clear();
        this.ColorUtilsCompanion.addAll(arrayList2);
        this.ColorUtilsCompanion.addAll(arrayList4);
        this.ColorUtilsCompanion.addAll(arrayList5);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        List<PendingItem> list = ((PendingItemAdapter) objArr[0]).ColorUtilsCompanion;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (!(!it.hasNext())) {
            int i2 = FlutterError + 1;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object next = it.next();
            if (((PendingItem) next).getStatus() == -1) {
                arrayList.add(next);
                int i4 = FlutterError + 45;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        return Integer.valueOf(arrayList.size());
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0096\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\n\u0010\u0003\u001a\u00060\u0000R\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\n\u0010\u0003\u001a\u00060\u0000R\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000b"}, d2 = {"Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter;Landroid/view/View;)V", "Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter$MyViewHolder;Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public class MyViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        final /* synthetic */ PendingItemAdapter IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyViewHolder(PendingItemAdapter pendingItemAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.IsEnabledMessage = pendingItemAdapter;
        }

        private static final void ColorUtils(MyViewHolder myViewHolder, MyViewHolder myViewHolder2, PendingItem pendingItem) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 111;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(myViewHolder, "");
                Intrinsics.checkNotNullParameter(myViewHolder2, "");
                Intrinsics.checkNotNullParameter(pendingItem, "");
                myViewHolder.IsEnabledMessageCompanion(myViewHolder2, pendingItem);
                return;
            }
            Intrinsics.checkNotNullParameter(myViewHolder, "");
            Intrinsics.checkNotNullParameter(myViewHolder2, "");
            Intrinsics.checkNotNullParameter(pendingItem, "");
            myViewHolder.IsEnabledMessageCompanion(myViewHolder2, pendingItem);
            int i3 = 11 / 0;
        }

        public void ColorUtilsCompanion(final MyViewHolder p0, final PendingItem p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            p0.itemView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.summary.presentation.adapter.PendingItemAdapter$MyViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 71;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    PendingItemAdapter.MyViewHolder.m402$r8$lambda$ELSBfbuDcnlilu_gSrpyrN230(this.IsEnabledMessageCompanion, p0, p1, view);
                    int i5 = IsEnabledMessage + 33;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            ((XPChooseBox) p0.itemView.findViewById(R.id.ColorUtils)).setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.summary.presentation.adapter.PendingItemAdapter$MyViewHolder$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 79;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 == 0) {
                        PendingItemAdapter.MyViewHolder.$r8$lambda$qkTEefFXmP4s4_E26HxVxcuJiYc(this.IsEnabledMessage, p0, p1, view);
                        int i4 = 70 / 0;
                    } else {
                        PendingItemAdapter.MyViewHolder.$r8$lambda$qkTEefFXmP4s4_E26HxVxcuJiYc(this.IsEnabledMessage, p0, p1, view);
                    }
                    int i5 = FlutterError + 61;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            int i2 = FlutterError + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }

        private static final void ColorUtilsCompanion(MyViewHolder myViewHolder, MyViewHolder myViewHolder2, PendingItem pendingItem) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 21;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(myViewHolder, "");
                Intrinsics.checkNotNullParameter(myViewHolder2, "");
                Intrinsics.checkNotNullParameter(pendingItem, "");
                myViewHolder.IsEnabledMessageCompanion(myViewHolder2, pendingItem);
                return;
            }
            Intrinsics.checkNotNullParameter(myViewHolder, "");
            Intrinsics.checkNotNullParameter(myViewHolder2, "");
            Intrinsics.checkNotNullParameter(pendingItem, "");
            myViewHolder.IsEnabledMessageCompanion(myViewHolder2, pendingItem);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private final void IsEnabledMessageCompanion(MyViewHolder p0, PendingItem p1) {
            int i = 2 % 2;
            if (p0 instanceof ItemViewHolder) {
                if (p1.getStatus() == -1) {
                    PendingItemAdapter.access$getPublish$p(this.IsEnabledMessage).onNext(p1);
                } else {
                    p1.setStatus(-1);
                    PendingItemAdapter.access$orderList(this.IsEnabledMessage);
                    this.IsEnabledMessage.notifyDataSetChanged();
                    int i2 = ColorUtilsCompanion + 47;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                }
            }
            List<PendingItem> list = (List) PendingItemAdapter.ColorUtils(new Object[]{this.IsEnabledMessage}, 1371378284, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1371378284);
            if (!(list instanceof Collection) || (!list.isEmpty())) {
                for (PendingItem pendingItem : list) {
                    int i4 = FlutterError + 57;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    if (pendingItem.getStatus() != 2) {
                        int i6 = ColorUtilsCompanion + 107;
                        FlutterError = i6 % 128;
                        int i7 = i6 % 2;
                        if (pendingItem.getStatus() == 3) {
                        }
                    }
                    PendingItemAdapter.access$getPublishNotSelected$p(this.IsEnabledMessage).onNext(Boolean.TRUE);
                }
                PendingItemAdapter.access$getPublishNotSelected$p(this.IsEnabledMessage).onNext(Boolean.FALSE);
            } else {
                PendingItemAdapter.access$getPublishNotSelected$p(this.IsEnabledMessage).onNext(Boolean.FALSE);
            }
            PendingItemAdapter.access$getPublishListChange$p(this.IsEnabledMessage).onNext(Integer.valueOf(((Integer) PendingItemAdapter.ColorUtils(new Object[]{this.IsEnabledMessage}, 141022910, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -141022909)).intValue()));
        }

        private static /* synthetic */ void IsEnabledMessage(MyViewHolder myViewHolder, MyViewHolder myViewHolder2, PendingItem pendingItem, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                ColorUtilsCompanion(myViewHolder, myViewHolder2, pendingItem);
                Callback.onClick_exit();
                int i4 = FlutterError + 35;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        /* JADX WARN: Finally extract failed */
        private static /* synthetic */ void FlutterError(MyViewHolder myViewHolder, MyViewHolder myViewHolder2, PendingItem pendingItem, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    ColorUtils(myViewHolder, myViewHolder2, pendingItem);
                    Callback.onClick_exit();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ColorUtils(myViewHolder, myViewHolder2, pendingItem);
                Callback.onClick_exit();
                int i4 = ColorUtilsCompanion + 47;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 96 / 0;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void $r8$lambda$qkTEefFXmP4s4_E26HxVxcuJiYc(MyViewHolder myViewHolder, MyViewHolder myViewHolder2, PendingItem pendingItem, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage(myViewHolder, myViewHolder2, pendingItem, view);
            if (i3 == 0) {
                throw null;
            }
        }

        /* JADX INFO: renamed from: $r8$lambda$ELSBfbuDcnlilu_g--SrpyrN230, reason: not valid java name */
        public static /* synthetic */ void m402$r8$lambda$ELSBfbuDcnlilu_gSrpyrN230(MyViewHolder myViewHolder, MyViewHolder myViewHolder2, PendingItem pendingItem, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 93;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(myViewHolder, myViewHolder2, pendingItem, view);
            if (i3 == 0) {
                throw null;
            }
            int i4 = ColorUtilsCompanion + 53;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 96 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0001R\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter$ItemViewHolder;", "Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter$MyViewHolder;", "Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter;", "Landroid/view/View;", "p0", "<init>", "(Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter;Landroid/view/View;)V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter$MyViewHolder;Lbr/com/xp/push/summary/domain/model/PendingItem;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ItemViewHolder extends MyViewHolder {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        final /* synthetic */ PendingItemAdapter ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(PendingItemAdapter pendingItemAdapter, View view) {
            super(pendingItemAdapter, view);
            Intrinsics.checkNotNullParameter(view, "");
            this.ColorUtils = pendingItemAdapter;
        }

        @Override // br.com.xp.push.summary.presentation.adapter.PendingItemAdapter.MyViewHolder
        public final void ColorUtilsCompanion(MyViewHolder p0, PendingItem p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ((XPChooseBox) p0.itemView.findViewById(R.id.ColorUtils)).setState(p1.getStatus());
            ((TextView) p0.itemView.findViewById(R.id.INotificationSideChannelDefault)).setText(p1.getContent().getTitle());
            ((TextView) p0.itemView.findViewById(R.id.ITrustedWebActivityCallback_Parcel)).setText(p1.getContent().getHeader());
            super.ColorUtilsCompanion(p0, p1);
            int i4 = FlutterError + 113;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PendingItemAdapter pendingItemAdapter = (PendingItemAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<PendingItem> list = pendingItemAdapter.ColorUtilsCompanion;
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        return list;
    }

    public final PublishSubject<Integer> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PublishSubject<Integer> publishSubject = this.IsEnabledMessageCompanion;
        int i5 = i3 + 49;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 39 / 0;
        }
        return publishSubject;
    }

    public final PublishSubject<PendingItem> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PublishSubject<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PublishSubject<Boolean> publishSubject = this.ColorUtils;
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return publishSubject;
    }

    public final int IsEnabledMessageCompanion() {
        return ((Integer) ColorUtils(new Object[]{this}, 141022910, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -141022909)).intValue();
    }

    public final List<PendingItem> FlutterError() {
        return (List) ColorUtils(new Object[]{this}, 1371378284, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1371378284);
    }
}
