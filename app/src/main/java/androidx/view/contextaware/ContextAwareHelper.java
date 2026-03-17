package androidx.view.contextaware;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/activity/contextaware/ContextAwareHelper;", "", "<init>", "()V", "Landroidx/activity/contextaware/OnContextAvailableListener;", "p0", "", "ColorUtils", "(Landroidx/activity/contextaware/OnContextAvailableListener;)V", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ColorUtilsCompanion", "()Landroid/content/Context;", "Landroid/content/Context;", "IsEnabledMessageCompanion", "", "IsEnabledMessage", "Ljava/util/Set;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ContextAwareHelper {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private volatile Context IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Set<OnContextAvailableListener> ColorUtilsCompanion = new CopyOnWriteArraySet();

    public final void ColorUtils(OnContextAvailableListener p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = this.IsEnabledMessageCompanion;
        if (context != null) {
            p0.IsEnabledMessageCompanion(context);
        }
        this.ColorUtilsCompanion.add(p0);
    }

    public final void ColorUtilsCompanion(OnContextAvailableListener p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.remove(p0);
    }

    public final void ColorUtils(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        Iterator<OnContextAvailableListener> it = this.ColorUtilsCompanion.iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessageCompanion(p0);
        }
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Context getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final void ColorUtils() {
        this.IsEnabledMessageCompanion = null;
    }
}
