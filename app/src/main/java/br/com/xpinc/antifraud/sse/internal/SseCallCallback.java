package br.com.xpinc.antifraud.sse.internal;

import br.com.xpinc.antifraud.sse.processor.MessageProcessor;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010 \u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u001e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u001a\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010%R\u0014\u0010!\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010'"}, d2 = {"Lbr/com/xpinc/antifraud/sse/internal/SseCallCallback;", "T", "Lio/reactivex/disposables/Disposable;", "Lretrofit2/Callback;", "Lretrofit2/Call;", "p0", "Lio/reactivex/Observer;", "p1", "Ljava/lang/reflect/Type;", "p2", "Lbr/com/xpinc/antifraud/sse/processor/MessageProcessor;", "p3", "<init>", "(Lretrofit2/Call;Lio/reactivex/Observer;Ljava/lang/reflect/Type;Lbr/com/xpinc/antifraud/sse/processor/MessageProcessor;)V", "", "isDisposed", "()Z", "", "dispose", "()V", "", "onFailure", "(Lretrofit2/Call;Ljava/lang/Throwable;)V", "Lretrofit2/Response;", "onResponse", "(Lretrofit2/Call;Lretrofit2/Response;)V", "IsEnabledMessage", "(Lretrofit2/Response;)V", "ColorUtils", "Lretrofit2/Call;", "FlutterError", "Lio/reactivex/Observer;", "IsEnabledMessageCompanion", "Messages_gKt", "Ljava/lang/reflect/Type;", "ColorUtilsCompanion", "Lbr/com/xpinc/antifraud/sse/processor/MessageProcessor;", "Z", "Lbr/com/xpinc/antifraud/sse/internal/SseCallCallback$sseEventListener$1;", "Lbr/com/xpinc/antifraud/sse/internal/SseCallCallback$sseEventListener$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SseCallCallback<T> implements Disposable, Callback<T> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Call<T> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MessageProcessor FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Observer<? super T> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SseCallCallback$sseEventListener$1 Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Type ColorUtilsCompanion;

    /* JADX WARN: Type inference failed for: r2v1, types: [br.com.xpinc.antifraud.sse.internal.SseCallCallback$sseEventListener$1] */
    public SseCallCallback(Call<T> call, Observer<? super T> observer, Type type, MessageProcessor messageProcessor) {
        Intrinsics.checkNotNullParameter(call, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(messageProcessor, "");
        this.ColorUtils = call;
        this.IsEnabledMessageCompanion = observer;
        this.ColorUtilsCompanion = type;
        this.FlutterError = messageProcessor;
        this.Messages_gKt = new SseEventListener(this) { // from class: br.com.xpinc.antifraud.sse.internal.SseCallCallback$sseEventListener$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;
            final /* synthetic */ SseCallCallback<T> ColorUtilsCompanion;

            {
                this.ColorUtilsCompanion = this;
            }

            @Override // br.com.xpinc.antifraud.sse.internal.SseEventListener
            public final void ColorUtils(Throwable p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 67;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Observer observerColorUtilsCompanion = SseCallCallback.ColorUtilsCompanion(this.ColorUtilsCompanion);
                if (observerColorUtilsCompanion != null) {
                    int i4 = IsEnabledMessageCompanion + 75;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    observerColorUtilsCompanion.onError(p0);
                    if (i5 == 0) {
                        throw null;
                    }
                }
            }

            @Override // br.com.xpinc.antifraud.sse.internal.SseEventListener
            public final void FlutterError(String p0, String p1, String p2) {
                int i = 2 % 2;
                int i2 = ColorUtils + 89;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Intrinsics.checkNotNullParameter(p2, "");
                try {
                    Observer observerColorUtilsCompanion = SseCallCallback.ColorUtilsCompanion(this.ColorUtilsCompanion);
                    if (observerColorUtilsCompanion != null) {
                        int i4 = ColorUtils + 71;
                        IsEnabledMessageCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        observerColorUtilsCompanion.onNext(SseCallCallback.IsEnabledMessage(this.ColorUtilsCompanion).IsEnabledMessage(p2, p1, SseCallCallback.IsEnabledMessageCompanion(this.ColorUtilsCompanion)));
                        return;
                    }
                } catch (Exception e) {
                    Observer observerColorUtilsCompanion2 = SseCallCallback.ColorUtilsCompanion(this.ColorUtilsCompanion);
                    if (observerColorUtilsCompanion2 != null) {
                        observerColorUtilsCompanion2.onError(e);
                    }
                }
                int i6 = IsEnabledMessageCompanion + 115;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // br.com.xpinc.antifraud.sse.internal.SseEventListener
            public final void ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 7;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Observer observerColorUtilsCompanion = SseCallCallback.ColorUtilsCompanion(this.ColorUtilsCompanion);
                if (observerColorUtilsCompanion != null) {
                    observerColorUtilsCompanion.onError(new UnsupportedOperationException("SSE retry is not supported by this adapter"));
                    int i4 = ColorUtils + 33;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                }
            }

            @Override // br.com.xpinc.antifraud.sse.internal.SseEventListener
            public final void ColorUtilsCompanion(String p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 41;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i4 = ColorUtils + 87;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
    }

    public static final /* synthetic */ Observer ColorUtilsCompanion(SseCallCallback sseCallCallback) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        Observer<? super T> observer = sseCallCallback.IsEnabledMessageCompanion;
        int i5 = i3 + 111;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return observer;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ MessageProcessor IsEnabledMessage(SseCallCallback sseCallCallback) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        MessageProcessor messageProcessor = sseCallCallback.FlutterError;
        int i5 = i3 + 105;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return messageProcessor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ Type IsEnabledMessageCompanion(SseCallCallback sseCallCallback) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Type type = sseCallCallback.ColorUtilsCompanion;
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
        return type;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        boolean z;
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.FlutterError();
            z = false;
        } else {
            this.ColorUtils.FlutterError();
            z = true;
        }
        this.IsEnabledMessage = z;
        int i3 = ToggleMessage + 71;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // retrofit2.Callback
    public final void onFailure(Call<T> p0, Throwable p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (this.IsEnabledMessage || p0.ColorUtilsCompanion()) {
            return;
        }
        int i3 = ToggleMessage;
        int i4 = i3 + 17;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        Observer<? super T> observer = this.IsEnabledMessageCompanion;
        if (observer != null) {
            int i6 = i3 + 109;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            observer.onError(p1);
        }
    }

    @Override // retrofit2.Callback
    public final void onResponse(Call<T> p0, Response<T> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (this.IsEnabledMessage || p0.ColorUtilsCompanion()) {
            return;
        }
        if (!p1.rawResponse.isSuccessful()) {
            Observer<? super T> observer = this.IsEnabledMessageCompanion;
            if (observer != null) {
                observer.onError(new HttpException(p1));
                int i2 = ToggleMessage + 89;
                WakelockPlusApiCompanion = i2 % 128;
                int i3 = i2 % 2;
                return;
            }
            return;
        }
        try {
            IsEnabledMessage(p1);
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th) {
            Observer<? super T> observer2 = this.IsEnabledMessageCompanion;
            if (observer2 != null) {
                observer2.onError(th);
                Unit unit2 = Unit.INSTANCE;
                int i4 = ToggleMessage + 69;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    private final void IsEnabledMessage(Response<T> p0) {
        int i = 2 % 2;
        T t = p0.body;
        ResponseBody responseBody = t instanceof ResponseBody ? (ResponseBody) t : null;
        if (responseBody != null) {
            int i2 = WakelockPlusApiCompanion + 71;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            BufferedSource bufferedSourceSource = responseBody.source();
            if (i3 != 0) {
                int i4 = 31 / 0;
                if (bufferedSourceSource == null) {
                    return;
                }
            } else if (bufferedSourceSource == null) {
                return;
            }
            BufferedSource bufferedSource = bufferedSourceSource;
            try {
                SseReader sseReader = new SseReader(bufferedSource, this.Messages_gKt, 0L, 4, null);
                int i5 = ToggleMessage + 99;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
                while (!this.IsEnabledMessage && !this.ColorUtils.ColorUtilsCompanion()) {
                    int i7 = WakelockPlusApiCompanion + 51;
                    ToggleMessage = i7 % 128;
                    int i8 = i7 % 2;
                    if (!sseReader.IsEnabledMessage()) {
                        break;
                    }
                }
                if (!this.IsEnabledMessage) {
                    int i9 = ToggleMessage + 71;
                    WakelockPlusApiCompanion = i9 % 128;
                    int i10 = i9 % 2;
                    if (this.ColorUtils.ColorUtilsCompanion()) {
                        Observer<? super T> observer = this.IsEnabledMessageCompanion;
                        if (observer != null) {
                            observer.onError(new RuntimeException());
                        }
                    } else {
                        int i11 = ToggleMessage + 1;
                        WakelockPlusApiCompanion = i11 % 128;
                        int i12 = i11 % 2;
                        Observer<? super T> observer2 = this.IsEnabledMessageCompanion;
                        if (observer2 != null) {
                            observer2.onComplete();
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedSource, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedSource, th);
                    throw th2;
                }
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.IsEnabledMessage;
        int i5 = i3 + 19;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
