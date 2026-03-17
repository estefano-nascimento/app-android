package br.com.xpinc.mobile.commons.network.sse.internal;

import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import com.qualtrics.digital.ViewCounter;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010 \u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010$R\u0016\u0010\u001a\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010'"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/sse/internal/SSECallCallback;", "T", "Lio/reactivex/disposables/Disposable;", "Lretrofit2/Callback;", "Lretrofit2/Call;", "p0", "Lio/reactivex/Observer;", "p1", "Ljava/lang/reflect/Type;", "p2", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "p3", "<init>", "(Lretrofit2/Call;Lio/reactivex/Observer;Ljava/lang/reflect/Type;Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;)V", "", "isDisposed", "()Z", "", "dispose", "()V", "", "onFailure", "(Lretrofit2/Call;Ljava/lang/Throwable;)V", "Lretrofit2/Response;", "onResponse", "(Lretrofit2/Call;Lretrofit2/Response;)V", "ColorUtilsCompanion", "(Lretrofit2/Response;)V", "ColorUtils", "Lretrofit2/Call;", "IsEnabledMessage", "Lio/reactivex/Observer;", "FlutterError", "ToggleMessage", "Ljava/lang/reflect/Type;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "Z", "Lbr/com/xpinc/mobile/commons/network/sse/internal/SSECallCallback$sseEventListener$1;", "Lbr/com/xpinc/mobile/commons/network/sse/internal/SSECallCallback$sseEventListener$1;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SSECallCallback<T> implements Disposable, Callback<T> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Call<T> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SSECallCallback$sseEventListener$1 WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SSEMessageProcessor ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Observer<? super T> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Type IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = i | i7 | i8;
        int i10 = ~(i3 | i7);
        int i11 = (~(i7 | i8)) | (~i);
        int i12 = i + i2 + i4 + ((-1537480081) * i5) + ((-1176924877) * i6);
        int i13 = i12 * i12;
        int i14 = (((-324914750) * i) - 1179058176) + ((-1443770816) * i2) + (1588055615 * i9) + (i10 * (-1588055615)) + ((-1588055615) * i11) + (1263140864 * i4) + (1226178560 * i5) + ((-1044512768) * i6) + (1201733632 * i13);
        int i15 = (i * 1018573086) + 1206756779 + (i2 * 1018572224) + (i9 * (-431)) + (i10 * 431) + (i11 * 431) + (i4 * 1018572655) + (i5 * (-758184159)) + (i6 * (-595421667)) + (i13 * (-1647378432));
        return i14 + ((i15 * i15) * 1518272512) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [br.com.xpinc.mobile.commons.network.sse.internal.SSECallCallback$sseEventListener$1] */
    public SSECallCallback(Call<T> call, Observer<? super T> observer, Type type, SSEMessageProcessor sSEMessageProcessor) {
        Intrinsics.checkNotNullParameter(call, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(sSEMessageProcessor, "");
        this.IsEnabledMessage = call;
        this.FlutterError = observer;
        this.IsEnabledMessageCompanion = type;
        this.ColorUtils = sSEMessageProcessor;
        this.WakelockPlusApiCompanion = new SSEEventListener(this) { // from class: br.com.xpinc.mobile.commons.network.sse.internal.SSECallCallback$sseEventListener$1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;
            final /* synthetic */ SSECallCallback<T> IsEnabledMessageCompanion;

            {
                this.IsEnabledMessageCompanion = this;
            }

            @Override // br.com.xpinc.mobile.commons.network.sse.internal.SSEEventListener
            public final void IsEnabledMessageCompanion(Throwable p0) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (SSECallCallback.IsEnabledMessage(this.IsEnabledMessageCompanion) || !(!((Call) SSECallCallback.IsEnabledMessage(-1211386235, 1211386235, new Object[]{this.IsEnabledMessageCompanion}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).ColorUtilsCompanion())) {
                    return;
                }
                int i2 = IsEnabledMessage + 19;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Observer observerColorUtilsCompanion = SSECallCallback.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                if (observerColorUtilsCompanion != null) {
                    int i4 = IsEnabledMessage + 117;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    observerColorUtilsCompanion.onError(p0);
                    if (i5 != 0) {
                        int i6 = 95 / 0;
                    }
                }
            }

            @Override // br.com.xpinc.mobile.commons.network.sse.internal.SSEEventListener
            public final void IsEnabledMessage(String p0, String p1, String p2) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Intrinsics.checkNotNullParameter(p2, "");
                if (SSECallCallback.IsEnabledMessage(this.IsEnabledMessageCompanion)) {
                    return;
                }
                int i2 = FlutterError + 95;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                if (((Call) SSECallCallback.IsEnabledMessage(-1211386235, 1211386235, new Object[]{this.IsEnabledMessageCompanion}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).ColorUtilsCompanion()) {
                    return;
                }
                int i4 = FlutterError + 29;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                try {
                    Observer observerColorUtilsCompanion = SSECallCallback.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                    if (observerColorUtilsCompanion != null) {
                        observerColorUtilsCompanion.onNext(SSECallCallback.FlutterError(this.IsEnabledMessageCompanion).IsEnabledMessage(p2, p1, SSECallCallback.ColorUtils(this.IsEnabledMessageCompanion)));
                    }
                } catch (Exception e) {
                    Observer observerColorUtilsCompanion2 = SSECallCallback.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                    if (observerColorUtilsCompanion2 != null) {
                        observerColorUtilsCompanion2.onError(e);
                    }
                }
            }

            @Override // br.com.xpinc.mobile.commons.network.sse.internal.SSEEventListener
            public final void IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError + 97;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                if (SSECallCallback.IsEnabledMessage(this.IsEnabledMessageCompanion)) {
                    return;
                }
                int i4 = FlutterError + 109;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 65 / 0;
                    if (((Call) SSECallCallback.IsEnabledMessage(-1211386235, 1211386235, new Object[]{this.IsEnabledMessageCompanion}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).ColorUtilsCompanion()) {
                        return;
                    }
                } else if (((Call) SSECallCallback.IsEnabledMessage(-1211386235, 1211386235, new Object[]{this.IsEnabledMessageCompanion}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).ColorUtilsCompanion()) {
                    return;
                }
                Observer observerColorUtilsCompanion = SSECallCallback.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                if (observerColorUtilsCompanion != null) {
                    observerColorUtilsCompanion.onError(new UnsupportedOperationException("SSE retry is not supported by this adapter, and need to be implemented in this abstraction"));
                }
            }

            @Override // br.com.xpinc.mobile.commons.network.sse.internal.SSEEventListener
            public final void ColorUtilsCompanion(String p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 103;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i4 = IsEnabledMessage + 83;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        };
    }

    public static final /* synthetic */ Type ColorUtils(SSECallCallback sSECallCallback) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        Type type = sSECallCallback.IsEnabledMessageCompanion;
        int i5 = i3 + 101;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return type;
    }

    public static final /* synthetic */ Observer ColorUtilsCompanion(SSECallCallback sSECallCallback) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Observer<? super T> observer = sSECallCallback.FlutterError;
        if (i3 != 0) {
            return observer;
        }
        throw null;
    }

    public static final /* synthetic */ SSEMessageProcessor FlutterError(SSECallCallback sSECallCallback) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 45;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        SSEMessageProcessor sSEMessageProcessor = sSECallCallback.ColorUtils;
        int i5 = i2 + 9;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return sSEMessageProcessor;
    }

    public static final /* synthetic */ boolean IsEnabledMessage(SSECallCallback sSECallCallback) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        boolean z = sSECallCallback.ColorUtilsCompanion;
        int i5 = i3 + 51;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SSECallCallback sSECallCallback = (SSECallCallback) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 83;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        Call<T> call = sSECallCallback.IsEnabledMessage;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 29;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return call;
        }
        obj.hashCode();
        throw null;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        boolean z;
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.FlutterError();
            z = false;
        } else {
            this.IsEnabledMessage.FlutterError();
            z = true;
        }
        this.ColorUtilsCompanion = z;
        int i3 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Observer<? super T> observer;
        SSECallCallback sSECallCallback = (SSECallCallback) objArr[0];
        Call call = (Call) objArr[1];
        Throwable th = (Throwable) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(call, "");
        Intrinsics.checkNotNullParameter(th, "");
        if (!(!sSECallCallback.ColorUtilsCompanion)) {
            return null;
        }
        int i2 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (call.ColorUtilsCompanion() || (observer = sSECallCallback.FlutterError) == null) {
            return null;
        }
        observer.onError(th);
        int i4 = WakelockPlusApiCompanion + 105;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // retrofit2.Callback
    public final void onResponse(Call<T> p0, Response<T> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (this.ColorUtilsCompanion) {
            return;
        }
        int i2 = Messages_gKt + 83;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (!p0.ColorUtilsCompanion()) {
            if (!p1.rawResponse.isSuccessful()) {
                Observer<? super T> observer = this.FlutterError;
                if (observer != null) {
                    observer.onError(new HttpException(p1));
                    return;
                }
                return;
            }
            int i4 = Messages_gKt + 33;
            WakelockPlusApiCompanion = i4 % 128;
            try {
                if (i4 % 2 == 0) {
                    ColorUtilsCompanion(p1);
                    Unit unit = Unit.INSTANCE;
                    int i5 = 57 / 0;
                } else {
                    ColorUtilsCompanion(p1);
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                Observer<? super T> observer2 = this.FlutterError;
                if (observer2 != null) {
                    observer2.onError(th);
                    Unit unit3 = Unit.INSTANCE;
                }
            }
        }
    }

    private final void ColorUtilsCompanion(Response<T> p0) {
        ResponseBody responseBody;
        BufferedSource bufferedSourceSource;
        int i = 2 % 2;
        T t = p0.body;
        Object obj = null;
        if (t instanceof ResponseBody) {
            int i2 = Messages_gKt + 15;
            WakelockPlusApiCompanion = i2 % 128;
            responseBody = (ResponseBody) t;
            if (i2 % 2 == 0) {
                throw null;
            }
        } else {
            responseBody = null;
        }
        if (responseBody == null || (bufferedSourceSource = responseBody.source()) == null) {
            return;
        }
        BufferedSource bufferedSource = bufferedSourceSource;
        try {
            SSEReader sSEReader = new SSEReader(bufferedSource, this.WakelockPlusApiCompanion, 0L, 4, null);
            int i3 = WakelockPlusApiCompanion + 95;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            while (!this.ColorUtilsCompanion && !this.IsEnabledMessage.ColorUtilsCompanion() && sSEReader.ColorUtils()) {
            }
            if (!this.ColorUtilsCompanion) {
                int i5 = Messages_gKt + 67;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
                if (this.IsEnabledMessage.ColorUtilsCompanion()) {
                    Observer<? super T> observer = this.FlutterError;
                    if (observer != null) {
                        observer.onError(new RuntimeException());
                    }
                } else {
                    int i7 = Messages_gKt + 61;
                    WakelockPlusApiCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        obj.hashCode();
                        throw null;
                    }
                    Observer<? super T> observer2 = this.FlutterError;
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

    @Override // retrofit2.Callback
    public final void onFailure(Call<T> p0, Throwable p1) {
        IsEnabledMessage(1407371559, -1407371558, new Object[]{this, p0, p1}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }

    public static final /* synthetic */ Call IsEnabledMessageCompanion(SSECallCallback sSECallCallback) {
        return (Call) IsEnabledMessage(-1211386235, 1211386235, new Object[]{sSECallCallback}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }
}
