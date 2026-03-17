package br.com.xpinc.mobile.commons.network.sse.di;

import br.com.xpinc.mobile.commons.network.sse.internal.SSECallAdapter;
import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.Utils;
import retrofit2.http.Streaming;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ8\u0010\u000f\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/sse/di/RxJavaSSECallAdapterFactory;", "Lretrofit2/CallAdapter$Factory;", "Lio/reactivex/Scheduler;", "p0", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "p1", "Lio/reactivex/BackpressureStrategy;", "p2", "<init>", "(Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;Lio/reactivex/BackpressureStrategy;)V", "Ljava/lang/reflect/Type;", "", "", "Lretrofit2/Retrofit;", "Lretrofit2/CallAdapter;", "ColorUtilsCompanion", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/CallAdapter;", "FlutterError", "Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "Lio/reactivex/BackpressureStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RxJavaSSECallAdapterFactory extends CallAdapter.Factory {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SSEMessageProcessor FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final BackpressureStrategy ColorUtils;

    public RxJavaSSECallAdapterFactory(Scheduler scheduler, SSEMessageProcessor sSEMessageProcessor, BackpressureStrategy backpressureStrategy) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(sSEMessageProcessor, "");
        Intrinsics.checkNotNullParameter(backpressureStrategy, "");
        this.IsEnabledMessageCompanion = scheduler;
        this.FlutterError = sSEMessageProcessor;
        this.ColorUtils = backpressureStrategy;
    }

    @Override // retrofit2.CallAdapter.Factory
    public final CallAdapter<?, ?> ColorUtilsCompanion(Type p0, Annotation[] p1, Retrofit p2) {
        Annotation annotation;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int length = p1.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                annotation = null;
                break;
            }
            annotation = p1[i2];
            if (annotation instanceof Streaming) {
                int i3 = ColorUtilsCompanion + 55;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            } else {
                i2++;
            }
        }
        if (annotation == null) {
            int i4 = IsEnabledMessage;
            int i5 = i4 + 39;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 84 / 0;
            }
            int i7 = i4 + 117;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return null;
        }
        Class<?> clsIsEnabledMessage = Utils.IsEnabledMessage(p0);
        if (!Intrinsics.areEqual(clsIsEnabledMessage, Observable.class) && !Intrinsics.areEqual(clsIsEnabledMessage, Flowable.class)) {
            return null;
        }
        if (!(p0 instanceof ParameterizedType)) {
            throw new IllegalStateException("Observable return type must be parameterized as Observable<Foo>");
        }
        boolean zAreEqual = Intrinsics.areEqual(clsIsEnabledMessage, Flowable.class);
        Type typeColorUtilsCompanion = Utils.ColorUtilsCompanion(0, (ParameterizedType) p0);
        if (Intrinsics.areEqual(Utils.IsEnabledMessage(typeColorUtilsCompanion), Response.class)) {
            int i9 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            if (!(typeColorUtilsCompanion instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo>");
            }
            typeColorUtilsCompanion = Utils.ColorUtilsCompanion(0, (ParameterizedType) typeColorUtilsCompanion);
        }
        Type type = typeColorUtilsCompanion;
        Intrinsics.checkNotNull(type);
        return new SSECallAdapter(type, this.IsEnabledMessageCompanion, this.FlutterError, zAreEqual, this.ColorUtils);
    }
}
