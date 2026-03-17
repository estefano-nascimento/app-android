package io.reactivex.exceptions;

/* JADX INFO: loaded from: classes.dex */
public final class OnErrorNotImplementedException extends RuntimeException {
    private OnErrorNotImplementedException(String str, Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }

    public OnErrorNotImplementedException(Throwable th) {
        StringBuilder sb = new StringBuilder("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | ");
        sb.append(th);
        this(sb.toString(), th);
    }
}
