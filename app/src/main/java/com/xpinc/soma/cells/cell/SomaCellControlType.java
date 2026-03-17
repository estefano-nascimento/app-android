package com.xpinc.soma.cells.cell;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\u000b\f\r\u000e"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellControlType;", "", "<init>", "()V", CoreConstants.Wrapper.Name.NONE, "Interaction", "More", "ChevronRight", "Checkbox", "Value", "ValueWithChevronRight", "Lcom/xpinc/soma/cells/cell/SomaCellControlType$Interaction;", "Lcom/xpinc/soma/cells/cell/SomaCellControlType$None;", "Lcom/xpinc/soma/cells/cell/SomaCellControlType$Value;", "Lcom/xpinc/soma/cells/cell/SomaCellControlType$ValueWithChevronRight;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaCellControlType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellControlType$None;", "Lcom/xpinc/soma/cells/cell/SomaCellControlType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class None extends SomaCellControlType {
        public static final None INSTANCE = new None();

        private None() {
            super(null);
        }
    }

    private SomaCellControlType() {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellControlType$Interaction;", "Lcom/xpinc/soma/cells/cell/SomaCellControlType;", "", "p0", "<init>", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Interaction extends SomaCellControlType {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final String IsEnabledMessageCompanion;

        public Interaction(String str) {
            super(null);
            this.IsEnabledMessageCompanion = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellControlType$More;", "Lcom/xpinc/soma/cells/cell/SomaCellControlType$Interaction;", "", "p0", "<init>", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class More extends Interaction {
        public /* synthetic */ More(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        private More(String str) {
            super(str);
        }

        public More() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellControlType$ChevronRight;", "Lcom/xpinc/soma/cells/cell/SomaCellControlType$Interaction;", "", "p0", "<init>", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChevronRight extends Interaction {
        public /* synthetic */ ChevronRight(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public ChevronRight(String str) {
            super(str);
        }

        public ChevronRight() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellControlType$Checkbox;", "Lcom/xpinc/soma/cells/cell/SomaCellControlType$Interaction;", "", "p0", "<init>", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Checkbox extends Interaction {
        public /* synthetic */ Checkbox(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        private Checkbox(String str) {
            super(str);
        }

        public Checkbox() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\b\u001a\u00020\u00048\u0007¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellControlType$Value;", "Lcom/xpinc/soma/cells/cell/SomaCellControlType;", "", "p0", "Lcom/xpinc/soma/cells/cell/SomaCellValueTextColorType;", "p1", "<init>", "(Ljava/lang/String;Lcom/xpinc/soma/cells/cell/SomaCellValueTextColorType;)V", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils", "ColorUtilsCompanion", "Lcom/xpinc/soma/cells/cell/SomaCellValueTextColorType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Value extends SomaCellControlType {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final SomaCellValueTextColorType IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        final String ColorUtils;

        public /* synthetic */ Value(String str, SomaCellValueTextColorType somaCellValueTextColorType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? SomaCellValueTextColorType.FlutterError : somaCellValueTextColorType);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Value(String str, SomaCellValueTextColorType somaCellValueTextColorType) {
            super(null);
            Intrinsics.checkNotNullParameter(somaCellValueTextColorType, "");
            this.ColorUtils = str;
            this.IsEnabledMessageCompanion = somaCellValueTextColorType;
        }

        public Value() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00048\u0007¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellControlType$ValueWithChevronRight;", "Lcom/xpinc/soma/cells/cell/SomaCellControlType;", "", "p0", "Lcom/xpinc/soma/cells/cell/SomaCellValueTextColorType;", "p1", "p2", "<init>", "(Ljava/lang/String;Lcom/xpinc/soma/cells/cell/SomaCellValueTextColorType;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtils", "Lcom/xpinc/soma/cells/cell/SomaCellValueTextColorType;", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ValueWithChevronRight extends SomaCellControlType {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        final SomaCellValueTextColorType ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final String ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final String IsEnabledMessageCompanion;

        public /* synthetic */ ValueWithChevronRight(String str, SomaCellValueTextColorType somaCellValueTextColorType, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? SomaCellValueTextColorType.FlutterError : somaCellValueTextColorType, (i & 4) != 0 ? null : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ValueWithChevronRight(String str, SomaCellValueTextColorType somaCellValueTextColorType, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(somaCellValueTextColorType, "");
            this.ColorUtils = str;
            this.ColorUtilsCompanion = somaCellValueTextColorType;
            this.IsEnabledMessageCompanion = str2;
        }

        public final String toString() {
            String str = this.ColorUtils;
            SomaCellValueTextColorType somaCellValueTextColorType = this.ColorUtilsCompanion;
            String str2 = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("ValueWithChevronRight(ColorUtils=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(somaCellValueTextColorType);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(str2);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            String str = this.ColorUtils;
            int iHashCode = str == null ? 0 : str.hashCode();
            int iHashCode2 = this.ColorUtilsCompanion.hashCode();
            String str2 = this.IsEnabledMessageCompanion;
            return (((iHashCode * 31) + iHashCode2) * 31) + (str2 != null ? str2.hashCode() : 0);
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ValueWithChevronRight)) {
                return false;
            }
            ValueWithChevronRight valueWithChevronRight = (ValueWithChevronRight) p0;
            return Intrinsics.areEqual(this.ColorUtils, valueWithChevronRight.ColorUtils) && this.ColorUtilsCompanion == valueWithChevronRight.ColorUtilsCompanion && Intrinsics.areEqual(this.IsEnabledMessageCompanion, valueWithChevronRight.IsEnabledMessageCompanion);
        }

        public ValueWithChevronRight() {
            this(null, null, null, 7, null);
        }
    }

    public /* synthetic */ SomaCellControlType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
