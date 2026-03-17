package com.xpinc.soma.cells.cell;

import com.xpinc.soma.avatar.SomaAvatarCircleVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellImageType;", "", "<init>", "()V", "TextOnly", "Icon", "Avatar", "Lcom/xpinc/soma/cells/cell/SomaCellImageType$Avatar;", "Lcom/xpinc/soma/cells/cell/SomaCellImageType$Icon;", "Lcom/xpinc/soma/cells/cell/SomaCellImageType$TextOnly;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaCellImageType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellImageType$TextOnly;", "Lcom/xpinc/soma/cells/cell/SomaCellImageType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TextOnly extends SomaCellImageType {
        public static final TextOnly INSTANCE = new TextOnly();

        private TextOnly() {
            super(null);
        }
    }

    private SomaCellImageType() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0011\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellImageType$Icon;", "Lcom/xpinc/soma/cells/cell/SomaCellImageType;", "", "p0", "p1", "", "p2", "<init>", "(IILjava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Icon extends SomaCellImageType {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        int IsEnabledMessage;

        public /* synthetic */ Icon(int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : str);
        }

        private Icon(int i, int i2, String str) {
            super(null);
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = i2;
            this.ColorUtilsCompanion = str;
        }

        public final String toString() {
            int i = this.IsEnabledMessageCompanion;
            int i2 = this.IsEnabledMessage;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Icon(IsEnabledMessageCompanion=");
            sb.append(i);
            sb.append(", IsEnabledMessage=");
            sb.append(i2);
            sb.append(", ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            int i = this.IsEnabledMessageCompanion;
            int i2 = this.IsEnabledMessage;
            String str = this.ColorUtilsCompanion;
            return (((i * 31) + i2) * 31) + (str == null ? 0 : str.hashCode());
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) p0;
            return this.IsEnabledMessageCompanion == icon.IsEnabledMessageCompanion && this.IsEnabledMessage == icon.IsEnabledMessage && Intrinsics.areEqual(this.ColorUtilsCompanion, icon.ColorUtilsCompanion);
        }

        public Icon() {
            this(0, 0, null, 7, null);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0010\u001a\u00020\r8\u0007¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellImageType$Avatar;", "Lcom/xpinc/soma/cells/cell/SomaCellImageType;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Avatar extends SomaCellImageType {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        final SomaAvatarCircleVO ColorUtils;

        public final String toString() {
            SomaAvatarCircleVO somaAvatarCircleVO = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Avatar(ColorUtils=");
            sb.append(somaAvatarCircleVO);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            return this.ColorUtils.hashCode();
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof Avatar) && Intrinsics.areEqual(this.ColorUtils, ((Avatar) p0).ColorUtils);
        }
    }

    public /* synthetic */ SomaCellImageType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
