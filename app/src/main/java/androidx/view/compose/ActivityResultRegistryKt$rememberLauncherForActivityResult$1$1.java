package androidx.view.compose;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.State;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.contract.ActivityResultContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"I", "O", "Landroidx/compose/runtime/DisposableEffectScope;", "Landroidx/compose/runtime/DisposableEffectResult;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1 extends Lambda implements Function1<DisposableEffectScope, DisposableEffectResult> {
    final /* synthetic */ ActivityResultLauncherHolder<I> $ColorUtils;
    final /* synthetic */ ActivityResultRegistry $ColorUtilsCompanion;
    final /* synthetic */ State<Function1<O, Unit>> $FlutterError;
    final /* synthetic */ String $IsEnabledMessage;
    final /* synthetic */ ActivityResultContract<I, O> $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
        ActivityResultLauncherHolder<I> activityResultLauncherHolder = this.$ColorUtils;
        ActivityResultRegistry activityResultRegistry = this.$ColorUtilsCompanion;
        String str = this.$IsEnabledMessage;
        Object obj = this.$IsEnabledMessageCompanion;
        final State<Function1<O, Unit>> state = this.$FlutterError;
        activityResultLauncherHolder.ColorUtils = activityResultRegistry.IsEnabledMessageCompanion(str, obj, new ActivityResultCallback() { // from class: androidx.activity.compose.ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1$$ExternalSyntheticLambda0
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj2) {
                ((Function1) state.getIsEnabledMessage()).invoke(obj2);
            }
        });
        final ActivityResultLauncherHolder<I> activityResultLauncherHolder2 = this.$ColorUtils;
        return new DisposableEffectResult() { // from class: androidx.activity.compose.ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1$invoke$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public final void dispose() {
                Unit unit;
                ActivityResultLauncher<I> activityResultLauncher = activityResultLauncherHolder2.ColorUtils;
                if (activityResultLauncher != 0) {
                    activityResultLauncher.ColorUtils();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    throw new IllegalStateException("Launcher has not been initialized".toString());
                }
            }
        };
    }
}
