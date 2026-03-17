package io.flutter.plugins.webviewflutter;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u0016*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0016B\u0018\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0012\u0010\u0011R#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0007X\u0087\u0004ø\u0001\u0001¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0016\u0010\u0015\u001a\u0004\u0018\u00018\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!"}, d2 = {"Lio/flutter/plugins/webviewflutter/ResultCompat;", "T", "", "Lkotlin/Result;", "result", "<init>", "(Ljava/lang/Object;)V", "", "exceptionOrNull", "()Ljava/lang/Throwable;", "getOrNull", "()Ljava/lang/Object;", Constants.EXCEPTION, "Ljava/lang/Throwable;", "", "isFailure", "Z", "()Z", "isSuccess", "Ljava/lang/Object;", "getResult-d1pmJ48", "value", "Companion"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ResultCompat<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Throwable exception;
    private final boolean isFailure;
    private final boolean isSuccess;
    private final Object result;
    private final T value;

    public ResultCompat(Object obj) {
        this.result = obj;
        this.value = Result.m1878isFailureimpl(obj) ? null : (T) obj;
        this.exception = Result.m1875exceptionOrNullimpl(obj);
        this.isSuccess = Result.m1879isSuccessimpl(obj);
        this.isFailure = Result.m1878isFailureimpl(obj);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t\u0012\u0004\u0012\u00020\u00070\u0005\"\u0004\b\u0001\u0010\u00042\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u00020\u0007\"\u0004\b\u0001\u0010\u00042\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/flutter/plugins/webviewflutter/ResultCompat$Companion;", "", "<init>", "()V", "T", "Lkotlin/Function1;", "Lio/flutter/plugins/webviewflutter/ResultCompat;", "", "result", "Lkotlin/Result;", "asCompatCallback", "(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "value", "callback", FirebaseAnalytics.Param.SUCCESS, "(Ljava/lang/Object;Ljava/lang/Object;)V"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public static int ColorUtils;
        public static int ColorUtilsCompanion;

        private Companion() {
        }

        @JvmStatic
        public final <T> void success(T value, Object callback) {
            Intrinsics.checkNotNullParameter(callback, "");
            Function1 function1 = (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(callback, 1);
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m1871boximpl(Result.m1872constructorimpl(value)));
        }

        @JvmStatic
        public final <T> Function1<Result<? extends T>, Unit> asCompatCallback(final Function1<? super ResultCompat<T>, Unit> result) {
            Intrinsics.checkNotNullParameter(result, "");
            return new Function1<Result<? extends T>, Unit>() { // from class: io.flutter.plugins.webviewflutter.ResultCompat$Companion$asCompatCallback$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Object obj) {
                    invoke2(((Result) obj).getValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object obj) {
                    result.invoke(new ResultCompat<>(obj));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            };
        }

        public static int IsEnabledMessage() {
            int i = ColorUtilsCompanion;
            int i2 = i % 7870023;
            ColorUtilsCompanion = i + 1;
            if (i2 != 0) {
                return ColorUtils;
            }
            int iNextInt = new Random().nextInt(592133553);
            ColorUtils = iNextInt;
            return iNextInt;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: isSuccess, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    /* JADX INFO: renamed from: isFailure, reason: from getter */
    public final boolean getIsFailure() {
        return this.isFailure;
    }

    /* JADX INFO: renamed from: getResult-d1pmJ48, reason: not valid java name and from getter */
    public final Object getResult() {
        return this.result;
    }

    public final T getOrNull() {
        return this.value;
    }

    /* JADX INFO: renamed from: exceptionOrNull, reason: from getter */
    public final Throwable getException() {
        return this.exception;
    }

    @JvmStatic
    public static final <T> void success(T t, Object obj) {
        INSTANCE.success(t, obj);
    }

    @JvmStatic
    public static final <T> Function1<Result<? extends T>, Unit> asCompatCallback(Function1<? super ResultCompat<T>, Unit> function1) {
        return INSTANCE.asCompatCallback(function1);
    }
}
