package br.com.xpinc.mobile.commons.network.sse.internal;

import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Call;
import retrofit2.CallAdapter;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/sse/internal/SSECallAdapter;", "Lretrofit2/CallAdapter;", "", "Ljava/lang/reflect/Type;", "p0", "Lio/reactivex/Scheduler;", "p1", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "p2", "", "p3", "Lio/reactivex/BackpressureStrategy;", "p4", "<init>", "(Ljava/lang/reflect/Type;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;ZLio/reactivex/BackpressureStrategy;)V", "Lretrofit2/Call;", "IsEnabledMessage", "(Lretrofit2/Call;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "()Ljava/lang/reflect/Type;", "Ljava/lang/reflect/Type;", "ColorUtilsCompanion", "Lio/reactivex/Scheduler;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "Z", "FlutterError", "Lio/reactivex/BackpressureStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SSECallAdapter implements CallAdapter<Object, Object> {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SSEMessageProcessor IsEnabledMessage;
    private final Scheduler ColorUtilsCompanion;
    private final BackpressureStrategy FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean ColorUtils;
    private final Type IsEnabledMessageCompanion;

    public SSECallAdapter(Type type, Scheduler scheduler, SSEMessageProcessor sSEMessageProcessor, boolean z, BackpressureStrategy backpressureStrategy) {
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(sSEMessageProcessor, "");
        Intrinsics.checkNotNullParameter(backpressureStrategy, "");
        this.IsEnabledMessageCompanion = type;
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessage = sSEMessageProcessor;
        this.ColorUtils = z;
        this.FlutterError = backpressureStrategy;
    }

    @Override // retrofit2.CallAdapter
    public final Object IsEnabledMessage(Call<Object> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Observable<T> observableSubscribeOn = new SSEEnqueueObservable(p0, this.IsEnabledMessageCompanion, this.IsEnabledMessage).subscribeOn(this.ColorUtilsCompanion);
        Object obj = observableSubscribeOn;
        if (this.ColorUtils) {
            int i2 = WakelockPlusApiCompanion + 47;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Object flowable = observableSubscribeOn.toFlowable(this.FlutterError);
            int i4 = WakelockPlusApiCompanion + 103;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            obj = flowable;
        }
        Intrinsics.checkNotNull(obj);
        int i6 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 != 0) {
            return obj;
        }
        throw null;
    }

    @Override // retrofit2.CallAdapter
    public final Type IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 69;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 27;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return cls;
    }
}
