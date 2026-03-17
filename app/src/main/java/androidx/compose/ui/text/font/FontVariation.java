package androidx.compose.ui.text.font;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/text/font/FontVariation;", "", "<init>", "()V", "Setting", "SettingFloat", "SettingInt", "SettingTextUnit", "Settings"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FontVariation {
    public static final FontVariation INSTANCE = new FontVariation();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0005\u001a\u00020\u00078'X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\n\u000b\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/FontVariation$Setting;", "", "Landroidx/compose/ui/unit/Density;", "p0", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;)F", "", "IsEnabledMessage", "()Ljava/lang/String;", "Landroidx/compose/ui/text/font/FontVariation$SettingFloat;", "Landroidx/compose/ui/text/font/FontVariation$SettingInt;", "Landroidx/compose/ui/text/font/FontVariation$SettingTextUnit;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Setting {
        float ColorUtilsCompanion(Density p0);

        /* JADX INFO: renamed from: IsEnabledMessage */
        String getColorUtils();
    }

    private FontVariation() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\u00038\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/ui/text/font/FontVariation$Settings;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "Z", "ColorUtilsCompanion", "()Z", "IsEnabledMessage", "", "Landroidx/compose/ui/text/font/FontVariation$Setting;", "FlutterError", "Ljava/util/List;", "IsEnabledMessageCompanion", "()Ljava/util/List;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Settings {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final boolean IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final List<Setting> ColorUtils;

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof Settings) && Intrinsics.areEqual(this.ColorUtils, ((Settings) p0).ColorUtils);
        }

        public final int hashCode() {
            return this.ColorUtils.hashCode();
        }

        public final List<Setting> IsEnabledMessageCompanion() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final boolean getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\n8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0014\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/compose/ui/text/font/FontVariation$SettingFloat;", "Landroidx/compose/ui/text/font/FontVariation$Setting;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/Density;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;)F", "Ljava/lang/String;", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SettingFloat implements Setting {
        private final float ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof SettingFloat)) {
                return false;
            }
            SettingFloat settingFloat = (SettingFloat) p0;
            return Intrinsics.areEqual(getColorUtils(), settingFloat.getColorUtils()) && this.ColorUtils == settingFloat.ColorUtils;
        }

        public final int hashCode() {
            return (getColorUtils().hashCode() * 31) + Float.floatToIntBits(this.ColorUtils);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FontVariation.Setting(axisName='");
            sb.append(getColorUtils());
            sb.append("', value=");
            sb.append(this.ColorUtils);
            sb.append(')');
            return sb.toString();
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public final float ColorUtilsCompanion(Density p0) {
            return this.ColorUtils;
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final String getColorUtils() {
            return this.IsEnabledMessageCompanion;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\n8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0017\u001a\u00020\u00148\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/font/FontVariation$SettingTextUnit;", "Landroidx/compose/ui/text/font/FontVariation$Setting;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/Density;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;)F", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtils", "Landroidx/compose/ui/unit/TextUnit;", "FlutterError", "J", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SettingTextUnit implements Setting {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final long IsEnabledMessageCompanion;

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public final float ColorUtilsCompanion(Density p0) {
            if (p0 == null) {
                throw new IllegalArgumentException("density must not be null".toString());
            }
            return TextUnit.IsEnabledMessage(this.IsEnabledMessageCompanion) * p0.getIsEnabledMessageCompanion();
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof SettingTextUnit)) {
                return false;
            }
            SettingTextUnit settingTextUnit = (SettingTextUnit) p0;
            return Intrinsics.areEqual(getColorUtils(), settingTextUnit.getColorUtils()) && TextUnit.FlutterError(this.IsEnabledMessageCompanion, settingTextUnit.IsEnabledMessageCompanion);
        }

        public final int hashCode() {
            return (getColorUtils().hashCode() * 31) + TextUnit.ToggleMessageCompanion(this.IsEnabledMessageCompanion);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FontVariation.Setting(axisName='");
            sb.append(getColorUtils());
            sb.append("', value=");
            sb.append((Object) TextUnit.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion));
            sb.append(')');
            return sb.toString();
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final String getColorUtils() {
            return this.ColorUtils;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u000f\u001a\u00020\n8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0014\u0010\u0015\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Landroidx/compose/ui/text/font/FontVariation$SettingInt;", "Landroidx/compose/ui/text/font/FontVariation$Setting;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/Density;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;)F", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SettingInt implements Setting {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof SettingInt)) {
                return false;
            }
            SettingInt settingInt = (SettingInt) p0;
            return Intrinsics.areEqual(getColorUtils(), settingInt.getColorUtils()) && this.IsEnabledMessageCompanion == settingInt.IsEnabledMessageCompanion;
        }

        public final int hashCode() {
            return (getColorUtils().hashCode() * 31) + this.IsEnabledMessageCompanion;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FontVariation.Setting(axisName='");
            sb.append(getColorUtils());
            sb.append("', value=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(')');
            return sb.toString();
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public final float ColorUtilsCompanion(Density p0) {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final String getColorUtils() {
            return this.ColorUtilsCompanion;
        }
    }
}
