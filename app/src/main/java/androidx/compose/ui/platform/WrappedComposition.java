package androidx.compose.ui.platform;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionServices;
import androidx.compose.ui.R;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0012\u001a\u00020\t2\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\b\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00178WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001aR\u0014\u0010\u0015\u001a\u00020\u00178WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001aR!\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\b\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\u00020\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u0012\u0010\u001eR\u001a\u0010\"\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b\u0018\u0010!"}, d2 = {"Landroidx/compose/ui/platform/WrappedComposition;", "Landroidx/compose/runtime/Composition;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/compose/runtime/CompositionServices;", "Landroidx/compose/ui/platform/AndroidComposeView;", "p0", "p1", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/runtime/Composition;)V", "", "FlutterError", "()V", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/Lifecycle$Event;", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function2;)V", "Landroidx/lifecycle/Lifecycle;", "IsEnabledMessageCompanion", "Landroidx/lifecycle/Lifecycle;", "", "ColorUtils", "Z", "()Z", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function2;", "Landroidx/compose/runtime/Composition;", "()Landroidx/compose/runtime/Composition;", "ToggleMessage", "Landroidx/compose/ui/platform/AndroidComposeView;", "()Landroidx/compose/ui/platform/AndroidComposeView;", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class WrappedComposition implements Composition, LifecycleEventObserver, CompositionServices {
    private boolean ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function2<? super Composer, ? super Integer, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final AndroidComposeView WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Composition ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Lifecycle FlutterError;

    public WrappedComposition(AndroidComposeView androidComposeView, Composition composition) {
        this.WakelockPlusApi = androidComposeView;
        this.ToggleMessage = composition;
        ComposableSingletons$Wrapper_androidKt composableSingletons$Wrapper_androidKt = ComposableSingletons$Wrapper_androidKt.IsEnabledMessage;
        this.IsEnabledMessage = ComposableSingletons$Wrapper_androidKt.FlutterError();
    }

    @Override // androidx.compose.runtime.Composition
    public final void IsEnabledMessage(Function2<? super Composer, ? super Integer, Unit> p0) {
        this.WakelockPlusApi.setOnViewTreeOwnersAvailable(new WrappedComposition$setContent$1(this, p0));
    }

    @Override // androidx.compose.runtime.Composition
    public final boolean IsEnabledMessageCompanion() {
        return this.ToggleMessage.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.runtime.Composition
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final boolean getWakelockPlusApiCompanion() {
        return this.ToggleMessage.getWakelockPlusApiCompanion();
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner p0, Lifecycle.Event p1) {
        if (p1 == Lifecycle.Event.ON_DESTROY) {
            FlutterError();
        } else {
            if (p1 != Lifecycle.Event.ON_CREATE || this.ColorUtils) {
                return;
            }
            this.WakelockPlusApi.setOnViewTreeOwnersAvailable(new WrappedComposition$setContent$1(this, this.IsEnabledMessage));
        }
    }

    @Override // androidx.compose.runtime.Composition
    public final void FlutterError() {
        if (!this.ColorUtils) {
            this.ColorUtils = true;
            this.WakelockPlusApi.setTag(R.id.IPostMessageServiceStubProxy, null);
            Lifecycle lifecycle = this.FlutterError;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
            }
        }
        this.ToggleMessage.FlutterError();
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final AndroidComposeView getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final Composition getToggleMessage() {
        return this.ToggleMessage;
    }
}
