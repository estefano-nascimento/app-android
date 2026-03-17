package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "", "", "p0", "<init>", "(I)V", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p1", "", "p2", "p3", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Landroid/view/ViewGroup;", "FlutterError", "(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "I", "()I", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ViewRenderer<VH extends RecyclerView.ViewHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    public abstract VH FlutterError(ViewGroup p0);

    public abstract void IsEnabledMessageCompanion(SimpleVO simpleVO, VH vh, int i);

    public ViewRenderer(int i) {
        this.ColorUtils = i;
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
