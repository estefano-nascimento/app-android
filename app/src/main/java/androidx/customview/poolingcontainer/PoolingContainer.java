package androidx.customview.poolingcontainer;

import android.view.View;
import androidx.core.view.ViewKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\u0006\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t\"\u0015\u0010\u0004\u001a\u00020\n*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0018\u0010\u000f\u001a\u00020\r*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u000e"}, d2 = {"Landroid/view/View;", "Landroidx/customview/poolingcontainer/PoolingContainerListener;", "p0", "", "ColorUtils", "(Landroid/view/View;Landroidx/customview/poolingcontainer/PoolingContainerListener;)V", "ColorUtilsCompanion", "", "IsEnabledMessage", "I", "", "IsEnabledMessageCompanion", "(Landroid/view/View;)Z", "Landroidx/customview/poolingcontainer/PoolingContainerListenerHolder;", "(Landroid/view/View;)Landroidx/customview/poolingcontainer/PoolingContainerListenerHolder;", "FlutterError"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class PoolingContainer {
    private static final int ColorUtils = R.id.IsEnabledMessage;
    private static final int IsEnabledMessage = R.id.IsEnabledMessageCompanion;

    public static final void ColorUtils(View view, PoolingContainerListener poolingContainerListener) {
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(poolingContainerListener, "");
        PoolingContainerListenerHolder poolingContainerListenerHolderIsEnabledMessage = IsEnabledMessage(view);
        Intrinsics.checkNotNullParameter(poolingContainerListener, "");
        poolingContainerListenerHolderIsEnabledMessage.IsEnabledMessage.add(poolingContainerListener);
    }

    public static final void ColorUtilsCompanion(View view, PoolingContainerListener poolingContainerListener) {
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(poolingContainerListener, "");
        PoolingContainerListenerHolder poolingContainerListenerHolderIsEnabledMessage = IsEnabledMessage(view);
        Intrinsics.checkNotNullParameter(poolingContainerListener, "");
        poolingContainerListenerHolderIsEnabledMessage.IsEnabledMessage.remove(poolingContainerListener);
    }

    public static final boolean IsEnabledMessageCompanion(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        for (Object obj : ViewKt.IsEnabledMessage(view)) {
            if (obj instanceof View) {
                View view2 = (View) obj;
                Intrinsics.checkNotNullParameter(view2, "");
                Object tag = view2.getTag(IsEnabledMessage);
                Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                if (bool != null && bool.booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static final PoolingContainerListenerHolder IsEnabledMessage(View view) {
        int i = ColorUtils;
        PoolingContainerListenerHolder poolingContainerListenerHolder = (PoolingContainerListenerHolder) view.getTag(i);
        if (poolingContainerListenerHolder != null) {
            return poolingContainerListenerHolder;
        }
        PoolingContainerListenerHolder poolingContainerListenerHolder2 = new PoolingContainerListenerHolder();
        view.setTag(i, poolingContainerListenerHolder2);
        return poolingContainerListenerHolder2;
    }
}
