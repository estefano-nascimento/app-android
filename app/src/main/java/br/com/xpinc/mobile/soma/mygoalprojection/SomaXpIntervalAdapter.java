package br.com.xpinc.mobile.soma.mygoalprojection;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0010\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalAdapter$ViewHolder;", "<init>", "()V", "", "", "p0", "", "ColorUtils", "(Ljava/util/List;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "p1", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalAdapter$ViewHolder;", "(Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalAdapter$ViewHolder;I)V", "", "FlutterError", "Ljava/util/List;", "IsEnabledMessage", "ViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpIntervalAdapter extends RecyclerView.Adapter<ViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<String> IsEnabledMessage = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((ViewHolder) viewHolder, i);
        if (i4 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ViewHolder viewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        if (i4 == 0) {
            return viewHolderColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(List<String> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.clear();
            this.IsEnabledMessage.addAll(p0);
            notifyDataSetChanged();
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.clear();
        this.IsEnabledMessage.addAll(p0);
        notifyDataSetChanged();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.size();
        }
        int i3 = 84 / 0;
        return this.IsEnabledMessage.size();
    }

    private ViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewHolder viewHolder = new ViewHolder(this, new SomaXpIntervalTextView(context, null, 0, 0, 14, null));
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return viewHolder;
        }
        throw null;
    }

    private void ColorUtilsCompanion(ViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = (String) CollectionsKt.getOrNull(this.IsEnabledMessage, p1);
        if (str != null) {
            int i4 = IsEnabledMessage + 117;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            p0.IsEnabledMessageCompanion().setText(str);
        }
        int i6 = IsEnabledMessage + 97;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalTextView;", "p0", "<init>", "(Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalAdapter;Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalTextView;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalTextView;", "()Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalTextView;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        final /* synthetic */ SomaXpIntervalAdapter IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final SomaXpIntervalTextView ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SomaXpIntervalAdapter somaXpIntervalAdapter, SomaXpIntervalTextView somaXpIntervalTextView) {
            super(somaXpIntervalTextView);
            Intrinsics.checkNotNullParameter(somaXpIntervalTextView, "");
            this.IsEnabledMessage = somaXpIntervalAdapter;
            this.ColorUtilsCompanion = somaXpIntervalTextView;
        }

        public final SomaXpIntervalTextView IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SomaXpIntervalTextView somaXpIntervalTextView = this.ColorUtilsCompanion;
            if (i3 == 0) {
                int i4 = 72 / 0;
            }
            return somaXpIntervalTextView;
        }
    }
}
