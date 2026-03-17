package io.grpc.protobuf.lite;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import io.grpc.KnownLength;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ProtoLiteUtils {
    static volatile ExtensionRegistryLite ColorUtilsCompanion = ExtensionRegistryLite.getEmptyRegistry();

    public static <T extends MessageLite> MethodDescriptor.Marshaller<T> IsEnabledMessage(T t) {
        return new MessageMarshaller(t);
    }

    static long ColorUtils(InputStream inputStream, OutputStream outputStream) throws IOException {
        Preconditions.checkNotNull(inputStream, "inputStream cannot be null!");
        Preconditions.checkNotNull(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += (long) i;
        }
    }

    private ProtoLiteUtils() {
    }

    static final class MessageMarshaller<T extends MessageLite> implements MethodDescriptor.PrototypeMarshaller<T> {
        private static final ThreadLocal<Reference<byte[]>> ColorUtils = new ThreadLocal<>();
        private final Parser<T> ColorUtilsCompanion;
        private final T IsEnabledMessageCompanion;

        @Override // io.grpc.MethodDescriptor.Marshaller
        public final /* synthetic */ InputStream FlutterError(Object obj) {
            return new ProtoInputStream((MessageLite) obj, this.ColorUtilsCompanion);
        }

        MessageMarshaller(T t) {
            this.IsEnabledMessageCompanion = t;
            this.ColorUtilsCompanion = (Parser<T>) t.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // io.grpc.MethodDescriptor.Marshaller
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public T ColorUtils(InputStream inputStream) {
            byte[] bArr;
            CodedInputStream codedInputStreamNewInstance;
            if ((inputStream instanceof ProtoInputStream) && ((ProtoInputStream) inputStream).ColorUtils == this.ColorUtilsCompanion) {
                try {
                    T t = (T) ((ProtoInputStream) inputStream).IsEnabledMessageCompanion;
                    if (t != null) {
                        return t;
                    }
                    throw new IllegalStateException("message not available");
                } catch (IllegalStateException unused) {
                }
            }
            if (inputStream instanceof KnownLength) {
                try {
                    int iAvailable = inputStream.available();
                    if (iAvailable <= 0 || iAvailable > 4194304) {
                        if (iAvailable == 0) {
                            return this.IsEnabledMessageCompanion;
                        }
                        codedInputStreamNewInstance = null;
                    } else {
                        ThreadLocal<Reference<byte[]>> threadLocal = ColorUtils;
                        Reference<byte[]> reference = threadLocal.get();
                        if (reference == null || (bArr = reference.get()) == null || bArr.length < iAvailable) {
                            bArr = new byte[iAvailable];
                            threadLocal.set(new WeakReference(bArr));
                        }
                        int i = iAvailable;
                        while (i > 0) {
                            int i2 = inputStream.read(bArr, iAvailable - i, i);
                            if (i2 == -1) {
                                break;
                            }
                            i -= i2;
                        }
                        if (i != 0) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("size inaccurate: ");
                            sb.append(iAvailable);
                            sb.append(" != ");
                            sb.append(iAvailable - i);
                            throw new RuntimeException(sb.toString());
                        }
                        codedInputStreamNewInstance = CodedInputStream.newInstance(bArr, 0, iAvailable);
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else {
                codedInputStreamNewInstance = null;
            }
            if (codedInputStreamNewInstance == null) {
                codedInputStreamNewInstance = CodedInputStream.newInstance(inputStream);
            }
            codedInputStreamNewInstance.setSizeLimit(Integer.MAX_VALUE);
            try {
                return (T) IsEnabledMessageCompanion(codedInputStreamNewInstance);
            } catch (InvalidProtocolBufferException e2) {
                Status status = Status.WakelockPlusApi;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "Invalid protobuf byte sequence")) {
                    status = new Status(status.ICustomTabsCallbackStub, "Invalid protobuf byte sequence", status.ICustomTabsCallback);
                }
                if (!Objects.equal(status.ICustomTabsCallback, e2)) {
                    status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, e2);
                }
                throw new StatusRuntimeException(status);
            }
        }

        private T IsEnabledMessageCompanion(CodedInputStream codedInputStream) throws InvalidProtocolBufferException {
            T from = this.ColorUtilsCompanion.parseFrom(codedInputStream, ProtoLiteUtils.ColorUtilsCompanion);
            try {
                codedInputStream.checkLastTagWas(0);
                return from;
            } catch (InvalidProtocolBufferException e) {
                e.setUnfinishedMessage(from);
                throw e;
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class MetadataMarshaller<T extends MessageLite> implements Metadata.BinaryMarshaller<T> {
        private final T FlutterError;

        @Override // io.grpc.Metadata.BinaryMarshaller
        public final /* synthetic */ byte[] ColorUtilsCompanion(Object obj) {
            return ((MessageLite) obj).toByteArray();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // io.grpc.Metadata.BinaryMarshaller
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public T IsEnabledMessageCompanion(byte[] bArr) {
            try {
                return (T) this.FlutterError.getParserForType().parseFrom(bArr, ProtoLiteUtils.ColorUtilsCompanion);
            } catch (InvalidProtocolBufferException e) {
                throw new IllegalArgumentException(e);
            }
        }
    }
}
