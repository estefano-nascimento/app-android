package io.grpc;

import io.grpc.Context;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
final class ThreadLocalContextStorage extends Context.Storage {
    private static final Logger IsEnabledMessage = Logger.getLogger(ThreadLocalContextStorage.class.getName());
    static final ThreadLocal<Context> ColorUtilsCompanion = new ThreadLocal<>();

    ThreadLocalContextStorage() {
    }

    @Override // io.grpc.Context.Storage
    public final Context FlutterError(Context context) {
        ThreadLocal<Context> threadLocal = ColorUtilsCompanion;
        Context context2 = threadLocal.get();
        if (context2 == null) {
            context2 = Context.FlutterError;
        }
        threadLocal.set(context);
        return context2;
    }

    @Override // io.grpc.Context.Storage
    public final void FlutterError(Context context, Context context2) {
        ThreadLocal<Context> threadLocal = ColorUtilsCompanion;
        Context context3 = threadLocal.get();
        if (context3 == null) {
            context3 = Context.FlutterError;
        }
        if (context3 != context) {
            IsEnabledMessage.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (context2 != Context.FlutterError) {
            threadLocal.set(context2);
        } else {
            threadLocal.set(null);
        }
    }

    @Override // io.grpc.Context.Storage
    public final Context IsEnabledMessageCompanion() {
        Context context = ColorUtilsCompanion.get();
        return context == null ? Context.FlutterError : context;
    }
}
