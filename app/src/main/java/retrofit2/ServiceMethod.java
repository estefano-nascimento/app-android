package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
abstract class ServiceMethod<T> {
    @Nullable
    abstract T ColorUtilsCompanion(Object[] objArr);

    ServiceMethod() {
    }

    static <T> ServiceMethod<T> ColorUtilsCompanion(Retrofit retrofit, Method method) {
        RequestFactory requestFactoryFlutterError = RequestFactory.FlutterError(retrofit, method);
        Type genericReturnType = method.getGenericReturnType();
        if (Utils.FlutterError(genericReturnType)) {
            throw Utils.IsEnabledMessage(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        }
        if (genericReturnType == Void.TYPE) {
            throw Utils.IsEnabledMessage(method, "Service methods cannot return void.", new Object[0]);
        }
        return HttpServiceMethod.ColorUtilsCompanion(retrofit, method, requestFactoryFlutterError);
    }
}
