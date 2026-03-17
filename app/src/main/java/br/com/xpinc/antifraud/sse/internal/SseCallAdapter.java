package br.com.xpinc.antifraud.sse.internal;

import br.com.xpinc.antifraud.sse.processor.MessageProcessor;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Call;
import retrofit2.CallAdapter;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018"}, d2 = {"Lbr/com/xpinc/antifraud/sse/internal/SseCallAdapter;", "Lretrofit2/CallAdapter;", "", "Ljava/lang/reflect/Type;", "p0", "Lio/reactivex/Scheduler;", "p1", "Lbr/com/xpinc/antifraud/sse/processor/MessageProcessor;", "p2", "", "p3", "<init>", "(Ljava/lang/reflect/Type;Lio/reactivex/Scheduler;Lbr/com/xpinc/antifraud/sse/processor/MessageProcessor;Z)V", "Lretrofit2/Call;", "IsEnabledMessage", "(Lretrofit2/Call;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "()Ljava/lang/reflect/Type;", "Ljava/lang/reflect/Type;", "FlutterError", "Lio/reactivex/Scheduler;", "ColorUtils", "Lbr/com/xpinc/antifraud/sse/processor/MessageProcessor;", "ColorUtilsCompanion", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SseCallAdapter implements CallAdapter<Object, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MessageProcessor ColorUtilsCompanion;
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Type IsEnabledMessage;

    public SseCallAdapter(Type type, Scheduler scheduler, MessageProcessor messageProcessor, boolean z) {
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(messageProcessor, "");
        this.IsEnabledMessage = type;
        this.FlutterError = scheduler;
        this.ColorUtilsCompanion = messageProcessor;
        this.IsEnabledMessageCompanion = z;
    }

    @Override // retrofit2.CallAdapter
    public final Object IsEnabledMessage(Call<Object> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Observable<T> observableSubscribeOn = new SseEnqueueObservable(p0, this.IsEnabledMessage, this.ColorUtilsCompanion).subscribeOn(this.FlutterError);
        Object obj = observableSubscribeOn;
        if (this.IsEnabledMessageCompanion) {
            int i2 = WakelockPlusApiCompanion + 57;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object flowable = observableSubscribeOn.toFlowable(BackpressureStrategy.LATEST);
            int i4 = WakelockPlusApiCompanion + 47;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            obj = flowable;
        }
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    @Override // retrofit2.CallAdapter
    public final Type IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 89;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return cls;
    }
}
