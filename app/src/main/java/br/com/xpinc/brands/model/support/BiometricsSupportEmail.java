package br.com.xpinc.brands.model.support;

import com.google.android.gms.common.Scopes;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/brands/model/support/BiometricsSupportEmail;", "", "", "brandName", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/brands/model/support/BiometricsSupportEmail;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getEmail", Scopes.EMAIL, "Email"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BiometricsSupportEmail {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String brandName;

    public BiometricsSupportEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.brandName = str;
    }

    public final String getEmail() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Email.Companion companion = Email.INSTANCE;
        String value = Email.Companion.ColorUtils(this.brandName).getValue();
        int i4 = ColorUtilsCompanion + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return value;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/brands/model/support/BiometricsSupportEmail$Email;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "RICO", "XP"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Email extends Enum<Email> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Email[] $VALUES;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static int FlutterError;
        private static int IsEnabledMessageCompanion;
        public static final Email RICO = new Email("RICO", 0, "biometria.atendimento@rico.com.vc");
        public static final Email XP = new Email("XP", 1, "atendimento.biometria@xpi.com.br");
        private static final Map<String, Email> map;
        private final String value;

        private Email(String str, int i, String str2) {
            super(str, i);
            this.value = str2;
        }

        static {
            int i = 0;
            Email[] emailArr$values = $values();
            $VALUES = emailArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(emailArr$values);
            Object obj = null;
            INSTANCE = new Companion(null);
            Email[] emailArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(emailArrValues.length), 16));
            int length = emailArrValues.length;
            int i2 = FlutterError + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            while (i < length) {
                Email email = emailArrValues[i];
                linkedHashMap.put(email.name(), email);
                i++;
                int i5 = ColorUtils + 27;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
            map = linkedHashMap;
            int i7 = FlutterError + 41;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/brands/model/support/BiometricsSupportEmail$Email$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/brands/model/support/BiometricsSupportEmail$Email;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/brands/model/support/BiometricsSupportEmail$Email;", "", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            private Companion() {
            }

            public static Email ColorUtils(String p0) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 109;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    Map mapAccess$getMap$cp = Email.access$getMap$cp();
                    String upperCase = p0.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "");
                    throw null;
                }
                Intrinsics.checkNotNullParameter(p0, "");
                Map mapAccess$getMap$cp2 = Email.access$getMap$cp();
                String upperCase2 = p0.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "");
                Email email = (Email) mapAccess$getMap$cp2.get(upperCase2);
                if (email != null) {
                    return email;
                }
                Email email2 = Email.XP;
                int i3 = ColorUtilsCompanion + 61;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return email2;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static Email valueOf(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Email email = (Email) Enum.valueOf(Email.class, str);
            int i4 = IsEnabledMessageCompanion + 109;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return email;
        }

        public static Email[] values() {
            Email[] emailArr;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                emailArr = (Email[]) $VALUES.clone();
                int i3 = 93 / 0;
            } else {
                emailArr = (Email[]) $VALUES.clone();
            }
            int i4 = ColorUtilsCompanion + 17;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return emailArr;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.value;
            int i4 = i3 + 25;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public static EnumEntries<Email> getEntries() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 19;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            EnumEntries<Email> enumEntries = $ENTRIES;
            int i5 = i2 + 113;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return enumEntries;
            }
            throw null;
        }

        public static final /* synthetic */ Map access$getMap$cp() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Map<String, Email> map2 = map;
            int i5 = i3 + 63;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 12 / 0;
            }
            return map2;
        }

        private static final /* synthetic */ Email[] $values() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 43;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Email[] emailArr = {RICO, XP};
            int i5 = i2 + 37;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return emailArr;
            }
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.brandName;
        StringBuilder sb = new StringBuilder("BiometricsSupportEmail(brandName=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.brandName.hashCode();
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 89;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof BiometricsSupportEmail)) {
            return false;
        }
        if (Intrinsics.areEqual(this.brandName, ((BiometricsSupportEmail) other).brandName)) {
            return true;
        }
        int i7 = ColorUtilsCompanion + 95;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final BiometricsSupportEmail copy(String brandName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(brandName, "");
        BiometricsSupportEmail biometricsSupportEmail = new BiometricsSupportEmail(brandName);
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return biometricsSupportEmail;
    }

    public static /* synthetic */ BiometricsSupportEmail copy$default(BiometricsSupportEmail biometricsSupportEmail, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            str = biometricsSupportEmail.brandName;
        }
        BiometricsSupportEmail biometricsSupportEmailCopy = biometricsSupportEmail.copy(str);
        int i5 = ColorUtils + 61;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return biometricsSupportEmailCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.brandName;
        }
        throw null;
    }
}
