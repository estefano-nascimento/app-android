package io.grpc;

import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.io.BaseEncoding;
import com.google.common.io.ByteStreams;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class Metadata {
    public int FlutterError;
    public Object[] IsEnabledMessageCompanion;
    private static final Logger ToggleMessage = Logger.getLogger(Metadata.class.getName());
    public static final BinaryMarshaller<byte[]> IsEnabledMessage = new BinaryMarshaller<byte[]>() { // from class: io.grpc.Metadata.1
        @Override // io.grpc.Metadata.BinaryMarshaller
        public final /* bridge */ /* synthetic */ byte[] IsEnabledMessageCompanion(byte[] bArr) {
            return bArr;
        }

        @Override // io.grpc.Metadata.BinaryMarshaller
        public final /* bridge */ /* synthetic */ byte[] ColorUtilsCompanion(byte[] bArr) {
            return bArr;
        }
    };
    public static final AsciiMarshaller<String> ColorUtilsCompanion = new AsciiMarshaller<String>() { // from class: io.grpc.Metadata.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.grpc.Metadata.AsciiMarshaller
        public final /* bridge */ /* synthetic */ String IsEnabledMessageCompanion(String str) {
            return str;
        }

        @Override // io.grpc.Metadata.AsciiMarshaller
        public final /* bridge */ /* synthetic */ String IsEnabledMessageCompanion(String str) {
            return str;
        }
    };
    static final BaseEncoding ColorUtils = BaseEncoding.base64().omitPadding();

    public interface AsciiMarshaller<T> {
        T IsEnabledMessageCompanion(String str);

        String IsEnabledMessageCompanion(T t);
    }

    public interface BinaryMarshaller<T> {
        byte[] ColorUtilsCompanion(T t);

        T IsEnabledMessageCompanion(byte[] bArr);
    }

    public interface BinaryStreamMarshaller<T> {
        InputStream ColorUtils();

        T FlutterError();
    }

    interface TrustedAsciiMarshaller<T> {
        T IsEnabledMessage(byte[] bArr);

        byte[] IsEnabledMessage(T t);
    }

    static /* synthetic */ byte[] IsEnabledMessage(Metadata metadata, int i) {
        return (byte[]) metadata.IsEnabledMessageCompanion[i * 2];
    }

    Metadata(byte[]... bArr) {
        this(bArr.length / 2, bArr);
    }

    private Metadata(int i, byte[]... bArr) {
        this(i, (Object[]) bArr);
    }

    private Metadata(int i, Object[] objArr) {
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = objArr;
    }

    private void FlutterError(int i, Object obj) {
        Object[] objArr = this.IsEnabledMessageCompanion;
        if (objArr instanceof byte[][]) {
            ColorUtils(objArr != null ? objArr.length : 0);
        }
        this.IsEnabledMessageCompanion[(i * 2) + 1] = obj;
    }

    private byte[] IsEnabledMessage(int i) {
        Object obj = this.IsEnabledMessageCompanion[(i * 2) + 1];
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        return ((LazyValue) obj).ColorUtils();
    }

    private <T> T ColorUtils(int i, Key<T> key) {
        Object obj = this.IsEnabledMessageCompanion[(i * 2) + 1];
        if (obj instanceof byte[]) {
            return key.ColorUtilsCompanion((byte[]) obj);
        }
        return (T) ((LazyValue) obj).ColorUtils(key);
    }

    public Metadata() {
    }

    /* JADX INFO: loaded from: classes10.dex */
    final class IterableAt<T> implements Iterable<T> {
        private int ColorUtils;
        private final Key<T> IsEnabledMessage;
        final /* synthetic */ Metadata IsEnabledMessageCompanion;

        @Override // java.lang.Iterable
        public final Iterator<T> iterator() {
            return new Iterator<T>() { // from class: io.grpc.Metadata.IterableAt.1
                private boolean ColorUtilsCompanion = true;
                private int IsEnabledMessage;

                {
                    this.IsEnabledMessage = IterableAt.this.ColorUtils;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.ColorUtilsCompanion) {
                        return true;
                    }
                    while (this.IsEnabledMessage < IterableAt.this.IsEnabledMessageCompanion.FlutterError) {
                        Metadata metadata = IterableAt.this.IsEnabledMessageCompanion;
                        if (Arrays.equals(IterableAt.this.IsEnabledMessage.IsEnabledMessageCompanion, Metadata.IsEnabledMessage(IterableAt.this.IsEnabledMessageCompanion, this.IsEnabledMessage))) {
                            this.ColorUtilsCompanion = true;
                            return true;
                        }
                        this.IsEnabledMessage++;
                    }
                    return false;
                }

                @Override // java.util.Iterator
                public T next() {
                    if (hasNext()) {
                        this.ColorUtilsCompanion = false;
                        Metadata metadata = IterableAt.this.IsEnabledMessageCompanion;
                        int i = this.IsEnabledMessage;
                        this.IsEnabledMessage = i + 1;
                        return (T) Metadata.ColorUtils(metadata, i, IterableAt.this.IsEnabledMessage);
                    }
                    throw new NoSuchElementException();
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException();
                }
            };
        }
    }

    public final <T> void FlutterError(Key<T> key, T t) {
        Preconditions.checkNotNull(key, Constants.KEY);
        Preconditions.checkNotNull(t, "value");
        FlutterError();
        this.IsEnabledMessageCompanion[this.FlutterError * 2] = key.IsEnabledMessageCompanion;
        if (key.ColorUtils()) {
            FlutterError(this.FlutterError, LazyValue.IsEnabledMessage(key, t));
        } else {
            this.IsEnabledMessageCompanion[(this.FlutterError * 2) + 1] = key.ColorUtils(t);
        }
        this.FlutterError++;
    }

    private void ColorUtils(int i) {
        Object[] objArr = new Object[i];
        int i2 = this.FlutterError;
        if (i2 != 0) {
            System.arraycopy(this.IsEnabledMessageCompanion, 0, objArr, 0, i2 * 2);
        }
        this.IsEnabledMessageCompanion = objArr;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i = 0; i < this.FlutterError; i++) {
            if (i != 0) {
                sb.append(',');
            }
            String str = new String((byte[]) this.IsEnabledMessageCompanion[i * 2], Charsets.US_ASCII);
            sb.append(str);
            sb.append('=');
            if (str.endsWith("-bin")) {
                sb.append(ColorUtils.encode(IsEnabledMessage(i)));
            } else {
                sb.append(new String(IsEnabledMessage(i), Charsets.US_ASCII));
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static boolean FlutterError(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    public static abstract class Key<T> {
        private static final BitSet IsEnabledMessage;
        public final String ColorUtils;
        private final String ColorUtilsCompanion;
        final Object FlutterError;
        public final byte[] IsEnabledMessageCompanion;

        boolean ColorUtils() {
            return false;
        }

        abstract byte[] ColorUtils(T t);

        abstract T ColorUtilsCompanion(byte[] bArr);

        /* synthetic */ Key(String str, boolean z, Object obj, byte b) {
            this(str, z, obj);
        }

        static <T> Key<T> ColorUtilsCompanion(String str, boolean z, TrustedAsciiMarshaller<T> trustedAsciiMarshaller) {
            return new TrustedAsciiKey(str, z, trustedAsciiMarshaller, (byte) 0);
        }

        private Key(String str, boolean z, Object obj) {
            String str2 = (String) Preconditions.checkNotNull(str, "name");
            this.ColorUtilsCompanion = str2;
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            Preconditions.checkNotNull(lowerCase, "name");
            Preconditions.checkArgument(!lowerCase.isEmpty(), "token must have at least 1 tchar");
            if (lowerCase.equals("connection")) {
                Metadata.ToggleMessage.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
            }
            for (int i = 0; i < lowerCase.length(); i++) {
                char cCharAt = lowerCase.charAt(i);
                if (!z || cCharAt != ':' || i != 0) {
                    Preconditions.checkArgument(IsEnabledMessage.get(cCharAt), "Invalid character '%s' in key name '%s'", cCharAt, (Object) lowerCase);
                }
            }
            this.ColorUtils = lowerCase;
            this.IsEnabledMessageCompanion = lowerCase.getBytes(Charsets.US_ASCII);
            this.FlutterError = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.ColorUtils.equals(((Key) obj).ColorUtils);
        }

        public final int hashCode() {
            return this.ColorUtils.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Key{name='");
            sb.append(this.ColorUtils);
            sb.append("'}");
            return sb.toString();
        }

        static {
            BitSet bitSet = new BitSet(127);
            bitSet.set(45);
            bitSet.set(95);
            bitSet.set(46);
            for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
                bitSet.set(c);
            }
            for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
                bitSet.set(c2);
            }
            IsEnabledMessage = bitSet;
        }

        public static <T> Key<T> ColorUtilsCompanion(String str, AsciiMarshaller<T> asciiMarshaller) {
            return new AsciiKey(str, false, asciiMarshaller, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class BinaryKey<T> extends Key<T> {
        private final BinaryMarshaller<T> ColorUtilsCompanion;

        @Override // io.grpc.Metadata.Key
        final byte[] ColorUtils(T t) {
            return this.ColorUtilsCompanion.ColorUtilsCompanion(t);
        }

        @Override // io.grpc.Metadata.Key
        final T ColorUtilsCompanion(byte[] bArr) {
            return this.ColorUtilsCompanion.IsEnabledMessageCompanion(bArr);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class LazyStreamBinaryKey<T> extends Key<T> {
        private final BinaryStreamMarshaller<T> IsEnabledMessage;

        @Override // io.grpc.Metadata.Key
        final boolean ColorUtils() {
            return true;
        }

        @Override // io.grpc.Metadata.Key
        final byte[] ColorUtils(T t) {
            return Metadata.ColorUtils(this.IsEnabledMessage.ColorUtils());
        }

        @Override // io.grpc.Metadata.Key
        final T ColorUtilsCompanion(byte[] bArr) {
            BinaryStreamMarshaller<T> binaryStreamMarshaller = this.IsEnabledMessage;
            new ByteArrayInputStream(bArr);
            return binaryStreamMarshaller.FlutterError();
        }
    }

    static final class LazyValue<T> {
        private volatile byte[] FlutterError;
        private final T IsEnabledMessage;
        private final BinaryStreamMarshaller<T> IsEnabledMessageCompanion;

        static <T> LazyValue<T> IsEnabledMessage(Key<T> key, T t) {
            return new LazyValue<>((BinaryStreamMarshaller) Preconditions.checkNotNull((BinaryStreamMarshaller) (BinaryStreamMarshaller.class.isInstance(key.FlutterError) ? BinaryStreamMarshaller.class.cast(key.FlutterError) : null)), t);
        }

        private LazyValue(BinaryStreamMarshaller<T> binaryStreamMarshaller, T t) {
            this.IsEnabledMessageCompanion = binaryStreamMarshaller;
            this.IsEnabledMessage = t;
        }

        final byte[] ColorUtils() {
            if (this.FlutterError == null) {
                synchronized (this) {
                    if (this.FlutterError == null) {
                        this.FlutterError = Metadata.ColorUtils(this.IsEnabledMessageCompanion.ColorUtils());
                    }
                }
            }
            return this.FlutterError;
        }

        final <T2> T2 ColorUtils(Key<T2> key) {
            BinaryStreamMarshaller binaryStreamMarshallerIsEnabledMessage;
            if (key.ColorUtils() && (binaryStreamMarshallerIsEnabledMessage = IsEnabledMessage(key)) != null) {
                return (T2) binaryStreamMarshallerIsEnabledMessage.FlutterError();
            }
            return key.ColorUtilsCompanion(ColorUtils());
        }

        @Nullable
        private static <T> BinaryStreamMarshaller<T> IsEnabledMessage(Key<T> key) {
            return (BinaryStreamMarshaller) (BinaryStreamMarshaller.class.isInstance(key.FlutterError) ? BinaryStreamMarshaller.class.cast(key.FlutterError) : null);
        }
    }

    static class AsciiKey<T> extends Key<T> {
        private final AsciiMarshaller<T> IsEnabledMessage;

        /* synthetic */ AsciiKey(String str, boolean z, AsciiMarshaller asciiMarshaller, byte b) {
            this(str, false, asciiMarshaller);
        }

        private AsciiKey(String str, boolean z, AsciiMarshaller<T> asciiMarshaller) {
            super(str, z, asciiMarshaller, (byte) 0);
            Preconditions.checkArgument(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            this.IsEnabledMessage = (AsciiMarshaller) Preconditions.checkNotNull(asciiMarshaller, "marshaller");
        }

        @Override // io.grpc.Metadata.Key
        final byte[] ColorUtils(T t) {
            return this.IsEnabledMessage.IsEnabledMessageCompanion(t).getBytes(Charsets.US_ASCII);
        }

        @Override // io.grpc.Metadata.Key
        final T ColorUtilsCompanion(byte[] bArr) {
            return this.IsEnabledMessage.IsEnabledMessageCompanion(new String(bArr, Charsets.US_ASCII));
        }
    }

    static final class TrustedAsciiKey<T> extends Key<T> {
        private final TrustedAsciiMarshaller<T> IsEnabledMessage;

        /* synthetic */ TrustedAsciiKey(String str, boolean z, TrustedAsciiMarshaller trustedAsciiMarshaller, byte b) {
            this(str, z, trustedAsciiMarshaller);
        }

        private TrustedAsciiKey(String str, boolean z, TrustedAsciiMarshaller<T> trustedAsciiMarshaller) {
            super(str, z, trustedAsciiMarshaller, (byte) 0);
            Preconditions.checkArgument(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            this.IsEnabledMessage = (TrustedAsciiMarshaller) Preconditions.checkNotNull(trustedAsciiMarshaller, "marshaller");
        }

        @Override // io.grpc.Metadata.Key
        final byte[] ColorUtils(T t) {
            return this.IsEnabledMessage.IsEnabledMessage(t);
        }

        @Override // io.grpc.Metadata.Key
        final T ColorUtilsCompanion(byte[] bArr) {
            return this.IsEnabledMessage.IsEnabledMessage(bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] ColorUtils(InputStream inputStream) {
        try {
            return ByteStreams.toByteArray(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("failure reading serialized stream", e);
        }
    }

    static /* synthetic */ Object ColorUtils(Metadata metadata, int i, Key key) {
        Object obj = metadata.IsEnabledMessageCompanion[(i * 2) + 1];
        if (obj instanceof byte[]) {
            return key.ColorUtilsCompanion((byte[]) obj);
        }
        return ((LazyValue) obj).ColorUtils(key);
    }

    private void FlutterError() {
        int i = this.FlutterError;
        if (i * 2 != 0) {
            int i2 = i * 2;
            Object[] objArr = this.IsEnabledMessageCompanion;
            if (i2 != (objArr != null ? objArr.length : 0)) {
                return;
            }
        }
        ColorUtils(Math.max(i * 4, 8));
    }

    public final <T> void ColorUtils(Key<T> key) {
        if (this.FlutterError == 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = this.FlutterError;
            if (i >= i3) {
                Arrays.fill(this.IsEnabledMessageCompanion, i2 * 2, i3 * 2, (Object) null);
                this.FlutterError = i2;
                return;
            }
            int i4 = i * 2;
            if (!Arrays.equals(key.IsEnabledMessageCompanion, (byte[]) this.IsEnabledMessageCompanion[i4])) {
                Object[] objArr = this.IsEnabledMessageCompanion;
                objArr[i2 * 2] = (byte[]) objArr[i4];
                FlutterError(i2, objArr[i4 + 1]);
                i2++;
            }
            i++;
        }
    }

    @Nullable
    public final <T> T IsEnabledMessage(Key<T> key) {
        for (int i = this.FlutterError - 1; i >= 0; i--) {
            if (Arrays.equals(key.IsEnabledMessageCompanion, (byte[]) this.IsEnabledMessageCompanion[i * 2])) {
                return (T) ColorUtils(i, key);
            }
        }
        return null;
    }

    public final void IsEnabledMessage(Metadata metadata) {
        int i = metadata.FlutterError;
        if (i == 0) {
            return;
        }
        Object[] objArr = this.IsEnabledMessageCompanion;
        int length = objArr != null ? objArr.length : 0;
        int i2 = this.FlutterError;
        int i3 = i2 * 2;
        if (i2 == 0 || length - i3 < i * 2) {
            ColorUtils((i2 * 2) + (i * 2));
        }
        System.arraycopy(metadata.IsEnabledMessageCompanion, 0, this.IsEnabledMessageCompanion, this.FlutterError * 2, metadata.FlutterError * 2);
        this.FlutterError += metadata.FlutterError;
    }
}
