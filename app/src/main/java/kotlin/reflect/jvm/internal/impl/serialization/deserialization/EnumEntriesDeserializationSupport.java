package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

/* JADX INFO: loaded from: classes.dex */
public interface EnumEntriesDeserializationSupport {
    Boolean canSynthesizeEnumEntries();

    public static final class Default implements EnumEntriesDeserializationSupport {
        public static final Default INSTANCE = new Default();

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.EnumEntriesDeserializationSupport
        public final Boolean canSynthesizeEnumEntries() {
            return null;
        }

        private Default() {
        }
    }
}
