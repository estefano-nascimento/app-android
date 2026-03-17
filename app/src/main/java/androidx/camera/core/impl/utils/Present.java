package androidx.camera.core.impl.utils;

/* JADX INFO: loaded from: classes6.dex */
final class Present<T> extends Optional<T> {
    private final T FlutterError;

    public final boolean equals(Object obj) {
        if (obj instanceof Present) {
            return this.FlutterError.equals(((Present) obj).FlutterError);
        }
        return false;
    }

    public final int hashCode() {
        return this.FlutterError.hashCode() + 1502476572;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Optional.of(");
        sb.append(this.FlutterError);
        sb.append(")");
        return sb.toString();
    }
}
