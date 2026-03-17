package androidx.view;

import androidx.view.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OnBackPressedDispatcherKt {
    public static /* synthetic */ OnBackPressedCallback FlutterError(OnBackPressedDispatcher onBackPressedDispatcher, LifecycleOwner lifecycleOwner, final Function1 function1) {
        Intrinsics.checkNotNullParameter(onBackPressedDispatcher, "");
        Intrinsics.checkNotNullParameter(function1, "");
        final boolean z = true;
        OnBackPressedCallback onBackPressedCallback = new OnBackPressedCallback(z, function1) { // from class: androidx.activity.OnBackPressedDispatcherKt$addCallback$callback$1
            final /* synthetic */ Function1<OnBackPressedCallback, Unit> ColorUtilsCompanion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(true);
                this.ColorUtilsCompanion = function1;
            }

            @Override // androidx.view.OnBackPressedCallback
            public final void handleOnBackPressed() {
                this.ColorUtilsCompanion.invoke(this);
            }
        };
        onBackPressedDispatcher.IsEnabledMessageCompanion(lifecycleOwner, onBackPressedCallback);
        return onBackPressedCallback;
    }
}
