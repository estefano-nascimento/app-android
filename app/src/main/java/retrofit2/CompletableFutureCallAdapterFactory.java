package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import retrofit2.CallAdapter;
import x.e3$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes5.dex */
final class CompletableFutureCallAdapterFactory extends CallAdapter.Factory {
    static final CallAdapter.Factory ColorUtils = new CompletableFutureCallAdapterFactory();

    CompletableFutureCallAdapterFactory() {
    }

    static final class BodyCallAdapter<R> implements CallAdapter<R, CompletableFuture<R>> {
        private final Type IsEnabledMessage;

        BodyCallAdapter(Type type) {
            this.IsEnabledMessage = type;
        }

        class BodyCallback implements Callback<R> {
            private final CompletableFuture<R> ColorUtilsCompanion;

            public BodyCallback(CompletableFuture<R> completableFuture) {
                this.ColorUtilsCompanion = completableFuture;
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<R> call, Response<R> response) {
                if (!response.rawResponse.isSuccessful()) {
                    this.ColorUtilsCompanion.completeExceptionally(new HttpException(response));
                } else {
                    this.ColorUtilsCompanion.complete(response.body);
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<R> call, Throwable th) {
                this.ColorUtilsCompanion.completeExceptionally(th);
            }
        }

        @Override // retrofit2.CallAdapter
        public final /* synthetic */ Object IsEnabledMessage(Call call) {
            CallCancelCompletableFuture callCancelCompletableFuture = new CallCancelCompletableFuture(call);
            call.ColorUtils(new BodyCallback(callCancelCompletableFuture));
            return callCancelCompletableFuture;
        }

        @Override // retrofit2.CallAdapter
        public final Type IsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }
    }

    static final class ResponseCallAdapter<R> implements CallAdapter<R, CompletableFuture<Response<R>>> {
        private final Type IsEnabledMessage;

        ResponseCallAdapter(Type type) {
            this.IsEnabledMessage = type;
        }

        class ResponseCallback implements Callback<R> {
            private final CompletableFuture<Response<R>> ColorUtilsCompanion;

            public ResponseCallback(CompletableFuture<Response<R>> completableFuture) {
                this.ColorUtilsCompanion = completableFuture;
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<R> call, Response<R> response) {
                this.ColorUtilsCompanion.complete(response);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<R> call, Throwable th) {
                this.ColorUtilsCompanion.completeExceptionally(th);
            }
        }

        @Override // retrofit2.CallAdapter
        public final /* synthetic */ Object IsEnabledMessage(Call call) {
            CallCancelCompletableFuture callCancelCompletableFuture = new CallCancelCompletableFuture(call);
            call.ColorUtils(new ResponseCallback(callCancelCompletableFuture));
            return callCancelCompletableFuture;
        }

        @Override // retrofit2.CallAdapter
        public final Type IsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }
    }

    static final class CallCancelCompletableFuture<T> extends CompletableFuture<T> {
        private final Call<?> ColorUtilsCompanion;

        CallCancelCompletableFuture(Call<?> call) {
            this.ColorUtilsCompanion = call;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            if (z) {
                this.ColorUtilsCompanion.FlutterError();
            }
            return super.cancel(z);
        }
    }

    @Override // retrofit2.CallAdapter.Factory
    @Nullable
    public final CallAdapter<?, ?> ColorUtilsCompanion(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (Utils.IsEnabledMessage(type) != e3$$ExternalSyntheticApiModelOutline0.ColorUtilsCompanion()) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeColorUtilsCompanion = Utils.ColorUtilsCompanion(0, (ParameterizedType) type);
        if (Utils.IsEnabledMessage(typeColorUtilsCompanion) != Response.class) {
            return new BodyCallAdapter(typeColorUtilsCompanion);
        }
        if (!(typeColorUtilsCompanion instanceof ParameterizedType)) {
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        return new ResponseCallAdapter(Utils.ColorUtilsCompanion(0, (ParameterizedType) typeColorUtilsCompanion));
    }
}
