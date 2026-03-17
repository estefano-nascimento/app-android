package br.com.xpinc.stock.commonsui.calendar.component.presentation;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/ScrollLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "", "IsEnabledMessageCompanion", "(Z)V", "canScrollVertically", "()Z", "IsEnabledMessage", "Z", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScrollLayoutManager extends LinearLayoutManager {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean ColorUtils;

    public ScrollLayoutManager(Context context) {
        super(context);
        this.ColorUtils = true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.ColorUtils && super.canScrollVertically()) {
            int i3 = FlutterError + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        } else {
            z = false;
        }
        int i5 = ColorUtils + 83;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final void IsEnabledMessageCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.ColorUtils = p0;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }
}
