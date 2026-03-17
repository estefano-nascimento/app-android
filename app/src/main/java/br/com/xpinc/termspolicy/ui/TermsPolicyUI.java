package br.com.xpinc.termspolicy.ui;

import br.com.xpinc.termspolicy.ui.TermsPolicyUISettings;
import br.com.xpinc.termspolicy.ui.di.TermsPolicyKoin;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUI;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyUI {
    private static int ColorUtils = 0;
    private static TermsPolicyUISettings FlutterError = null;
    private static int IsEnabledMessage = 1;
    private static TermsPolicyUI IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static TermsPolicyUISettings.ErrorActions ColorUtilsCompanion = new TermsPolicyUISettings.ErrorActions(null, null, null, null, 15, null);

    private TermsPolicyUI() {
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUI$Companion;", "", "<init>", "()V", "", "ColorUtilsCompanion", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings;", "ColorUtils", "()Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorActions;", "IsEnabledMessage", "()Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorActions;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUI;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUI;", "FlutterError", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorActions;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @JvmStatic
        public static void ColorUtilsCompanion() {
            int i = 2 % 2;
            TermsPolicyUI.FlutterError();
            TermsPolicyUI.IsEnabledMessage(new TermsPolicyUISettings.ErrorActions(null, null, null, null, 15, null));
            TermsPolicyKoin termsPolicyKoin = TermsPolicyKoin.INSTANCE;
            TermsPolicyKoin.ColorUtilsCompanion();
            int i2 = IsEnabledMessage + 29;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 30 / 0;
            }
        }

        public static TermsPolicyUISettings ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils + 49;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                TermsPolicyUI.ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            TermsPolicyUISettings termsPolicyUISettingsColorUtilsCompanion = TermsPolicyUI.ColorUtilsCompanion();
            if (termsPolicyUISettingsColorUtilsCompanion == null) {
                termsPolicyUISettingsColorUtilsCompanion = new TermsPolicyUISettings(0, null, null, null, 15, null);
            }
            int i3 = ColorUtils + 41;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return termsPolicyUISettingsColorUtilsCompanion;
        }

        public static TermsPolicyUISettings.ErrorActions IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 65;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return TermsPolicyUI.IsEnabledMessageCompanion();
            }
            TermsPolicyUI.IsEnabledMessageCompanion();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 123;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static final /* synthetic */ void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 63;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion = null;
        int i5 = i2 + 3;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 56 / 0;
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(TermsPolicyUISettings.ErrorActions errorActions) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 43;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        ColorUtilsCompanion = errorActions;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 109;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ TermsPolicyUISettings ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 47;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        TermsPolicyUISettings termsPolicyUISettings = FlutterError;
        int i4 = i2 + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return termsPolicyUISettings;
    }

    public static final /* synthetic */ TermsPolicyUISettings.ErrorActions IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion;
        }
        throw null;
    }
}
