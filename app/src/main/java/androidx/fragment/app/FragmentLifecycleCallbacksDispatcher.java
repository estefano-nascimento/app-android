package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u000fJ'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000fJ%\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\rJ\u001d\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000fJ/\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001d"}, d2 = {"Landroidx/fragment/app/FragmentLifecycleCallbacksDispatcher;", "", "Landroidx/fragment/app/FragmentManager;", "p0", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "Landroidx/fragment/app/Fragment;", "Landroid/os/Bundle;", "p1", "", "p2", "", "IsEnabledMessage", "(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V", "ColorUtils", "(Landroidx/fragment/app/Fragment;Z)V", "IsEnabledMessageCompanion", "FlutterError", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessage", "Landroid/view/View;", "p3", "(Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;Z)V", "ToggleMessageCompanion", "Landroidx/fragment/app/FragmentManager;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/fragment/app/FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "FragmentLifecycleCallbacksHolder"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FragmentLifecycleCallbacksDispatcher {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FragmentManager IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final CopyOnWriteArrayList<FragmentLifecycleCallbacksHolder> IsEnabledMessage;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001a\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000b\u0010\u000e"}, d2 = {"Landroidx/fragment/app/FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder;", "", "Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;", "p0", "", "p1", "<init>", "(Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;Z)V", "ColorUtilsCompanion", "Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;", "()Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;", "ColorUtils", "FlutterError", "Z", "()Z", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class FragmentLifecycleCallbacksHolder {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final FragmentManager.FragmentLifecycleCallbacks ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final boolean IsEnabledMessage;

        public FragmentLifecycleCallbacksHolder(FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z) {
            Intrinsics.checkNotNullParameter(fragmentLifecycleCallbacks, "");
            this.ColorUtils = fragmentLifecycleCallbacks;
            this.IsEnabledMessage = false;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final boolean getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final FragmentManager.FragmentLifecycleCallbacks getColorUtils() {
            return this.ColorUtils;
        }
    }

    public FragmentLifecycleCallbacksDispatcher(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        this.IsEnabledMessageCompanion = fragmentManager;
        this.IsEnabledMessage = new CopyOnWriteArrayList<>();
    }

    public final void IsEnabledMessage(Fragment p0, Bundle p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.IsEnabledMessage(p0, p1, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p2 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void ColorUtils(Fragment p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.WakelockPlusApiCodec.getIsEnabledMessage();
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.ColorUtils(p0, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p1 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void ColorUtils(Fragment p0, Bundle p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.ColorUtils(p0, p1, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p2 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void IsEnabledMessageCompanion(Fragment p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(p0, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p1 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void FlutterError(Fragment p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.FlutterError(p0, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p1 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void IsEnabledMessage(Fragment p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.IsEnabledMessage(p0, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p1 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void ColorUtilsCompanion(Fragment p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.WakelockPlusApiCodec.getIsEnabledMessage();
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(p0, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p1 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void FlutterError(Fragment p0, Bundle p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.FlutterError(p0, p1, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p2 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void WakelockPlusApiCompanion(Fragment p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanion(p0, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p1 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void IsEnabledMessageCompanion(Fragment p0, Bundle p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(p0, p1, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p2 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void WakelockPlusApi(Fragment p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.WakelockPlusApi(p0, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p1 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void ToggleMessage(Fragment p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.ToggleMessage(p0, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p1 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }

    public final void IsEnabledMessageCompanion(Fragment p0, View p1, Bundle p2, boolean p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(p0, p1, p2, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p3 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils().ColorUtilsCompanion(this.IsEnabledMessageCompanion, p0, p1);
            }
        }
    }

    public final void ToggleMessageCompanion(Fragment p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Fragment fragment = this.IsEnabledMessageCompanion.ICustomTabsCallback;
        if (fragment != null) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
            parentFragmentManager.WakelockPlusApiCompanioncodec2.ToggleMessageCompanion(p0, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.IsEnabledMessage) {
            if (!p1 || fragmentLifecycleCallbacksHolder.getIsEnabledMessage()) {
                fragmentLifecycleCallbacksHolder.getColorUtils();
            }
        }
    }
}
