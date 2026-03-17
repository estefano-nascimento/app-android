package br.com.xpinc.finance.navigations.model.pix;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToKeyRegisterNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "<init>", "()V", "ToDocumentKey", "ToPhoneKey", "Lbr/com/xpinc/finance/navigations/model/pix/ToKeyRegisterNavDirection$ToDocumentKey;", "Lbr/com/xpinc/finance/navigations/model/pix/ToKeyRegisterNavDirection$ToPhoneKey;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ToKeyRegisterNavDirection implements NavDirection {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToKeyRegisterNavDirection$ToDocumentKey;", "Lbr/com/xpinc/finance/navigations/model/pix/ToKeyRegisterNavDirection;", "", "keyValue", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/pix/ToKeyRegisterNavDirection$ToDocumentKey;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getKeyValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ToDocumentKey extends ToKeyRegisterNavDirection {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        private final String keyValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToDocumentKey(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.keyValue = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.keyValue;
            StringBuilder sb = new StringBuilder("ToDocumentKey(keyValue=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 111;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.keyValue.hashCode();
            int i4 = IsEnabledMessageCompanion + 83;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getKeyValue() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.keyValue;
            int i5 = i3 + 25;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 91;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this != other) {
                return (other instanceof ToDocumentKey) && Intrinsics.areEqual(this.keyValue, ((ToDocumentKey) other).keyValue);
            }
            int i5 = i2 + 7;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }

        public final ToDocumentKey copy(String keyValue) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(keyValue, "");
            ToDocumentKey toDocumentKey = new ToDocumentKey(keyValue);
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return toDocumentKey;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.keyValue;
            }
            throw null;
        }

        public static /* synthetic */ ToDocumentKey copy$default(ToDocumentKey toDocumentKey, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtilsCompanion + 67;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    String str2 = toDocumentKey.keyValue;
                    throw null;
                }
                str = toDocumentKey.keyValue;
            }
            ToDocumentKey toDocumentKeyCopy = toDocumentKey.copy(str);
            int i4 = ColorUtilsCompanion + 19;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return toDocumentKeyCopy;
        }
    }

    private ToKeyRegisterNavDirection() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToKeyRegisterNavDirection$ToPhoneKey;", "Lbr/com/xpinc/finance/navigations/model/pix/ToKeyRegisterNavDirection;", "", "keyValue", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/pix/ToKeyRegisterNavDirection$ToPhoneKey;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getKeyValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ToPhoneKey extends ToKeyRegisterNavDirection {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final String keyValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToPhoneKey(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.keyValue = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.keyValue;
            StringBuilder sb = new StringBuilder("ToPhoneKey(keyValue=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 49;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 0 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 65;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                this.keyValue.hashCode();
                throw null;
            }
            int iHashCode = this.keyValue.hashCode();
            int i3 = IsEnabledMessage + 39;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            obj.hashCode();
            throw null;
        }

        public final String getKeyValue() {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.keyValue;
            int i5 = i3 + 31;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 7;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof ToPhoneKey)) {
                int i4 = IsEnabledMessage + 81;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.keyValue, ((ToPhoneKey) other).keyValue)) {
                int i6 = FlutterError + 87;
                IsEnabledMessage = i6 % 128;
                return i6 % 2 != 0;
            }
            int i7 = IsEnabledMessage + 33;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ToPhoneKey copy(String keyValue) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(keyValue, "");
            ToPhoneKey toPhoneKey = new ToPhoneKey(keyValue);
            int i2 = IsEnabledMessage + 29;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return toPhoneKey;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 7;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.keyValue;
            int i5 = i3 + 9;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ ToPhoneKey copy$default(ToPhoneKey toPhoneKey, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 73;
            IsEnabledMessage = i3 % 128;
            int i4 = i & 1;
            if (i3 % 2 == 0 ? i4 != 0 : i4 != 0) {
                str = toPhoneKey.keyValue;
            }
            ToPhoneKey toPhoneKeyCopy = toPhoneKey.copy(str);
            int i5 = FlutterError + 71;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return toPhoneKeyCopy;
            }
            throw null;
        }
    }

    public /* synthetic */ ToKeyRegisterNavDirection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
