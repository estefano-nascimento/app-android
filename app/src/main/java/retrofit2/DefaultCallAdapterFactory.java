package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.Request;
import retrofit2.CallAdapter;
import retrofit2.DefaultCallAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
final class DefaultCallAdapterFactory extends CallAdapter.Factory {

    @Nullable
    private final Executor ColorUtilsCompanion;

    DefaultCallAdapterFactory(@Nullable Executor executor) {
        this.ColorUtilsCompanion = executor;
    }

    static final class ExecutorCallbackCall<T> implements Call<T> {
        final Executor FlutterError;
        final Call<T> IsEnabledMessageCompanion;

        ExecutorCallbackCall(Executor executor, Call<T> call) {
            this.FlutterError = executor;
            this.IsEnabledMessageCompanion = call;
        }

        @Override // retrofit2.Call
        public final void ColorUtils(Callback<T> callback) {
            Objects.requireNonNull(callback, "callback == null");
            this.IsEnabledMessageCompanion.ColorUtils(new AnonymousClass1(callback));
        }

        /* JADX INFO: renamed from: retrofit2.DefaultCallAdapterFactory$ExecutorCallbackCall$1, reason: invalid class name */
        class AnonymousClass1 implements Callback<T> {
            final /* synthetic */ Callback ColorUtils;

            AnonymousClass1(Callback callback) {
                this.ColorUtils = callback;
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call, final Response<T> response) {
                Executor executor = ExecutorCallbackCall.this.FlutterError;
                final Callback callback = this.ColorUtils;
                executor.execute(new Runnable() { // from class: retrofit2.DefaultCallAdapterFactory$ExecutorCallbackCall$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultCallAdapterFactory.ExecutorCallbackCall.AnonymousClass1 anonymousClass1 = this.ColorUtilsCompanion;
                        Callback callback2 = callback;
                        Response response2 = response;
                        if (DefaultCallAdapterFactory.ExecutorCallbackCall.this.IsEnabledMessageCompanion.ColorUtilsCompanion()) {
                            callback2.onFailure(DefaultCallAdapterFactory.ExecutorCallbackCall.this, new IOException("Canceled"));
                        } else {
                            callback2.onResponse(DefaultCallAdapterFactory.ExecutorCallbackCall.this, response2);
                        }
                    }
                });
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<T> call, final Throwable th) {
                Executor executor = ExecutorCallbackCall.this.FlutterError;
                final Callback callback = this.ColorUtils;
                executor.execute(new Runnable() { // from class: retrofit2.DefaultCallAdapterFactory$ExecutorCallbackCall$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultCallAdapterFactory.ExecutorCallbackCall.AnonymousClass1 anonymousClass1 = this.ColorUtilsCompanion;
                        callback.onFailure(DefaultCallAdapterFactory.ExecutorCallbackCall.this, th);
                    }
                });
            }
        }

        @Override // retrofit2.Call
        public final Response<T> IsEnabledMessageCompanion() throws IOException {
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        }

        @Override // retrofit2.Call
        public final void FlutterError() {
            this.IsEnabledMessageCompanion.FlutterError();
        }

        @Override // retrofit2.Call
        public final boolean ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }

        @Override // retrofit2.Call
        public final Call<T> IsEnabledMessage() {
            return new ExecutorCallbackCall(this.FlutterError, this.IsEnabledMessageCompanion.IsEnabledMessage());
        }

        @Override // retrofit2.Call
        public final Request ColorUtils() {
            return this.IsEnabledMessageCompanion.ColorUtils();
        }

        public final /* synthetic */ Object clone() throws CloneNotSupportedException {
            return new ExecutorCallbackCall(this.FlutterError, this.IsEnabledMessageCompanion.IsEnabledMessage());
        }
    }

    @Override // retrofit2.CallAdapter.Factory
    @Nullable
    public final CallAdapter<?, ?> ColorUtilsCompanion(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (Utils.IsEnabledMessage(type) != Call.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        }
        final Type typeColorUtilsCompanion = Utils.ColorUtilsCompanion(0, (ParameterizedType) type);
        final Executor executor = Utils.FlutterError(annotationArr, (Class<? extends Annotation>) SkipCallbackExecutor.class) ? null : this.ColorUtilsCompanion;
        return new CallAdapter<Object, Call<?>>() { // from class: retrofit2.DefaultCallAdapterFactory.1
            @Override // retrofit2.CallAdapter
            public final /* synthetic */ Call<?> IsEnabledMessage(Call<Object> call) {
                Executor executor2 = executor;
                return executor2 != null ? new ExecutorCallbackCall(executor2, call) : call;
            }

            @Override // retrofit2.CallAdapter
            public final Type IsEnabledMessageCompanion() {
                return typeColorUtilsCompanion;
            }
        };
    }
}
