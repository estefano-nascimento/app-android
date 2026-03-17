package androidx.compose.ui.platform;

import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.platform.AndroidUiDispatcher;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007"}, d2 = {"Landroidx/compose/ui/platform/GlobalSnapshotManager;", "", "<init>", "()V", "", "IsEnabledMessageCompanion", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ColorUtils", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GlobalSnapshotManager {
    public static final GlobalSnapshotManager INSTANCE = new GlobalSnapshotManager();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final AtomicBoolean FlutterError = new AtomicBoolean(false);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final AtomicBoolean ColorUtils = new AtomicBoolean(false);
    public static final int ColorUtils = 8;

    private GlobalSnapshotManager() {
    }

    public static void IsEnabledMessageCompanion() {
        if (FlutterError.compareAndSet(false, true)) {
            final Channel channelColorUtilsCompanion = ChannelKt.ColorUtilsCompanion(1, null, 6);
            AndroidUiDispatcher.Companion companion = AndroidUiDispatcher.INSTANCE;
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineScopeKt.IsEnabledMessage(AndroidUiDispatcher.Companion.FlutterError()), null, null, new GlobalSnapshotManager$ensureStarted$1(channelColorUtilsCompanion, null), 3, null);
            Snapshot.Companion companion2 = Snapshot.INSTANCE;
            Snapshot.Companion.ColorUtilsCompanion(new Function1<Object, Unit>() { // from class: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Object obj) {
                    IsEnabledMessageCompanion(obj);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Object obj) {
                    if (GlobalSnapshotManager.ColorUtils.compareAndSet(false, true)) {
                        channelColorUtilsCompanion.ColorUtilsCompanion(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
        }
    }
}
