package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.Recomposer;
import androidx.compose.ui.platform.WindowRecomposerFactory;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/platform/WindowRecomposerPolicy;", "", "<init>", "()V", "Landroid/view/View;", "p0", "Landroidx/compose/runtime/Recomposer;", "ColorUtils", "(Landroid/view/View;)Landroidx/compose/runtime/Recomposer;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/platform/WindowRecomposerFactory;", "IsEnabledMessage", "Ljava/util/concurrent/atomic/AtomicReference;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowRecomposerPolicy {
    public static final int ColorUtilsCompanion;
    public static final WindowRecomposerPolicy INSTANCE = new WindowRecomposerPolicy();
    private static final AtomicReference<WindowRecomposerFactory> IsEnabledMessage;

    private WindowRecomposerPolicy() {
    }

    static {
        WindowRecomposerFactory.Companion companion = WindowRecomposerFactory.INSTANCE;
        IsEnabledMessage = new AtomicReference<>(WindowRecomposerFactory.Companion.FlutterError());
        ColorUtilsCompanion = 8;
    }

    public static Recomposer ColorUtils(View p0) {
        Recomposer recomposerColorUtils = IsEnabledMessage.get().ColorUtils(p0);
        WindowRecomposer_androidKt.IsEnabledMessage(p0, recomposerColorUtils);
        final Job jobColorUtilsCompanion$default = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(GlobalScope.INSTANCE, HandlerDispatcherKt.IsEnabledMessageCompanion(p0.getHandler(), "windowRecomposer cleanup").IsEnabledMessage(), null, new WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1(recomposerColorUtils, p0, null), 2, null);
        p0.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View p02) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View p02) {
                p02.removeOnAttachStateChangeListener(this);
                jobColorUtilsCompanion$default.cancel((CancellationException) null);
            }
        });
        return recomposerColorUtils;
    }
}
