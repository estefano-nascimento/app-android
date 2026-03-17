package androidx.compose.ui.platform;

import androidx.compose.runtime.Composition;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ViewCompositionStrategy_androidKt {
    public static /* synthetic */ void ColorUtilsCompanion(AbstractComposeView abstractComposeView, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            Composition composition = abstractComposeView.IsEnabledMessage;
            if (composition != null) {
                composition.FlutterError();
            }
            abstractComposeView.IsEnabledMessage = null;
            abstractComposeView.requestLayout();
        }
    }

    public static final /* synthetic */ Function0 FlutterError(final AbstractComposeView abstractComposeView, final Lifecycle lifecycle) {
        if (lifecycle.getState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            StringBuilder sb = new StringBuilder("Cannot configure ");
            sb.append(abstractComposeView);
            sb.append(" to disposeComposition at Lifecycle ON_DESTROY: ");
            sb.append(lifecycle);
            sb.append("is already destroyed");
            throw new IllegalStateException(sb.toString().toString());
        }
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: androidx.compose.ui.platform.ViewCompositionStrategy_androidKt$$ExternalSyntheticLambda0
            @Override // androidx.view.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ViewCompositionStrategy_androidKt.ColorUtilsCompanion(abstractComposeView, event);
            }
        };
        lifecycle.addObserver(lifecycleEventObserver);
        return new Function0<Unit>() { // from class: androidx.compose.ui.platform.ViewCompositionStrategy_androidKt$installForLifecycle$2
            public final void IsEnabledMessage() {
                lifecycle.removeObserver(lifecycleEventObserver);
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        };
    }
}
