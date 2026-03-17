package androidx.content.preferences.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ByteString implements Iterable<Byte>, Serializable {
    public static final ByteString ColorUtils = new LiteralByteString(Internal.ColorUtils);
    private static final ByteArrayCopier ColorUtilsCompanion;
    private static final Comparator<ByteString> IsEnabledMessage;
    private int IsEnabledMessageCompanion = 0;

    interface ByteArrayCopier {
        byte[] FlutterError(byte[] bArr, int i, int i2);
    }

    public interface ByteIterator extends Iterator<Byte> {
        byte IsEnabledMessageCompanion();
    }

    static /* synthetic */ int IsEnabledMessageCompanion(byte b) {
        return b & 255;
    }

    protected abstract String ColorUtils(Charset charset);

    public abstract ByteBuffer ColorUtils();

    protected abstract void ColorUtilsCompanion(byte[] bArr, int i, int i2, int i3);

    public abstract boolean ColorUtilsCompanion();

    public abstract byte FlutterError(int i);

    protected abstract int FlutterError(int i, int i2, int i3);

    public abstract CodedInputStream FlutterError();

    abstract void FlutterError(ByteOutput byteOutput) throws IOException;

    abstract byte IsEnabledMessage(int i);

    public abstract ByteString IsEnabledMessage(int i, int i2);

    abstract void IsEnabledMessage(ByteOutput byteOutput) throws IOException;

    protected abstract int IsEnabledMessageCompanion();

    protected abstract int IsEnabledMessageCompanion(int i, int i2, int i3);

    public abstract int Messages_gKt();

    static {
        byte b = 0;
        ColorUtilsCompanion = Android.ColorUtilsCompanion() ? new SystemByteArrayCopier(b) : new ArraysByteArrayCopier(b);
        IsEnabledMessage = new Comparator<ByteString>() { // from class: androidx.datastore.preferences.protobuf.ByteString.2
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(ByteString byteString, ByteString byteString2) {
                ByteString byteString3 = byteString;
                ByteString byteString4 = byteString2;
                ByteIterator it = byteString3.iterator();
                ByteIterator it2 = byteString4.iterator();
                while (it.hasNext() && it2.hasNext()) {
                    int iCompare = Integer.compare(ByteString.IsEnabledMessageCompanion(it.IsEnabledMessageCompanion()), ByteString.IsEnabledMessageCompanion(it2.IsEnabledMessageCompanion()));
                    if (iCompare != 0) {
                        return iCompare;
                    }
                }
                return Integer.compare(byteString3.Messages_gKt(), byteString4.Messages_gKt());
            }
        };
    }

    static final class SystemByteArrayCopier implements ByteArrayCopier {
        private SystemByteArrayCopier() {
        }

        /* synthetic */ SystemByteArrayCopier(byte b) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.ByteArrayCopier
        public final byte[] FlutterError(byte[] bArr, int i, int i2) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return bArr2;
        }
    }

    static final class ArraysByteArrayCopier implements ByteArrayCopier {
        private ArraysByteArrayCopier() {
        }

        /* synthetic */ ArraysByteArrayCopier(byte b) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.ByteArrayCopier
        public final byte[] FlutterError(byte[] bArr, int i, int i2) {
            return Arrays.copyOfRange(bArr, i, i2 + i);
        }
    }

    ByteString() {
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public ByteIterator iterator() {
        return new AbstractByteIterator() { // from class: androidx.datastore.preferences.protobuf.ByteString.1
            private int IsEnabledMessage = 0;
            private final int IsEnabledMessageCompanion;

            {
                this.IsEnabledMessageCompanion = ByteString.this.Messages_gKt();
            }

            @Override // androidx.datastore.preferences.protobuf.ByteString.ByteIterator
            public final byte IsEnabledMessageCompanion() {
                int i = this.IsEnabledMessage;
                if (i >= this.IsEnabledMessageCompanion) {
                    throw new NoSuchElementException();
                }
                this.IsEnabledMessage = i + 1;
                return ByteString.this.IsEnabledMessage(i);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.IsEnabledMessage < this.IsEnabledMessageCompanion;
            }
        };
    }

    static abstract class AbstractByteIterator implements ByteIterator {
        AbstractByteIterator() {
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public /* synthetic */ Byte next() {
            return Byte.valueOf(IsEnabledMessageCompanion());
        }
    }

    public static ByteString FlutterError(byte[] bArr, int i, int i2) {
        ColorUtils(i, i + i2, bArr.length);
        return new LiteralByteString(ColorUtilsCompanion.FlutterError(bArr, i, i2));
    }

    public static ByteString FlutterError(byte[] bArr) {
        int length = bArr.length;
        ColorUtils(0, length, bArr.length);
        return new LiteralByteString(ColorUtilsCompanion.FlutterError(bArr, 0, length));
    }

    static ByteString ColorUtilsCompanion(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new BoundedByteString(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
        }
        return new NioByteString(byteBuffer);
    }

    static ByteString IsEnabledMessage(byte[] bArr) {
        return new LiteralByteString(bArr);
    }

    static ByteString IsEnabledMessage(byte[] bArr, int i, int i2) {
        return new BoundedByteString(bArr, i, i2);
    }

    public static ByteString ColorUtilsCompanion(String str) {
        return new LiteralByteString(str.getBytes(Internal.IsEnabledMessage));
    }

    @Deprecated
    public final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2, int i3) {
        ColorUtils(i, i + i3, Messages_gKt());
        ColorUtils(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            ColorUtilsCompanion(bArr, i, i2, i3);
        }
    }

    public final byte[] WakelockPlusApiCompanion() {
        int iMessages_gKt = Messages_gKt();
        if (iMessages_gKt == 0) {
            return Internal.ColorUtils;
        }
        byte[] bArr = new byte[iMessages_gKt];
        ColorUtilsCompanion(bArr, 0, 0, iMessages_gKt);
        return bArr;
    }

    public final String WakelockPlusApi() {
        return Messages_gKt() == 0 ? "" : ColorUtils(Internal.IsEnabledMessage);
    }

    static abstract class LeafByteString extends ByteString {
        abstract boolean FlutterError(ByteString byteString, int i, int i2);

        @Override // androidx.content.preferences.protobuf.ByteString
        protected final int IsEnabledMessageCompanion() {
            return 0;
        }

        LeafByteString() {
        }

        @Override // androidx.content.preferences.protobuf.ByteString, java.lang.Iterable
        public /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        final void IsEnabledMessage(ByteOutput byteOutput) throws IOException {
            FlutterError(byteOutput);
        }
    }

    public final int hashCode() {
        int iIsEnabledMessageCompanion = this.IsEnabledMessageCompanion;
        if (iIsEnabledMessageCompanion == 0) {
            int iMessages_gKt = Messages_gKt();
            iIsEnabledMessageCompanion = IsEnabledMessageCompanion(iMessages_gKt, 0, iMessages_gKt);
            if (iIsEnabledMessageCompanion == 0) {
                iIsEnabledMessageCompanion = 1;
            }
            this.IsEnabledMessageCompanion = iIsEnabledMessageCompanion;
        }
        return iIsEnabledMessageCompanion;
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Output extends OutputStream {
        private static final byte[] ColorUtils = new byte[0];
        private byte[] ColorUtilsCompanion;
        private final ArrayList<ByteString> FlutterError;
        private int IsEnabledMessage;
        private int IsEnabledMessageCompanion;
        private final int Messages_gKt;

        @Override // java.io.OutputStream
        public final void write(int i) {
            synchronized (this) {
                if (this.IsEnabledMessage == this.ColorUtilsCompanion.length) {
                    ColorUtils(1);
                }
                byte[] bArr = this.ColorUtilsCompanion;
                int i2 = this.IsEnabledMessage;
                this.IsEnabledMessage = i2 + 1;
                bArr[i2] = (byte) i;
            }
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) {
            synchronized (this) {
                byte[] bArr2 = this.ColorUtilsCompanion;
                int length = bArr2.length;
                int i3 = this.IsEnabledMessage;
                if (i2 <= length - i3) {
                    System.arraycopy(bArr, i, bArr2, i3, i2);
                    this.IsEnabledMessage += i2;
                } else {
                    int length2 = bArr2.length - i3;
                    System.arraycopy(bArr, i, bArr2, i3, length2);
                    int i4 = i2 - length2;
                    ColorUtils(i4);
                    System.arraycopy(bArr, i + length2, this.ColorUtilsCompanion, 0, i4);
                    this.IsEnabledMessage = i4;
                }
            }
        }

        private int IsEnabledMessageCompanion() {
            int i;
            int i2;
            synchronized (this) {
                i = this.IsEnabledMessageCompanion;
                i2 = this.IsEnabledMessage;
            }
            return i + i2;
        }

        public final String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(IsEnabledMessageCompanion()));
        }

        private void ColorUtils(int i) {
            this.FlutterError.add(new LiteralByteString(this.ColorUtilsCompanion));
            int length = this.IsEnabledMessageCompanion + this.ColorUtilsCompanion.length;
            this.IsEnabledMessageCompanion = length;
            this.ColorUtilsCompanion = new byte[Math.max(this.Messages_gKt, Math.max(i, length >>> 1))];
            this.IsEnabledMessage = 0;
        }
    }

    static CodedBuilder IsEnabledMessageCompanion(int i) {
        return new CodedBuilder(i, (byte) 0);
    }

    static final class CodedBuilder {
        final CodedOutputStream ColorUtilsCompanion;
        final byte[] FlutterError;

        /* synthetic */ CodedBuilder(int i, byte b) {
            this(i);
        }

        private CodedBuilder(int i) {
            byte[] bArr = new byte[i];
            this.FlutterError = bArr;
            this.ColorUtilsCompanion = CodedOutputStream.IsEnabledMessage(bArr);
        }
    }

    static void IsEnabledMessageCompanion(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                StringBuilder sb = new StringBuilder("Index < 0: ");
                sb.append(i);
                throw new ArrayIndexOutOfBoundsException(sb.toString());
            }
            StringBuilder sb2 = new StringBuilder("Index > length: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
    }

    static int ColorUtils(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(Messages_gKt()));
    }

    static class LiteralByteString extends LeafByteString {
        protected final byte[] IsEnabledMessage;

        protected int ToggleMessageCompanion() {
            return 0;
        }

        LiteralByteString(byte[] bArr) {
            this.IsEnabledMessage = bArr;
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        public byte FlutterError(int i) {
            return this.IsEnabledMessage[i];
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        byte IsEnabledMessage(int i) {
            return this.IsEnabledMessage[i];
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        public int Messages_gKt() {
            return this.IsEnabledMessage.length;
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        public final ByteString IsEnabledMessage(int i, int i2) {
            int iColorUtils = ColorUtils(i, i2, Messages_gKt());
            if (iColorUtils == 0) {
                return ByteString.ColorUtils;
            }
            return new BoundedByteString(this.IsEnabledMessage, ToggleMessageCompanion() + i, iColorUtils);
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        protected void ColorUtilsCompanion(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.IsEnabledMessage, i, bArr, i2, i3);
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        public final ByteBuffer ColorUtils() {
            return ByteBuffer.wrap(this.IsEnabledMessage, ToggleMessageCompanion(), Messages_gKt()).asReadOnlyBuffer();
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        final void FlutterError(ByteOutput byteOutput) throws IOException {
            byteOutput.ColorUtilsCompanion(this.IsEnabledMessage, ToggleMessageCompanion(), Messages_gKt());
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        protected final String ColorUtils(Charset charset) {
            return new String(this.IsEnabledMessage, ToggleMessageCompanion(), Messages_gKt(), charset);
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        public final boolean ColorUtilsCompanion() {
            int iToggleMessageCompanion = ToggleMessageCompanion();
            return Utf8.IsEnabledMessageCompanion(this.IsEnabledMessage, iToggleMessageCompanion, Messages_gKt() + iToggleMessageCompanion);
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        protected final int FlutterError(int i, int i2, int i3) {
            int iToggleMessageCompanion = ToggleMessageCompanion() + i2;
            return Utf8.IsEnabledMessageCompanion(i, this.IsEnabledMessage, iToggleMessageCompanion, i3 + iToggleMessageCompanion);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString) || Messages_gKt() != ((ByteString) obj).Messages_gKt()) {
                return false;
            }
            if (Messages_gKt() == 0) {
                return true;
            }
            if (obj instanceof LiteralByteString) {
                LiteralByteString literalByteString = (LiteralByteString) obj;
                int iToggleMessage = ToggleMessage();
                int iToggleMessage2 = literalByteString.ToggleMessage();
                if (iToggleMessage == 0 || iToggleMessage2 == 0 || iToggleMessage == iToggleMessage2) {
                    return FlutterError(literalByteString, 0, Messages_gKt());
                }
                return false;
            }
            return obj.equals(this);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LeafByteString
        final boolean FlutterError(ByteString byteString, int i, int i2) {
            if (i2 > byteString.Messages_gKt()) {
                StringBuilder sb = new StringBuilder("Length too large: ");
                sb.append(i2);
                sb.append(Messages_gKt());
                throw new IllegalArgumentException(sb.toString());
            }
            int i3 = i + i2;
            if (i3 > byteString.Messages_gKt()) {
                StringBuilder sb2 = new StringBuilder("Ran off end of other: ");
                sb2.append(i);
                sb2.append(", ");
                sb2.append(i2);
                sb2.append(", ");
                sb2.append(byteString.Messages_gKt());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (byteString instanceof LiteralByteString) {
                LiteralByteString literalByteString = (LiteralByteString) byteString;
                byte[] bArr = this.IsEnabledMessage;
                byte[] bArr2 = literalByteString.IsEnabledMessage;
                int iToggleMessageCompanion = ToggleMessageCompanion();
                int iToggleMessageCompanion2 = ToggleMessageCompanion();
                int iToggleMessageCompanion3 = literalByteString.ToggleMessageCompanion() + i;
                while (iToggleMessageCompanion2 < iToggleMessageCompanion + i2) {
                    if (bArr[iToggleMessageCompanion2] != bArr2[iToggleMessageCompanion3]) {
                        return false;
                    }
                    iToggleMessageCompanion2++;
                    iToggleMessageCompanion3++;
                }
                return true;
            }
            return byteString.IsEnabledMessage(i, i3).equals(IsEnabledMessage(0, i2));
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        protected final int IsEnabledMessageCompanion(int i, int i2, int i3) {
            return Internal.IsEnabledMessage(i, this.IsEnabledMessage, ToggleMessageCompanion() + i2, i3);
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        public final CodedInputStream FlutterError() {
            return CodedInputStream.FlutterError(this.IsEnabledMessage, ToggleMessageCompanion(), Messages_gKt(), true);
        }
    }

    static final class BoundedByteString extends LiteralByteString {
        private final int ColorUtilsCompanion;
        private final int FlutterError;

        BoundedByteString(byte[] bArr, int i, int i2) {
            super(bArr);
            ColorUtils(i, i + i2, bArr.length);
            this.ColorUtilsCompanion = i;
            this.FlutterError = i2;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.content.preferences.protobuf.ByteString
        final byte IsEnabledMessage(int i) {
            return this.IsEnabledMessage[this.ColorUtilsCompanion + i];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.content.preferences.protobuf.ByteString
        protected final void ColorUtilsCompanion(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.IsEnabledMessage, this.ColorUtilsCompanion + i, bArr, i2, i3);
        }

        final Object writeReplace() {
            return new LiteralByteString(WakelockPlusApiCompanion());
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.content.preferences.protobuf.ByteString
        public final byte FlutterError(int i) {
            IsEnabledMessageCompanion(i, this.FlutterError);
            return this.IsEnabledMessage[this.ColorUtilsCompanion + i];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.content.preferences.protobuf.ByteString
        public final int Messages_gKt() {
            return this.FlutterError;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString
        protected final int ToggleMessageCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    protected final int ToggleMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
