package androidx.view;

import android.os.Bundle;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import androidx.view.Recreator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0003\"!#B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0007\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0007\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0013J\u001d\u0010\u0011\u001a\u00020\r2\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0011\u0010\u0016R\u0016\u0010\n\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0016\u0010\u000f\u001a\u00020\u00178\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u001e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00178G@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Landroidx/savedstate/SavedStateRegistry;", "", "<init>", "()V", "", "p0", "Landroid/os/Bundle;", "ColorUtilsCompanion", "(Ljava/lang/String;)Landroid/os/Bundle;", "Landroidx/savedstate/SavedStateRegistry$SavedStateProvider;", "FlutterError", "(Ljava/lang/String;)Landroidx/savedstate/SavedStateRegistry$SavedStateProvider;", "Landroidx/lifecycle/Lifecycle;", "", "(Landroidx/lifecycle/Lifecycle;)V", "IsEnabledMessage", "(Landroid/os/Bundle;)V", "IsEnabledMessageCompanion", "p1", "(Ljava/lang/String;Landroidx/savedstate/SavedStateRegistry$SavedStateProvider;)V", "Ljava/lang/Class;", "Landroidx/savedstate/SavedStateRegistry$AutoRecreated;", "(Ljava/lang/Class;)V", "", "ColorUtils", "Z", "Landroidx/arch/core/internal/SafeIterableMap;", "Landroidx/arch/core/internal/SafeIterableMap;", "Landroidx/savedstate/Recreator$SavedStateProvider;", "Landroidx/savedstate/Recreator$SavedStateProvider;", "Messages_gKt", "Landroid/os/Bundle;", "ToggleMessageCompanion", "Companion", "AutoRecreated", "SavedStateProvider"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SavedStateRegistry {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean FlutterError;
    private Recreator.SavedStateProvider ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Bundle ToggleMessageCompanion;
    public final SafeIterableMap<String, SavedStateProvider> IsEnabledMessageCompanion = new SafeIterableMap<>();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public boolean IsEnabledMessage = true;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/savedstate/SavedStateRegistry$AutoRecreated;", "", "Landroidx/savedstate/SavedStateRegistryOwner;", "owner", "", "onRecreated", "(Landroidx/savedstate/SavedStateRegistryOwner;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface AutoRecreated {
        void onRecreated(SavedStateRegistryOwner owner);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/savedstate/SavedStateRegistry$SavedStateProvider;", "", "Landroid/os/Bundle;", "saveState", "()Landroid/os/Bundle;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface SavedStateProvider {
        Bundle saveState();
    }

    public final Bundle ColorUtilsCompanion(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.ColorUtils) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.ToggleMessageCompanion;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(p0) : null;
        Bundle bundle3 = this.ToggleMessageCompanion;
        if (bundle3 != null) {
            bundle3.remove(p0);
        }
        Bundle bundle4 = this.ToggleMessageCompanion;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.ToggleMessageCompanion = null;
        }
        return bundle2;
    }

    public final void IsEnabledMessageCompanion(String p0, SavedStateProvider p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (this.IsEnabledMessageCompanion.ColorUtils(p0, p1) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final SavedStateProvider FlutterError(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        for (Map.Entry<String, SavedStateProvider> entry : this.IsEnabledMessageCompanion) {
            Intrinsics.checkNotNullExpressionValue(entry, "");
            String key = entry.getKey();
            SavedStateProvider value = entry.getValue();
            if (Intrinsics.areEqual(key, p0)) {
                return value;
            }
        }
        return null;
    }

    public final void IsEnabledMessageCompanion(Class<? extends AutoRecreated> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.IsEnabledMessage) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        Recreator.SavedStateProvider savedStateProvider = this.ColorUtilsCompanion;
        if (savedStateProvider == null) {
            savedStateProvider = new Recreator.SavedStateProvider(this);
        }
        this.ColorUtilsCompanion = savedStateProvider;
        try {
            p0.getDeclaredConstructor(new Class[0]);
            Recreator.SavedStateProvider savedStateProvider2 = this.ColorUtilsCompanion;
            if (savedStateProvider2 != null) {
                String name = p0.getName();
                Intrinsics.checkNotNullExpressionValue(name, "");
                Intrinsics.checkNotNullParameter(name, "");
                savedStateProvider2.FlutterError.add(name);
            }
        } catch (NoSuchMethodException e) {
            StringBuilder sb = new StringBuilder("Class ");
            sb.append(p0.getSimpleName());
            sb.append(" must have default constructor in order to be automatically recreated");
            throw new IllegalArgumentException(sb.toString(), e);
        }
    }

    public final void ColorUtilsCompanion(Lifecycle p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.FlutterError)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        p0.addObserver(new LifecycleEventObserver() { // from class: androidx.savedstate.SavedStateRegistry$$ExternalSyntheticLambda0
            @Override // androidx.view.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                SavedStateRegistry.ColorUtils(this.IsEnabledMessage, lifecycleOwner, event);
            }
        });
        this.FlutterError = true;
    }

    public final void IsEnabledMessage(Bundle p0) {
        if (!this.FlutterError) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        this.ToggleMessageCompanion = p0 != null ? p0.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.ColorUtils = true;
    }

    public final void IsEnabledMessageCompanion(Bundle p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.ToggleMessageCompanion;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        SafeIterableMap<String, SavedStateProvider> safeIterableMap = this.IsEnabledMessageCompanion;
        SafeIterableMap.IteratorWithAdditions iteratorWithAdditions = new SafeIterableMap.IteratorWithAdditions();
        safeIterableMap.IsEnabledMessageCompanion.put(iteratorWithAdditions, Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(iteratorWithAdditions, "");
        SafeIterableMap.IteratorWithAdditions iteratorWithAdditions2 = iteratorWithAdditions;
        while (iteratorWithAdditions2.hasNext()) {
            Map.Entry next = iteratorWithAdditions2.next();
            bundle.putBundle((String) next.getKey(), ((SavedStateProvider) next.getValue()).saveState());
        }
        if (bundle.isEmpty()) {
            return;
        }
        p0.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/savedstate/SavedStateRegistry$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void ColorUtils(SavedStateRegistry savedStateRegistry, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        Intrinsics.checkNotNullParameter(event, "");
        if (event == Lifecycle.Event.ON_START) {
            savedStateRegistry.IsEnabledMessage = true;
        } else if (event == Lifecycle.Event.ON_STOP) {
            savedStateRegistry.IsEnabledMessage = false;
        }
    }
}
