package br.com.xp.main.v2.main.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/MainTooltip;", "", "<init>", "()V", "ShowTooltipNavigation", "Lbr/com/xp/main/v2/main/presentation/MainTooltip$ShowTooltipNavigation;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class MainTooltip {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/MainTooltip$ShowTooltipNavigation;", "Lbr/com/xp/main/v2/main/presentation/MainTooltip;", "text", "", "position", "", "<init>", "(Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getPosition", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "main_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowTooltipNavigation extends MainTooltip {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final String FlutterError;
        private final int IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ShowTooltipNavigation(String str, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
            this.IsEnabledMessage = i;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            int i2 = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("ShowTooltipNavigation(text=");
            sb.append(str);
            sb.append(", position=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtils + 71;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            return i3 != 0 ? (iHashCode >>> 51) << this.IsEnabledMessage : (iHashCode * 31) + this.IsEnabledMessage;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 99;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.FlutterError;
            int i4 = i2 + 97;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 47 / 0;
            }
            return str;
        }

        public final int IsEnabledMessage() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 97;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                i = this.IsEnabledMessage;
                int i5 = 4 / 0;
            } else {
                i = this.IsEnabledMessage;
            }
            int i6 = i3 + 107;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return i;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils + 29;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowTooltipNavigation)) {
                int i4 = i3 + 95;
                ColorUtils = i4 % 128;
                boolean z = i4 % 2 != 0;
                int i5 = i3 + 79;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 4 / 0;
                }
                return z;
            }
            ShowTooltipNavigation showTooltipNavigation = (ShowTooltipNavigation) other;
            if (!Intrinsics.areEqual(this.FlutterError, showTooltipNavigation.FlutterError)) {
                return false;
            }
            if (this.IsEnabledMessage == showTooltipNavigation.IsEnabledMessage) {
                return true;
            }
            int i7 = ColorUtils;
            int i8 = i7 + 13;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = i7 + 69;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }

        private static ShowTooltipNavigation IsEnabledMessage(String str, int i) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            ShowTooltipNavigation showTooltipNavigation = new ShowTooltipNavigation(str, i);
            int i3 = ColorUtilsCompanion + 17;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 61 / 0;
            }
            return showTooltipNavigation;
        }

        public static /* synthetic */ ShowTooltipNavigation copy$default(ShowTooltipNavigation showTooltipNavigation, String str, int i, int i2, Object obj) {
            int i3 = 2 % 2;
            int i4 = ColorUtilsCompanion + 31;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i4 % 2;
            if ((i2 & 1) != 0) {
                str = showTooltipNavigation.FlutterError;
            }
            if ((i2 & 2) != 0) {
                int i7 = i5 + 77;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                int i9 = showTooltipNavigation.IsEnabledMessage;
                if (i8 == 0) {
                    int i10 = 9 / 0;
                }
                i = i9;
            }
            ShowTooltipNavigation showTooltipNavigationIsEnabledMessage = IsEnabledMessage(str, i);
            int i11 = ColorUtils + 85;
            ColorUtilsCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                return showTooltipNavigationIsEnabledMessage;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private MainTooltip() {
    }

    public /* synthetic */ MainTooltip(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
