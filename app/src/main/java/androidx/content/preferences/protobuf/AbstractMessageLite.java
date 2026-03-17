package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.AbstractMessageLite;
import androidx.content.preferences.protobuf.ByteString;
import androidx.content.preferences.protobuf.MessageLite;
import androidx.datastore.preferences.protobuf.AbstractMessageLite.Builder;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractMessageLite<MessageType extends AbstractMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> implements MessageLite {
    protected int memoizedHashCode = 0;

    /* JADX INFO: loaded from: classes6.dex */
    protected interface InternalOneOfEnum {
    }

    @Override // androidx.content.preferences.protobuf.MessageLite
    public ByteString Messages_gKt() {
        try {
            ByteString.CodedBuilder codedBuilderIsEnabledMessageCompanion = ByteString.IsEnabledMessageCompanion(WakelockPlusApiCompanionExternalSyntheticLambda0());
            ColorUtils(codedBuilderIsEnabledMessageCompanion.ColorUtilsCompanion);
            if (codedBuilderIsEnabledMessageCompanion.ColorUtilsCompanion.ToggleMessageCompanion() == 0) {
                return new ByteString.LiteralByteString(codedBuilderIsEnabledMessageCompanion.FlutterError);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(ColorUtils("ByteString"), e);
        }
    }

    public void IsEnabledMessageCompanion(OutputStream outputStream) throws IOException {
        CodedOutputStream codedOutputStreamIsEnabledMessageCompanion = CodedOutputStream.IsEnabledMessageCompanion(outputStream, CodedOutputStream.WakelockPlusApiCompanion(WakelockPlusApiCompanionExternalSyntheticLambda0()));
        ColorUtils(codedOutputStreamIsEnabledMessageCompanion);
        codedOutputStreamIsEnabledMessageCompanion.Messages_gKt();
    }

    int ToggleMessage() {
        throw new UnsupportedOperationException();
    }

    void ColorUtilsCompanion(int i) {
        throw new UnsupportedOperationException();
    }

    int ColorUtilsCompanion(Schema schema) {
        int iToggleMessage = ToggleMessage();
        if (iToggleMessage != -1) {
            return iToggleMessage;
        }
        int iFlutterError = schema.FlutterError(this);
        ColorUtilsCompanion(iFlutterError);
        return iFlutterError;
    }

    UninitializedMessageException ToggleMessageCompanion() {
        return new UninitializedMessageException();
    }

    private String ColorUtils(String str) {
        StringBuilder sb = new StringBuilder("Serializing ");
        sb.append(getClass().getName());
        sb.append(" to a ");
        sb.append(str);
        sb.append(" threw an IOException (should never happen).");
        return sb.toString();
    }

    public static <T> void IsEnabledMessageCompanion(Iterable<T> iterable, List<? super T> list) {
        Builder.ColorUtils(iterable, list);
    }

    public static abstract class Builder<MessageType extends AbstractMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> implements MessageLite.Builder {
        @Override // 
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public abstract BuilderType clone();

        public abstract BuilderType FlutterError(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException;

        protected abstract BuilderType IsEnabledMessageCompanion(MessageType messagetype);

        public BuilderType ColorUtilsCompanion(CodedInputStream codedInputStream) throws IOException {
            return (BuilderType) FlutterError(codedInputStream, ExtensionRegistryLite.IsEnabledMessage());
        }

        @Override // androidx.datastore.preferences.protobuf.MessageLite.Builder
        /* JADX INFO: renamed from: FlutterError */
        public BuilderType IsEnabledMessageCompanion(byte[] bArr) throws InvalidProtocolBufferException {
            return (BuilderType) IsEnabledMessageCompanion(bArr, 0, bArr.length);
        }

        public BuilderType IsEnabledMessageCompanion(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            try {
                CodedInputStream codedInputStreamColorUtils = CodedInputStream.ColorUtils(bArr, i, i2);
                ColorUtilsCompanion(codedInputStreamColorUtils);
                codedInputStreamColorUtils.IsEnabledMessage(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(ColorUtils("byte array"), e2);
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        static final class LimitedInputStream extends FilterInputStream {
            private int FlutterError;

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int available() throws IOException {
                return Math.min(super.available(), this.FlutterError);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read() throws IOException {
                if (this.FlutterError <= 0) {
                    return -1;
                }
                int i = super.read();
                if (i >= 0) {
                    this.FlutterError--;
                }
                return i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) throws IOException {
                int i3 = this.FlutterError;
                if (i3 <= 0) {
                    return -1;
                }
                int i4 = super.read(bArr, i, Math.min(i2, i3));
                if (i4 >= 0) {
                    this.FlutterError -= i4;
                }
                return i4;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final long skip(long j) throws IOException {
                long jSkip = super.skip(Math.min(j, this.FlutterError));
                if (jSkip >= 0) {
                    this.FlutterError = (int) (((long) this.FlutterError) - jSkip);
                }
                return jSkip;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.MessageLite.Builder
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public BuilderType IsEnabledMessage(MessageLite messageLite) {
            if (!WakelockPlusApiCompanionExternalSyntheticLambda1().getClass().isInstance(messageLite)) {
                throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
            }
            return (BuilderType) IsEnabledMessageCompanion((AbstractMessageLite) messageLite);
        }

        private String ColorUtils(String str) {
            StringBuilder sb = new StringBuilder("Reading ");
            sb.append(getClass().getName());
            sb.append(" from a ");
            sb.append(str);
            sb.append(" threw an IOException (should never happen).");
            return sb.toString();
        }

        private static <T> void IsEnabledMessage(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t : iterable) {
                if (t == null) {
                    StringBuilder sb = new StringBuilder("Element at index ");
                    sb.append(list.size() - size);
                    sb.append(" is null.");
                    String string = sb.toString();
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(string);
                }
                list.add(t);
            }
        }

        protected static UninitializedMessageException IsEnabledMessageCompanion(MessageLite messageLite) {
            return new UninitializedMessageException();
        }

        protected static <T> void ColorUtils(Iterable<T> iterable, List<? super T> list) {
            Internal.IsEnabledMessage(iterable);
            if (iterable instanceof LazyStringList) {
                List<?> listIsEnabledMessage = ((LazyStringList) iterable).IsEnabledMessage();
                LazyStringList lazyStringList = (LazyStringList) list;
                int size = list.size();
                for (Object obj : listIsEnabledMessage) {
                    if (obj == null) {
                        StringBuilder sb = new StringBuilder("Element at index ");
                        sb.append(lazyStringList.size() - size);
                        sb.append(" is null.");
                        String string = sb.toString();
                        for (int size2 = lazyStringList.size() - 1; size2 >= size; size2--) {
                            lazyStringList.remove(size2);
                        }
                        throw new NullPointerException(string);
                    }
                    if (obj instanceof ByteString) {
                        lazyStringList.FlutterError((ByteString) obj);
                    } else {
                        lazyStringList.add((String) obj);
                    }
                }
                return;
            }
            if (iterable instanceof PrimitiveNonBoxingCollection) {
                list.addAll((Collection) iterable);
            } else {
                IsEnabledMessage(iterable, list);
            }
        }
    }
}
