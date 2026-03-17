package com.xpinc.soma.shortcuts.sm;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001a\u0010\u000f\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000b\u0010\u000e\u0082\u0001\u0002\u0012\u0013"}, d2 = {"Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "Ljava/lang/String;", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError", "I", "()I", "ColorUtils", "Normal", "Badge", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Badge;", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Normal;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaShortcutSMVO {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    private SomaShortcutSMVO(String str, int i) {
        this.IsEnabledMessageCompanion = str;
        this.ColorUtils = i;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\r"}, d2 = {"Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Normal;", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Normal extends SomaShortcutSMVO {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Normal(String str, int i) {
            super(str, i, null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
            this.ColorUtilsCompanion = i;
        }

        public final String toString() {
            String str = this.IsEnabledMessage;
            int i = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Normal(IsEnabledMessage=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(i);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            return (this.IsEnabledMessage.hashCode() * 31) + this.ColorUtilsCompanion;
        }

        @Override // com.xpinc.soma.shortcuts.sm.SomaShortcutSMVO
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final String getIsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }

        @Override // com.xpinc.soma.shortcuts.sm.SomaShortcutSMVO
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtilsCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Normal)) {
                return false;
            }
            Normal normal = (Normal) p0;
            return Intrinsics.areEqual(this.IsEnabledMessage, normal.IsEnabledMessage) && this.ColorUtilsCompanion == normal.ColorUtilsCompanion;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012"}, d2 = {"Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Badge;", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;", "", "p0", "", "p1", "p2", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "I", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Badge extends SomaShortcutSMVO {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final String ColorUtils;
        private final String IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Badge(String str, int i, String str2) {
            super(str, i, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.IsEnabledMessage = str;
            this.ColorUtilsCompanion = i;
            this.ColorUtils = str2;
        }

        public final String toString() {
            String str = this.IsEnabledMessage;
            int i = this.ColorUtilsCompanion;
            String str2 = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Badge(IsEnabledMessage=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(i);
            sb.append(", ColorUtils=");
            sb.append(str2);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            return (((this.IsEnabledMessage.hashCode() * 31) + this.ColorUtilsCompanion) * 31) + this.ColorUtils.hashCode();
        }

        @Override // com.xpinc.soma.shortcuts.sm.SomaShortcutSMVO
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final String getIsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }

        @Override // com.xpinc.soma.shortcuts.sm.SomaShortcutSMVO
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtilsCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) p0;
            return Intrinsics.areEqual(this.IsEnabledMessage, badge.IsEnabledMessage) && this.ColorUtilsCompanion == badge.ColorUtilsCompanion && Intrinsics.areEqual(this.ColorUtils, badge.ColorUtils);
        }
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public String getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public int getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ SomaShortcutSMVO(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i);
    }
}
