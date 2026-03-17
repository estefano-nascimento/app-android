package br.com.xpinc.termspolicy.ui;

import android.content.Context;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.termspolicy.ui.TermsPolicyUISettings;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u001e\u001f !\"#B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001a\u0010\u0017\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u0017\u0010\u001d"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings;", "", "", "p0", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$TermsList;", "p1", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$TermDetail;", "p2", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$LgpdDialog;", "p3", "<init>", "(ILbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$TermsList;Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$TermDetail;Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$LgpdDialog;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$TermsList;", "ColorUtils", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$TermDetail;", "()Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$TermDetail;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$LgpdDialog;", "()Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$LgpdDialog;", "Image", "LgpdDialog", "TermsList", "TermDetail", "ErrorActions", "ErrorAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermsPolicyUISettings {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final TermDetail ColorUtils;
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TermsList IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LgpdDialog IsEnabledMessage;

    private TermsPolicyUISettings(int i, TermsList termsList, TermDetail termDetail, LgpdDialog lgpdDialog) {
        Intrinsics.checkNotNullParameter(termsList, "");
        Intrinsics.checkNotNullParameter(termDetail, "");
        Intrinsics.checkNotNullParameter(lgpdDialog, "");
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessageCompanion = termsList;
        this.ColorUtils = termDetail;
        this.IsEnabledMessage = lgpdDialog;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ TermsPolicyUISettings(int r19, br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.TermsList r20, br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.TermDetail r21, br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.LgpdDialog r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
        /*
            r18 = this;
            r0 = r23 & 1
            r1 = 2
            if (r0 == 0) goto L13
            int r0 = br.com.xpinc.termspolicy.ui.R.layout.FlutterError
            int r2 = br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.WakelockPlusApiCompanion
            int r2 = r2 + 41
            int r3 = r2 % 128
            br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.FlutterError = r3
            int r2 = r2 % r1
            int r2 = r1 % r1
            goto L15
        L13:
            r0 = r19
        L15:
            r2 = r23 & 2
            r3 = 0
            if (r2 == 0) goto L2f
            br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$TermsList r2 = new br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$TermsList
            r4 = 1
            r2.<init>(r3, r4, r3)
            int r4 = br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.FlutterError
            int r4 = r4 + 99
            int r5 = r4 % 128
            br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.WakelockPlusApiCompanion = r5
            int r4 = r4 % r1
            if (r4 != 0) goto L2c
            goto L31
        L2c:
            int r4 = r1 % r1
            goto L31
        L2f:
            r2 = r20
        L31:
            r4 = r23 & 4
            if (r4 == 0) goto L3c
            br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$TermDetail r4 = new br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$TermDetail
            r5 = 3
            r4.<init>(r3, r3, r5, r3)
            goto L3e
        L3c:
            r4 = r21
        L3e:
            r3 = r23 & 8
            if (r3 == 0) goto L63
            br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$LgpdDialog r3 = new br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$LgpdDialog
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 1023(0x3ff, float:1.434E-42)
            r17 = 0
            r5 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            int r5 = br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.WakelockPlusApiCompanion
            int r5 = r5 + 35
            int r6 = r5 % 128
            br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.FlutterError = r6
            int r5 = r5 % r1
            int r1 = r1 % r1
            r1 = r18
            goto L67
        L63:
            r1 = r18
            r3 = r22
        L67:
            r1.<init>(r0, r2, r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.<init>(int, br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$TermsList, br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$TermDetail, br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$LgpdDialog, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image;", "", "<init>", "()V", "Resource", "Remote", CoreConstants.Wrapper.Name.NONE, "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image$None;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image$Remote;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image$Resource;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Image {
        private Image() {
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image$None;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class None extends Image {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;
            public static final None INSTANCE = new None();

            private None() {
                super(null);
            }

            static {
                int i = ColorUtilsCompanion + 65;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\n8\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\f"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image$Remote;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Remote extends Image {
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final String ColorUtils;

            public final String toString() {
                int i = 2 % 2;
                String str = this.ColorUtils;
                StringBuilder sb = new StringBuilder("Remote(ColorUtils=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtils + 115;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 83;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.ColorUtils.hashCode();
                int i4 = IsEnabledMessage + 67;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            public final String IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 49;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                String str = this.ColorUtils;
                int i5 = i3 + 111;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return str;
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
                if (p0 instanceof Remote) {
                    if (Intrinsics.areEqual(this.ColorUtils, ((Remote) p0).ColorUtils)) {
                        return true;
                    }
                    int i2 = ColorUtils + 61;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    return false;
                }
                int i4 = IsEnabledMessage + 59;
                int i5 = i4 % 128;
                ColorUtils = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 109;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    return false;
                }
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\t"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image$Resource;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Resource extends Image {
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final int ColorUtils;

            public final String toString() {
                int i = 2 % 2;
                int i2 = this.ColorUtils;
                StringBuilder sb = new StringBuilder("Resource(ColorUtils=");
                sb.append(i2);
                sb.append(")");
                String string = sb.toString();
                int i3 = FlutterError + 77;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return string;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtils + 21;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return this.ColorUtils;
                }
                throw null;
            }

            public final int ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtils + 45;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                int i5 = this.ColorUtils;
                int i6 = i3 + 17;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return i5;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = FlutterError + 43;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof Resource)) {
                    int i4 = FlutterError + 71;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
                if (this.ColorUtils == ((Resource) p0).ColorUtils) {
                    return true;
                }
                int i6 = ColorUtils + 125;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
        }

        public /* synthetic */ Image(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001c\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010 \u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017R\u001c\u0010!\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b!\u0010\u0017R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u001c\u0010\u0017R\u001c\u0010#\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b#\u0010\u0017R\u001a\u0010\u001f\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b\u001d\u0010%R\u001a\u0010\u001a\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b\"\u0010%R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b \u0010\u0017R\u001c\u0010&\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b&\u0010\u0017"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$LgpdDialog;", "", "", "p0", "", "p1", "p2", "p3", "p4", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image;", "p5", "p6", "p7", "p8", "p9", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image;Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ToggleMessageCompanion", "Z", "WakelockPlusApi", "()Z", "ColorUtilsCompanion", "ToggleMessage", "Ljava/lang/String;", "WakelockPlusApiCompanion", "FlutterError", "ColorUtils", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image;", "()Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$Image;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LgpdDialog {
        private static int ArtificialStackFrames = 0;
        private static int WakelockPlusApiCodec = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Image WakelockPlusApi;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ToggleMessageCompanion;
        private final String Messages_gKt;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final boolean ColorUtilsCompanion;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private final Image WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final String ToggleMessage;

        public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
            int i7 = ~i;
            int i8 = ~i2;
            int i9 = ~(i7 | i8);
            int i10 = ~i5;
            int i11 = ~(i8 | i10);
            int i12 = i9 | i11;
            int i13 = (~(i5 | i8 | i)) | (~(i7 | i2)) | (~(i10 | i7));
            int i14 = i + i2 + i4 + ((-1336646162) * i6) + (1706069763 * i3);
            int i15 = i14 * i14;
            int i16 = ((i * (-1709230891)) - 203685888) + ((-1709230891) * i2) + ((-1137600936) * i12) + (568800468 * i11) + ((-568800468) * i13) + (2016935936 * i4) + ((-602931200) * i6) + ((-1331167232) * i3) + ((-1604583424) * i15);
            int i17 = ((i * 112646815) - 831444653) + (i2 * 112646815) + (i12 * 520) + (i11 * (-260)) + (i13 * 260) + (i4 * 112647075) + (i6 * (-2078048118)) + (i3 * (-2015059991)) + (i15 * (-829161472));
            return i16 + ((i17 * i17) * (-1266417664)) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
        }

        private LgpdDialog(boolean z, String str, String str2, String str3, String str4, Image image, Image image2, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(image, "");
            Intrinsics.checkNotNullParameter(image2, "");
            this.ColorUtilsCompanion = z;
            this.FlutterError = str;
            this.ColorUtils = str2;
            this.IsEnabledMessage = str3;
            this.IsEnabledMessageCompanion = str4;
            this.WakelockPlusApiCompanion = image;
            this.WakelockPlusApi = image2;
            this.ToggleMessage = str5;
            this.ToggleMessageCompanion = str6;
            this.Messages_gKt = str7;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ LgpdDialog(boolean z, String str, String str2, String str3, String str4, Image image, Image image2, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            String str8;
            String str9;
            String str10;
            Image.None none;
            Image.None none2;
            String str11;
            if ((i & 1) != 0) {
                int i2 = WakelockPlusApiCodec + 39;
                int i3 = i2 % 128;
                ArtificialStackFrames = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 7;
                WakelockPlusApiCodec = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 2 % 2;
                }
                z2 = true;
            } else {
                z2 = z;
            }
            if ((i & 2) != 0) {
                int i7 = ArtificialStackFrames + 115;
                WakelockPlusApiCodec = i7 % 128;
                if (i7 % 2 == 0) {
                    throw null;
                }
                str8 = "";
            } else {
                str8 = str;
            }
            String str12 = (i & 4) != 0 ? "" : str2;
            if ((i & 8) != 0) {
                int i8 = ArtificialStackFrames + 33;
                WakelockPlusApiCodec = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 2 % 2;
                }
                str9 = "";
            } else {
                str9 = str3;
            }
            if ((i & 16) != 0) {
                int i10 = WakelockPlusApiCodec + 101;
                ArtificialStackFrames = i10 % 128;
                int i11 = i10 % 2;
                str10 = "";
            } else {
                str10 = str4;
            }
            if ((i & 32) != 0) {
                int i12 = ArtificialStackFrames + 35;
                WakelockPlusApiCodec = i12 % 128;
                int i13 = i12 % 2;
                none = Image.None.INSTANCE;
                int i14 = 2 % 2;
            } else {
                none = image;
            }
            if ((i & 64) != 0) {
                none2 = Image.None.INSTANCE;
                int i15 = 2 % 2;
            } else {
                none2 = image2;
            }
            if ((i & 128) != 0) {
                int i16 = WakelockPlusApiCodec + 11;
                ArtificialStackFrames = i16 % 128;
                if (i16 % 2 != 0) {
                    throw null;
                }
                int i17 = 2 % 2;
                str11 = "";
            } else {
                str11 = str5;
            }
            this(z2, str8, str12, str9, str10, none, none2, str11, (i & 256) != 0 ? "" : str6, (i & 512) == 0 ? str7 : "");
        }

        private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
            LgpdDialog lgpdDialog = (LgpdDialog) objArr[0];
            Object obj = objArr[1];
            int i = 2 % 2;
            int i2 = ArtificialStackFrames;
            int i3 = i2 + 103;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            if (lgpdDialog == obj) {
                return true;
            }
            if (!(obj instanceof LgpdDialog)) {
                int i5 = i2 + 87;
                WakelockPlusApiCodec = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            LgpdDialog lgpdDialog2 = (LgpdDialog) obj;
            if (lgpdDialog.ColorUtilsCompanion != lgpdDialog2.ColorUtilsCompanion) {
                return false;
            }
            if (!Intrinsics.areEqual(lgpdDialog.FlutterError, lgpdDialog2.FlutterError)) {
                int i7 = WakelockPlusApiCodec + 33;
                ArtificialStackFrames = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if ((!Intrinsics.areEqual(lgpdDialog.ColorUtils, lgpdDialog2.ColorUtils)) || !Intrinsics.areEqual(lgpdDialog.IsEnabledMessage, lgpdDialog2.IsEnabledMessage)) {
                return false;
            }
            if (!Intrinsics.areEqual(lgpdDialog.IsEnabledMessageCompanion, lgpdDialog2.IsEnabledMessageCompanion)) {
                int i9 = WakelockPlusApiCodec + 95;
                ArtificialStackFrames = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(lgpdDialog.WakelockPlusApiCompanion, lgpdDialog2.WakelockPlusApiCompanion)) {
                int i11 = WakelockPlusApiCodec + 115;
                ArtificialStackFrames = i11 % 128;
                int i12 = i11 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(lgpdDialog.WakelockPlusApi, lgpdDialog2.WakelockPlusApi)) {
                int i13 = WakelockPlusApiCodec + 79;
                ArtificialStackFrames = i13 % 128;
                int i14 = i13 % 2;
                return false;
            }
            if (Intrinsics.areEqual(lgpdDialog.ToggleMessage, lgpdDialog2.ToggleMessage)) {
                return !(Intrinsics.areEqual(lgpdDialog.ToggleMessageCompanion, lgpdDialog2.ToggleMessageCompanion) ^ true) && Intrinsics.areEqual(lgpdDialog.Messages_gKt, lgpdDialog2.Messages_gKt);
            }
            int i15 = ArtificialStackFrames + 105;
            WakelockPlusApiCodec = i15 % 128;
            return Boolean.valueOf(i15 % 2 == 0);
        }

        private static /* synthetic */ Object FlutterError(Object[] objArr) {
            LgpdDialog lgpdDialog = (LgpdDialog) objArr[0];
            int i = 2 % 2;
            int i2 = ArtificialStackFrames;
            int i3 = i2 + 67;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            boolean z = lgpdDialog.ColorUtilsCompanion;
            int i5 = i2 + 107;
            WakelockPlusApiCodec = i5 % 128;
            if (i5 % 2 != 0) {
                return Boolean.valueOf(z);
            }
            int i6 = 19 / 0;
            return Boolean.valueOf(z);
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.ColorUtilsCompanion;
            String str = this.FlutterError;
            String str2 = this.ColorUtils;
            String str3 = this.IsEnabledMessage;
            String str4 = this.IsEnabledMessageCompanion;
            Image image = this.WakelockPlusApiCompanion;
            Image image2 = this.WakelockPlusApi;
            String str5 = this.ToggleMessage;
            String str6 = this.ToggleMessageCompanion;
            String str7 = this.Messages_gKt;
            StringBuilder sb = new StringBuilder("LgpdDialog(ColorUtilsCompanion=");
            sb.append(z);
            sb.append(", FlutterError=");
            sb.append(str);
            sb.append(", ColorUtils=");
            sb.append(str2);
            sb.append(", IsEnabledMessage=");
            sb.append(str3);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(str4);
            sb.append(", WakelockPlusApiCompanion=");
            sb.append(image);
            sb.append(", WakelockPlusApi=");
            sb.append(image2);
            sb.append(", ToggleMessage=");
            sb.append(str5);
            sb.append(", ToggleMessageCompanion=");
            sb.append(str6);
            sb.append(", Messages_gKt=");
            sb.append(str7);
            sb.append(")");
            String string = sb.toString();
            int i2 = WakelockPlusApiCodec + 53;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0028 A[PHI: r1 r3 r4
          0x0028: PHI (r1v26 int) = (r1v5 int), (r1v28 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
          0x0028: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
          0x0028: PHI (r4v5 int) = (r4v0 int), (r4v6 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[PHI: r1 r4
          0x0026: PHI (r1v6 int) = (r1v5 int), (r1v28 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
          0x0026: PHI (r4v1 int) = (r4v0 int), (r4v6 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int hashCode() {
            /*
                r12 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.LgpdDialog.WakelockPlusApiCodec
                int r1 = r1 + 101
                int r2 = r1 % 128
                br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.LgpdDialog.ArtificialStackFrames = r2
                int r1 = r1 % r0
                r2 = 0
                if (r1 == 0) goto L1b
                boolean r1 = r12.ColorUtilsCompanion
                int r1 = kotlin.UByte$$ExternalSyntheticBackport0.m(r1)
                java.lang.String r3 = r12.FlutterError
                r4 = 1
                if (r3 != 0) goto L28
                goto L26
            L1b:
                boolean r1 = r12.ColorUtilsCompanion
                int r1 = kotlin.UByte$$ExternalSyntheticBackport0.m(r1)
                java.lang.String r3 = r12.FlutterError
                r4 = r2
                if (r3 != 0) goto L28
            L26:
                r3 = r2
                goto L2c
            L28:
                int r3 = r3.hashCode()
            L2c:
                java.lang.String r5 = r12.ColorUtils
                if (r5 != 0) goto L3b
                int r5 = br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.LgpdDialog.WakelockPlusApiCodec
                int r5 = r5 + 125
                int r6 = r5 % 128
                br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.LgpdDialog.ArtificialStackFrames = r6
                int r5 = r5 % r0
                r5 = r2
                goto L3f
            L3b:
                int r5 = r5.hashCode()
            L3f:
                java.lang.String r6 = r12.IsEnabledMessage
                if (r6 != 0) goto L4e
                int r6 = br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.LgpdDialog.ArtificialStackFrames
                int r6 = r6 + 113
                int r7 = r6 % 128
                br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.LgpdDialog.WakelockPlusApiCodec = r7
                int r6 = r6 % r0
                r6 = r2
                goto L52
            L4e:
                int r6 = r6.hashCode()
            L52:
                java.lang.String r7 = r12.IsEnabledMessageCompanion
                if (r7 != 0) goto L58
                r7 = r2
                goto L5c
            L58:
                int r7 = r7.hashCode()
            L5c:
                br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$Image r8 = r12.WakelockPlusApiCompanion
                int r8 = r8.hashCode()
                br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$Image r9 = r12.WakelockPlusApi
                int r9 = r9.hashCode()
                java.lang.String r10 = r12.ToggleMessage
                if (r10 != 0) goto L7b
                int r10 = br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.LgpdDialog.ArtificialStackFrames
                int r10 = r10 + 23
                int r11 = r10 % 128
                br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.LgpdDialog.WakelockPlusApiCodec = r11
                int r10 = r10 % r0
                if (r10 != 0) goto L79
                int r0 = r0 / 3
            L79:
                r0 = r2
                goto L7f
            L7b:
                int r0 = r10.hashCode()
            L7f:
                java.lang.String r10 = r12.ToggleMessageCompanion
                if (r10 != 0) goto L84
                goto L88
            L84:
                int r2 = r10.hashCode()
            L88:
                java.lang.String r10 = r12.Messages_gKt
                if (r10 == 0) goto L90
                int r4 = r10.hashCode()
            L90:
                int r1 = r1 * 31
                int r1 = r1 + r3
                int r1 = r1 * 31
                int r1 = r1 + r5
                int r1 = r1 * 31
                int r1 = r1 + r6
                int r1 = r1 * 31
                int r1 = r1 + r7
                int r1 = r1 * 31
                int r1 = r1 + r8
                int r1 = r1 * 31
                int r1 = r1 + r9
                int r1 = r1 * 31
                int r1 = r1 + r0
                int r1 = r1 * 31
                int r1 = r1 + r2
                int r1 = r1 * 31
                int r1 = r1 + r4
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.LgpdDialog.hashCode():int");
        }

        public final String WakelockPlusApiCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec;
            int i3 = i2 + 107;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            String str = this.FlutterError;
            int i5 = i2 + 91;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 75 / 0;
            }
            return str;
        }

        public final String Messages_gKt() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec;
            int i3 = i2 + 41;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            String str = this.Messages_gKt;
            int i5 = i2 + 31;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String ToggleMessageCompanion() {
            int i = 2 % 2;
            int i2 = ArtificialStackFrames;
            int i3 = i2 + 123;
            WakelockPlusApiCodec = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.ToggleMessage;
            int i4 = i2 + 51;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 11 / 0;
            }
            return str;
        }

        public final Image ToggleMessage() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec;
            int i3 = i2 + 97;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            Image image = this.WakelockPlusApiCompanion;
            int i5 = i2 + 89;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 51 / 0;
            }
            return image;
        }

        public final boolean WakelockPlusApi() {
            Object[] objArr = {this};
            return ((Boolean) IsEnabledMessage(-1798444243, 1798444243, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), objArr)).booleanValue();
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec;
            int i3 = i2 + 53;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtils;
            int i5 = i2 + 119;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 55 / 0;
            }
            return str;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec;
            int i3 = i2 + 3;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ToggleMessageCompanion;
            int i5 = i2 + 17;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final Image IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec;
            int i3 = i2 + 89;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            Image image = this.WakelockPlusApi;
            int i5 = i2 + 87;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 == 0) {
                return image;
            }
            throw null;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ArtificialStackFrames;
            int i3 = i2 + 5;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessageCompanion;
            int i5 = i2 + 1;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec + 123;
            int i3 = i2 % 128;
            ArtificialStackFrames = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.IsEnabledMessage;
            int i4 = i3 + 43;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            Object[] objArr = {this, p0};
            return ((Boolean) IsEnabledMessage(-2048605698, 2048605699, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), objArr)).booleanValue();
        }

        public LgpdDialog() {
            this(false, null, null, null, null, null, null, null, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$TermsList;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TermsList {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final String IsEnabledMessageCompanion;

        private TermsList(String str) {
            this.IsEnabledMessageCompanion = str;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ TermsList(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = ColorUtilsCompanion + 99;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 45;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
                str = "";
            }
            this(str);
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("TermsList(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 81;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 105;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessageCompanion;
            if (str == null) {
                int i5 = i2 + 19;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return 0;
            }
            int iHashCode = str.hashCode();
            int i7 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof TermsList)) {
                int i2 = IsEnabledMessage + 57;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((TermsList) p0).IsEnabledMessageCompanion)) {
                int i3 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            int i5 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public TermsList() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0013\u0010\u000e"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$TermDetail;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TermDetail {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtils;

        private TermDetail(String str, String str2) {
            this.ColorUtils = str;
            this.ColorUtilsCompanion = str2;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ TermDetail(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = FlutterError + 45;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
                str = "";
            }
            if ((i & 2) != 0) {
                int i5 = FlutterError;
                int i6 = i5 + 91;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                int i8 = i5 + 31;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                int i10 = 2 % 2;
                str2 = "";
            }
            this(str, str2);
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            String str2 = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("TermDetail(ColorUtils=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 103;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 103;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.ColorUtils;
            int i4 = 0;
            int iHashCode = str == null ? 0 : str.hashCode();
            String str2 = this.ColorUtilsCompanion;
            if (str2 != null) {
                int i5 = IsEnabledMessageCompanion + 49;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                int iHashCode2 = str2.hashCode();
                if (i6 != 0) {
                    int i7 = 53 / 0;
                }
                i4 = iHashCode2;
            }
            return (iHashCode * 31) + i4;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 121;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.ColorUtils;
            int i4 = i3 + 51;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 121;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.ColorUtilsCompanion;
            int i4 = i2 + 87;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 41;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof TermDetail)) {
                return false;
            }
            TermDetail termDetail = (TermDetail) p0;
            if (!Intrinsics.areEqual(this.ColorUtils, termDetail.ColorUtils)) {
                int i3 = FlutterError + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, termDetail.ColorUtilsCompanion)) {
                return true;
            }
            int i5 = IsEnabledMessageCompanion + 65;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        public TermDetail() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\"\b\u0002\u0010\u0007\u001a\u001c\u0012\u0012\u0012\u00100\u0003j\u0007`\u0004¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\u00060\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R6\u0010\u0017\u001a\u001c\u0012\u0012\u0012\u00100\u0003j\u0007`\u0004¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\u00060\u00028\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0019\u001a\u00020\b8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u001c\u0010\u001b\u001a\u00020\b8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u001dR\u001c\u0010\u001e\u001a\u00020\b8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001f\u0010\u001d"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorActions;", "", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "Lkotlin/ParameterName;", "", "p0", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;", "p1", "p2", "p3", "<init>", "(Lkotlin/jvm/functions/Function1;Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion", "()Lkotlin/jvm/functions/Function1;", "FlutterError", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;", "()Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ErrorActions {
        private static int IsEnabledMessageCompanion = 0;
        private static int WakelockPlusApiCompanion = 1;
        private Function1<? super Exception, Unit> ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private ErrorAction IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private ErrorAction ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private ErrorAction FlutterError;

        private ErrorActions(Function1<? super Exception, Unit> function1, ErrorAction errorAction, ErrorAction errorAction2, ErrorAction errorAction3) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(errorAction, "");
            Intrinsics.checkNotNullParameter(errorAction2, "");
            Intrinsics.checkNotNullParameter(errorAction3, "");
            this.ColorUtils = function1;
            this.ColorUtilsCompanion = errorAction;
            this.FlutterError = errorAction2;
            this.IsEnabledMessage = errorAction3;
        }

        public /* synthetic */ ErrorActions(Function1 function1, ErrorAction errorAction, ErrorAction errorAction2, ErrorAction errorAction3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                function1 = new Function1() { // from class: br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$ErrorActions$$ExternalSyntheticLambda0
                    private static int ColorUtils = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i2 = 2 % 2;
                        int i3 = ColorUtils + 113;
                        IsEnabledMessageCompanion = i3 % 128;
                        int i4 = i3 % 2;
                        Unit unitColorUtilsCompanion = TermsPolicyUISettings.ErrorActions.ColorUtilsCompanion((Exception) obj);
                        if (i4 != 0) {
                            int i5 = 52 / 0;
                        }
                        return unitColorUtilsCompanion;
                    }
                };
                int i2 = WakelockPlusApiCompanion + 125;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
            }
            if ((i & 2) != 0) {
                errorAction = new ErrorAction.AlertDialog(null, null, null, 7, null);
                int i5 = 2 % 2;
            }
            errorAction2 = (i & 4) != 0 ? new ErrorAction.AlertDialog(null, null, null, 7, null) : errorAction2;
            if ((i & 8) != 0) {
                errorAction3 = new ErrorAction.AlertDialog(null, null, null, 7, null);
                int i6 = IsEnabledMessageCompanion + 21;
                WakelockPlusApiCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 2 % 2;
                }
            }
            this(function1, errorAction, errorAction2, errorAction3);
        }

        private static final Unit FlutterError(Exception exc) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 17;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(exc, "");
            Unit unit = Unit.INSTANCE;
            int i4 = WakelockPlusApiCompanion + 73;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        public final String toString() {
            int i = 2 % 2;
            Function1<? super Exception, Unit> function1 = this.ColorUtils;
            ErrorAction errorAction = this.ColorUtilsCompanion;
            ErrorAction errorAction2 = this.FlutterError;
            ErrorAction errorAction3 = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("ErrorActions(ColorUtils=");
            sb.append(function1);
            sb.append(", ColorUtilsCompanion=");
            sb.append(errorAction);
            sb.append(", FlutterError=");
            sb.append(errorAction2);
            sb.append(", IsEnabledMessage=");
            sb.append(errorAction3);
            sb.append(")");
            String string = sb.toString();
            int i2 = WakelockPlusApiCompanion + 61;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((this.ColorUtils.hashCode() * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.FlutterError.hashCode()) * 31) + this.IsEnabledMessage.hashCode();
            int i4 = WakelockPlusApiCompanion + 71;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final ErrorAction IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 27;
            WakelockPlusApiCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            ErrorAction errorAction = this.IsEnabledMessage;
            int i4 = i2 + 1;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return errorAction;
            }
            throw null;
        }

        public final ErrorAction IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.FlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ErrorAction ColorUtils() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 75;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            ErrorAction errorAction = this.ColorUtilsCompanion;
            int i5 = i3 + 93;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            return errorAction;
        }

        public final Function1<Exception, Unit> ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion;
            int i3 = i2 + 55;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Function1 function1 = this.ColorUtils;
            int i5 = i2 + 79;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return function1;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessageCompanion + 49;
                WakelockPlusApiCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof ErrorActions)) {
                return false;
            }
            ErrorActions errorActions = (ErrorActions) p0;
            if (!Intrinsics.areEqual(this.ColorUtils, errorActions.ColorUtils)) {
                int i4 = IsEnabledMessageCompanion + 85;
                WakelockPlusApiCompanion = i4 % 128;
                return i4 % 2 == 0;
            }
            if (!Intrinsics.areEqual(this.ColorUtilsCompanion, errorActions.ColorUtilsCompanion) || !Intrinsics.areEqual(this.FlutterError, errorActions.FlutterError) || !Intrinsics.areEqual(this.IsEnabledMessage, errorActions.IsEnabledMessage)) {
                return false;
            }
            int i5 = IsEnabledMessageCompanion + 51;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }

        public ErrorActions() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ Unit ColorUtilsCompanion(Exception exc) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 17;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitFlutterError = FlutterError(exc);
            if (i3 != 0) {
                int i4 = 36 / 0;
            }
            int i5 = WakelockPlusApiCompanion + 39;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 84 / 0;
            }
            return unitFlutterError;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;", "", "<init>", "()V", "AlertDialog", "BlockAction", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction$AlertDialog;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction$BlockAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class ErrorAction {
        private ErrorAction() {
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0010R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction$AlertDialog;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;", "", "p0", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class AlertDialog extends ErrorAction {
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final String ColorUtilsCompanion;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final String FlutterError;
            private final String IsEnabledMessage;

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ AlertDialog(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = IsEnabledMessageCompanion + 51;
                    FlutterError = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i3 = 2 % 3;
                    } else {
                        int i4 = 2 % 2;
                    }
                    str = "";
                }
                str2 = (i & 2) != 0 ? "" : str2;
                if ((i & 4) != 0) {
                    int i5 = IsEnabledMessageCompanion + 53;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    str3 = "";
                }
                this(str, str2, str3);
            }

            private AlertDialog(String str, String str2, String str3) {
                super(null);
                this.ColorUtilsCompanion = str;
                this.IsEnabledMessage = str2;
                this.FlutterError = str3;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.ColorUtilsCompanion;
                String str2 = this.IsEnabledMessage;
                String str3 = this.FlutterError;
                StringBuilder sb = new StringBuilder("AlertDialog(ColorUtilsCompanion=");
                sb.append(str);
                sb.append(", IsEnabledMessage=");
                sb.append(str2);
                sb.append(", FlutterError=");
                sb.append(str3);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 33;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 73 / 0;
                }
                return string;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                String str = this.ColorUtilsCompanion;
                int iHashCode2 = 0;
                if (str == null) {
                    int i2 = FlutterError + 37;
                    int i3 = i2 % 128;
                    IsEnabledMessageCompanion = i3;
                    int i4 = i2 % 2;
                    int i5 = i3 + 105;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    iHashCode = 0;
                } else {
                    iHashCode = str.hashCode();
                }
                String str2 = this.IsEnabledMessage;
                int iHashCode3 = str2 == null ? 0 : str2.hashCode();
                String str3 = this.FlutterError;
                if (str3 != null) {
                    int i7 = FlutterError + 19;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        int iHashCode4 = str3.hashCode();
                        int i8 = 70 / 0;
                        iHashCode2 = iHashCode4;
                    } else {
                        iHashCode2 = str3.hashCode();
                    }
                }
                return (((iHashCode * 31) + iHashCode3) * 31) + iHashCode2;
            }

            public final String ColorUtils() {
                int i = 2 % 2;
                int i2 = FlutterError + 25;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                String str = this.ColorUtilsCompanion;
                int i5 = i3 + 39;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public final String ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 97;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                String str = this.FlutterError;
                int i5 = i2 + 25;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 53 / 0;
                }
                return str;
            }

            public final String FlutterError() {
                String str;
                int i = 2 % 2;
                int i2 = FlutterError + 89;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                if (i2 % 2 != 0) {
                    str = this.IsEnabledMessage;
                    int i4 = 53 / 0;
                } else {
                    str = this.IsEnabledMessage;
                }
                int i5 = i3 + 53;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return str;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
            
                if ((r6 instanceof br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog) != false) goto L13;
             */
            /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
            
                return false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
            
                r6 = (br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog) r6;
             */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
            
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtilsCompanion, r6.ColorUtilsCompanion)) == true) goto L27;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessage, r6.IsEnabledMessage) != false) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
            
                r6 = br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog.FlutterError + 23;
                r1 = r6 % 128;
                br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog.IsEnabledMessageCompanion = r1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
            
                if ((r6 % 2) == 0) goto L20;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
            
                r3 = false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
            
                r1 = r1 + 87;
                br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog.FlutterError = r1 % 128;
                r1 = r1 % 2;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
            
                return r3;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r5.FlutterError, r6.FlutterError) != false) goto L26;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
            
                return false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
            
                return true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
            
                return false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
            
                if (r5 == r6) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
            
                if (r5 == r6) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
            
                r2 = r2 + 79;
                br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog.IsEnabledMessageCompanion = r2 % 128;
                r2 = r2 % 2;
             */
            /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
            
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
                    int r1 = br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog.IsEnabledMessageCompanion
                    int r1 = r1 + 27
                    int r2 = r1 % 128
                    br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog.FlutterError = r2
                    int r1 = r1 % r0
                    r3 = 1
                    r4 = 0
                    if (r1 != 0) goto L16
                    r1 = 28
                    int r1 = r1 / r4
                    if (r5 != r6) goto L20
                    goto L18
                L16:
                    if (r5 != r6) goto L20
                L18:
                    int r2 = r2 + 79
                    int r6 = r2 % 128
                    br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog.IsEnabledMessageCompanion = r6
                    int r2 = r2 % r0
                    return r3
                L20:
                    boolean r1 = r6 instanceof br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog
                    if (r1 != 0) goto L25
                    return r4
                L25:
                    br.com.xpinc.termspolicy.ui.TermsPolicyUISettings$ErrorAction$AlertDialog r6 = (br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog) r6
                    java.lang.String r1 = r5.ColorUtilsCompanion
                    java.lang.String r2 = r6.ColorUtilsCompanion
                    boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                    r1 = r1 ^ r3
                    if (r1 == r3) goto L5d
                    java.lang.String r1 = r5.IsEnabledMessage
                    java.lang.String r2 = r6.IsEnabledMessage
                    boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                    if (r1 != 0) goto L51
                    int r6 = br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog.FlutterError
                    int r6 = r6 + 23
                    int r1 = r6 % 128
                    br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog.IsEnabledMessageCompanion = r1
                    int r6 = r6 % r0
                    if (r6 == 0) goto L48
                    goto L49
                L48:
                    r3 = r4
                L49:
                    int r1 = r1 + 87
                    int r6 = r1 % 128
                    br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog.FlutterError = r6
                    int r1 = r1 % r0
                    return r3
                L51:
                    java.lang.String r0 = r5.FlutterError
                    java.lang.String r6 = r6.FlutterError
                    boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                    if (r6 != 0) goto L5c
                    return r4
                L5c:
                    return r3
                L5d:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.ui.TermsPolicyUISettings.ErrorAction.AlertDialog.equals(java.lang.Object):boolean");
            }

            public AlertDialog() {
                this(null, null, null, 7, null);
            }
        }

        @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fRM\u0010\u0018\u001a8\u0012\u0012\u0012\u00100\u000ej\u0007`\u000f¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0010\u0012\t\u0012\u00070\u0011¢\u0006\u0002\b\u0010\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u0010\u0012\u0004\u0012\u00020\u00130\r8\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction$BlockAction;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/Function3;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "Lkotlin/ParameterName;", "Landroid/content/Context;", "Lkotlin/Function0;", "", "IsEnabledMessage", "Lkotlin/jvm/functions/Function3;", "ColorUtils", "()Lkotlin/jvm/functions/Function3;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class BlockAction extends ErrorAction {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final Function3<Exception, Context, Function0<Unit>, Unit> FlutterError;

            public final String toString() {
                int i = 2 % 2;
                Function3<Exception, Context, Function0<Unit>, Unit> function3 = this.FlutterError;
                StringBuilder sb = new StringBuilder("BlockAction(FlutterError=");
                sb.append(function3);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 20 / 0;
                }
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 87;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Function3<Exception, Context, Function0<Unit>, Unit> function3 = this.FlutterError;
                if (i3 != 0) {
                    return function3.hashCode();
                }
                function3.hashCode();
                throw null;
            }

            public final Function3<Exception, Context, Function0<Unit>, Unit> ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 105;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                Function3<Exception, Context, Function0<Unit>, Unit> function3 = this.FlutterError;
                int i5 = i3 + 59;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return function3;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = IsEnabledMessageCompanion + 83;
                    ColorUtilsCompanion = i2 % 128;
                    return i2 % 2 != 0;
                }
                if (!(p0 instanceof BlockAction)) {
                    int i3 = ColorUtilsCompanion + 9;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    return false;
                }
                if (!Intrinsics.areEqual(this.FlutterError, ((BlockAction) p0).FlutterError)) {
                    return false;
                }
                int i5 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
        }

        public /* synthetic */ ErrorAction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.ColorUtilsCompanion;
        TermsList termsList = this.IsEnabledMessageCompanion;
        TermDetail termDetail = this.ColorUtils;
        LgpdDialog lgpdDialog = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("TermsPolicyUISettings(ColorUtilsCompanion=");
        sb.append(i2);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(termsList);
        sb.append(", ColorUtils=");
        sb.append(termDetail);
        sb.append(", IsEnabledMessage=");
        sb.append(lgpdDialog);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 57;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 38 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((((this.ColorUtilsCompanion * 121) << this.IsEnabledMessageCompanion.hashCode()) - 32) >>> this.ColorUtils.hashCode()) >>> 73) >>> this.IsEnabledMessage.hashCode() : (((((this.ColorUtilsCompanion * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtils.hashCode()) * 31) + this.IsEnabledMessage.hashCode();
        int i3 = WakelockPlusApiCompanion + 89;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final TermDetail ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        TermDetail termDetail = this.ColorUtils;
        int i4 = i3 + 123;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return termDetail;
        }
        obj.hashCode();
        throw null;
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.ColorUtilsCompanion;
        int i6 = i2 + 25;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LgpdDialog IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        LgpdDialog lgpdDialog = this.IsEnabledMessage;
        int i4 = i2 + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return lgpdDialog;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TermsPolicyUISettings)) {
            int i2 = FlutterError + 43;
            WakelockPlusApiCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        TermsPolicyUISettings termsPolicyUISettings = (TermsPolicyUISettings) p0;
        if (this.ColorUtilsCompanion != termsPolicyUISettings.ColorUtilsCompanion) {
            int i3 = WakelockPlusApiCompanion + 85;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, termsPolicyUISettings.IsEnabledMessageCompanion)) {
            int i5 = WakelockPlusApiCompanion + 113;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.ColorUtils, termsPolicyUISettings.ColorUtils)) {
            return Intrinsics.areEqual(this.IsEnabledMessage, termsPolicyUISettings.IsEnabledMessage);
        }
        int i7 = WakelockPlusApiCompanion + 121;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public TermsPolicyUISettings() {
        this(0, null, null, null, 15, null);
    }
}
