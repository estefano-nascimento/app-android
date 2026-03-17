package br.com.xpinc.mobile.commons.dynamic.presentation.adapter.renderes;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u0017\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0006\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000b\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/dynamic/presentation/adapter/renderes/ViewRenderer;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "", "Landroid/view/ViewGroup;", "p0", "FlutterError", "()Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion", "()Ljava/lang/String;", "", "I", "IsEnabledMessage", "()I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ViewRenderer<VH extends RecyclerView.ViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;
    private final int ColorUtilsCompanion;

    public abstract VH FlutterError();

    public final int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.ColorUtilsCompanion;
        int i6 = i3 + 119;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ColorUtilsCompanion() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.FlutterError;
            int i4 = 13 / 0;
        } else {
            str = this.FlutterError;
        }
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
