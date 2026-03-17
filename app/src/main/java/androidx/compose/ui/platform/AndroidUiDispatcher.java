package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.runtime.MonotonicFrameClock;
import androidx.core.os.HandlerCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000f\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0011\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0019\u001a\u00020\u001d8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0016\u0010\u0017\u001a\u00020\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010 R\u0016\u0010\u001b\u001a\u00020\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010 R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0(8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010*"}, d2 = {"Landroidx/compose/ui/platform/AndroidUiDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Landroid/view/Choreographer;", "p0", "Landroid/os/Handler;", "p1", "<init>", "(Landroid/view/Choreographer;Landroid/os/Handler;)V", "Lkotlin/coroutines/CoroutineContext;", "Ljava/lang/Runnable;", "", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "IsEnabledMessage", "()Ljava/lang/Runnable;", "ColorUtils", "Landroid/view/Choreographer;", "FlutterError", "()Landroid/view/Choreographer;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/platform/AndroidUiDispatcher$dispatchCallback$1;", "Landroidx/compose/ui/platform/AndroidUiDispatcher$dispatchCallback$1;", "Landroidx/compose/runtime/MonotonicFrameClock;", "Messages_gKt", "Landroidx/compose/runtime/MonotonicFrameClock;", "ColorUtilsCompanion", "()Landroidx/compose/runtime/MonotonicFrameClock;", "ToggleMessageCompanion", "Landroid/os/Handler;", "", "Ljava/lang/Object;", "", "Z", "WakelockPlusApiCodec", "", "Landroid/view/Choreographer$FrameCallback;", "WakelockPlusApiCompanioncodec2", "Ljava/util/List;", "WakelockPlusApi", "ToggleMessage", "Lkotlin/collections/ArrayDeque;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lkotlin/collections/ArrayDeque;", "WakelockPlusApiCompanion", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidUiDispatcher extends CoroutineDispatcher {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final Choreographer IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final AndroidUiDispatcher$dispatchCallback$1 ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final Object ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MonotonicFrameClock FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Handler IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    List<Choreographer.FrameCallback> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final ArrayDeque<Runnable> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private List<Choreographer.FrameCallback> WakelockPlusApi;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ColorUtilsCompanion = 8;
    private static final Lazy<CoroutineContext> ToggleMessage = LazyKt.lazy(new Function0<CoroutineContext>() { // from class: androidx.compose.ui.platform.AndroidUiDispatcher$Companion$Main$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final CoroutineContext invoke() {
            AndroidUiDispatcher androidUiDispatcher = new AndroidUiDispatcher(AndroidUiDispatcher_androidKt.IsEnabledMessageCompanion() ? Choreographer.getInstance() : (Choreographer) BuildersKt.ColorUtils(Dispatchers.FlutterError(), new AndroidUiDispatcher$Companion$Main$2$dispatcher$1(null)), HandlerCompat.IsEnabledMessageCompanion(Looper.getMainLooper()), null);
            return androidUiDispatcher.plus(androidUiDispatcher.getFlutterError());
        }
    });
    private static final ThreadLocal<CoroutineContext> WakelockPlusApiCompanion = new ThreadLocal<CoroutineContext>() { // from class: androidx.compose.ui.platform.AndroidUiDispatcher$Companion$currentThread$1
        @Override // java.lang.ThreadLocal
        public final /* synthetic */ CoroutineContext initialValue() {
            Choreographer choreographer = Choreographer.getInstance();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                AndroidUiDispatcher androidUiDispatcher = new AndroidUiDispatcher(choreographer, HandlerCompat.IsEnabledMessageCompanion(looperMyLooper), null);
                return androidUiDispatcher.plus(androidUiDispatcher.getFlutterError());
            }
            throw new IllegalStateException("no Looper on this thread".toString());
        }
    };

    public static final /* synthetic */ void IsEnabledMessage(AndroidUiDispatcher androidUiDispatcher, long j) {
        synchronized (androidUiDispatcher.ColorUtilsCompanion) {
            if (androidUiDispatcher.Messages_gKt) {
                androidUiDispatcher.Messages_gKt = false;
                List<Choreographer.FrameCallback> list = androidUiDispatcher.ToggleMessage;
                androidUiDispatcher.ToggleMessage = androidUiDispatcher.WakelockPlusApi;
                androidUiDispatcher.WakelockPlusApi = list;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).doFrame(j);
                }
                list.clear();
            }
        }
    }

    private AndroidUiDispatcher(Choreographer choreographer, Handler handler) {
        this.IsEnabledMessageCompanion = choreographer;
        this.IsEnabledMessage = handler;
        this.ColorUtilsCompanion = new Object();
        this.WakelockPlusApiCompanion = new ArrayDeque<>();
        this.ToggleMessage = new ArrayList();
        this.WakelockPlusApi = new ArrayList();
        this.ColorUtils = new AndroidUiDispatcher$dispatchCallback$1(this);
        this.FlutterError = new AndroidUiFrameClock(choreographer, this);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0007\u001a\u00020\u00048GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/ui/platform/AndroidUiDispatcher$Companion;", "", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "ToggleMessage", "Lkotlin/Lazy;", "FlutterError", "()Lkotlin/coroutines/CoroutineContext;", "Ljava/lang/ThreadLocal;", "WakelockPlusApiCompanion", "Ljava/lang/ThreadLocal;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static CoroutineContext FlutterError() {
            return (CoroutineContext) AndroidUiDispatcher.ToggleMessage.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final Runnable IsEnabledMessage() {
        Runnable runnableRemoveFirstOrNull;
        synchronized (this.ColorUtilsCompanion) {
            runnableRemoveFirstOrNull = this.WakelockPlusApiCompanion.removeFirstOrNull();
        }
        return runnableRemoveFirstOrNull;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext p0, Runnable p1) {
        synchronized (this.ColorUtilsCompanion) {
            this.WakelockPlusApiCompanion.addLast(p1);
            if (!this.ToggleMessageCompanion) {
                this.ToggleMessageCompanion = true;
                this.IsEnabledMessage.post(this.ColorUtils);
                if (!this.Messages_gKt) {
                    this.Messages_gKt = true;
                    this.IsEnabledMessageCompanion.postFrameCallback(this.ColorUtils);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(AndroidUiDispatcher androidUiDispatcher) {
        boolean z;
        while (true) {
            Runnable runnableIsEnabledMessage = androidUiDispatcher.IsEnabledMessage();
            if (runnableIsEnabledMessage != null) {
                runnableIsEnabledMessage.run();
            } else {
                synchronized (androidUiDispatcher.ColorUtilsCompanion) {
                    if (androidUiDispatcher.WakelockPlusApiCompanion.isEmpty()) {
                        z = false;
                        androidUiDispatcher.ToggleMessageCompanion = false;
                    } else {
                        z = true;
                    }
                }
                if (!z) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final MonotonicFrameClock getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Choreographer getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public /* synthetic */ AndroidUiDispatcher(Choreographer choreographer, Handler handler, DefaultConstructorMarker defaultConstructorMarker) {
        this(choreographer, handler);
    }
}
