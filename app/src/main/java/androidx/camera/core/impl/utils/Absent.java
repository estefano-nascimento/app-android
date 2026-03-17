package androidx.camera.core.impl.utils;

/* JADX INFO: loaded from: classes6.dex */
final class Absent<T> extends Optional<T> {
    static final Absent<Object> ColorUtilsCompanion = new Absent<>();

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    private Absent() {
    }

    public final String toString() {
        return "Optional.absent()";
    }

    private Object readResolve() {
        return ColorUtilsCompanion;
    }
}
