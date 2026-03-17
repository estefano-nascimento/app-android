package androidx.core.util;

/* JADX INFO: loaded from: classes2.dex */
public class Pair<F, S> {
    public final S ColorUtilsCompanion;
    public final F FlutterError;

    public Pair(F f, S s) {
        this.FlutterError = f;
        this.ColorUtilsCompanion = s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return ObjectsCompat.IsEnabledMessageCompanion(pair.FlutterError, this.FlutterError) && ObjectsCompat.IsEnabledMessageCompanion(pair.ColorUtilsCompanion, this.ColorUtilsCompanion);
    }

    public int hashCode() {
        F f = this.FlutterError;
        int iHashCode = f == null ? 0 : f.hashCode();
        S s = this.ColorUtilsCompanion;
        return iHashCode ^ (s != null ? s.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Pair{");
        sb.append(this.FlutterError);
        sb.append(" ");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public static <A, B> Pair<A, B> IsEnabledMessage(A a, B b) {
        return new Pair<>(a, b);
    }
}
