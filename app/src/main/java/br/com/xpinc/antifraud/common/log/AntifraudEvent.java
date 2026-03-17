package br.com.xpinc.antifraud.common.log;

import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lbr/com/xpinc/antifraud/common/log/AntifraudEvent;", "", FlutterAEPCoreDataBridge.EVENT_TYPE_KEY, "Lbr/com/xpinc/antifraud/common/log/EventType;", "message", "", "<init>", "(Lbr/com/xpinc/antifraud/common/log/EventType;Ljava/lang/String;)V", "getEventType", "()Lbr/com/xpinc/antifraud/common/log/EventType;", "setEventType", "(Lbr/com/xpinc/antifraud/common/log/EventType;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudEvent {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private EventType ColorUtils;
    private String ColorUtilsCompanion;

    public AntifraudEvent(EventType eventType, String str) {
        Intrinsics.checkNotNullParameter(eventType, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = eventType;
        this.ColorUtilsCompanion = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudEvent(EventType eventType, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 15;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                EventType eventType2 = EventType.ColorUtilsCompanion;
                throw null;
            }
            eventType = EventType.ColorUtilsCompanion;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError + 87;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            str = "";
        }
        this(eventType, str);
    }

    public final String toString() {
        int i = 2 % 2;
        EventType eventType = this.ColorUtils;
        String str = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("AntifraudEvent(eventType=");
        sb.append(eventType);
        sb.append(", message=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = str;
        int i4 = IsEnabledMessageCompanion + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
    }

    public final void IsEnabledMessageCompanion(EventType eventType) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(eventType, "");
        this.ColorUtils = eventType;
        int i4 = FlutterError + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.ColorUtils.hashCode() * 31) + this.ColorUtilsCompanion.hashCode();
        int i4 = FlutterError + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final EventType IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        EventType eventType = this.ColorUtils;
        int i5 = i3 + 99;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return eventType;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.antifraud.common.log.AntifraudEvent) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.antifraud.common.log.AntifraudEvent) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if (r5.ColorUtils == r6.ColorUtils) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtilsCompanion, r6.ColorUtilsCompanion) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        r6 = br.com.xpinc.antifraud.common.log.AntifraudEvent.IsEnabledMessageCompanion + 43;
        br.com.xpinc.antifraud.common.log.AntifraudEvent.FlutterError = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if ((r6 % 2) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        r6 = 25 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        r6 = br.com.xpinc.antifraud.common.log.AntifraudEvent.FlutterError + 115;
        br.com.xpinc.antifraud.common.log.AntifraudEvent.IsEnabledMessageCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if ((r6 % 2) != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        r6 = 82 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.antifraud.common.log.AntifraudEvent.IsEnabledMessageCompanion
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xpinc.antifraud.common.log.AntifraudEvent.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L16
            r1 = 36
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.antifraud.common.log.AntifraudEvent
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.antifraud.common.log.AntifraudEvent r6 = (br.com.xpinc.antifraud.common.log.AntifraudEvent) r6
            br.com.xpinc.antifraud.common.log.EventType r1 = r5.ColorUtils
            br.com.xpinc.antifraud.common.log.EventType r4 = r6.ColorUtils
            if (r1 == r4) goto L27
            return r3
        L27:
            java.lang.String r1 = r5.ColorUtilsCompanion
            java.lang.String r6 = r6.ColorUtilsCompanion
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L40
            int r6 = br.com.xpinc.antifraud.common.log.AntifraudEvent.IsEnabledMessageCompanion
            int r6 = r6 + 43
            int r1 = r6 % 128
            br.com.xpinc.antifraud.common.log.AntifraudEvent.FlutterError = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L3f
            r6 = 25
            int r6 = r6 / r3
        L3f:
            return r3
        L40:
            int r6 = br.com.xpinc.antifraud.common.log.AntifraudEvent.FlutterError
            int r6 = r6 + 115
            int r1 = r6 % 128
            br.com.xpinc.antifraud.common.log.AntifraudEvent.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L4e
            r6 = 82
            int r6 = r6 / r3
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.common.log.AntifraudEvent.equals(java.lang.Object):boolean");
    }

    private static AntifraudEvent FlutterError(EventType eventType, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(eventType, "");
        Intrinsics.checkNotNullParameter(str, "");
        AntifraudEvent antifraudEvent = new AntifraudEvent(eventType, str);
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 73 / 0;
        }
        return antifraudEvent;
    }

    public static /* synthetic */ AntifraudEvent IsEnabledMessage(AntifraudEvent antifraudEvent, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AntifraudEvent antifraudEventFlutterError = FlutterError(antifraudEvent.ColorUtils, str);
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        int i5 = FlutterError + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return antifraudEventFlutterError;
    }

    public AntifraudEvent() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
