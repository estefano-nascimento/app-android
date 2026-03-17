package br.com.xpinc.stock.analysis.watchlist.list.presentation.adapter;

import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/adapter/BindingAdapters;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/OptionPreviewWithButtonView;", "p0", "", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/OptionPreviewWithButtonView;Ljava/lang/String;)V", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final BindingAdapters INSTANCE = new BindingAdapters();
    private static int IsEnabledMessage;

    private BindingAdapters() {
    }

    @BindingAdapter({"previewTitleList"})
    @JvmStatic
    public static final void ColorUtilsCompanion(OptionPreviewWithButtonView p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            p0.setTitle(p1);
        }
        int i3 = ColorUtilsCompanion + 107;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 32 / 0;
        }
    }

    @BindingAdapter({"previewNameTagFilter"})
    @JvmStatic
    public static final void ColorUtils(OptionPreviewWithButtonView p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            p0.setName(p1);
        }
        int i3 = ColorUtilsCompanion + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 27;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
