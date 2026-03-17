package br.com.xpinc.credit.rotativeloan.domain.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0013\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel;", "", "", "navigationTitle", "title", "description", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Reason;", Constants.REASON, "buttonName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Reason;Ljava/lang/String;)V", "Ljava/lang/String;", "getNavigationTitle", "()Ljava/lang/String;", "getTitle", "getDescription", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Reason;", "getReason", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Reason;", "getButtonName", "Reason", "Option"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanDeactivationReasonModel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String buttonName;
    private final String description;
    private final String navigationTitle;
    private final Reason reason;
    private final String title;

    public RotativeLoanDeactivationReasonModel(String str, String str2, String str3, Reason reason, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(reason, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.navigationTitle = str;
        this.title = str2;
        this.description = str3;
        this.reason = reason;
        this.buttonName = str4;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Reason;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Option;", "options", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Reason;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getOptions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Reason {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final List<Option> options;
        private final String title;

        public Reason(String str, List<Option> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.options = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<Option> list = this.options;
            StringBuilder sb = new StringBuilder("Reason(title=");
            sb.append(str);
            sb.append(", options=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 15;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 119;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.options.hashCode();
            int i4 = IsEnabledMessage + 115;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 29;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 23;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final List<Option> getOptions() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 11;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<Option> list = this.options;
            int i5 = i2 + 63;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return list;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Reason) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r6 = (br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Reason) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.options, r6.options) != false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
        
            r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Reason.IsEnabledMessage + 7;
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Reason.IsEnabledMessageCompanion = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
        
            if ((r6 % 2) == 0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
        
            r6 = 43 / 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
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
                int r1 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Reason.IsEnabledMessageCompanion
                int r1 = r1 + 9
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Reason.IsEnabledMessage = r2
                int r1 = r1 % r0
                r2 = 1
                r3 = 0
                if (r1 != 0) goto L16
                r1 = 84
                int r1 = r1 / r3
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r2
            L19:
                boolean r1 = r6 instanceof br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Reason
                if (r1 == 0) goto L44
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel$Reason r6 = (br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Reason) r6
                java.lang.String r1 = r5.title
                java.lang.String r4 = r6.title
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto L2a
                return r3
            L2a:
                java.util.List<br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel$Option> r1 = r5.options
                java.util.List<br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel$Option> r6 = r6.options
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L35
                return r3
            L35:
                int r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Reason.IsEnabledMessage
                int r6 = r6 + 7
                int r1 = r6 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Reason.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 == 0) goto L43
                r6 = 43
                int r6 = r6 / r3
            L43:
                return r2
            L44:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Reason.equals(java.lang.Object):boolean");
        }

        public final Reason copy(String title, List<Option> options) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(options, "");
            Reason reason = new Reason(title, options);
            int i2 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return reason;
        }

        public final List<Option> component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 63;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<Option> list = this.options;
            int i5 = i2 + 7;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 79;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 103;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Reason copy$default(Reason reason, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 119;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                str = reason.title;
                int i5 = i3 + 65;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
            if ((i & 2) != 0) {
                list = reason.options;
            }
            return reason.copy(str, list);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Option;", "", "", "id", "", "text", "hint", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "copy", "(ILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Option;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getText", "getHint"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Option {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final String hint;
        private final int id;
        private final String text;

        public Option(int i, String str, String str2) {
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
            StringBuilder sb = new StringBuilder("Option(id=");
            sb.append(i2);
            sb.append(", text=");
            sb.append(str);
            sb.append(", hint=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i3 = FlutterError + 13;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 115;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.id;
            int iHashCode = this.text.hashCode();
            String str = this.hint;
            if (str == null) {
                int i6 = ColorUtilsCompanion + 75;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                i = 0;
            } else {
                int iHashCode2 = str.hashCode();
                int i8 = ColorUtilsCompanion + 17;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                i = iHashCode2;
            }
            return (((i5 * 31) + iHashCode) * 31) + i;
        }

        public final String getText() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 9;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.text;
            int i5 = i3 + 21;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final int getId() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 51;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this.id;
            int i6 = i3 + 31;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final String getHint() {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.hint;
            if (i3 != 0) {
                int i4 = 27 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                int i2 = ColorUtilsCompanion + 101;
                FlutterError = i2 % 128;
                return i2 % 2 == 0;
            }
            Option option = (Option) other;
            if (this.id == option.id) {
                return Intrinsics.areEqual(this.text, option.text) && Intrinsics.areEqual(this.hint, option.hint);
            }
            int i3 = FlutterError + 59;
            ColorUtilsCompanion = i3 % 128;
            return i3 % 2 != 0;
        }

        public final Option copy(int id, String text, String hint) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(text, "");
            Option option = new Option(id, text, hint);
            int i2 = FlutterError + 31;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return option;
            }
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 93;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.hint;
            int i5 = i3 + 121;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 57;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.text;
            int i5 = i2 + 107;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 99;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this.id;
            int i6 = i3 + 41;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            throw null;
        }

        public static /* synthetic */ Option copy$default(Option option, int i, String str, String str2, int i2, Object obj) {
            String str3;
            int i3 = 2 % 2;
            if ((i2 & 1) != 0) {
                i = option.id;
                int i4 = ColorUtilsCompanion + 69;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
            if ((i2 & 2) != 0) {
                str = option.text;
            }
            if ((i2 & 4) != 0) {
                int i6 = FlutterError;
                int i7 = i6 + 65;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    str3 = option.hint;
                    int i8 = 44 / 0;
                } else {
                    str3 = option.hint;
                }
                int i9 = i6 + 93;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                str2 = str3;
            }
            return option.copy(i, str, str2);
        }
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Reason getReason() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Reason reason = this.reason;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return reason;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.navigationTitle;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 96 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final String getButtonName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonName;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
