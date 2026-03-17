package br.com.xpinc.mobile.commons.network.sse.internal;

import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0016\u0010\u000b\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/sse/internal/SSEReader;", "", "Lokio/BufferedSource;", "p0", "Lbr/com/xpinc/mobile/commons/network/sse/internal/SSEEventListener;", "p1", "", "p2", "<init>", "(Lokio/BufferedSource;Lbr/com/xpinc/mobile/commons/network/sse/internal/SSEEventListener;J)V", "", "ColorUtils", "()Z", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "()V", "ColorUtilsCompanion", "Lokio/BufferedSource;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/network/sse/internal/SSEEventListener;", "FlutterError", "Ljava/lang/StringBuilder;", "Ljava/lang/StringBuilder;", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SSEReader {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StringBuilder IsEnabledMessageCompanion;
    private final BufferedSource ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SSEEventListener FlutterError;

    private SSEReader(BufferedSource bufferedSource, SSEEventListener sSEEventListener, long j) {
        Intrinsics.checkNotNullParameter(bufferedSource, "");
        Intrinsics.checkNotNullParameter(sSEEventListener, "");
        this.ColorUtilsCompanion = bufferedSource;
        this.FlutterError = sSEEventListener;
        this.IsEnabledMessageCompanion = new StringBuilder();
        this.ColorUtils = "";
        this.IsEnabledMessage = "";
        bufferedSource.getIsEnabledMessageCompanion().timeout(j, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SSEReader(BufferedSource bufferedSource, SSEEventListener sSEEventListener, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = WakelockPlusApiCompanion + 125;
            int i3 = i2 % 128;
            ToggleMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 27;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            j = 0;
        }
        this(bufferedSource, sSEEventListener, j);
    }

    public final boolean ColorUtils() {
        boolean z;
        int i = 2 % 2;
        try {
            String strICustomTabsCallbackDefault = this.ColorUtilsCompanion.ICustomTabsCallbackDefault();
            Intrinsics.checkNotNullExpressionValue(strICustomTabsCallbackDefault, "");
            IsEnabledMessage(strICustomTabsCallbackDefault);
            IsEnabledMessage();
            int i2 = ToggleMessageCompanion + 33;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } catch (EOFException unused) {
            IsEnabledMessage();
            z = false;
        } catch (IOException e) {
            this.FlutterError.IsEnabledMessageCompanion(e);
            z = false;
        }
        int i4 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005b, code lost:
    
        if (r1 == 3) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005d, code lost:
    
        r3 = br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.ToggleMessageCompanion;
        r4 = r3 + 1;
        br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.WakelockPlusApiCompanion = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0066, code lost:
    
        if ((r4 % 2) != 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
    
        if (r1 == 3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006c, code lost:
    
        if (r1 == 4) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        if (r1 == 5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0071, code lost:
    
        r3 = r3 + 39;
        br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.WakelockPlusApiCompanion = r3 % 128;
        r3 = r3 % 2;
        kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0083, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0084, code lost:
    
        r6.FlutterError.ColorUtilsCompanion(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
    
        r0 = r6.FlutterError;
        kotlin.text.StringsKt.toLongOrNull(r7);
        r0.IsEnabledMessageCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0092, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0093, code lost:
    
        r6.ColorUtils = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0096, code lost:
    
        r6.IsEnabledMessageCompanion.append(r7);
        r7 = br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.ToggleMessageCompanion + 95;
        br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.WakelockPlusApiCompanion = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a4, code lost:
    
        if ((r7 % 2) == 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
    
        r6.IsEnabledMessage = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ab, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0031, code lost:
    
        if (r1 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0056, code lost:
    
        if (r1 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0058, code lost:
    
        if (r1 == 2) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.ToggleMessageCompanion
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 != 0) goto L34
            br.com.xpinc.mobile.commons.network.sse.internal.LineType$Companion r1 = br.com.xpinc.mobile.commons.network.sse.internal.LineType.INSTANCE
            br.com.xpinc.mobile.commons.network.sse.internal.LineType r1 = br.com.xpinc.mobile.commons.network.sse.internal.LineType.Companion.IsEnabledMessageCompanion(r7)
            java.lang.String r3 = r1.ColorUtilsCompanion()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r7 = kotlin.text.StringsKt.removePrefix(r7, r3)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            java.lang.CharSequence r7 = kotlin.text.StringsKt.trim(r7)
            java.lang.String r7 = r7.toString()
            int[] r3 = br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto La9
            goto L58
        L34:
            br.com.xpinc.mobile.commons.network.sse.internal.LineType$Companion r1 = br.com.xpinc.mobile.commons.network.sse.internal.LineType.INSTANCE
            br.com.xpinc.mobile.commons.network.sse.internal.LineType r1 = br.com.xpinc.mobile.commons.network.sse.internal.LineType.Companion.IsEnabledMessageCompanion(r7)
            java.lang.String r3 = r1.ColorUtilsCompanion()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r7 = kotlin.text.StringsKt.removePrefix(r7, r3)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            java.lang.CharSequence r7 = kotlin.text.StringsKt.trim(r7)
            java.lang.String r7 = r7.toString()
            int[] r3 = br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto La9
        L58:
            if (r1 == r0) goto L96
            r2 = 3
            if (r1 == r2) goto L93
            int r3 = br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.ToggleMessageCompanion
            int r4 = r3 + 1
            int r5 = r4 % 128
            br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.WakelockPlusApiCompanion = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L6b
            if (r1 == r2) goto L8a
            goto L6e
        L6b:
            r2 = 4
            if (r1 == r2) goto L8a
        L6e:
            r2 = 5
            if (r1 == r2) goto L84
            int r3 = r3 + 39
            int r7 = r3 % 128
            br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.WakelockPlusApiCompanion = r7
            int r3 = r3 % r0
            java.lang.Class r7 = r6.getClass()
            kotlin.reflect.KClass r7 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r7)
            r7.getSimpleName()
            return
        L84:
            br.com.xpinc.mobile.commons.network.sse.internal.SSEEventListener r0 = r6.FlutterError
            r0.ColorUtilsCompanion(r7)
            return
        L8a:
            br.com.xpinc.mobile.commons.network.sse.internal.SSEEventListener r0 = r6.FlutterError
            kotlin.text.StringsKt.toLongOrNull(r7)
            r0.IsEnabledMessageCompanion()
            return
        L93:
            r6.ColorUtils = r7
            return
        L96:
            java.lang.StringBuilder r1 = r6.IsEnabledMessageCompanion
            r1.append(r7)
            int r7 = br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.ToggleMessageCompanion
            int r7 = r7 + 95
            int r1 = r7 % 128
            br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.WakelockPlusApiCompanion = r1
            int r7 = r7 % r0
            if (r7 == 0) goto La7
            return
        La7:
            r7 = 0
            throw r7
        La9:
            r6.IsEnabledMessage = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.network.sse.internal.SSEReader.IsEnabledMessage(java.lang.String):void");
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        if (this.IsEnabledMessageCompanion.length() > 0) {
            int i2 = ToggleMessageCompanion + 7;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            SSEEventListener sSEEventListener = this.FlutterError;
            String str = this.ColorUtils;
            String str2 = this.IsEnabledMessage;
            String string = this.IsEnabledMessageCompanion.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            sSEEventListener.IsEnabledMessage(str, str2, string);
            StringsKt.clear(this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = "";
            int i4 = WakelockPlusApiCompanion + 111;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[LineType.values().length];
            try {
                iArr[LineType.FlutterError.ordinal()] = 1;
                int i = ColorUtilsCompanion + 87;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineType.ColorUtils.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineType.ColorUtilsCompanion.ordinal()] = 3;
                int i4 = ColorUtilsCompanion + 77;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineType.Messages_gKt.ordinal()] = 4;
                int i7 = ColorUtilsCompanion + 103;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 2 % 2;
                }
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LineType.IsEnabledMessageCompanion.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
