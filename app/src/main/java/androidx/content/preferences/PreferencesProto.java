package androidx.content.preferences;

import androidx.content.preferences.protobuf.AbstractMessageLite;
import androidx.content.preferences.protobuf.GeneratedMessageLite;
import androidx.content.preferences.protobuf.Internal;
import androidx.content.preferences.protobuf.MapEntryLite;
import androidx.content.preferences.protobuf.MapFieldLite;
import androidx.content.preferences.protobuf.MessageLiteOrBuilder;
import androidx.content.preferences.protobuf.Parser;
import androidx.content.preferences.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class PreferencesProto {

    public interface PreferenceMapOrBuilder extends MessageLiteOrBuilder {
    }

    public interface StringSetOrBuilder extends MessageLiteOrBuilder {
    }

    public interface ValueOrBuilder extends MessageLiteOrBuilder {
    }

    private PreferencesProto() {
    }

    public static final class PreferenceMap extends GeneratedMessageLite<PreferenceMap, Builder> implements PreferenceMapOrBuilder {
        private static final PreferenceMap DEFAULT_INSTANCE;
        private static volatile Parser<PreferenceMap> PARSER = null;
        public static final int PREFERENCES_FIELD_NUMBER = 1;
        public MapFieldLite<String, Value> preferences_ = MapFieldLite.IsEnabledMessageCompanion();

        private PreferenceMap() {
        }

        static final class PreferencesDefaultEntryHolder {
            static final MapEntryLite<String, Value> ColorUtils = MapEntryLite.IsEnabledMessage(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Value.ColorUtils());

            private PreferencesDefaultEntryHolder() {
            }
        }

        public static PreferenceMap FlutterError(InputStream inputStream) throws IOException {
            return (PreferenceMap) GeneratedMessageLite.ColorUtilsCompanion(DEFAULT_INSTANCE, inputStream);
        }

        public static Builder ColorUtils() {
            return DEFAULT_INSTANCE.WakelockPlusApiCompanioncodec2();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<PreferenceMap, Builder> implements PreferenceMapOrBuilder {
            /* synthetic */ Builder(byte b) {
                this();
            }

            private Builder() {
                super(PreferenceMap.DEFAULT_INSTANCE);
            }

            public final Builder FlutterError(String str, Value value) {
                WakelockPlusApi();
                PreferenceMap.IsEnabledMessage((PreferenceMap) this.FlutterError).put(str, value);
                return this;
            }
        }

        @Override // androidx.content.preferences.protobuf.GeneratedMessageLite
        public final Object FlutterError(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            byte b = 0;
            switch (AnonymousClass1.FlutterError[methodToInvoke.ordinal()]) {
                case 1:
                    return new PreferenceMap();
                case 2:
                    return new Builder(b);
                case 3:
                    return IsEnabledMessage(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", PreferencesDefaultEntryHolder.ColorUtils});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PreferenceMap> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PreferenceMap.class) {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            PreferenceMap preferenceMap = new PreferenceMap();
            DEFAULT_INSTANCE = preferenceMap;
            GeneratedMessageLite.IsEnabledMessageCompanion((Class<PreferenceMap>) PreferenceMap.class, preferenceMap);
        }

        static /* synthetic */ Map IsEnabledMessage(PreferenceMap preferenceMap) {
            if (!preferenceMap.preferences_.ColorUtilsCompanion) {
                MapFieldLite<String, Value> mapFieldLite = preferenceMap.preferences_;
                preferenceMap.preferences_ = mapFieldLite.isEmpty() ? new MapFieldLite<>() : new MapFieldLite<>(mapFieldLite);
            }
            return preferenceMap.preferences_;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.PreferencesProto$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            FlutterError = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                FlutterError[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                FlutterError[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                FlutterError[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                FlutterError[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class Value extends GeneratedMessageLite<Value, Builder> implements ValueOrBuilder {
        public static final int BOOLEAN_FIELD_NUMBER = 1;
        private static final Value DEFAULT_INSTANCE;
        public static final int DOUBLE_FIELD_NUMBER = 7;
        public static final int FLOAT_FIELD_NUMBER = 2;
        public static final int INTEGER_FIELD_NUMBER = 3;
        public static final int LONG_FIELD_NUMBER = 4;
        private static volatile Parser<Value> PARSER = null;
        public static final int STRING_FIELD_NUMBER = 5;
        public static final int STRING_SET_FIELD_NUMBER = 6;
        private int bitField0_;
        public int valueCase_ = 0;
        public Object value_;

        static /* synthetic */ void ColorUtilsCompanion(Value value, float f) {
            value.valueCase_ = 2;
            value.value_ = Float.valueOf(f);
        }

        static /* synthetic */ void FlutterError(Value value, boolean z) {
            value.valueCase_ = 1;
            value.value_ = Boolean.valueOf(z);
        }

        static /* synthetic */ void IsEnabledMessage(Value value, double d) {
            value.valueCase_ = 7;
            value.value_ = Double.valueOf(d);
        }

        static /* synthetic */ void IsEnabledMessageCompanion(Value value, int i) {
            value.valueCase_ = 3;
            value.value_ = Integer.valueOf(i);
        }

        static /* synthetic */ void IsEnabledMessageCompanion(Value value, long j) {
            value.valueCase_ = 4;
            value.value_ = Long.valueOf(j);
        }

        private Value() {
        }

        public enum ValueCase {
            BOOLEAN(1),
            FLOAT(2),
            INTEGER(3),
            LONG(4),
            STRING(5),
            STRING_SET(6),
            DOUBLE(7),
            VALUE_NOT_SET(0);

            private final int WakelockPlusApi;

            ValueCase(int i) {
                this.WakelockPlusApi = i;
            }

            public static ValueCase ColorUtilsCompanion(int i) {
                switch (i) {
                    case 0:
                        return VALUE_NOT_SET;
                    case 1:
                        return BOOLEAN;
                    case 2:
                        return FLOAT;
                    case 3:
                        return INTEGER;
                    case 4:
                        return LONG;
                    case 5:
                        return STRING;
                    case 6:
                        return STRING_SET;
                    case 7:
                        return DOUBLE;
                    default:
                        return null;
                }
            }
        }

        public static Builder ColorUtilsCompanion() {
            return DEFAULT_INSTANCE.WakelockPlusApiCompanioncodec2();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<Value, Builder> implements ValueOrBuilder {
            /* synthetic */ Builder(byte b) {
                this();
            }

            private Builder() {
                super(Value.DEFAULT_INSTANCE);
            }

            public final Builder ColorUtilsCompanion(boolean z) {
                WakelockPlusApi();
                Value.FlutterError((Value) this.FlutterError, z);
                return this;
            }

            public final Builder ColorUtilsCompanion(float f) {
                WakelockPlusApi();
                Value.ColorUtilsCompanion((Value) this.FlutterError, f);
                return this;
            }

            public final Builder IsEnabledMessage(int i) {
                WakelockPlusApi();
                Value.IsEnabledMessageCompanion((Value) this.FlutterError, i);
                return this;
            }

            public final Builder ColorUtilsCompanion(long j) {
                WakelockPlusApi();
                Value.IsEnabledMessageCompanion((Value) this.FlutterError, j);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(String str) {
                WakelockPlusApi();
                Value.FlutterError((Value) this.FlutterError, str);
                return this;
            }

            public final Builder ColorUtils(StringSet.Builder builder) {
                WakelockPlusApi();
                Value.IsEnabledMessage((Value) this.FlutterError, builder);
                return this;
            }

            public final Builder IsEnabledMessage(double d) {
                WakelockPlusApi();
                Value.IsEnabledMessage((Value) this.FlutterError, d);
                return this;
            }
        }

        @Override // androidx.content.preferences.protobuf.GeneratedMessageLite
        public final Object FlutterError(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            byte b = 0;
            switch (AnonymousClass1.FlutterError[methodToInvoke.ordinal()]) {
                case 1:
                    return new Value();
                case 2:
                    return new Builder(b);
                case 3:
                    return IsEnabledMessage(DEFAULT_INSTANCE, "\u0001\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000", new Object[]{"value_", "valueCase_", "bitField0_", StringSet.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Value> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Value.class) {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Value value = new Value();
            DEFAULT_INSTANCE = value;
            GeneratedMessageLite.IsEnabledMessageCompanion((Class<Value>) Value.class, value);
        }

        static /* synthetic */ void FlutterError(Value value, String str) {
            value.valueCase_ = 5;
            value.value_ = str;
        }

        static /* synthetic */ void IsEnabledMessage(Value value, StringSet.Builder builder) {
            value.value_ = builder.FlutterError();
            value.valueCase_ = 6;
        }

        public static Value ColorUtils() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class StringSet extends GeneratedMessageLite<StringSet, Builder> implements StringSetOrBuilder {
        private static final StringSet DEFAULT_INSTANCE;
        private static volatile Parser<StringSet> PARSER = null;
        public static final int STRINGS_FIELD_NUMBER = 1;
        public Internal.ProtobufList<String> strings_ = GeneratedMessageLite.WakelockPlusApiCompanion();

        private StringSet() {
        }

        public static Builder ColorUtilsCompanion() {
            return DEFAULT_INSTANCE.WakelockPlusApiCompanioncodec2();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<StringSet, Builder> implements StringSetOrBuilder {
            /* synthetic */ Builder(byte b) {
                this();
            }

            private Builder() {
                super(StringSet.DEFAULT_INSTANCE);
            }

            public final Builder IsEnabledMessage(Iterable<String> iterable) {
                WakelockPlusApi();
                StringSet.IsEnabledMessage((StringSet) this.FlutterError, iterable);
                return this;
            }
        }

        @Override // androidx.content.preferences.protobuf.GeneratedMessageLite
        public final Object FlutterError(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            byte b = 0;
            switch (AnonymousClass1.FlutterError[methodToInvoke.ordinal()]) {
                case 1:
                    return new StringSet();
                case 2:
                    return new Builder(b);
                case 3:
                    return IsEnabledMessage(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<StringSet> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (StringSet.class) {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            StringSet stringSet = new StringSet();
            DEFAULT_INSTANCE = stringSet;
            GeneratedMessageLite.IsEnabledMessageCompanion((Class<StringSet>) StringSet.class, stringSet);
        }

        static /* synthetic */ void IsEnabledMessage(StringSet stringSet, Iterable iterable) {
            if (!stringSet.strings_.IsEnabledMessageCompanion()) {
                stringSet.strings_ = GeneratedMessageLite.FlutterError(stringSet.strings_);
            }
            AbstractMessageLite.IsEnabledMessageCompanion(iterable, stringSet.strings_);
        }

        public static StringSet ColorUtils() {
            return DEFAULT_INSTANCE;
        }
    }
}
