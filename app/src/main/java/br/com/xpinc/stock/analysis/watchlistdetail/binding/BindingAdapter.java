package br.com.xpinc.stock.analysis.watchlistdetail.binding;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.content.ContextCompat;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import com.xpinc.soma.toolbar.SomaToolbar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/binding/BindingAdapter;", "", "<init>", "()V", "Lcom/xpinc/soma/toolbar/SomaToolbar;", "p0", "", "p1", "Lkotlin/Function0;", "", "p2", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/toolbar/SomaToolbar;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapter {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final BindingAdapter INSTANCE = new BindingAdapter();
    private static int IsEnabledMessageCompanion;

    private BindingAdapter() {
    }

    @androidx.databinding.BindingAdapter(requireAll = true, value = {"shareVisible", "onShareClick"})
    @JvmStatic
    public static final void IsEnabledMessageCompanion(SomaToolbar p0, Boolean p1, Function0<Unit> p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (!Intrinsics.areEqual(p1, Boolean.TRUE)) {
            ViewParent parent = p0.ColorUtils.FlutterError.getParent();
            Intrinsics.checkNotNull(parent, "");
            ((ViewGroup) parent).setVisibility(8);
        } else {
            p0.setRightActionIcon(ContextCompat.getDrawable(p0.getContext(), R.drawable.IsEnabledMessage), p2);
            int i4 = IsEnabledMessageCompanion + 27;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }
    }

    static {
        int i = ColorUtilsCompanion + 39;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
