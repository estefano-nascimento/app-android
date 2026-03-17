package br.com.xpinc.stock.widget.xpviewcomponents;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.widget.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u000e8\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\f\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/AdditionalDataAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/AdditionalDataAdapter$MyViewHolder;", "Landroid/view/ViewGroup;", "p0", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/widget/xpviewcomponents/AdditionalDataAdapter$MyViewHolder;", "getItemCount", "()I", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/AdditionalDataAdapter$MyViewHolder;I)V", "", "", "Ljava/util/List;", "FlutterError", "I", "IsEnabledMessageCompanion", "MyViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AdditionalDataAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<List<String>> FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((MyViewHolder) viewHolder, i);
        int i5 = FlutterError + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        MyViewHolder myViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        int i5 = ColorUtils + 37;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return myViewHolderIsEnabledMessage;
    }

    private MyViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(this.IsEnabledMessageCompanion, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        MyViewHolder myViewHolder = new MyViewHolder(viewInflate);
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return myViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int size = this.FlutterError.size();
        int i4 = FlutterError + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return size;
    }

    private void ColorUtilsCompanion(MyViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.IsEnabledMessage(this.FlutterError.get(p1));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessage(this.FlutterError.get(p1));
        int i3 = FlutterError + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/AdditionalDataAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "", "", "", "IsEnabledMessage", "(Ljava/util/List;)V", "IsEnabledMessageCompanion", "Landroid/view/View;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyViewHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final View IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.IsEnabledMessageCompanion = view;
        }

        public final void IsEnabledMessage(List<String> p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            TextView textView = (TextView) this.IsEnabledMessageCompanion.findViewById(R.id.MediaBrowserCompatMediaItem1);
            if (textView != null) {
                int i2 = FlutterError + 123;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                textView.setText(p0.get(0));
                int i4 = FlutterError + 101;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
            TextView textView2 = (TextView) this.IsEnabledMessageCompanion.findViewById(R.id._BOUNDARY);
            if (textView2 != null) {
                int i6 = FlutterError + 53;
                IsEnabledMessage = i6 % 128;
                textView2.setText(i6 % 2 != 0 ? p0.get(0) : p0.get(1));
            }
        }
    }
}
