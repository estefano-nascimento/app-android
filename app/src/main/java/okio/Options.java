package okio;

import java.io.IOException;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0013B!\b\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00058\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00078\u0001X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lokio/Options;", "Lkotlin/collections/AbstractList;", "Lokio/ByteString;", "Ljava/util/RandomAccess;", "Lkotlin/collections/ToggleMessage;", "", "p0", "", "p1", "<init>", "([Lokio/ByteString;[I)V", "IsEnabledMessage", "[Lokio/ByteString;", "", "getSize", "()I", "IsEnabledMessageCompanion", "[I", "FlutterError", "Companion_"}, k = 1, mv = {1, 4, 1})
public final class Options extends AbstractList<ByteString> implements RandomAccess {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    final ByteString[] IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final int[] FlutterError;

    public /* synthetic */ Options(ByteString[] byteStringArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteStringArr, iArr);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return super.contains((ByteString) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return this.IsEnabledMessage[i];
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.indexOf((ByteString) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.lastIndexOf((ByteString) obj);
        }
        return -1;
    }

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.IsEnabledMessage = byteStringArr;
        this.FlutterError = iArr;
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: getSize */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessage.length;
    }

    /* JADX INFO: renamed from: okio.Options$Companion_, reason: from kotlin metadata */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JT\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002J!\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0016\"\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0017R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lokio/Options$Companion;", "", "()V", "intCount", "", "Lokio/Buffer;", "getIntCount", "(Lokio/Buffer;)J", "buildTrieRecursive", "", "nodeOffset", "node", "byteStringOffset", "", "byteStrings", "", "Lokio/ByteString;", "fromIndex", "toIndex", "indexes", "of", "Lokio/Options;", "", "([Lokio/ByteString;)Lokio/Options;", "okio"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        static /* synthetic */ void FlutterError(Companion companion, Buffer buffer, List list, List list2) throws IOException {
            companion.IsEnabledMessage(0L, buffer, 0, list, 0, list.size(), list2);
        }

        private final void IsEnabledMessage(long j, Buffer buffer, int i, List<? extends ByteString> list, int i2, int i3, List<Integer> list2) throws IOException {
            int i4;
            int i5;
            int i6;
            int i7;
            Buffer buffer2;
            int i8 = i;
            if (i2 >= i3) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i9 = i2; i9 < i3; i9++) {
                if (list.get(i9).ColorUtilsCompanion() < i8) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            ByteString byteString = list.get(i2);
            ByteString byteString2 = list.get(i3 - 1);
            if (i8 == byteString.ColorUtilsCompanion()) {
                int iIntValue = list2.get(i2).intValue();
                int i10 = i2 + 1;
                ByteString byteString3 = list.get(i10);
                i4 = i10;
                i5 = iIntValue;
                byteString = byteString3;
            } else {
                i4 = i2;
                i5 = -1;
            }
            if (byteString.ColorUtils(i8) == byteString2.ColorUtils(i8)) {
                int iMin = Math.min(byteString.ColorUtilsCompanion(), byteString2.ColorUtilsCompanion());
                int i11 = 0;
                for (int i12 = i8; i12 < iMin && byteString.ColorUtils(i12) == byteString2.ColorUtils(i12); i12++) {
                    i11++;
                }
                long j2 = j + (buffer.size / 4) + 2 + ((long) i11) + 1;
                buffer.ToggleMessageCompanion(-i11);
                buffer.ToggleMessageCompanion(i5);
                int i13 = i11 + i8;
                while (i8 < i13) {
                    buffer.ToggleMessageCompanion(byteString.ColorUtils(i8) & 255);
                    i8++;
                }
                if (i4 + 1 != i3) {
                    Buffer buffer3 = new Buffer();
                    buffer.ToggleMessageCompanion(((int) ((buffer3.size / 4) + j2)) * (-1));
                    IsEnabledMessage(j2, buffer3, i13, list, i4, i3, list2);
                    buffer.IsEnabledMessageCompanion(buffer3);
                    return;
                }
                if (i13 != list.get(i4).ColorUtilsCompanion()) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                buffer.ToggleMessageCompanion(list2.get(i4).intValue());
                return;
            }
            int i14 = 1;
            for (int i15 = i4 + 1; i15 < i3; i15++) {
                if (list.get(i15 - 1).ColorUtils(i8) != list.get(i15).ColorUtils(i8)) {
                    i14++;
                }
            }
            long j3 = j + (buffer.size / 4) + 2 + ((long) (i14 * 2));
            buffer.ToggleMessageCompanion(i14);
            buffer.ToggleMessageCompanion(i5);
            for (int i16 = i4; i16 < i3; i16++) {
                byte bColorUtils = list.get(i16).ColorUtils(i8);
                if (i16 == i4 || bColorUtils != list.get(i16 - 1).ColorUtils(i8)) {
                    buffer.ToggleMessageCompanion(bColorUtils & 255);
                }
            }
            Buffer buffer4 = new Buffer();
            while (i4 < i3) {
                byte bColorUtils2 = list.get(i4).ColorUtils(i8);
                int i17 = i4 + 1;
                int i18 = i17;
                while (true) {
                    if (i18 >= i3) {
                        i6 = i3;
                        break;
                    } else {
                        if (bColorUtils2 != list.get(i18).ColorUtils(i8)) {
                            i6 = i18;
                            break;
                        }
                        i18++;
                    }
                }
                if (i17 == i6 && i8 + 1 == list.get(i4).ColorUtilsCompanion()) {
                    buffer.ToggleMessageCompanion(list2.get(i4).intValue());
                    i7 = i6;
                    buffer2 = buffer4;
                } else {
                    buffer.ToggleMessageCompanion(((int) (j3 + (buffer4.size / 4))) * (-1));
                    i7 = i6;
                    buffer2 = buffer4;
                    IsEnabledMessage(j3, buffer4, i8 + 1, list, i4, i6, list2);
                }
                i4 = i7;
                buffer4 = buffer2;
            }
            buffer.IsEnabledMessageCompanion(buffer4);
        }

        static long ColorUtils(Buffer buffer) {
            return buffer.size / 4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x00e9, code lost:
    
        continue;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final okio.Options FlutterError(okio.ByteString... r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Options.FlutterError(okio.ByteString[]):okio.Options");
    }
}
