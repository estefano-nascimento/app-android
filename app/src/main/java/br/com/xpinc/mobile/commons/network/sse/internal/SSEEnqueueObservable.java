package br.com.xpinc.mobile.commons.network.sse.internal;

import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import io.reactivex.Observable;
import io.reactivex.Observer;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\f2\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/sse/internal/SSEEnqueueObservable;", "T", "Lio/reactivex/Observable;", "Lretrofit2/Call;", "p0", "Ljava/lang/reflect/Type;", "p1", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "p2", "<init>", "(Lretrofit2/Call;Ljava/lang/reflect/Type;Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;)V", "Lio/reactivex/Observer;", "", "subscribeActual", "(Lio/reactivex/Observer;)V", "FlutterError", "Lretrofit2/Call;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Ljava/lang/reflect/Type;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SSEEnqueueObservable<T> extends Observable<T> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Call<T> ColorUtilsCompanion;
    private final SSEMessageProcessor IsEnabledMessage;
    private final Type IsEnabledMessageCompanion;

    public SSEEnqueueObservable(Call<T> call, Type type, SSEMessageProcessor sSEMessageProcessor) {
        Intrinsics.checkNotNullParameter(call, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(sSEMessageProcessor, "");
        this.ColorUtilsCompanion = call;
        this.IsEnabledMessageCompanion = type;
        this.IsEnabledMessage = sSEMessageProcessor;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> p0) {
        int i = 2 % 2;
        Call<T> callIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(callIsEnabledMessage, "");
        SSECallCallback sSECallCallback = new SSECallCallback(callIsEnabledMessage, p0, this.IsEnabledMessageCompanion, this.IsEnabledMessage);
        if (p0 != null) {
            int i2 = ColorUtils + 63;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            p0.onSubscribe(sSECallCallback);
        }
        callIsEnabledMessage.ColorUtils(sSECallCallback);
        int i4 = ColorUtils + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
