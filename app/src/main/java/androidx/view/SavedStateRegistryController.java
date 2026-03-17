package androidx.view;

import android.os.Bundle;
import androidx.view.Lifecycle;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\nR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0017\u0010\r\u001a\u00020\u00128\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0011\u0010\u0014"}, d2 = {"Landroidx/savedstate/SavedStateRegistryController;", "", "Landroidx/savedstate/SavedStateRegistryOwner;", "p0", "<init>", "(Landroidx/savedstate/SavedStateRegistryOwner;)V", "", "ColorUtils", "()V", "Landroid/os/Bundle;", "(Landroid/os/Bundle;)V", "ColorUtilsCompanion", "", "IsEnabledMessageCompanion", "Z", "FlutterError", "Landroidx/savedstate/SavedStateRegistryOwner;", "IsEnabledMessage", "Landroidx/savedstate/SavedStateRegistry;", "Landroidx/savedstate/SavedStateRegistry;", "()Landroidx/savedstate/SavedStateRegistry;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SavedStateRegistryController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SavedStateRegistryOwner IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final SavedStateRegistry IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean FlutterError;

    private SavedStateRegistryController(SavedStateRegistryOwner savedStateRegistryOwner) {
        this.IsEnabledMessage = savedStateRegistryOwner;
        this.IsEnabledMessageCompanion = new SavedStateRegistry();
    }

    public final void ColorUtils() {
        Lifecycle lifecycle = this.IsEnabledMessage.getLifecycle();
        if (lifecycle.getState() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        lifecycle.addObserver(new Recreator(this.IsEnabledMessage));
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(lifecycle);
        this.FlutterError = true;
    }

    public final void ColorUtils(Bundle p0) {
        if (!this.FlutterError) {
            ColorUtils();
        }
        Lifecycle lifecycle = this.IsEnabledMessage.getLifecycle();
        if (!(!lifecycle.getState().isAtLeast(Lifecycle.State.STARTED))) {
            StringBuilder sb = new StringBuilder("performRestore cannot be called when owner is ");
            sb.append(lifecycle.getState());
            throw new IllegalStateException(sb.toString().toString());
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
    }

    public final void ColorUtilsCompanion(Bundle p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/savedstate/SavedStateRegistryController$Companion;", "", "<init>", "()V", "Landroidx/savedstate/SavedStateRegistryOwner;", "p0", "Landroidx/savedstate/SavedStateRegistryController;", "IsEnabledMessage", "(Landroidx/savedstate/SavedStateRegistryOwner;)Landroidx/savedstate/SavedStateRegistryController;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final SavedStateRegistryController IsEnabledMessage(SavedStateRegistryOwner p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return new SavedStateRegistryController(p0, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmStatic
    public static final SavedStateRegistryController FlutterError(SavedStateRegistryOwner savedStateRegistryOwner) {
        Intrinsics.checkNotNullParameter(savedStateRegistryOwner, "");
        return new SavedStateRegistryController(savedStateRegistryOwner, null);
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final SavedStateRegistry getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public /* synthetic */ SavedStateRegistryController(SavedStateRegistryOwner savedStateRegistryOwner, DefaultConstructorMarker defaultConstructorMarker) {
        this(savedStateRegistryOwner);
    }
}
