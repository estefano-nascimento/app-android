package br.com.xp.dynamic.presentation.adapter.renderers;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import br.com.xp.dynamic.data.model.OptionFilterVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0019"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "", "", "viewType", "<init>", "(I)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "hide", "()V", "show", "getMinHeight", "()I", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "optionFilterVO", "updateContent", "(Lbr/com/xp/dynamic/data/model/OptionFilterVO;)V", "", SearchIntents.EXTRA_QUERY, "simpleVO", "filterByQuery", "(Ljava/lang/String;Lbr/com/xp/dynamic/data/model/SimpleVO;)Z", "I", "getViewType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ViewRenderer<VH extends RecyclerView.ViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final int viewType;

    public abstract void bindView(SimpleVO model, VH holder, boolean isHidden, int position);

    public abstract VH createViewHolder(ViewGroup parent);

    public ViewRenderer(int i) {
        this.viewType = i;
    }

    public void updateContent(OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(optionFilterVO, "");
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public void show() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 99 / 0;
        }
    }

    public void hide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    public final int getViewType() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 71;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0) {
            i = this.viewType;
            int i5 = 29 / 0;
        } else {
            i = this.viewType;
        }
        int i6 = i4 + 45;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        throw null;
    }

    public int getMinHeight() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public boolean filterByQuery(String str, SimpleVO simpleVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(simpleVO, "");
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return false;
    }
}
