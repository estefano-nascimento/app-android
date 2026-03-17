package androidx.content.preferences.protobuf;

import androidx.content.preferences.PreferencesProto;
import androidx.content.preferences.protobuf.AbstractMessageLite;
import androidx.content.preferences.protobuf.ArrayDecoders;
import androidx.content.preferences.protobuf.FieldSet;
import androidx.content.preferences.protobuf.GeneratedMessageLite;
import androidx.content.preferences.protobuf.Internal;
import androidx.content.preferences.protobuf.MessageLite;
import androidx.content.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite.Builder;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> extends AbstractMessageLite<MessageType, BuilderType> {
    private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected UnknownFieldSetLite unknownFields = UnknownFieldSetLite.IsEnabledMessageCompanion();
    protected int memoizedSerializedSize = -1;

    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class ExtendableBuilder<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType, BuilderType> {
    }

    public interface ExtendableMessageOrBuilder<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends MessageLiteOrBuilder {
    }

    public static class GeneratedExtension<ContainingType extends MessageLite, Type> extends ExtensionLite<ContainingType, Type> {
        final MessageLite ColorUtilsCompanion;
        final ExtensionDescriptor IsEnabledMessage;
    }

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected abstract Object FlutterError(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    @Override // androidx.content.preferences.protobuf.MessageLite
    public final Parser<MessageType> WakelockPlusApiCodec() {
        return (Parser) IsEnabledMessageCompanion(MethodToInvoke.GET_PARSER);
    }

    @Override // androidx.content.preferences.protobuf.MessageLiteOrBuilder
    /* JADX INFO: renamed from: ArtificialStackFrames */
    public final MessageType WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return (MessageType) IsEnabledMessageCompanion(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    @Override // androidx.content.preferences.protobuf.MessageLite
    /* JADX INFO: renamed from: CoroutineDebuggingKt */
    public final BuilderType _CREATION() {
        return (BuilderType) IsEnabledMessageCompanion(MethodToInvoke.NEW_BUILDER);
    }

    public String toString() {
        return MessageLiteToString.IsEnabledMessageCompanion(this, super.toString());
    }

    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        this.memoizedHashCode = Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(getClass()).ColorUtilsCompanion(this);
        return this.memoizedHashCode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (WakelockPlusApiCompanionExternalSyntheticLambda1().getClass().isInstance(obj)) {
            return Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(getClass()).IsEnabledMessageCompanion(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    protected void ICustomTabsCallbackDefault() {
        Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(getClass()).IsEnabledMessageCompanion(this);
    }

    public final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> BuilderType WakelockPlusApiCompanioncodec2() {
        return (BuilderType) IsEnabledMessageCompanion(MethodToInvoke.NEW_BUILDER);
    }

    @Override // androidx.content.preferences.protobuf.MessageLiteOrBuilder
    public final boolean _BOUNDARY() {
        return IsEnabledMessageCompanion(this, true);
    }

    @Override // androidx.content.preferences.protobuf.MessageLite
    /* JADX INFO: renamed from: ICustomTabsCallback */
    public final BuilderType ICustomTabsCallbackStub() {
        BuilderType buildertype = (BuilderType) IsEnabledMessageCompanion(MethodToInvoke.NEW_BUILDER);
        buildertype.FlutterError(this);
        return buildertype;
    }

    protected Object ColorUtilsCompanion(MethodToInvoke methodToInvoke, Object obj) {
        return FlutterError(methodToInvoke, obj, null);
    }

    protected Object IsEnabledMessageCompanion(MethodToInvoke methodToInvoke) {
        return FlutterError(methodToInvoke, null, null);
    }

    @Override // androidx.content.preferences.protobuf.MessageLite
    public void ColorUtils(CodedOutputStream codedOutputStream) throws IOException {
        Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(getClass()).IsEnabledMessage(this, CodedOutputStreamWriter.ColorUtilsCompanion(codedOutputStream));
    }

    @Override // androidx.content.preferences.protobuf.MessageLite
    public int WakelockPlusApiCompanionExternalSyntheticLambda0() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(getClass()).FlutterError(this);
        }
        return this.memoizedSerializedSize;
    }

    Object WakelockPlusApi() throws Exception {
        return IsEnabledMessageCompanion(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    static <T extends GeneratedMessageLite<?, ?>> T ColorUtils(Class<T> cls) {
        GeneratedMessageLite<?, ?> generatedMessageLite = defaultInstanceMap.get(cls);
        if (generatedMessageLite == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                generatedMessageLite = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (generatedMessageLite == null) {
            generatedMessageLite = (T) ((GeneratedMessageLite) UnsafeUtil.FlutterError(cls)).WakelockPlusApiCompanionExternalSyntheticLambda1();
            if (generatedMessageLite == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, generatedMessageLite);
        }
        return (T) generatedMessageLite;
    }

    public static <T extends GeneratedMessageLite<?, ?>> void IsEnabledMessageCompanion(Class<T> cls, T t) {
        defaultInstanceMap.put(cls, t);
    }

    protected static Object IsEnabledMessage(MessageLite messageLite, String str, Object[] objArr) {
        return new RawMessageInfo(messageLite, str, objArr);
    }

    public static abstract class Builder<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> extends AbstractMessageLite.Builder<MessageType, BuilderType> {
        protected boolean ColorUtilsCompanion = false;
        protected MessageType FlutterError;
        private final MessageType IsEnabledMessage;

        public Builder(MessageType messagetype) {
            this.IsEnabledMessage = messagetype;
            this.FlutterError = (MessageType) messagetype.IsEnabledMessageCompanion(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        }

        protected void WakelockPlusApi() {
            if (this.ColorUtilsCompanion) {
                MessageType messagetype = (MessageType) this.FlutterError.IsEnabledMessageCompanion(MethodToInvoke.NEW_MUTABLE_INSTANCE);
                IsEnabledMessageCompanion(messagetype, this.FlutterError);
                this.FlutterError = messagetype;
                this.ColorUtilsCompanion = false;
            }
        }

        @Override // androidx.content.preferences.protobuf.MessageLiteOrBuilder
        public final boolean _BOUNDARY() {
            return GeneratedMessageLite.IsEnabledMessageCompanion(this.FlutterError, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: Messages_gKt, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType clone() {
            PreferencesProto.PreferenceMap.Builder builder = (BuilderType) WakelockPlusApiCompanionExternalSyntheticLambda1()._CREATION();
            builder.FlutterError(ColorUtils());
            return builder;
        }

        @Override // androidx.datastore.preferences.protobuf.MessageLite.Builder
        /* JADX INFO: renamed from: IsEnabledMessage */
        public MessageType ColorUtils() {
            if (this.ColorUtilsCompanion) {
                return this.FlutterError;
            }
            this.FlutterError.ICustomTabsCallbackDefault();
            this.ColorUtilsCompanion = true;
            return this.FlutterError;
        }

        @Override // androidx.datastore.preferences.protobuf.MessageLite.Builder
        /* JADX INFO: renamed from: IsEnabledMessageCompanion */
        public final MessageType FlutterError() {
            MessageType messagetype = (MessageType) ColorUtils();
            if (messagetype._BOUNDARY()) {
                return messagetype;
            }
            throw IsEnabledMessageCompanion((MessageLite) messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public BuilderType IsEnabledMessageCompanion(MessageType messagetype) {
            return (BuilderType) FlutterError(messagetype);
        }

        public BuilderType FlutterError(MessageType messagetype) {
            WakelockPlusApi();
            IsEnabledMessageCompanion(this.FlutterError, messagetype);
            return this;
        }

        private void IsEnabledMessageCompanion(MessageType messagetype, MessageType messagetype2) {
            Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(messagetype.getClass()).ColorUtils(messagetype, messagetype2);
        }

        public BuilderType FlutterError(byte[] bArr, int i, int i2, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            WakelockPlusApi();
            try {
                Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(this.FlutterError.getClass()).ColorUtils(this.FlutterError, bArr, i, i + i2, new ArrayDecoders.Registers(extensionRegistryLite));
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: FlutterError */
        public BuilderType IsEnabledMessageCompanion(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            return (BuilderType) FlutterError(bArr, i, i2, ExtensionRegistryLite.IsEnabledMessage());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: ColorUtils */
        public BuilderType FlutterError(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            WakelockPlusApi();
            try {
                Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(this.FlutterError.getClass()).ColorUtilsCompanion(this.FlutterError, CodedInputStreamReader.IsEnabledMessage(codedInputStream), extensionRegistryLite);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }

        @Override // androidx.content.preferences.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: WakelockPlusApiCompanion */
        public MessageType WakelockPlusApiCompanionExternalSyntheticLambda1() {
            return this.IsEnabledMessage;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.GeneratedMessageLite$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[WireFormat.JavaType.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends GeneratedMessageLite<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType, BuilderType> {
        protected FieldSet<ExtensionDescriptor> extensions = FieldSet.ColorUtils();

        /* JADX INFO: loaded from: classes6.dex */
        protected class ExtensionWriter {
        }

        final FieldSet<ExtensionDescriptor> IsEnabledMessage() {
            if (this.extensions.IsEnabledMessageCompanion) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }
    }

    static final class ExtensionDescriptor implements FieldSet.FieldDescriptorLite<ExtensionDescriptor> {
        final Internal.EnumLiteMap<?> ColorUtils;
        final WireFormat.FieldType ColorUtilsCompanion;
        final boolean FlutterError;
        final int IsEnabledMessage;
        final boolean IsEnabledMessageCompanion;

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return this.IsEnabledMessage - ((ExtensionDescriptor) obj).IsEnabledMessage;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        public final MessageLite.Builder IsEnabledMessageCompanion(MessageLite.Builder builder, MessageLite messageLite) {
            return ((Builder) builder).FlutterError((GeneratedMessageLite) messageLite);
        }

        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        public final WireFormat.JavaType IsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion.ICustomTabsCallbackDefault;
        }

        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        public final boolean ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        public final boolean IsEnabledMessage() {
            return this.FlutterError;
        }

        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        public final int FlutterError() {
            return this.IsEnabledMessage;
        }

        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        public final WireFormat.FieldType ColorUtils() {
            return this.ColorUtilsCompanion;
        }
    }

    static Object ColorUtilsCompanion(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    protected static final class SerializedForm implements Serializable {
        private final String ColorUtils;
        private final byte[] ColorUtilsCompanion;
        private final Class<?> IsEnabledMessageCompanion;

        protected final Object readResolve() throws ObjectStreamException {
            try {
                Class<?> cls = this.IsEnabledMessageCompanion;
                if (cls == null) {
                    cls = Class.forName(this.ColorUtils);
                }
                Field declaredField = cls.getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((MessageLite) declaredField.get(null))._CREATION().IsEnabledMessageCompanion(this.ColorUtilsCompanion).ColorUtils();
            } catch (InvalidProtocolBufferException e) {
                throw new RuntimeException("Unable to understand proto buffer", e);
            } catch (ClassNotFoundException e2) {
                StringBuilder sb = new StringBuilder("Unable to find proto buffer class: ");
                sb.append(this.ColorUtils);
                throw new RuntimeException(sb.toString(), e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (NoSuchFieldException unused) {
                return ColorUtils();
            } catch (SecurityException e4) {
                StringBuilder sb2 = new StringBuilder("Unable to call DEFAULT_INSTANCE in ");
                sb2.append(this.ColorUtils);
                throw new RuntimeException(sb2.toString(), e4);
            }
        }

        @Deprecated
        private Object ColorUtils() throws ObjectStreamException {
            try {
                Class<?> cls = this.IsEnabledMessageCompanion;
                if (cls == null) {
                    cls = Class.forName(this.ColorUtils);
                }
                Field declaredField = cls.getDeclaredField("defaultInstance");
                declaredField.setAccessible(true);
                return ((MessageLite) declaredField.get(null))._CREATION().IsEnabledMessageCompanion(this.ColorUtilsCompanion).ColorUtils();
            } catch (InvalidProtocolBufferException e) {
                throw new RuntimeException("Unable to understand proto buffer", e);
            } catch (ClassNotFoundException e2) {
                StringBuilder sb = new StringBuilder("Unable to find proto buffer class: ");
                sb.append(this.ColorUtils);
                throw new RuntimeException(sb.toString(), e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (NoSuchFieldException e4) {
                StringBuilder sb2 = new StringBuilder("Unable to find defaultInstance in ");
                sb2.append(this.ColorUtils);
                throw new RuntimeException(sb2.toString(), e4);
            } catch (SecurityException e5) {
                StringBuilder sb3 = new StringBuilder("Unable to call defaultInstance in ");
                sb3.append(this.ColorUtils);
                throw new RuntimeException(sb3.toString(), e5);
            }
        }
    }

    protected static final <T extends GeneratedMessageLite<T, ?>> boolean IsEnabledMessageCompanion(T t, boolean z) {
        byte bByteValue = ((Byte) t.IsEnabledMessageCompanion(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zIsEnabledMessage = Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(t.getClass()).IsEnabledMessage(t);
        if (z) {
            t.ColorUtilsCompanion(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zIsEnabledMessage ? t : null);
        }
        return zIsEnabledMessage;
    }

    public static <E> Internal.ProtobufList<E> WakelockPlusApiCompanion() {
        return ProtobufArrayList.IsEnabledMessage();
    }

    public static <E> Internal.ProtobufList<E> FlutterError(Internal.ProtobufList<E> protobufList) {
        int size = protobufList.size();
        return protobufList.IsEnabledMessage(size == 0 ? 10 : size * 2);
    }

    public static class DefaultInstanceBasedParser<T extends GeneratedMessageLite<T, ?>> extends AbstractParser<T> {
        private final T FlutterError;

        @Override // androidx.content.preferences.protobuf.Parser
        public final /* bridge */ /* synthetic */ Object ColorUtilsCompanion(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.ColorUtilsCompanion(this.FlutterError, codedInputStream, extensionRegistryLite);
        }

        public DefaultInstanceBasedParser(T t) {
            this.FlutterError = t;
        }
    }

    static <T extends GeneratedMessageLite<T, ?>> T ColorUtilsCompanion(T t, CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        T t2 = (T) t.IsEnabledMessageCompanion(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            Schema schemaIsEnabledMessageCompanion = Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(t2.getClass());
            schemaIsEnabledMessageCompanion.ColorUtilsCompanion(t2, CodedInputStreamReader.IsEnabledMessage(codedInputStream), extensionRegistryLite);
            schemaIsEnabledMessageCompanion.IsEnabledMessageCompanion(t2);
            return t2;
        } catch (IOException e) {
            if (e.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e.getCause());
            }
            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e.getMessage());
            invalidProtocolBufferException.ColorUtilsCompanion = t2;
            throw invalidProtocolBufferException;
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e2.getCause());
            }
            throw e2;
        }
    }

    private static <T extends GeneratedMessageLite<T, ?>> T ColorUtilsCompanion(T t) throws InvalidProtocolBufferException {
        if (t == null || t._BOUNDARY()) {
            return t;
        }
        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(t.ToggleMessageCompanion().getMessage());
        invalidProtocolBufferException.ColorUtilsCompanion = t;
        throw invalidProtocolBufferException;
    }

    public static <T extends GeneratedMessageLite<T, ?>> T ColorUtilsCompanion(T t, InputStream inputStream) throws InvalidProtocolBufferException {
        return (T) ColorUtilsCompanion(ColorUtilsCompanion(t, CodedInputStream.IsEnabledMessageCompanion(inputStream), ExtensionRegistryLite.IsEnabledMessage()));
    }

    @Override // androidx.content.preferences.protobuf.AbstractMessageLite
    void ColorUtilsCompanion(int i) {
        this.memoizedSerializedSize = i;
    }

    @Override // androidx.content.preferences.protobuf.AbstractMessageLite
    int ToggleMessage() {
        return this.memoizedSerializedSize;
    }
}
