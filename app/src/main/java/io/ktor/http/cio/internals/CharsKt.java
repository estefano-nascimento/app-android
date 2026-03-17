package io.ktor.http.cio.internals;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.http.HttpMethod;
import io.ktor.utils.io.core.Buffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u000b\u001a/\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0012\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0017\u001a\u00020\u0014*\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u0014\u0010\u0019\u001a\u00020\u0002*\u00020\u0002H\u0082\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001d\u001a\u00020\b*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0002H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010\u001d\u001a\u00020\b*\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001d\u0010 \"&\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0001X\u0080\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b'\u0010(\u001a\u0004\b%\u0010&\"\u0014\u0010*\u001a\u00020)8\u0000X\u0081T¢\u0006\u0006\n\u0004\b*\u0010+\" \u0010-\u001a\u00020,8\u0001X\u0080\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u0010(\u001a\u0004\b/\u00100\"\u001a\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\f\n\u0004\b3\u00104\u0012\u0004\b5\u0010(\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"", "s", "", "idx", "", "hexNumberFormatException", "(Ljava/lang/CharSequence;I)Ljava/lang/Void;", "cs", "", "numberFormatException", "(Ljava/lang/CharSequence;)V", "(Ljava/lang/CharSequence;I)V", "start", TtmlNode.END, "other", "", "equalsLowerCase", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Z", "hashCodeLowerCase", "(Ljava/lang/CharSequence;II)I", "", "parseDecLong", "(Ljava/lang/CharSequence;)J", "parseDecLongWithCheck", "parseHexLong", "toLowerCase", "(I)I", "Lio/ktor/utils/io/ByteWriteChannel;", "value", "writeIntHex", "(Lio/ktor/utils/io/ByteWriteChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/Buffer;", "(Lio/ktor/utils/io/core/Buffer;I)V", "Lio/ktor/http/cio/internals/AsciiCharTree;", "Lio/ktor/http/HttpMethod;", "DefaultHttpMethods", "Lio/ktor/http/cio/internals/AsciiCharTree;", "getDefaultHttpMethods", "()Lio/ktor/http/cio/internals/AsciiCharTree;", "getDefaultHttpMethods$annotations", "()V", "", "HTAB", CoreConstants.Wrapper.Type.CORDOVA, "", "HexLetterTable", "[B", "getHexLetterTable", "()[B", "getHexLetterTable$annotations", "", "HexTable", "[J", "getHexTable$annotations"}, k = 2, mv = {1, 4, 1})
public final class CharsKt {
    private static final AsciiCharTree<HttpMethod> DefaultHttpMethods = AsciiCharTree.INSTANCE.build(HttpMethod.INSTANCE.getDefaultMethods(), new Function1<HttpMethod, Integer>() { // from class: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final int invoke2(HttpMethod httpMethod) {
            Intrinsics.checkNotNullParameter(httpMethod, "");
            return httpMethod.getValue().length();
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Integer invoke(HttpMethod httpMethod) {
            return Integer.valueOf(invoke2(httpMethod));
        }
    }, new Function2<HttpMethod, Integer, Character>() { // from class: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2
        public final char invoke(HttpMethod httpMethod, int i) {
            Intrinsics.checkNotNullParameter(httpMethod, "");
            return httpMethod.getValue().charAt(i);
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Character invoke(HttpMethod httpMethod, Integer num) {
            return Character.valueOf(invoke(httpMethod, num.intValue()));
        }
    });
    public static final char HTAB = '\t';
    private static final byte[] HexLetterTable;
    private static final long[] HexTable;

    public static /* synthetic */ void getDefaultHttpMethods$annotations() {
    }

    public static /* synthetic */ void getHexLetterTable$annotations() {
    }

    private static /* synthetic */ void getHexTable$annotations() {
    }

    private static final int toLowerCase(int i) {
        return (65 <= i && 90 >= i) ? i + 32 : i;
    }

    public static /* synthetic */ int hashCodeLowerCase$default(CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = charSequence.length();
        }
        return hashCodeLowerCase(charSequence, i, i2);
    }

    public static final int hashCodeLowerCase(CharSequence charSequence, int i, int i2) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        int i3 = 0;
        while (i < i2) {
            int iCharAt = charSequence.charAt(i);
            if (65 <= iCharAt && 90 >= iCharAt) {
                iCharAt += 32;
            }
            i3 = (i3 * 31) + iCharAt;
            i++;
        }
        return i3;
    }

    public static /* synthetic */ boolean equalsLowerCase$default(CharSequence charSequence, int i, int i2, CharSequence charSequence2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = charSequence.length();
        }
        return equalsLowerCase(charSequence, i, i2, charSequence2);
    }

    public static final boolean equalsLowerCase(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        Intrinsics.checkNotNullParameter(charSequence2, "");
        if (i2 - i != charSequence2.length()) {
            return false;
        }
        for (int i3 = i; i3 < i2; i3++) {
            int iCharAt = charSequence.charAt(i3);
            if (65 <= iCharAt && 90 >= iCharAt) {
                iCharAt += 32;
            }
            int iCharAt2 = charSequence2.charAt(i3 - i);
            if (65 <= iCharAt2 && 90 >= iCharAt2) {
                iCharAt2 += 32;
            }
            if (iCharAt != iCharAt2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[PHI: r6
      0x0066: PHI (r6v2 long) = (r6v1 long), (r6v0 long) binds: [B:18:0x0063, B:13:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        /*
            io.ktor.http.cio.internals.AsciiCharTree$Companion r0 = io.ktor.http.cio.internals.AsciiCharTree.INSTANCE
            io.ktor.http.HttpMethod$Companion r1 = io.ktor.http.HttpMethod.INSTANCE
            java.util.List r1 = r1.getDefaultMethods()
            io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1 r2 = new kotlin.jvm.functions.Function1<io.ktor.http.HttpMethod, java.lang.Integer>() { // from class: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final int invoke2(io.ktor.http.HttpMethod r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = ""
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        java.lang.String r2 = r2.getValue()
                        int r2 = r2.length()
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1.invoke2(io.ktor.http.HttpMethod):int");
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ java.lang.Integer invoke(io.ktor.http.HttpMethod r1) {
                    /*
                        r0 = this;
                        io.ktor.http.HttpMethod r1 = (io.ktor.http.HttpMethod) r1
                        int r1 = r0.invoke2(r1)
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1.invoke(java.lang.Object):java.lang.Object");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1.<init>():void");
                }

                static {
                    /*
                        io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1 r0 = new io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1) io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1.INSTANCE io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1.<clinit>():void");
                }
            }
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2 r3 = new kotlin.jvm.functions.Function2<io.ktor.http.HttpMethod, java.lang.Integer, java.lang.Character>() { // from class: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2
                public final char invoke(io.ktor.http.HttpMethod r2, int r3) {
                    /*
                        r1 = this;
                        java.lang.String r0 = ""
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        java.lang.String r2 = r2.getValue()
                        char r2 = r2.charAt(r3)
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2.invoke(io.ktor.http.HttpMethod, int):char");
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ java.lang.Character invoke(io.ktor.http.HttpMethod r1, java.lang.Integer r2) {
                    /*
                        r0 = this;
                        io.ktor.http.HttpMethod r1 = (io.ktor.http.HttpMethod) r1
                        java.lang.Number r2 = (java.lang.Number) r2
                        int r2 = r2.intValue()
                        char r1 = r0.invoke(r1, r2)
                        java.lang.Character r1 = java.lang.Character.valueOf(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }

                {
                    /*
                        r1 = this;
                        r0 = 2
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2.<init>():void");
                }

                static {
                    /*
                        io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2 r0 = new io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2) io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2.INSTANCE io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2.<clinit>():void");
                }
            }
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            io.ktor.http.cio.internals.AsciiCharTree r0 = r0.build(r1, r2, r3)
            io.ktor.http.cio.internals.CharsKt.DefaultHttpMethods = r0
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            r1 = 255(0xff, float:3.57E-43)
            r2 = 0
            r0.<init>(r2, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 10
            int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, r3)
            r1.<init>(r4)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r0 = r0.iterator()
        L31:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L75
            r4 = r0
            kotlin.collections.IntIterator r4 = (kotlin.collections.IntIterator) r4
            int r4 = r4.nextInt()
            r5 = 48
            if (r5 > r4) goto L4b
            r5 = 57
            if (r5 < r4) goto L4b
            long r4 = (long) r4
            r6 = 48
            long r4 = r4 - r6
            goto L6d
        L4b:
            long r4 = (long) r4
            r6 = 97
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 < 0) goto L59
            r8 = 102(0x66, double:5.04E-322)
            int r8 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r8 > 0) goto L59
            goto L66
        L59:
            r6 = 65
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 < 0) goto L6b
            r8 = 70
            int r8 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r8 <= 0) goto L66
            goto L6b
        L66:
            long r4 = r4 - r6
            r6 = 10
            long r4 = r4 + r6
            goto L6d
        L6b:
            r4 = -1
        L6d:
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r1.add(r4)
            goto L31
        L75:
            java.util.List r1 = (java.util.List) r1
            java.util.Collection r1 = (java.util.Collection) r1
            long[] r0 = kotlin.collections.CollectionsKt.toLongArray(r1)
            io.ktor.http.cio.internals.CharsKt.HexTable = r0
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            r1 = 15
            r0.<init>(r2, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, r3)
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r0 = r0.iterator()
        L97:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lb7
            r2 = r0
            kotlin.collections.IntIterator r2 = (kotlin.collections.IntIterator) r2
            int r2 = r2.nextInt()
            if (r2 >= r3) goto La9
            int r2 = r2 + 48
            goto Lae
        La9:
            int r2 = r2 + 97
            char r2 = (char) r2
            int r2 = r2 - r3
            char r2 = (char) r2
        Lae:
            byte r2 = (byte) r2
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            r1.add(r2)
            goto L97
        Lb7:
            java.util.List r1 = (java.util.List) r1
            java.util.Collection r1 = (java.util.Collection) r1
            byte[] r0 = kotlin.collections.CollectionsKt.toByteArray(r1)
            io.ktor.http.cio.internals.CharsKt.HexLetterTable = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.internals.CharsKt.<clinit>():void");
    }

    public static final long parseHexLong(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        long[] jArr = HexTable;
        int length = charSequence.length();
        long j = 0;
        for (int i = 0; i < length; i++) {
            int iCharAt = charSequence.charAt(i) & CharCompanionObject.MAX_VALUE;
            long j2 = iCharAt < 255 ? jArr[iCharAt] : -1L;
            if (j2 == -1) {
                hexNumberFormatException(charSequence, i);
                throw new KotlinNothingValueException();
            }
            j = (j << 4) | j2;
        }
        return j;
    }

    public static final long parseDecLong(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        int length = charSequence.length();
        if (length > 19) {
            numberFormatException(charSequence);
        }
        if (length == 19) {
            return parseDecLongWithCheck(charSequence);
        }
        long j = 0;
        for (int i = 0; i < length; i++) {
            long jCharAt = ((long) charSequence.charAt(i)) - 48;
            if (jCharAt < 0 || jCharAt > 9) {
                numberFormatException(charSequence, i);
            }
            j = (j << 3) + (j << 1) + jCharAt;
        }
        return j;
    }

    private static final long parseDecLongWithCheck(CharSequence charSequence) {
        int length = charSequence.length();
        long j = 0;
        for (int i = 0; i < length; i++) {
            long jCharAt = ((long) charSequence.charAt(i)) - 48;
            if (jCharAt < 0 || jCharAt > 9) {
                numberFormatException(charSequence, i);
            }
            j = (j << 3) + (j << 1) + jCharAt;
            if (j < 0) {
                numberFormatException(charSequence);
            }
        }
        return j;
    }

    public static final void writeIntHex(Buffer buffer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(buffer, "");
        if (i <= 0) {
            throw new IllegalArgumentException("Does only work for positive numbers".toString());
        }
        byte[] bArr = HexLetterTable;
        int i3 = 0;
        while (true) {
            i2 = i3 + 1;
            if (i3 >= 8) {
                break;
            }
            int i4 = i >>> 28;
            i <<= 4;
            if (i4 != 0) {
                buffer.writeByte(bArr[i4]);
                break;
            }
            i3 = i2;
        }
        while (i2 < 8) {
            buffer.writeByte(bArr[i >>> 28]);
            i2++;
            i <<= 4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object writeIntHex(io.ktor.utils.io.ByteWriteChannel r7, int r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.http.cio.internals.CharsKt.AnonymousClass2
            if (r0 == 0) goto L14
            r0 = r9
            io.ktor.http.cio.internals.CharsKt$writeIntHex$2 r0 = (io.ktor.http.cio.internals.CharsKt.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 + r2
            r0.label = r9
            goto L19
        L14:
            io.ktor.http.cio.internals.CharsKt$writeIntHex$2 r0 = new io.ktor.http.cio.internals.CharsKt$writeIntHex$2
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 8
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            goto L34
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            int r7 = r0.I$1
            int r8 = r0.I$0
            java.lang.Object r2 = r0.L$1
            byte[] r2 = (byte[]) r2
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.ByteWriteChannel r5 = (io.ktor.utils.io.ByteWriteChannel) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6d
        L44:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r8 <= 0) goto L8e
            byte[] r2 = io.ktor.http.cio.internals.CharsKt.HexLetterTable
            r9 = 0
        L4c:
            int r6 = r9 + 1
            if (r9 >= r3) goto L6b
            int r9 = r8 >>> 28
            int r8 = r8 << 4
            if (r9 == 0) goto L69
            r9 = r2[r9]
            r0.L$0 = r7
            r0.L$1 = r2
            r0.I$0 = r8
            r0.I$1 = r6
            r0.label = r5
            java.lang.Object r9 = r7.writeByte(r9, r0)
            if (r9 != r1) goto L6b
            return r1
        L69:
            r9 = r6
            goto L4c
        L6b:
            r5 = r7
            r7 = r6
        L6d:
            int r9 = r7 + 1
            if (r7 >= r3) goto L8b
            int r7 = r8 << 4
            int r8 = r8 >>> 28
            r8 = r2[r8]
            r0.L$0 = r5
            r0.L$1 = r2
            r0.I$0 = r7
            r0.I$1 = r9
            r0.label = r4
            java.lang.Object r8 = r5.writeByte(r8, r0)
            if (r8 != r1) goto L88
            return r1
        L88:
            r8 = r7
            r7 = r9
            goto L6d
        L8b:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L8e:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Does only work for positive numbers"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.internals.CharsKt.writeIntHex(io.ktor.utils.io.ByteWriteChannel, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final Void hexNumberFormatException(CharSequence charSequence, int i) {
        StringBuilder sb = new StringBuilder("Invalid HEX number: ");
        sb.append(charSequence);
        sb.append(", wrong digit: ");
        sb.append(charSequence.charAt(i));
        throw new NumberFormatException(sb.toString());
    }

    private static final void numberFormatException(CharSequence charSequence, int i) {
        StringBuilder sb = new StringBuilder("Invalid number: ");
        sb.append(charSequence);
        sb.append(", wrong digit: ");
        sb.append(charSequence.charAt(i));
        sb.append(" at position ");
        sb.append(i);
        throw new NumberFormatException(sb.toString());
    }

    private static final void numberFormatException(CharSequence charSequence) {
        StringBuilder sb = new StringBuilder("Invalid number ");
        sb.append(charSequence);
        sb.append(": too large for Long type");
        throw new NumberFormatException(sb.toString());
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.internals.CharsKt$writeIntHex$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0080@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", "", "value", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "writeIntHex", "(Lio/ktor/utils/io/ByteWriteChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "writeIntHex", ColorUtilsCompanion = "Chars.kt", FlutterError = "io.ktor.http.cio.internals.CharsKt", IsEnabledMessage = {0, 0, 0, 0, 1, 1, 1, 1}, IsEnabledMessageCompanion = {133, 141}, ToggleMessage = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"}, ToggleMessageCompanion = {"$this$writeIntHex", "table", "current", "digits", "$this$writeIntHex", "table", "current", "digits"})
    static final class AnonymousClass2 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CharsKt.writeIntHex(null, 0, this);
        }

        AnonymousClass2(Continuation continuation) {
            super(continuation);
        }
    }

    public static final byte[] getHexLetterTable() {
        return HexLetterTable;
    }

    public static final AsciiCharTree<HttpMethod> getDefaultHttpMethods() {
        return DefaultHttpMethods;
    }
}
