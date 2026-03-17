package io.jsonwebtoken.impl.lang;

/* JADX INFO: loaded from: classes10.dex */
public final class UnavailableImplementationException extends RuntimeException {
    UnavailableImplementationException(Class cls) {
        super(String.format("Unable to find an implementation for %s using java.util.ServiceLoader. Ensure you include a backing implementation .jar in the classpath, for example jjwt-impl.jar, or your own .jar for custom implementations.", cls));
    }
}
