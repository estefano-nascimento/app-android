package br.com.xpinc.commons.xpuzzle.dynamic.renderer;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010JK\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00122*\u0010\u000b\u001a&\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0014\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0014\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015H&¢\u0006\u0004\b\u000f\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u000f\u0010\u001a"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p1", "", "p2", "", "p3", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lkotlin/jvm/functions/Function2;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "ColorUtils", "()I", "Ljava/lang/String;", "()Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ViewRenderer<VH extends RecyclerView.ViewHolder> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    public abstract VH ColorUtilsCompanion(ViewGroup p0, IAnalytics p1, Function2<? super String, ? super String, Unit> p2);

    public abstract void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, VH vh);

    public ViewRenderer(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        int i4 = FlutterError + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
