package br.com.xpinc.credit.rotativeloan.data.response;

import com.squareup.moshi.Json;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0002#$B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse;", "", "", "navigationTitle", "title", "description", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$ReasonResponse;", Constants.REASON, "buttonName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$ReasonResponse;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$ReasonResponse;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$ReasonResponse;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "getTitle", "getDescription", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$ReasonResponse;", "getReason", "getButtonName", "ReasonResponse", "OptionResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanDeactivationReasonResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String buttonName;
    private final String description;
    private final String navigationTitle;
    private final ReasonResponse reason;
    private final String title;

    public RotativeLoanDeactivationReasonResponse(@Json(name = "navigationTitle") String str, @Json(name = "title") String str2, @Json(name = "description") String str3, @Json(name = Constants.REASON) ReasonResponse reasonResponse, @Json(name = "buttonName") String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(reasonResponse, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.navigationTitle = str;
        this.title = str2;
        this.description = str3;
        this.reason = reasonResponse;
        this.buttonName = str4;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$ReasonResponse;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$OptionResponse;", "options", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$ReasonResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getOptions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ReasonResponse {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final List<OptionResponse> options;
        private final String title;

        public ReasonResponse(@Json(name = "title") String str, @Json(name = "options") List<OptionResponse> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.options = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<OptionResponse> list = this.options;
            StringBuilder sb = new StringBuilder("ReasonResponse(title=");
            sb.append(str);
            sb.append(", options=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 57;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.options.hashCode();
            int i4 = ColorUtils + 89;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 113;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 125;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 68 / 0;
            }
            return str;
        }

        public final List<OptionResponse> getOptions() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            List<OptionResponse> list = this.options;
            int i5 = i2 + 125;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReasonResponse)) {
                int i2 = ColorUtils + 115;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 != 0;
            }
            ReasonResponse reasonResponse = (ReasonResponse) other;
            if (!Intrinsics.areEqual(this.title, reasonResponse.title)) {
                int i3 = ColorUtils + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.options, reasonResponse.options)) {
                return true;
            }
            int i5 = ColorUtils + 3;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        public final ReasonResponse copy(@Json(name = "title") String title, @Json(name = "options") List<OptionResponse> options) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(options, "");
            ReasonResponse reasonResponse = new ReasonResponse(title, options);
            int i2 = ColorUtils + 77;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return reasonResponse;
        }

        public final List<OptionResponse> component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 85;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.options;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 97;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.title;
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReasonResponse copy$default(ReasonResponse reasonResponse, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = reasonResponse.title;
                int i3 = ColorUtilsCompanion + 1;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
            if ((i & 2) != 0) {
                int i5 = ColorUtilsCompanion + 13;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                list = reasonResponse.options;
            }
            return reasonResponse.copy(str, list);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$OptionResponse;", "", "", "id", "", "text", "hint", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "copy", "(ILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$OptionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getText", "getHint"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OptionResponse {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String hint;
        private final int id;
        private final String text;

        public OptionResponse(@Json(name = "id") int i, @Json(name = "text") String str, @Json(name = "hint") String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            this.id = i;
            this.text = str;
            this.hint = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.id;
            String str = this.text;
            String str2 = this.hint;
            StringBuilder sb = new StringBuilder("OptionResponse(id=");
            sb.append(i2);
            sb.append(", text=");
            sb.append(str);
            sb.append(", hint=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessageCompanion + 5;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = this.id;
            int iHashCode2 = this.text.hashCode();
            String str = this.hint;
            if (str == null) {
                int i3 = IsEnabledMessageCompanion + 77;
                ColorUtils = i3 % 128;
                iHashCode = i3 % 2 != 0 ? 1 : 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i4 = (((i2 * 31) + iHashCode2) * 31) + iHashCode;
            int i5 = ColorUtils + 85;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return i4;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getText() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 87;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.text;
            int i4 = i2 + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final int getId() {
            int i = 2 % 2;
            int i2 = ColorUtils + 23;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this.id;
            int i6 = i3 + 51;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 74 / 0;
            }
            return i5;
        }

        public final String getHint() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 77;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.hint;
                int i4 = 39 / 0;
            } else {
                str = this.hint;
            }
            int i5 = i2 + 41;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 125;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof OptionResponse)) {
                int i4 = ColorUtils + 101;
                int i5 = i4 % 128;
                IsEnabledMessageCompanion = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 117;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 42 / 0;
                }
                return false;
            }
            OptionResponse optionResponse = (OptionResponse) other;
            if (this.id != optionResponse.id) {
                int i9 = IsEnabledMessageCompanion + 33;
                int i10 = i9 % 128;
                ColorUtils = i10;
                int i11 = i9 % 2;
                int i12 = i10 + 109;
                IsEnabledMessageCompanion = i12 % 128;
                int i13 = i12 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.text, optionResponse.text)) {
                return false;
            }
            if (Intrinsics.areEqual(this.hint, optionResponse.hint)) {
                return true;
            }
            int i14 = ColorUtils + 71;
            IsEnabledMessageCompanion = i14 % 128;
            if (i14 % 2 != 0) {
                return false;
            }
            throw null;
        }

        public final OptionResponse copy(@Json(name = "id") int id, @Json(name = "text") String text, @Json(name = "hint") String hint) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(text, "");
            OptionResponse optionResponse = new OptionResponse(id, text, hint);
            int i2 = ColorUtils + 5;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return optionResponse;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.hint;
            if (i3 != 0) {
                int i4 = 94 / 0;
            }
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 103;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.text;
            int i5 = i3 + 15;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 125;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.id;
            int i6 = i2 + 13;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public static /* synthetic */ OptionResponse copy$default(OptionResponse optionResponse, int i, String str, String str2, int i2, Object obj) {
            int i3 = 2 % 2;
            int i4 = ColorUtils;
            int i5 = i4 + 45;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0 && (i2 & 1) != 0) {
                i = optionResponse.id;
                int i6 = i4 + 53;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            if ((i2 & 2) != 0) {
                str = optionResponse.text;
            }
            if ((i2 & 4) != 0) {
                str2 = optionResponse.hint;
            }
            return optionResponse.copy(i, str, str2);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        String str2 = this.title;
        String str3 = this.description;
        ReasonResponse reasonResponse = this.reason;
        String str4 = this.buttonName;
        StringBuilder sb = new StringBuilder("RotativeLoanDeactivationReasonResponse(navigationTitle=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", reason=");
        sb.append(reasonResponse);
        sb.append(", buttonName=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.navigationTitle.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.reason.hashCode()) * 31) + this.buttonName.hashCode();
        int i4 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final ReasonResponse getReason() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ReasonResponse reasonResponse = this.reason;
        int i5 = i3 + 35;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return reasonResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.navigationTitle;
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getButtonName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonName;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanDeactivationReasonResponse)) {
            int i5 = i3 + 27;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }
        RotativeLoanDeactivationReasonResponse rotativeLoanDeactivationReasonResponse = (RotativeLoanDeactivationReasonResponse) other;
        if (!Intrinsics.areEqual(this.navigationTitle, rotativeLoanDeactivationReasonResponse.navigationTitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, rotativeLoanDeactivationReasonResponse.title)) {
            int i6 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 13 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.description, rotativeLoanDeactivationReasonResponse.description)) {
            int i8 = IsEnabledMessage + 27;
            ColorUtilsCompanion = i8 % 128;
            return i8 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.reason, rotativeLoanDeactivationReasonResponse.reason)) {
            return Intrinsics.areEqual(this.buttonName, rotativeLoanDeactivationReasonResponse.buttonName);
        }
        int i9 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final RotativeLoanDeactivationReasonResponse copy(@Json(name = "navigationTitle") String navigationTitle, @Json(name = "title") String title, @Json(name = "description") String description, @Json(name = Constants.REASON) ReasonResponse reason, @Json(name = "buttonName") String buttonName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(reason, "");
        Intrinsics.checkNotNullParameter(buttonName, "");
        RotativeLoanDeactivationReasonResponse rotativeLoanDeactivationReasonResponse = new RotativeLoanDeactivationReasonResponse(navigationTitle, title, description, reason, buttonName);
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanDeactivationReasonResponse;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.buttonName;
            int i4 = 73 / 0;
        } else {
            str = this.buttonName;
        }
        int i5 = i2 + 3;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final ReasonResponse component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        ReasonResponse reasonResponse = this.reason;
        int i4 = i3 + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return reasonResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.navigationTitle;
        }
        throw null;
    }

    public static /* synthetic */ RotativeLoanDeactivationReasonResponse copy$default(RotativeLoanDeactivationReasonResponse rotativeLoanDeactivationReasonResponse, String str, String str2, String str3, ReasonResponse reasonResponse, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = rotativeLoanDeactivationReasonResponse.navigationTitle;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = rotativeLoanDeactivationReasonResponse.title;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            int i6 = i3 + 9;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str3 = rotativeLoanDeactivationReasonResponse.description;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            reasonResponse = rotativeLoanDeactivationReasonResponse.reason;
        }
        ReasonResponse reasonResponse2 = reasonResponse;
        if ((i & 16) != 0) {
            str4 = rotativeLoanDeactivationReasonResponse.buttonName;
        }
        return rotativeLoanDeactivationReasonResponse.copy(str5, str6, str7, reasonResponse2, str4);
    }
}
