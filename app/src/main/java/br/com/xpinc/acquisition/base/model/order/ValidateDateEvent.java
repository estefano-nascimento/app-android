package br.com.xpinc.acquisition.base.model.order;

import br.com.xpinc.acquisition.base.model.AcquisitionValidateDateResponse;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent;", "", "Idle", "ValidateDate", "Loading", "Success", "Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent$Idle;", "Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent$Loading;", "Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent$Success;", "Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent$ValidateDate;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ValidateDateEvent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent$Idle;", "Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Idle implements ValidateDateEvent {
        private static int FlutterError = 1;
        public static final Idle INSTANCE = new Idle();
        private static int IsEnabledMessage;

        private Idle() {
        }

        static {
            int i = FlutterError + 125;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent$ValidateDate;", "Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent;", "", "url", "scheduleDate", "uniqueId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent$ValidateDate;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUrl", "getScheduleDate", "getUniqueId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ValidateDate implements ValidateDateEvent {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String scheduleDate;
        private final String uniqueId;
        private final String url;

        public ValidateDate(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.url = str;
            this.scheduleDate = str2;
            this.uniqueId = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.url;
            String str2 = this.scheduleDate;
            String str3 = this.uniqueId;
            StringBuilder sb = new StringBuilder("ValidateDate(url=");
            sb.append(str);
            sb.append(", scheduleDate=");
            sb.append(str2);
            sb.append(", uniqueId=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 67 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0 ? (((r0 >> 34) + this.scheduleDate.hashCode()) - 7) * this.uniqueId.hashCode() : (((this.url.hashCode() * 31) + this.scheduleDate.hashCode()) * 31) + this.uniqueId.hashCode();
        }

        public final String getUrl() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.url;
            if (i3 != 0) {
                int i4 = 1 / 0;
            }
            return str;
        }

        public final String getUniqueId() {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.uniqueId;
            if (i3 == 0) {
                int i4 = 58 / 0;
            }
            return str;
        }

        public final String getScheduleDate() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.scheduleDate;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidateDate)) {
                int i2 = IsEnabledMessageCompanion + 69;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            ValidateDate validateDate = (ValidateDate) other;
            if (!Intrinsics.areEqual(this.url, validateDate.url)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.scheduleDate, validateDate.scheduleDate)) {
                int i4 = IsEnabledMessageCompanion + 49;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.uniqueId, validateDate.uniqueId)) {
                return true;
            }
            int i6 = IsEnabledMessageCompanion + 31;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final ValidateDate copy(String url, String scheduleDate, String uniqueId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(url, "");
            Intrinsics.checkNotNullParameter(scheduleDate, "");
            Intrinsics.checkNotNullParameter(uniqueId, "");
            ValidateDate validateDate = new ValidateDate(url, scheduleDate, uniqueId);
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return validateDate;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = ColorUtils + 9;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.uniqueId;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 61;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.scheduleDate;
            int i5 = i3 + 39;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 54 / 0;
            }
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 27;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.url;
            int i5 = i2 + 19;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 61 / 0;
            }
            return str;
        }

        public static /* synthetic */ ValidateDate copy$default(ValidateDate validateDate, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 97;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 61;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    String str4 = validateDate.url;
                    throw null;
                }
                str = validateDate.url;
            }
            if ((i & 2) != 0) {
                str2 = validateDate.scheduleDate;
            }
            if ((i & 4) != 0) {
                str3 = validateDate.uniqueId;
            }
            return validateDate.copy(str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent$Loading;", "Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading implements ValidateDateEvent {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        static {
            int i = ColorUtilsCompanion + 83;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 41 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent$Success;", "Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;", "response", "", "uniqueId", "", "changedDate", "<init>", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;Ljava/lang/String;Z)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;Ljava/lang/String;Z)Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent$Success;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;", "getResponse", "Ljava/lang/String;", "getUniqueId", "Z", "getChangedDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success implements ValidateDateEvent {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final boolean changedDate;
        private final AcquisitionValidateDateResponse response;
        private final String uniqueId;

        public Success(AcquisitionValidateDateResponse acquisitionValidateDateResponse, String str, boolean z) {
            Intrinsics.checkNotNullParameter(acquisitionValidateDateResponse, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.response = acquisitionValidateDateResponse;
            this.uniqueId = str;
            this.changedDate = z;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Success(AcquisitionValidateDateResponse acquisitionValidateDateResponse, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 4) != 0) {
                int i2 = FlutterError + 51;
                IsEnabledMessageCompanion = i2 % 128;
                z = i2 % 2 != 0;
                int i3 = 2 % 2;
            }
            this(acquisitionValidateDateResponse, str, z);
        }

        public final String toString() {
            int i = 2 % 2;
            AcquisitionValidateDateResponse acquisitionValidateDateResponse = this.response;
            String str = this.uniqueId;
            boolean z = this.changedDate;
            StringBuilder sb = new StringBuilder("Success(response=");
            sb.append(acquisitionValidateDateResponse);
            sb.append(", uniqueId=");
            sb.append(str);
            sb.append(", changedDate=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 121;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((this.response.hashCode() * 31) + this.uniqueId.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.changedDate);
            int i4 = FlutterError + 51;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 67 / 0;
            }
            return iHashCode;
        }

        public final String getUniqueId() {
            int i = 2 % 2;
            int i2 = FlutterError + 87;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.uniqueId;
            }
            throw null;
        }

        public final AcquisitionValidateDateResponse getResponse() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 1;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            AcquisitionValidateDateResponse acquisitionValidateDateResponse = this.response;
            int i5 = i2 + 39;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return acquisitionValidateDateResponse;
        }

        public final boolean getChangedDate() {
            int i = 2 % 2;
            int i2 = FlutterError + 99;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.changedDate;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 81;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (this == other) {
                int i5 = i3 + 13;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            if (!Intrinsics.areEqual(this.response, success.response) || !Intrinsics.areEqual(this.uniqueId, success.uniqueId)) {
                return false;
            }
            if (this.changedDate == success.changedDate) {
                return true;
            }
            int i7 = FlutterError + 7;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final Success copy(AcquisitionValidateDateResponse response, String uniqueId, boolean changedDate) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(response, "");
            Intrinsics.checkNotNullParameter(uniqueId, "");
            Success success = new Success(response, uniqueId, changedDate);
            int i2 = IsEnabledMessageCompanion + 125;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return success;
        }

        public final boolean component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 13;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.changedDate;
            int i5 = i2 + 105;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 9;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.uniqueId;
            int i5 = i2 + 103;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final AcquisitionValidateDateResponse component1() {
            AcquisitionValidateDateResponse acquisitionValidateDateResponse;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 91;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                acquisitionValidateDateResponse = this.response;
                int i4 = 18 / 0;
            } else {
                acquisitionValidateDateResponse = this.response;
            }
            int i5 = i3 + 83;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return acquisitionValidateDateResponse;
        }

        public static /* synthetic */ Success copy$default(Success success, AcquisitionValidateDateResponse acquisitionValidateDateResponse, String str, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 33;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                acquisitionValidateDateResponse = success.response;
            }
            if ((i & 2) != 0) {
                str = success.uniqueId;
                int i6 = i3 + 73;
                FlutterError = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 5 / 5;
                }
            }
            if ((i & 4) != 0) {
                z = success.changedDate;
            }
            return success.copy(acquisitionValidateDateResponse, str, z);
        }
    }
}
