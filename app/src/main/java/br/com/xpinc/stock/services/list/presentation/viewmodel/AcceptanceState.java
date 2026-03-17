package br.com.xpinc.stock.services.list.presentation.viewmodel;

import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState;", "", "<init>", "()V", "Loading", "Success", "SuccessForm", "ErrorAlert", "ErrorFeedback", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState$ErrorAlert;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState$ErrorFeedback;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState$Loading;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState$Success;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState$SuccessForm;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AcceptanceState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState$Loading;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends AcceptanceState {
        private static int ColorUtilsCompanion = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private AcceptanceState() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState$Success;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState;", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "()Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends AcceptanceState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Feedback ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(Feedback feedback) {
            super(null);
            Intrinsics.checkNotNullParameter(feedback, "");
            this.ColorUtils = feedback;
        }

        public final String toString() {
            int i = 2 % 2;
            Feedback feedback = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Success(ColorUtils=");
            sb.append(feedback);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final Feedback FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Feedback feedback = this.ColorUtils;
            int i5 = i3 + 89;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return feedback;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if ((r7 instanceof br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success) != false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            r7 = r1 + 15;
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.ColorUtilsCompanion = r7 % 128;
            r7 = r7 % 2;
            r1 = r1 + 37;
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.ColorUtilsCompanion = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
        
            if ((r1 % 2) != 0) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r6.ColorUtils, ((br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success) r7).ColorUtils) != false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        
            r7 = br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.IsEnabledMessageCompanion + 71;
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.ColorUtilsCompanion = r7 % 128;
            r7 = r7 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r6 == r7) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r6 == r7) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r3 = r3 + 33;
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.IsEnabledMessageCompanion = r3 % 128;
            r3 = r3 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r7) {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.IsEnabledMessageCompanion
                int r2 = r1 + 121
                int r3 = r2 % 128
                br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.ColorUtilsCompanion = r3
                int r2 = r2 % r0
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L16
                r2 = 42
                int r2 = r2 / r5
                if (r6 != r7) goto L20
                goto L18
            L16:
                if (r6 != r7) goto L20
            L18:
                int r3 = r3 + 33
                int r7 = r3 % 128
                br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.IsEnabledMessageCompanion = r7
                int r3 = r3 % r0
                return r4
            L20:
                boolean r2 = r7 instanceof br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success
                if (r2 != 0) goto L37
                int r7 = r1 + 15
                int r2 = r7 % 128
                br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.ColorUtilsCompanion = r2
                int r7 = r7 % r0
                int r1 = r1 + 37
                int r7 = r1 % 128
                br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.ColorUtilsCompanion = r7
                int r1 = r1 % r0
                if (r1 != 0) goto L35
                return r5
            L35:
                r7 = 0
                throw r7
            L37:
                br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState$Success r7 = (br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success) r7
                br.com.xpinc.stock.services.feedback.domain.model.Feedback r1 = r6.ColorUtils
                br.com.xpinc.stock.services.feedback.domain.model.Feedback r7 = r7.ColorUtils
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
                if (r7 != 0) goto L4d
                int r7 = br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.IsEnabledMessageCompanion
                int r7 = r7 + 71
                int r1 = r7 % 128
                br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.ColorUtilsCompanion = r1
                int r7 = r7 % r0
                return r5
            L4d:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState.Success.equals(java.lang.Object):boolean");
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState$SuccessForm;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState;", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/survey/domain/model/Survey;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SuccessForm extends AcceptanceState {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Survey ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuccessForm(Survey survey) {
            super(null);
            Intrinsics.checkNotNullParameter(survey, "");
            this.ColorUtils = survey;
        }

        public final String toString() {
            int i = 2 % 2;
            Survey survey = this.ColorUtils;
            StringBuilder sb = new StringBuilder("SuccessForm(ColorUtils=");
            sb.append(survey);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            if (i3 != 0) {
                int i4 = 64 / 0;
            }
            return iHashCode;
        }

        public final Survey ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 107;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Survey survey = this.ColorUtils;
            int i5 = i2 + 47;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return survey;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 117;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof SuccessForm)) {
                int i4 = IsEnabledMessage + 83;
                FlutterError = i4 % 128;
                return i4 % 2 == 0;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((SuccessForm) p0).ColorUtils)) {
                return true;
            }
            int i5 = FlutterError + 45;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState$ErrorAlert;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ErrorAlert extends AcceptanceState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        public ErrorAlert(String str) {
            super(null);
            this.ColorUtilsCompanion = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("ErrorAlert(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 121;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            if (str != null) {
                return str.hashCode();
            }
            int i2 = ColorUtils;
            int i3 = i2 + 81;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 121;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 113;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtilsCompanion;
            int i5 = i2 + 65;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 33;
                IsEnabledMessageCompanion = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(!(p0 instanceof ErrorAlert))) {
                return Intrinsics.areEqual(this.ColorUtilsCompanion, ((ErrorAlert) p0).ColorUtilsCompanion);
            }
            int i3 = ColorUtils + 9;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState$ErrorFeedback;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState;", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ErrorFeedback extends AcceptanceState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Feedback ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorFeedback(Feedback feedback) {
            super(null);
            Intrinsics.checkNotNullParameter(feedback, "");
            this.ColorUtils = feedback;
        }

        public final String toString() {
            int i = 2 % 2;
            Feedback feedback = this.ColorUtils;
            StringBuilder sb = new StringBuilder("ErrorFeedback(ColorUtils=");
            sb.append(feedback);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = ColorUtils + 59;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 29 / 0;
            }
            return iHashCode;
        }

        public final Feedback ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            Feedback feedback = this.ColorUtils;
            int i5 = i3 + 43;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return feedback;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 43;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof ErrorFeedback)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((ErrorFeedback) p0).ColorUtils)) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    public /* synthetic */ AcceptanceState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
