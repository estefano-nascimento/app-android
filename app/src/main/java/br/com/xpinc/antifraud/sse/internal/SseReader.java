package br.com.xpinc.antifraud.sse.internal;

import br.com.xpinc.antifraud.sse.internal.LineType;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018"}, d2 = {"Lbr/com/xpinc/antifraud/sse/internal/SseReader;", "", "Lokio/BufferedSource;", "p0", "Lbr/com/xpinc/antifraud/sse/internal/SseEventListener;", "p1", "", "p2", "<init>", "(Lokio/BufferedSource;Lbr/com/xpinc/antifraud/sse/internal/SseEventListener;J)V", "", "IsEnabledMessage", "()Z", "", "", "FlutterError", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "()V", "Lokio/BufferedSource;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/antifraud/sse/internal/SseEventListener;", "Ljava/lang/StringBuilder;", "Ljava/lang/StringBuilder;", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SseReader {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private String ColorUtils;
    private final BufferedSource ColorUtilsCompanion;
    private String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StringBuilder IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SseEventListener IsEnabledMessage;

    private SseReader(BufferedSource bufferedSource, SseEventListener sseEventListener, long j) {
        Intrinsics.checkNotNullParameter(bufferedSource, "");
        Intrinsics.checkNotNullParameter(sseEventListener, "");
        this.ColorUtilsCompanion = bufferedSource;
        this.IsEnabledMessage = sseEventListener;
        bufferedSource.getIsEnabledMessageCompanion().timeout(j, TimeUnit.MILLISECONDS);
        this.IsEnabledMessageCompanion = new StringBuilder();
        this.FlutterError = "";
        this.ColorUtils = "";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SseReader(BufferedSource bufferedSource, SseEventListener sseEventListener, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 71;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 23;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            j = 0;
        }
        this(bufferedSource, sseEventListener, j);
    }

    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        ToggleMessage = i2 % 128;
        boolean z = false;
        try {
            if (i2 % 2 != 0) {
                String strICustomTabsCallbackDefault = this.ColorUtilsCompanion.ICustomTabsCallbackDefault();
                Intrinsics.checkNotNullExpressionValue(strICustomTabsCallbackDefault, "");
                FlutterError(strICustomTabsCallbackDefault);
            } else {
                String strICustomTabsCallbackDefault2 = this.ColorUtilsCompanion.ICustomTabsCallbackDefault();
                Intrinsics.checkNotNullExpressionValue(strICustomTabsCallbackDefault2, "");
                FlutterError(strICustomTabsCallbackDefault2);
                z = true;
            }
            return z;
        } catch (EOFException unused) {
            ColorUtilsCompanion();
            return z;
        } catch (IOException e) {
            this.IsEnabledMessage.ColorUtils(e);
            return z;
        }
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LineType.Companion companion = LineType.INSTANCE;
        LineType lineTypeIsEnabledMessage = LineType.Companion.IsEnabledMessage(p0);
        String string = StringsKt.trim((CharSequence) StringsKt.removePrefix(p0, (CharSequence) lineTypeIsEnabledMessage.FlutterError())).toString();
        switch (WhenMappings.$EnumSwitchMapping$0[lineTypeIsEnabledMessage.ordinal()]) {
            case 1:
                break;
            case 2:
                this.ColorUtils = string;
                return;
            case 3:
                this.IsEnabledMessageCompanion.append(string);
                int i4 = ToggleMessageCompanion + 21;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                return;
            case 4:
                ColorUtilsCompanion();
                this.FlutterError = string;
                return;
            case 5:
                SseEventListener sseEventListener = this.IsEnabledMessage;
                StringsKt.toLongOrNull(string);
                sseEventListener.ColorUtilsCompanion();
                return;
            case 6:
                this.IsEnabledMessage.ColorUtilsCompanion(string);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ColorUtilsCompanion();
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SseEventListener sseEventListener = this.IsEnabledMessage;
        String str = this.FlutterError;
        String str2 = this.ColorUtils;
        String string = this.IsEnabledMessageCompanion.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        sseEventListener.FlutterError(str, str2, string);
        StringsKt.clear(this.IsEnabledMessageCompanion);
        this.ColorUtils = "";
        int i4 = ToggleMessage + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[LineType.values().length];
            try {
                iArr[LineType.FlutterError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineType.ColorUtils.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineType.ColorUtilsCompanion.ordinal()] = 3;
                int i = FlutterError + 35;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineType.IsEnabledMessageCompanion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LineType.ToggleMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LineType.IsEnabledMessage.ordinal()] = 6;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtils + 61;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }
    }
}
