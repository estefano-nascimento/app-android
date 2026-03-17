package br.com.xpinc.antifraud.sse;

import br.com.xpinc.antifraud.sse.internal.SseCallAdapter;
import br.com.xpinc.antifraud.sse.processor.MessageProcessor;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\u000e\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/antifraud/sse/RxJavaSseCallAdapterFactory;", "Lretrofit2/CallAdapter$Factory;", "Lio/reactivex/Scheduler;", "p0", "Lbr/com/xpinc/antifraud/sse/processor/MessageProcessor;", "p1", "<init>", "(Lio/reactivex/Scheduler;Lbr/com/xpinc/antifraud/sse/processor/MessageProcessor;)V", "Ljava/lang/reflect/Type;", "", "", "Lretrofit2/Retrofit;", "p2", "Lretrofit2/CallAdapter;", "ColorUtilsCompanion", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/CallAdapter;", "Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lbr/com/xpinc/antifraud/sse/processor/MessageProcessor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RxJavaSseCallAdapterFactory extends CallAdapter.Factory {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;
    private final MessageProcessor IsEnabledMessage;

    public RxJavaSseCallAdapterFactory(Scheduler scheduler, MessageProcessor messageProcessor) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(messageProcessor, "");
        this.IsEnabledMessageCompanion = scheduler;
        this.IsEnabledMessage = messageProcessor;
    }

    @Override // retrofit2.CallAdapter.Factory
    public final CallAdapter<?, ?> ColorUtilsCompanion(Type p0, Annotation[] p1, Retrofit p2) {
        Annotation annotation;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
        }
        int length = p1.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                annotation = null;
                break;
            }
            int i4 = IsEnabledMessageCompanion + 77;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            annotation = p1[i3];
            if (annotation instanceof Streaming) {
                break;
            }
            i3++;
        }
        if (annotation == null) {
            return null;
        }
        Class<?> clsIsEnabledMessage = Utils.IsEnabledMessage(p0);
        if (!Intrinsics.areEqual(clsIsEnabledMessage, Observable.class)) {
            int i6 = IsEnabledMessageCompanion + 109;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            if (!Intrinsics.areEqual(clsIsEnabledMessage, Flowable.class)) {
                int i8 = FlutterError + 29;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return null;
            }
        }
        if (!(p0 instanceof ParameterizedType)) {
            throw new IllegalStateException("Observable return type must be parameterized as Observable<Foo>");
        }
        boolean zAreEqual = Intrinsics.areEqual(clsIsEnabledMessage, Flowable.class);
        Type typeColorUtilsCompanion = Utils.ColorUtilsCompanion(0, (ParameterizedType) p0);
        if (Intrinsics.areEqual(Utils.IsEnabledMessage(typeColorUtilsCompanion), Response.class)) {
            if (!(typeColorUtilsCompanion instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo>");
            }
            int i10 = IsEnabledMessageCompanion + 77;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            typeColorUtilsCompanion = Utils.ColorUtilsCompanion(0, (ParameterizedType) typeColorUtilsCompanion);
        }
        Intrinsics.checkNotNull(typeColorUtilsCompanion);
        return new SseCallAdapter(typeColorUtilsCompanion, this.IsEnabledMessageCompanion, this.IsEnabledMessage, zAreEqual);
    }
}
