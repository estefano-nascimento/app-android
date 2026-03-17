package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.ByteString;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
final class RopeByteString extends ByteString {
    static final int[] FlutterError = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int ColorUtilsCompanion;
    final int IsEnabledMessage;
    private final ByteString IsEnabledMessageCompanion;
    private final ByteString Messages_gKt;
    private final int ToggleMessage;

    private RopeByteString(ByteString byteString, ByteString byteString2) {
        this.IsEnabledMessageCompanion = byteString;
        this.Messages_gKt = byteString2;
        int iMessages_gKt = byteString.Messages_gKt();
        this.ColorUtilsCompanion = iMessages_gKt;
        this.ToggleMessage = iMessages_gKt + byteString2.Messages_gKt();
        this.IsEnabledMessage = Math.max(byteString.IsEnabledMessageCompanion(), byteString2.IsEnabledMessageCompanion()) + 1;
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final byte FlutterError(int i) {
        IsEnabledMessageCompanion(i, this.ToggleMessage);
        int i2 = this.ColorUtilsCompanion;
        if (i < i2) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage(i);
        }
        return this.Messages_gKt.IsEnabledMessage(i - i2);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    final byte IsEnabledMessage(int i) {
        int i2 = this.ColorUtilsCompanion;
        if (i < i2) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage(i);
        }
        return this.Messages_gKt.IsEnabledMessage(i - i2);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.RopeByteString$1, reason: invalid class name */
    class AnonymousClass1 extends ByteString.AbstractByteIterator {
        ByteString.ByteIterator FlutterError;
        final PieceIterator IsEnabledMessageCompanion;

        AnonymousClass1() {
            ByteString.ByteIterator it;
            PieceIterator pieceIterator = new PieceIterator(RopeByteString.this, (byte) 0);
            this.IsEnabledMessageCompanion = pieceIterator;
            if (pieceIterator.hasNext()) {
                ByteString.LeafByteString leafByteString = pieceIterator.FlutterError;
                if (leafByteString == null) {
                    throw new NoSuchElementException();
                }
                pieceIterator.FlutterError = pieceIterator.ColorUtils();
                it = leafByteString.iterator();
            } else {
                it = null;
            }
            this.FlutterError = it;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.ByteIterator
        public final byte IsEnabledMessageCompanion() {
            ByteString.ByteIterator it;
            ByteString.ByteIterator byteIterator = this.FlutterError;
            if (byteIterator == null) {
                throw new NoSuchElementException();
            }
            byte bIsEnabledMessageCompanion = byteIterator.IsEnabledMessageCompanion();
            if (!this.FlutterError.hasNext()) {
                if (this.IsEnabledMessageCompanion.hasNext()) {
                    PieceIterator pieceIterator = this.IsEnabledMessageCompanion;
                    ByteString.LeafByteString leafByteString = pieceIterator.FlutterError;
                    if (leafByteString == null) {
                        throw new NoSuchElementException();
                    }
                    pieceIterator.FlutterError = pieceIterator.ColorUtils();
                    it = leafByteString.iterator();
                } else {
                    it = null;
                }
                this.FlutterError = it;
            }
            return bIsEnabledMessageCompanion;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.FlutterError != null;
        }
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: IsEnabledMessage */
    public final ByteString.ByteIterator iterator() {
        return new AnonymousClass1();
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final ByteString IsEnabledMessage(int i, int i2) {
        int iColorUtils = ColorUtils(i, i2, this.ToggleMessage);
        if (iColorUtils == 0) {
            return ByteString.ColorUtils;
        }
        if (iColorUtils == this.ToggleMessage) {
            return this;
        }
        int i3 = this.ColorUtilsCompanion;
        if (i2 <= i3) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage(i, i2);
        }
        if (i >= i3) {
            return this.Messages_gKt.IsEnabledMessage(i - i3, i2 - i3);
        }
        ByteString byteString = this.IsEnabledMessageCompanion;
        return new RopeByteString(byteString.IsEnabledMessage(i, byteString.Messages_gKt()), this.Messages_gKt.IsEnabledMessage(0, i2 - this.ColorUtilsCompanion));
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    protected final void ColorUtilsCompanion(byte[] bArr, int i, int i2, int i3) {
        int i4 = this.ColorUtilsCompanion;
        if (i + i3 <= i4) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(bArr, i, i2, i3);
        } else {
            if (i >= i4) {
                this.Messages_gKt.ColorUtilsCompanion(bArr, i - i4, i2, i3);
                return;
            }
            int i5 = i4 - i;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(bArr, i, i2, i5);
            this.Messages_gKt.ColorUtilsCompanion(bArr, 0, i2 + i5, i3 - i5);
        }
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final ByteBuffer ColorUtils() {
        return ByteBuffer.wrap(WakelockPlusApiCompanion()).asReadOnlyBuffer();
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    final void FlutterError(ByteOutput byteOutput) throws IOException {
        this.IsEnabledMessageCompanion.FlutterError(byteOutput);
        this.Messages_gKt.FlutterError(byteOutput);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    final void IsEnabledMessage(ByteOutput byteOutput) throws IOException {
        this.Messages_gKt.IsEnabledMessage(byteOutput);
        this.IsEnabledMessageCompanion.IsEnabledMessage(byteOutput);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    protected final String ColorUtils(Charset charset) {
        return new String(WakelockPlusApiCompanion(), charset);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final boolean ColorUtilsCompanion() {
        int iFlutterError = this.IsEnabledMessageCompanion.FlutterError(0, 0, this.ColorUtilsCompanion);
        ByteString byteString = this.Messages_gKt;
        return byteString.FlutterError(iFlutterError, 0, byteString.Messages_gKt()) == 0;
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    protected final int FlutterError(int i, int i2, int i3) {
        int i4 = this.ColorUtilsCompanion;
        if (i2 + i3 <= i4) {
            return this.IsEnabledMessageCompanion.FlutterError(i, i2, i3);
        }
        if (i2 >= i4) {
            return this.Messages_gKt.FlutterError(i, i2 - i4, i3);
        }
        int i5 = i4 - i2;
        return this.Messages_gKt.FlutterError(this.IsEnabledMessageCompanion.FlutterError(i, i2, i5), 0, i3 - i5);
    }

    public final boolean equals(Object obj) {
        boolean zFlutterError;
        if (obj == this) {
            return true;
        }
        byte b = 0;
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.ToggleMessage != byteString.Messages_gKt()) {
            return false;
        }
        if (this.ToggleMessage == 0) {
            return true;
        }
        int iToggleMessage = ToggleMessage();
        int iToggleMessage2 = byteString.ToggleMessage();
        if (iToggleMessage != 0 && iToggleMessage2 != 0 && iToggleMessage != iToggleMessage2) {
            return false;
        }
        PieceIterator pieceIterator = new PieceIterator(this, b);
        ByteString.LeafByteString next = pieceIterator.next();
        PieceIterator pieceIterator2 = new PieceIterator(byteString, b);
        ByteString.LeafByteString next2 = pieceIterator2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int iMessages_gKt = next.Messages_gKt() - i;
            int iMessages_gKt2 = next2.Messages_gKt() - i2;
            int iMin = Math.min(iMessages_gKt, iMessages_gKt2);
            if (i == 0) {
                zFlutterError = next.FlutterError(next2, i2, iMin);
            } else {
                zFlutterError = next2.FlutterError(next, i, iMin);
            }
            if (!zFlutterError) {
                return false;
            }
            i3 += iMin;
            int i4 = this.ToggleMessage;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iMessages_gKt) {
                i = 0;
                next = pieceIterator.next();
            } else {
                i += iMin;
                next = next;
            }
            if (iMin == iMessages_gKt2) {
                next2 = pieceIterator2.next();
                i2 = 0;
            } else {
                i2 += iMin;
            }
        }
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    protected final int IsEnabledMessageCompanion(int i, int i2, int i3) {
        int i4 = this.ColorUtilsCompanion;
        if (i2 + i3 <= i4) {
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(i, i2, i3);
        }
        if (i2 >= i4) {
            return this.Messages_gKt.IsEnabledMessageCompanion(i, i2 - i4, i3);
        }
        int i5 = i4 - i2;
        return this.Messages_gKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(i, i2, i5), 0, i3 - i5);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final CodedInputStream FlutterError() {
        return CodedInputStream.IsEnabledMessageCompanion(new RopeInputStream());
    }

    static class Balancer {
        private final ArrayDeque<ByteString> IsEnabledMessageCompanion = new ArrayDeque<>();

        private Balancer() {
        }
    }

    static final class PieceIterator implements Iterator<ByteString.LeafByteString> {
        ByteString.LeafByteString FlutterError;
        private final ArrayDeque<RopeByteString> IsEnabledMessage;

        /* synthetic */ PieceIterator(ByteString byteString, byte b) {
            this(byteString);
        }

        @Override // java.util.Iterator
        public final /* synthetic */ ByteString.LeafByteString next() {
            ByteString.LeafByteString leafByteString = this.FlutterError;
            if (leafByteString == null) {
                throw new NoSuchElementException();
            }
            this.FlutterError = ColorUtils();
            return leafByteString;
        }

        private PieceIterator(ByteString byteString) {
            if (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                ArrayDeque<RopeByteString> arrayDeque = new ArrayDeque<>(ropeByteString.IsEnabledMessage);
                this.IsEnabledMessage = arrayDeque;
                arrayDeque.push(ropeByteString);
                this.FlutterError = FlutterError(ropeByteString.IsEnabledMessageCompanion);
                return;
            }
            this.IsEnabledMessage = null;
            this.FlutterError = (ByteString.LeafByteString) byteString;
        }

        private ByteString.LeafByteString FlutterError(ByteString byteString) {
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                this.IsEnabledMessage.push(ropeByteString);
                byteString = ropeByteString.IsEnabledMessageCompanion;
            }
            return (ByteString.LeafByteString) byteString;
        }

        final ByteString.LeafByteString ColorUtils() {
            ByteString.LeafByteString leafByteStringFlutterError;
            do {
                ArrayDeque<RopeByteString> arrayDeque = this.IsEnabledMessage;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByteStringFlutterError = FlutterError(this.IsEnabledMessage.pop().Messages_gKt);
            } while (leafByteStringFlutterError.Messages_gKt() == 0);
            return leafByteStringFlutterError;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.FlutterError != null;
        }
    }

    final Object writeReplace() {
        return new ByteString.LiteralByteString(WakelockPlusApiCompanion());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    class RopeInputStream extends InputStream {
        private int ColorUtils;
        private ByteString.LeafByteString ColorUtilsCompanion;
        private int FlutterError;
        private int IsEnabledMessage;
        private PieceIterator Messages_gKt;
        private int WakelockPlusApiCompanion;

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        public RopeInputStream() {
            ColorUtilsCompanion();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            return FlutterError(bArr, i, i2);
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (j < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j > 2147483647L) {
                j = 2147483647L;
            }
            return FlutterError(null, 0, (int) j);
        }

        private int FlutterError(byte[] bArr, int i, int i2) {
            int i3 = i2;
            while (true) {
                if (i3 <= 0) {
                    break;
                }
                ColorUtils();
                if (this.ColorUtilsCompanion != null) {
                    int iMin = Math.min(this.IsEnabledMessage - this.ColorUtils, i3);
                    if (bArr != null) {
                        this.ColorUtilsCompanion.IsEnabledMessageCompanion(bArr, this.ColorUtils, i, iMin);
                        i += iMin;
                    }
                    this.ColorUtils += iMin;
                    i3 -= iMin;
                } else if (i3 == i2) {
                    return -1;
                }
            }
            return i2 - i3;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            ColorUtils();
            ByteString.LeafByteString leafByteString = this.ColorUtilsCompanion;
            if (leafByteString == null) {
                return -1;
            }
            int i = this.ColorUtils;
            this.ColorUtils = i + 1;
            return leafByteString.FlutterError(i) & 255;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return RopeByteString.this.Messages_gKt() - (this.FlutterError + this.ColorUtils);
        }

        @Override // java.io.InputStream
        public void reset() {
            synchronized (this) {
                ColorUtilsCompanion();
                FlutterError(null, 0, this.WakelockPlusApiCompanion);
            }
        }

        private void ColorUtilsCompanion() {
            PieceIterator pieceIterator = new PieceIterator(RopeByteString.this, (byte) 0);
            this.Messages_gKt = pieceIterator;
            ByteString.LeafByteString leafByteString = pieceIterator.FlutterError;
            if (leafByteString == null) {
                throw new NoSuchElementException();
            }
            pieceIterator.FlutterError = pieceIterator.ColorUtils();
            this.ColorUtilsCompanion = leafByteString;
            this.IsEnabledMessage = leafByteString.Messages_gKt();
            this.ColorUtils = 0;
            this.FlutterError = 0;
        }

        private void ColorUtils() {
            if (this.ColorUtilsCompanion != null) {
                int i = this.ColorUtils;
                int i2 = this.IsEnabledMessage;
                if (i == i2) {
                    this.FlutterError += i2;
                    this.ColorUtils = 0;
                    if (this.Messages_gKt.hasNext()) {
                        PieceIterator pieceIterator = this.Messages_gKt;
                        ByteString.LeafByteString leafByteString = pieceIterator.FlutterError;
                        if (leafByteString == null) {
                            throw new NoSuchElementException();
                        }
                        pieceIterator.FlutterError = pieceIterator.ColorUtils();
                        this.ColorUtilsCompanion = leafByteString;
                        this.IsEnabledMessage = leafByteString.Messages_gKt();
                        return;
                    }
                    this.ColorUtilsCompanion = null;
                    this.IsEnabledMessage = 0;
                }
            }
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            this.WakelockPlusApiCompanion = this.FlutterError + this.ColorUtils;
        }
    }

    @Override // androidx.content.preferences.protobuf.ByteString, java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new AnonymousClass1();
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final int Messages_gKt() {
        return this.ToggleMessage;
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    protected final int IsEnabledMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
