package br.com.xpinc.mobile.facialbiometrics.signup.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\r\u000eB!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\f\u0010\n\u0082\u0001\u0002\u000f\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO;", "", "", "titleRes", "messageRes", "illustrationRes", "<init>", "(III)V", "I", "getTitleRes", "()I", "getMessageRes", "getIllustrationRes", "Success", "Failure", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Failure;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SignUpResultVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final int illustrationRes;
    private final int messageRes;
    private final int titleRes;

    private SignUpResultVO(int i, int i2, int i3) {
        this.titleRes = i;
        this.messageRes = i2;
        this.illustrationRes = i3;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000bJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b \u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Success;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO;", "", "_titleRes", "_messageRes", "_illustrationRes", "dialogMessage", "dialogTitle", "<init>", "(IIIII)V", "component1", "()I", "component2", "component3", "component4", "component5", "copy", "(IIIII)Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "get_titleRes", "get_messageRes", "get_illustrationRes", "getDialogMessage", "getDialogTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends SignUpResultVO {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final int _illustrationRes;
        private final int _messageRes;
        private final int _titleRes;
        private final int dialogMessage;
        private final int dialogTitle;

        public Success(int i, int i2, int i3, int i4, int i5) {
            super(i, i2, i3, null);
            this._titleRes = i;
            this._messageRes = i2;
            this._illustrationRes = i3;
            this.dialogMessage = i4;
            this.dialogTitle = i5;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this._titleRes;
            int i3 = this._messageRes;
            int i4 = this._illustrationRes;
            int i5 = this.dialogMessage;
            int i6 = this.dialogTitle;
            StringBuilder sb = new StringBuilder("Success(_titleRes=");
            sb.append(i2);
            sb.append(", _messageRes=");
            sb.append(i3);
            sb.append(", _illustrationRes=");
            sb.append(i4);
            sb.append(", dialogMessage=");
            sb.append(i5);
            sb.append(", dialogTitle=");
            sb.append(i6);
            sb.append(")");
            String string = sb.toString();
            int i7 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 28 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this._titleRes;
            return i3 == 0 ? (((((((i4 << 85) + this._messageRes) >> 97) >>> this._illustrationRes) / 77) % this.dialogMessage) / 104) / this.dialogTitle : (((((((i4 * 31) + this._messageRes) * 31) + this._illustrationRes) * 31) + this.dialogMessage) * 31) + this.dialogTitle;
        }

        public final int get_titleRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 31;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this._titleRes;
            int i6 = i3 + 95;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int get_messageRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 103;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this._messageRes;
            if (i3 == 0) {
                int i5 = 58 / 0;
            }
            return i4;
        }

        public final int get_illustrationRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this._illustrationRes;
            int i6 = i3 + 81;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 54 / 0;
            }
            return i5;
        }

        public final int getDialogTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 1;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = this.dialogTitle;
            int i5 = i2 + 125;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return i4;
            }
            throw null;
        }

        public final int getDialogMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.dialogMessage;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            if (this._titleRes != success._titleRes) {
                return false;
            }
            if (this._messageRes != success._messageRes) {
                int i2 = IsEnabledMessage + 61;
                IsEnabledMessageCompanion = i2 % 128;
                return !(i2 % 2 != 0);
            }
            if (this._illustrationRes == success._illustrationRes) {
                return this.dialogMessage == success.dialogMessage && this.dialogTitle == success.dialogTitle;
            }
            int i3 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public final Success copy(int _titleRes, int _messageRes, int _illustrationRes, int dialogMessage, int dialogTitle) {
            int i = 2 % 2;
            Success success = new Success(_titleRes, _messageRes, _illustrationRes, dialogMessage, dialogTitle);
            int i2 = IsEnabledMessage + 43;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return success;
        }

        public final int component5() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.dialogTitle;
            }
            throw null;
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.dialogMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 53;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this._illustrationRes;
            int i6 = i3 + 17;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 35;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._messageRes;
            int i6 = i2 + 47;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 83;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._titleRes;
            int i6 = i2 + 99;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public static /* synthetic */ Success copy$default(Success success, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            int i7;
            int i8 = 2 % 2;
            if ((i6 & 1) != 0) {
                int i9 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                i = success._titleRes;
            }
            int i11 = i;
            if ((i6 & 2) != 0) {
                i2 = success._messageRes;
            }
            int i12 = i2;
            if ((i6 & 4) != 0) {
                i3 = success._illustrationRes;
            }
            int i13 = i3;
            if ((i6 & 8) != 0) {
                int i14 = IsEnabledMessageCompanion + 7;
                IsEnabledMessage = i14 % 128;
                if (i14 % 2 != 0) {
                    i7 = success.dialogMessage;
                    int i15 = 41 / 0;
                } else {
                    i7 = success.dialogMessage;
                }
                i4 = i7;
            }
            int i16 = i4;
            if ((i6 & 16) != 0) {
                i5 = success.dialogTitle;
            }
            return success.copy(i11, i12, i13, i16, i5);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Failure;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO;", "", "_titleRes", "_messageRes", "_illustrationRes", "<init>", "(III)V", "component1", "()I", "component2", "component3", "copy", "(III)Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Failure;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "get_titleRes", "get_messageRes", "get_illustrationRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Failure extends SignUpResultVO {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        private final int _illustrationRes;
        private final int _messageRes;
        private final int _titleRes;

        public Failure(int i, int i2, int i3) {
            super(i, i2, i3, null);
            this._titleRes = i;
            this._messageRes = i2;
            this._illustrationRes = i3;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this._titleRes;
            int i3 = this._messageRes;
            int i4 = this._illustrationRes;
            StringBuilder sb = new StringBuilder("Failure(_titleRes=");
            sb.append(i2);
            sb.append(", _messageRes=");
            sb.append(i3);
            sb.append(", _illustrationRes=");
            sb.append(i4);
            sb.append(")");
            String string = sb.toString();
            int i5 = ColorUtilsCompanion + 81;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this._titleRes;
            return i3 == 0 ? (((i4 - 98) / this._messageRes) + 69) - this._illustrationRes : (((i4 * 31) + this._messageRes) * 31) + this._illustrationRes;
        }

        public final int get_titleRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this._titleRes;
            }
            throw null;
        }

        public final int get_messageRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this._messageRes;
            int i6 = i3 + 23;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 63 / 0;
            }
            return i5;
        }

        public final int get_illustrationRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 35;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._illustrationRes;
            int i6 = i2 + 123;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 19;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (this == other) {
                int i6 = i4 + 39;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (!(other instanceof Failure)) {
                int i8 = i2 + 21;
                ColorUtilsCompanion = i8 % 128;
                return i8 % 2 == 0;
            }
            Failure failure = (Failure) other;
            if (this._titleRes != failure._titleRes) {
                int i9 = i2 + 87;
                ColorUtilsCompanion = i9 % 128;
                return i9 % 2 == 0;
            }
            if (this._messageRes != failure._messageRes) {
                int i10 = i4 + 109;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                return false;
            }
            if (this._illustrationRes == failure._illustrationRes) {
                return true;
            }
            int i12 = i2 + 121;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }

        public final Failure copy(int _titleRes, int _messageRes, int _illustrationRes) {
            int i = 2 % 2;
            Failure failure = new Failure(_titleRes, _messageRes, _illustrationRes);
            int i2 = IsEnabledMessageCompanion + 37;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return failure;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 33;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this._illustrationRes;
            int i6 = i3 + 39;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int component2() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 7;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                i = this._messageRes;
                int i5 = 32 / 0;
            } else {
                i = this._messageRes;
            }
            int i6 = i3 + 27;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 0 / 0;
            }
            return i;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 7;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this._titleRes;
            }
            throw null;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, int i, int i2, int i3, int i4, Object obj) {
            int i5 = 2 % 2;
            int i6 = IsEnabledMessageCompanion + 113;
            int i7 = i6 % 128;
            ColorUtilsCompanion = i7;
            if (i6 % 2 != 0 && (i4 & 1) != 0) {
                i = failure._titleRes;
            }
            if ((i4 & 2) != 0) {
                i2 = failure._messageRes;
                int i8 = i7 + 101;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
            if ((i4 & 4) != 0) {
                int i10 = i7 + 107;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                i3 = failure._illustrationRes;
            }
            return failure.copy(i, i2, i3);
        }
    }

    public final int getTitleRes() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.titleRes;
        int i6 = i2 + 27;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getMessageRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.messageRes;
        int i6 = i2 + 117;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getIllustrationRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.illustrationRes;
        int i6 = i3 + 21;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ SignUpResultVO(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3);
    }
}
