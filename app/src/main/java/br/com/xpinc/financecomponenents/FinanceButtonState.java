package br.com.xpinc.financecomponenents;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0012\u0013\u0014B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\u000f\u0082\u0001\u0003\u0015\u0016\u0017"}, d2 = {"Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "", "", "p0", "", "p1", "p2", "<init>", "(IZZ)V", "IsEnabledMessage", "I", "FlutterError", "()I", "IsEnabledMessageCompanion", "Z", "()Z", "ColorUtils", "ColorUtilsCompanion", "Disabled", "Loading", "Enabled", "Lbr/com/xpinc/financecomponenents/FinanceButtonState$Disabled;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState$Enabled;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState$Loading;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FinanceButtonState {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    private FinanceButtonState(int i, boolean z, boolean z2) {
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = z;
        this.IsEnabledMessage = z2;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/FinanceButtonState$Disabled;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "I", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Disabled extends FinanceButtonState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int FlutterError;

        /* JADX WARN: Illegal instructions before constructor call */
        public Disabled(int i) {
            boolean z = false;
            super(i, z, z, null);
            this.FlutterError = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.FlutterError;
            StringBuilder sb = new StringBuilder("Disabled(FlutterError=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtils + 73;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 85 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 53;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.FlutterError;
            int i6 = i2 + 45;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        @Override // br.com.xpinc.financecomponenents.FinanceButtonState
        public final int FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 91;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.FlutterError;
            int i6 = i2 + 105;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Disabled)) {
                int i2 = ColorUtils + 113;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (this.FlutterError == ((Disabled) p0).FlutterError) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 25;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/FinanceButtonState$Loading;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Loading extends FinanceButtonState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        public Loading(int i) {
            super(i, false, true, null);
            this.IsEnabledMessageCompanion = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("Loading(IsEnabledMessageCompanion=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessageCompanion + 87;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 63;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.IsEnabledMessageCompanion;
            if (i3 == 0) {
                int i5 = 83 / 0;
            }
            return i4;
        }

        @Override // br.com.xpinc.financecomponenents.FinanceButtonState
        public final int FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils + 91;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this.IsEnabledMessageCompanion;
            int i6 = i3 + 119;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (this != p0) {
                return !((p0 instanceof Loading) ^ true) && this.IsEnabledMessageCompanion == ((Loading) p0).IsEnabledMessageCompanion;
            }
            int i5 = i3 + 37;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/FinanceButtonState$Enabled;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "I", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Enabled extends FinanceButtonState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int FlutterError;

        public Enabled(int i) {
            super(i, true, false, null);
            this.FlutterError = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.FlutterError;
            StringBuilder sb = new StringBuilder("Enabled(FlutterError=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessageCompanion + 121;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 99;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                i = this.FlutterError;
                int i5 = 97 / 0;
            } else {
                i = this.FlutterError;
            }
            int i6 = i3 + 93;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return i;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.financecomponenents.FinanceButtonState
        public final int FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils + 25;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.FlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Enabled)) {
                int i2 = IsEnabledMessageCompanion + 11;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (this.FlutterError != ((Enabled) p0).FlutterError) {
                int i4 = IsEnabledMessageCompanion + 89;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            int i6 = ColorUtils + 41;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
    }

    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.ColorUtils;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.IsEnabledMessage;
        int i4 = i3 + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public int FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }

    public /* synthetic */ FinanceButtonState(int i, boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, z2);
    }
}
