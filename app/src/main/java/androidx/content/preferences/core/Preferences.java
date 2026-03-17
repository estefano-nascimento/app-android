package androidx.content.preferences.core;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0006\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00010\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\n\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H¦\u0002¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/datastore/preferences/core/Preferences;", "", "<init>", "()V", "", "Landroidx/datastore/preferences/core/Preferences$Key;", "IsEnabledMessageCompanion", "()Ljava/util/Map;", "T", "p0", "FlutterError", "(Landroidx/datastore/preferences/core/Preferences$Key;)Ljava/lang/Object;", "Key", "Pair"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class Preferences {
    public abstract <T> T FlutterError(Key<T> p0);

    public abstract Map<Key<?>, Object> IsEnabledMessageCompanion();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Landroidx/datastore/preferences/core/Preferences$Key;", "T", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils", "FlutterError"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Key<T> {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        public Key(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
        }

        public final boolean equals(Object p0) {
            if (p0 instanceof Key) {
                return Intrinsics.areEqual(this.FlutterError, ((Key) p0).FlutterError);
            }
            return false;
        }

        public final int hashCode() {
            return this.FlutterError.hashCode();
        }

        public final String toString() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final String getFlutterError() {
            return this.FlutterError;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\u00028\u00008\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0004\u0010\n"}, d2 = {"Landroidx/datastore/preferences/core/Preferences$Pair;", "T", "", "Landroidx/datastore/preferences/core/Preferences$Key;", "ColorUtilsCompanion", "Landroidx/datastore/preferences/core/Preferences$Key;", "FlutterError", "()Landroidx/datastore/preferences/core/Preferences$Key;", "ColorUtils", "Ljava/lang/Object;", "()Ljava/lang/Object;", "IsEnabledMessage"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Pair<T> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final T IsEnabledMessage;
        private final Key<T> ColorUtilsCompanion;

        public final T ColorUtilsCompanion() {
            return this.IsEnabledMessage;
        }

        public final Key<T> FlutterError() {
            return this.ColorUtilsCompanion;
        }
    }
}
