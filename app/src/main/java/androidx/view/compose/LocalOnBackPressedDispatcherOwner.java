package androidx.view.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.C0288ViewTreeOnBackPressedDispatcherOwner;
import androidx.view.OnBackPressedDispatcherOwner;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00058G¢\u0006\u0006\u001a\u0004\b\t\u0010\n"}, d2 = {"Landroidx/activity/compose/LocalOnBackPressedDispatcherOwner;", "", "<init>", "()V", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/activity/OnBackPressedDispatcherOwner;", "ColorUtilsCompanion", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "IsEnabledMessageCompanion", "FlutterError", "(Landroidx/compose/runtime/Composer;)Landroidx/activity/OnBackPressedDispatcherOwner;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LocalOnBackPressedDispatcherOwner {
    public static final LocalOnBackPressedDispatcherOwner INSTANCE = new LocalOnBackPressedDispatcherOwner();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final ProvidableCompositionLocal<OnBackPressedDispatcherOwner> IsEnabledMessageCompanion = CompositionLocalKt.ColorUtils(new Function0<OnBackPressedDispatcherOwner>() { // from class: androidx.activity.compose.LocalOnBackPressedDispatcherOwner$LocalOnBackPressedDispatcherOwner$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final OnBackPressedDispatcherOwner invoke() {
            return null;
        }
    });

    private LocalOnBackPressedDispatcherOwner() {
    }

    public static OnBackPressedDispatcherOwner FlutterError(Composer composer) {
        composer.IsEnabledMessage(-2068013981);
        OnBackPressedDispatcherOwner onBackPressedDispatcherOwnerIsEnabledMessageCompanion = (OnBackPressedDispatcherOwner) composer.IsEnabledMessage((CompositionLocal) IsEnabledMessageCompanion);
        composer.IsEnabledMessage(1680121597);
        if (onBackPressedDispatcherOwnerIsEnabledMessageCompanion == null) {
            onBackPressedDispatcherOwnerIsEnabledMessageCompanion = C0288ViewTreeOnBackPressedDispatcherOwner.IsEnabledMessageCompanion((View) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.ToggleMessage()));
        }
        composer.Messages_gKt();
        if (onBackPressedDispatcherOwnerIsEnabledMessageCompanion == null) {
            Object baseContext = (Context) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.IsEnabledMessageCompanion());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof OnBackPressedDispatcherOwner) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            onBackPressedDispatcherOwnerIsEnabledMessageCompanion = (OnBackPressedDispatcherOwner) baseContext;
        }
        composer.Messages_gKt();
        return onBackPressedDispatcherOwnerIsEnabledMessageCompanion;
    }
}
