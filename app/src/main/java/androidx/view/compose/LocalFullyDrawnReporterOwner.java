package androidx.view.compose;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.FullyDrawnReporterOwner;
import androidx.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u00058G¢\u0006\u0006\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/activity/compose/LocalFullyDrawnReporterOwner;", "", "<init>", "()V", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/activity/FullyDrawnReporterOwner;", "ColorUtils", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/Composer;)Landroidx/activity/FullyDrawnReporterOwner;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LocalFullyDrawnReporterOwner {
    public static final LocalFullyDrawnReporterOwner INSTANCE = new LocalFullyDrawnReporterOwner();
    private static final ProvidableCompositionLocal<FullyDrawnReporterOwner> ColorUtils = CompositionLocalKt.ColorUtils(new Function0<FullyDrawnReporterOwner>() { // from class: androidx.activity.compose.LocalFullyDrawnReporterOwner$LocalFullyDrawnReporterOwner$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final FullyDrawnReporterOwner invoke() {
            return null;
        }
    });

    private LocalFullyDrawnReporterOwner() {
    }

    public static FullyDrawnReporterOwner IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(540186968);
        FullyDrawnReporterOwner fullyDrawnReporterOwnerIsEnabledMessageCompanion = (FullyDrawnReporterOwner) composer.IsEnabledMessage((CompositionLocal) ColorUtils);
        composer.IsEnabledMessage(1606493384);
        if (fullyDrawnReporterOwnerIsEnabledMessageCompanion == null) {
            fullyDrawnReporterOwnerIsEnabledMessageCompanion = View.IsEnabledMessageCompanion((android.view.View) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.ToggleMessage()));
        }
        composer.Messages_gKt();
        if (fullyDrawnReporterOwnerIsEnabledMessageCompanion == null) {
            Object baseContext = (Context) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.IsEnabledMessageCompanion());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof FullyDrawnReporterOwner) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            fullyDrawnReporterOwnerIsEnabledMessageCompanion = (FullyDrawnReporterOwner) baseContext;
        }
        composer.Messages_gKt();
        return fullyDrawnReporterOwnerIsEnabledMessageCompanion;
    }
}
