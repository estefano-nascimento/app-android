package br.com.xpinc.financecomponenents.recycler.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.databinding.FinanceShortcutBinding;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.recycler.home.model.Shortcut;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.shortcuts.lg.SomaShortcutLGVO;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\f\u001a\u00020\u000e2\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter$ShortcutViewHolder;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "p1", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter$ShortcutViewHolder;", "", "(Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter$ShortcutViewHolder;I)V", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/Shortcut;", "FlutterError", "(Ljava/util/List;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "", "IsEnabledMessage", "Ljava/util/List;", "IsEnabledMessageCompanion", "ShortcutViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShortcutAdapter extends RecyclerView.Adapter<ShortcutViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IActionClickListener ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<Shortcut> IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((ShortcutViewHolder) viewHolder, i);
        if (i4 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ShortcutViewHolder shortcutViewHolderColorUtils = ColorUtils(viewGroup);
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = IsEnabledMessageCompanion + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return shortcutViewHolderColorUtils;
    }

    public ShortcutAdapter(IActionClickListener iActionClickListener) {
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        this.ColorUtils = iActionClickListener;
        this.IsEnabledMessageCompanion = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessageCompanion.size();
        int i4 = FlutterError + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 79 / 0;
        }
        return size;
    }

    private ShortcutViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        FinanceShortcutBinding financeShortcutBindingColorUtils = FinanceShortcutBinding.ColorUtils(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(financeShortcutBindingColorUtils, "");
        ShortcutViewHolder shortcutViewHolder = new ShortcutViewHolder(this, financeShortcutBindingColorUtils);
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return shortcutViewHolder;
    }

    private void ColorUtils(ShortcutViewHolder p0, final int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.FlutterError(this.IsEnabledMessageCompanion.get(p1));
        p0.itemView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.recycler.home.ShortcutAdapter$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ShortcutAdapter.IsEnabledMessage(this.IsEnabledMessage, p1, view);
                int i5 = ColorUtils + 27;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void ColorUtils(ShortcutAdapter shortcutAdapter, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(shortcutAdapter, "");
            shortcutAdapter.ColorUtils.ColorUtilsCompanion(shortcutAdapter.IsEnabledMessageCompanion.get(i).getAction());
        } else {
            Intrinsics.checkNotNullParameter(shortcutAdapter, "");
            shortcutAdapter.ColorUtils.ColorUtilsCompanion(shortcutAdapter.IsEnabledMessageCompanion.get(i).getAction());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void FlutterError(List<Shortcut> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            List<Shortcut> list = this.IsEnabledMessageCompanion;
            list.clear();
            list.addAll(p0);
            notifyDataSetChanged();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        List<Shortcut> list2 = this.IsEnabledMessageCompanion;
        list2.clear();
        list2.addAll(p0);
        notifyDataSetChanged();
        int i3 = FlutterError + 57;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 99 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter$ShortcutViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financecomponenents/databinding/FinanceShortcutBinding;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter;Lbr/com/xpinc/financecomponenents/databinding/FinanceShortcutBinding;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/Shortcut;", "", "FlutterError", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/Shortcut;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/databinding/FinanceShortcutBinding;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ShortcutViewHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        final /* synthetic */ ShortcutAdapter ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final FinanceShortcutBinding ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShortcutViewHolder(ShortcutAdapter shortcutAdapter, FinanceShortcutBinding financeShortcutBinding) {
            super(financeShortcutBinding.getRoot());
            Intrinsics.checkNotNullParameter(financeShortcutBinding, "");
            this.ColorUtils = shortcutAdapter;
            this.ColorUtilsCompanion = financeShortcutBinding;
        }

        public final void FlutterError(Shortcut p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setShortcutLGVO(new SomaShortcutLGVO(p0.getTitle(), Integer.valueOf(p0.getIcon()), null, 4, null));
            int i2 = IsEnabledMessage + 83;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(ShortcutAdapter shortcutAdapter, int i, View view) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(shortcutAdapter, i);
            Callback.onClick_exit();
            int i5 = FlutterError + 11;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(ShortcutAdapter shortcutAdapter, int i, View view) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion(shortcutAdapter, i, view);
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = FlutterError + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }
}
