package androidx.window.area;

import androidx.window.area.WindowAreaCapability;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/window/area/WindowAreaAdapter;", "", "<init>", "()V", "", "status", "Landroidx/window/area/WindowAreaCapability$Status;", "translate$window_release", "(I)Landroidx/window/area/WindowAreaCapability$Status;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowAreaAdapter {
    public static final WindowAreaAdapter INSTANCE = new WindowAreaAdapter();

    private WindowAreaAdapter() {
    }

    public final WindowAreaCapability.Status translate$window_release(int status) {
        if (status != 0) {
            if (status == 1) {
                return WindowAreaCapability.Status.WINDOW_AREA_STATUS_UNAVAILABLE;
            }
            if (status == 2) {
                return WindowAreaCapability.Status.WINDOW_AREA_STATUS_AVAILABLE;
            }
            if (status == 3) {
                return WindowAreaCapability.Status.WINDOW_AREA_STATUS_ACTIVE;
            }
        }
        return WindowAreaCapability.Status.WINDOW_AREA_STATUS_UNSUPPORTED;
    }
}
