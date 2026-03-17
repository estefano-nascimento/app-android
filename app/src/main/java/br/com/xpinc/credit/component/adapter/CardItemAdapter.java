package br.com.xpinc.credit.component.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.component.adapter.viewholder.CardItemViewHolder;
import br.com.xpinc.credit.component.data.model.CardContract;
import br.com.xpinc.credit.component.databinding.ViewContractItemBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0007\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\nJ-\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R=\u0010\u001a\u001a+\u0012\t\u0012\u00070\u0017¢\u0006\u0002\b\u0018\u0012\t\u0012\u00070\u0017¢\u0006\u0002\b\u0018\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R)\u0010\u000e\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\u0017¢\u0006\u0002\b\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/credit/component/adapter/CardItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemViewHolder;", "Landroid/view/ViewGroup;", "p0", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemViewHolder;", "", "(Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemViewHolder;I)V", "", "", "p2", "ColorUtils", "(Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemViewHolder;ILjava/util/List;)V", "getItemCount", "()I", "", "Lbr/com/xpinc/credit/component/data/model/CardContract;", "ColorUtilsCompanion", "Ljava/util/List;", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "Lkotlin/jvm/functions/Function3;", "IsEnabledMessageCompanion", "Lkotlin/Function1;", "FlutterError", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardItemAdapter extends RecyclerView.Adapter<CardItemViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<CardContract> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<String, Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function3<String, String, Integer, Unit> IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage((CardItemViewHolder) viewHolder, i);
        int i5 = IsEnabledMessageCompanion + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        ColorUtils((CardItemViewHolder) viewHolder, i, list);
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = ColorUtils + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        CardItemViewHolder cardItemViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        if (i4 == 0) {
            throw null;
        }
        int i5 = ColorUtils + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return cardItemViewHolderIsEnabledMessage;
    }

    private static CardItemViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ViewContractItemBinding viewContractItemBindingFlutterError = ViewContractItemBinding.FlutterError(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewContractItemBindingFlutterError, "");
        CardItemViewHolder cardItemViewHolder = new CardItemViewHolder(viewContractItemBindingFlutterError);
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return cardItemViewHolder;
    }

    private void IsEnabledMessage(CardItemViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtilsCompanion(p1, this.ColorUtilsCompanion.get(p1), this.ColorUtils, this.IsEnabledMessageCompanion);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtilsCompanion(p1, this.ColorUtilsCompanion.get(p1), this.ColorUtils, this.IsEnabledMessageCompanion);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0037 A[PHI: r1
      0x0037: PHI (r1v5 java.util.List<br.com.xpinc.credit.component.data.model.CardContract>) = 
      (r1v4 java.util.List<br.com.xpinc.credit.component.data.model.CardContract>)
      (r1v8 java.util.List<br.com.xpinc.credit.component.data.model.CardContract>)
     binds: [B:8:0x0035, B:5:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtils(br.com.xpinc.credit.component.adapter.viewholder.CardItemViewHolder r5, int r6, java.util.List<java.lang.Object> r7) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.component.adapter.CardItemAdapter.ColorUtils
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.credit.component.adapter.CardItemAdapter.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            java.util.List<br.com.xpinc.credit.component.data.model.CardContract> r1 = r4.ColorUtilsCompanion
            r3 = r7
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            r3 = r3 ^ 1
            if (r3 == 0) goto L52
            goto L37
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            java.util.List<br.com.xpinc.credit.component.data.model.CardContract> r1 = r4.ColorUtilsCompanion
            r3 = r7
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            r3 = r3 ^ 1
            if (r3 == 0) goto L52
        L37:
            java.lang.Object r3 = r1.get(r6)
            br.com.xpinc.credit.component.data.model.CardContract r3 = (br.com.xpinc.credit.component.data.model.CardContract) r3
            java.lang.Object r7 = kotlin.collections.CollectionsKt.first(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r2)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r3.setLoading(r7)
            int r7 = br.com.xpinc.credit.component.adapter.CardItemAdapter.ColorUtils
            int r7 = r7 + 81
            int r2 = r7 % 128
            br.com.xpinc.credit.component.adapter.CardItemAdapter.IsEnabledMessageCompanion = r2
            int r7 = r7 % r0
        L52:
            java.lang.Object r7 = r1.get(r6)
            br.com.xpinc.credit.component.data.model.CardContract r7 = (br.com.xpinc.credit.component.data.model.CardContract) r7
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r0 = r4.ColorUtils
            kotlin.jvm.functions.Function3<java.lang.String, java.lang.String, java.lang.Integer, kotlin.Unit> r1 = r4.IsEnabledMessageCompanion
            r5.ColorUtilsCompanion(r6, r7, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.component.adapter.CardItemAdapter.ColorUtils(br.com.xpinc.credit.component.adapter.viewholder.CardItemViewHolder, int, java.util.List):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.size();
        int i4 = ColorUtils + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 74 / 0;
        }
        return size;
    }
}
