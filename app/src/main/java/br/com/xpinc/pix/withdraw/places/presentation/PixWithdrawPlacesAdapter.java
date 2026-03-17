package br.com.xpinc.pix.withdraw.places.presentation;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.pix.withdraw.places.presentation.model.PixWithdrawPlaceVO;
import com.xpinc.soma.cells.SomaCellPlace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0015"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesViewHolder;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesViewHolder;I)V", "getItemCount", "()I", "", "Lbr/com/xpinc/pix/withdraw/places/presentation/model/PixWithdrawPlaceVO;", "IsEnabledMessage", "(Ljava/util/List;)V", "", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawPlacesAdapter extends RecyclerView.Adapter<PixWithdrawPlacesViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private List<PixWithdrawPlaceVO> IsEnabledMessage = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((PixWithdrawPlacesViewHolder) viewHolder, i);
        if (i4 == 0) {
            int i5 = 3 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PixWithdrawPlacesViewHolder pixWithdrawPlacesViewHolderFlutterError = FlutterError(viewGroup);
        int i5 = IsEnabledMessage + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return pixWithdrawPlacesViewHolderFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PixWithdrawPlacesViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        PixWithdrawPlacesViewHolder pixWithdrawPlacesViewHolder = new PixWithdrawPlacesViewHolder(new SomaCellPlace(context, null, 0, 0, 14, null));
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 78 / 0;
        }
        return pixWithdrawPlacesViewHolder;
    }

    private void IsEnabledMessageCompanion(PixWithdrawPlacesViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            PixWithdrawPlacesViewHolder.FlutterError(this.IsEnabledMessage.get(p1));
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            PixWithdrawPlacesViewHolder.FlutterError(this.IsEnabledMessage.get(p1));
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.size();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int size = this.IsEnabledMessage.size();
        int i3 = IsEnabledMessage + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return size;
    }

    public final void IsEnabledMessage(List<PixWithdrawPlaceVO> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.clear();
        this.IsEnabledMessage.addAll(p0);
        notifyDataSetChanged();
        int i4 = ColorUtils + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
