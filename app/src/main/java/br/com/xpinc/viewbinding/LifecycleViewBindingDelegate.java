package br.com.xpinc.viewbinding;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.viewbinding.observer.DelegateLifecycleObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u001b*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\f\u0010\rR$\u0010\f\u001a\u0004\u0018\u00018\u00008\u0015@\u0015X\u0094\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\f\u0010\u0011R$\u0010\u000e\u001a\u0004\u0018\u00010\u00128\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0014\u0010\u0016R\u001a\u0010\u0014\u001a\u00020\u00178\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a"}, d2 = {"Lbr/com/xpinc/viewbinding/LifecycleViewBindingDelegate;", "Landroidx/viewbinding/ViewBinding;", "VB", "Lkotlin/properties/ReadOnlyProperty;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/fragment/app/Fragment;)V", "", "FlutterError", "(Landroidx/fragment/app/Fragment;)Z", "ColorUtils", "Landroidx/viewbinding/ViewBinding;", "()Landroidx/viewbinding/ViewBinding;", "(Landroidx/viewbinding/ViewBinding;)V", "Landroid/view/ViewGroup;", "Landroid/view/ViewGroup;", "ColorUtilsCompanion", "()Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "Lbr/com/xpinc/viewbinding/observer/DelegateLifecycleObserver;", "IsEnabledMessage", "Lbr/com/xpinc/viewbinding/observer/DelegateLifecycleObserver;", "()Lbr/com/xpinc/viewbinding/observer/DelegateLifecycleObserver;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class LifecycleViewBindingDelegate<VB extends ViewBinding> implements ReadOnlyProperty<Fragment, VB> {
    private static int ColorUtilsCompanion = 0;
    protected static final Companion Companion = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private VB FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ViewGroup ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final DelegateLifecycleObserver ColorUtilsCompanion = new DelegateLifecycleObserver(this) { // from class: br.com.xpinc.viewbinding.LifecycleViewBindingDelegate$bindingObserver$1
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        final /* synthetic */ LifecycleViewBindingDelegate<VB> IsEnabledMessageCompanion;

        {
            this.IsEnabledMessageCompanion = this;
        }

        @Override // br.com.xpinc.viewbinding.observer.DelegateLifecycleObserver
        public final void onDestroy(LifecycleOwner p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getLifecycle().removeObserver(this);
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(null);
            this.IsEnabledMessageCompanion.FlutterError((ViewBinding) null);
            int i4 = FlutterError + 73;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    };

    protected final void IsEnabledMessageCompanion(Fragment p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getLifecycle().addObserver(IsEnabledMessage());
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.getLifecycle().addObserver(IsEnabledMessage());
        int i3 = Messages_gKt + 53;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    protected static boolean FlutterError(Fragment p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Lifecycle lifecycle = p0.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "");
        boolean z = !lifecycle.getState().isAtLeast(Lifecycle.State.INITIALIZED);
        int i4 = Messages_gKt + 21;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0084\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/viewbinding/LifecycleViewBindingDelegate$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    protected static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    protected final void ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = viewGroup;
        if (i3 != 0) {
            throw null;
        }
    }

    protected final void FlutterError(VB vb) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        this.FlutterError = vb;
        int i5 = i3 + 83;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    protected final ViewGroup ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        ViewGroup viewGroup = this.ColorUtils;
        int i4 = i3 + 35;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewGroup;
    }

    private DelegateLifecycleObserver IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 61;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        DelegateLifecycleObserver delegateLifecycleObserver = this.ColorUtilsCompanion;
        int i5 = i2 + 81;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return delegateLifecycleObserver;
    }

    protected final VB ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 31;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        VB vb = this.FlutterError;
        int i5 = i2 + 77;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return vb;
    }

    static {
        int i = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 9 / 0;
        }
    }
}
