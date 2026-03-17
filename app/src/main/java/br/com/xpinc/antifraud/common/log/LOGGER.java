package br.com.xpinc.antifraud.common.log;

import br.com.xpinc.antifraud.AntifraudSDK;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\u00062\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u00020\u00062\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\f\u001a\u00020\u0005*\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000b\u001a\u00020\u0005*\u00020\u0005¢\u0006\u0004\b\u000b\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/antifraud/common/log/LOGGER;", "Lbr/com/xpinc/antifraud/common/log/AntifraudLogger;", "<init>", "()V", "Lkotlin/Function1;", "Lbr/com/xpinc/antifraud/common/log/AntifraudEvent;", "", "Lkotlin/ExtensionFunctionType;", "p0", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/antifraud/common/log/AntifraudEvent;)Lbr/com/xpinc/antifraud/common/log/AntifraudEvent;", "logEvent", "(Lbr/com/xpinc/antifraud/common/log/AntifraudEvent;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LOGGER implements AntifraudLogger {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    public static final LOGGER INSTANCE = new LOGGER();
    private static int IsEnabledMessageCompanion = 1;

    private LOGGER() {
    }

    public final void ColorUtils(Function1<? super AntifraudEvent, Unit> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AntifraudEvent antifraudEvent = new AntifraudEvent(null, null, 3, null);
        p0.invoke(antifraudEvent);
        logEvent(IsEnabledMessageCompanion(antifraudEvent));
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void IsEnabledMessage(Function1<? super AntifraudEvent, Unit> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AntifraudEvent antifraudEvent = new AntifraudEvent(null, null, 3, null);
        p0.invoke(antifraudEvent);
        logEvent(IsEnabledMessage(antifraudEvent));
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static AntifraudEvent IsEnabledMessageCompanion(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.IsEnabledMessageCompanion(EventType.ColorUtilsCompanion);
        int i4 = FlutterError + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 15 / 0;
        }
        return antifraudEvent;
    }

    private static AntifraudEvent IsEnabledMessage(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(antifraudEvent, "");
            antifraudEvent.IsEnabledMessageCompanion(EventType.FlutterError);
            int i3 = 92 / 0;
        } else {
            Intrinsics.checkNotNullParameter(antifraudEvent, "");
            antifraudEvent.IsEnabledMessageCompanion(EventType.FlutterError);
        }
        return antifraudEvent;
    }

    @Override // br.com.xpinc.antifraud.common.log.AntifraudLogger
    public final void logEvent(AntifraudEvent p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strColorUtilsCompanion = p0.ColorUtilsCompanion();
        StringBuilder sb = new StringBuilder("[AntifraudSDK]");
        sb.append(strColorUtilsCompanion);
        AntifraudEvent antifraudEventIsEnabledMessage = AntifraudEvent.IsEnabledMessage(p0, sb.toString());
        AntifraudSDK.Companion companion = AntifraudSDK.IsEnabledMessageCompanion;
        AntifraudLogger antifraudLoggerFlutterError = AntifraudSDK.Companion.FlutterError();
        if (antifraudLoggerFlutterError != null) {
            int i2 = IsEnabledMessageCompanion + 81;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            antifraudLoggerFlutterError.logEvent(antifraudEventIsEnabledMessage);
            if (i3 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        int i4 = FlutterError + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = ColorUtils + 79;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
