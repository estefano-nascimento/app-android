package io.grpc;

import com.google.common.base.Objects;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class Attributes {
    public static final Attributes FlutterError;
    private static final IdentityHashMap<Key<?>, Object> IsEnabledMessageCompanion;
    public final IdentityHashMap<Key<?>, Object> IsEnabledMessage;

    /* synthetic */ Attributes(IdentityHashMap identityHashMap, byte b) {
        this(identityHashMap);
    }

    static {
        IdentityHashMap<Key<?>, Object> identityHashMap = new IdentityHashMap<>();
        IsEnabledMessageCompanion = identityHashMap;
        FlutterError = new Attributes(identityHashMap);
    }

    private Attributes(IdentityHashMap<Key<?>, Object> identityHashMap) {
        this.IsEnabledMessage = identityHashMap;
    }

    public static Builder ColorUtils() {
        return new Builder(FlutterError, (byte) 0);
    }

    public static final class Key<T> {
        private final String ColorUtilsCompanion;

        private Key(String str) {
            this.ColorUtilsCompanion = str;
        }

        public static <T> Key<T> FlutterError(String str) {
            return new Key<>(str);
        }

        public final String toString() {
            return this.ColorUtilsCompanion;
        }
    }

    public final String toString() {
        return this.IsEnabledMessage.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Attributes attributes = (Attributes) obj;
        if (this.IsEnabledMessage.size() != attributes.IsEnabledMessage.size()) {
            return false;
        }
        for (Map.Entry<Key<?>, Object> entry : this.IsEnabledMessage.entrySet()) {
            if (!attributes.IsEnabledMessage.containsKey(entry.getKey()) || !Objects.equal(entry.getValue(), attributes.IsEnabledMessage.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry<Key<?>, Object> entry : this.IsEnabledMessage.entrySet()) {
            iHashCode += Objects.hashCode(entry.getKey(), entry.getValue());
        }
        return iHashCode;
    }

    public static final class Builder {
        private IdentityHashMap<Key<?>, Object> ColorUtilsCompanion;
        private Attributes IsEnabledMessage;

        public /* synthetic */ Builder(Attributes attributes, byte b) {
            this(attributes);
        }

        private Builder(Attributes attributes) {
            this.IsEnabledMessage = attributes;
        }

        public final <T> Builder ColorUtilsCompanion(Key<T> key, T t) {
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = new IdentityHashMap<>(1);
            }
            this.ColorUtilsCompanion.put(key, t);
            return this;
        }

        public final <T> Builder ColorUtils(Key<T> key) {
            if (this.IsEnabledMessage.IsEnabledMessage.containsKey(key)) {
                IdentityHashMap identityHashMap = new IdentityHashMap(this.IsEnabledMessage.IsEnabledMessage);
                identityHashMap.remove(key);
                this.IsEnabledMessage = new Attributes(identityHashMap, (byte) 0);
            }
            IdentityHashMap<Key<?>, Object> identityHashMap2 = this.ColorUtilsCompanion;
            if (identityHashMap2 != null) {
                identityHashMap2.remove(key);
            }
            return this;
        }

        public final Attributes IsEnabledMessage() {
            if (this.ColorUtilsCompanion != null) {
                for (Map.Entry entry : this.IsEnabledMessage.IsEnabledMessage.entrySet()) {
                    if (!this.ColorUtilsCompanion.containsKey(entry.getKey())) {
                        this.ColorUtilsCompanion.put((Key) entry.getKey(), entry.getValue());
                    }
                }
                this.IsEnabledMessage = new Attributes(this.ColorUtilsCompanion, (byte) 0);
                this.ColorUtilsCompanion = null;
            }
            return this.IsEnabledMessage;
        }
    }
}
