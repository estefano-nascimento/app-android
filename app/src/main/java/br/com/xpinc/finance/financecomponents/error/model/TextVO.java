package br.com.xpinc.finance.financecomponents.error.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "Landroid/os/Parcelable;", "<init>", "()V", "TextResVO", "TextStringVO", "Lbr/com/xpinc/finance/financecomponents/error/model/TextVO$TextResVO;", "Lbr/com/xpinc/finance/financecomponents/error/model/TextVO$TextStringVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TextVO implements Parcelable {
    private TextVO() {
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0007J\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0007J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/error/model/TextVO$TextResVO;", "Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "", "valueRes", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lbr/com/xpinc/finance/financecomponents/error/model/TextVO$TextResVO;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getValueRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TextResVO extends TextVO {
        public static final Parcelable.Creator<TextResVO> CREATOR = new Creator();
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;
        private final int valueRes;

        public TextResVO(int i) {
            super(null);
            this.valueRes = i;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = FlutterError + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            if (i3 != 0) {
                dest.writeInt(this.valueRes);
                int i4 = 51 / 0;
            } else {
                dest.writeInt(this.valueRes);
            }
            int i5 = FlutterError + 99;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.valueRes;
            StringBuilder sb = new StringBuilder("TextResVO(valueRes=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = FlutterError + 31;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this.valueRes;
            int i6 = i3 + 79;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int getValueRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 123;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = this.valueRes;
            int i5 = i2 + 111;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return i4;
            }
            throw null;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<TextResVO> {
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ TextResVO[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    ColorUtilsCompanion(i);
                    throw null;
                }
                TextResVO[] textResVOArrColorUtilsCompanion = ColorUtilsCompanion(i);
                int i4 = IsEnabledMessage + 19;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return textResVOArrColorUtilsCompanion;
                }
                throw null;
            }

            private static TextResVO[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion;
                int i4 = i3 + 5;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                TextResVO[] textResVOArr = new TextResVO[i];
                int i6 = i3 + 83;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return textResVOArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ TextResVO createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                TextResVO textResVOColorUtilsCompanion = ColorUtilsCompanion(parcel);
                if (i3 == 0) {
                    int i4 = 52 / 0;
                }
                return textResVOColorUtilsCompanion;
            }

            private static TextResVO ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                TextResVO textResVO = new TextResVO(parcel.readInt());
                int i2 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return textResVO;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
        
            r4 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            return !r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            if ((r6 instanceof br.com.xpinc.finance.financecomponents.error.model.TextVO.TextResVO) != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
        
            if (r5.valueRes == ((br.com.xpinc.finance.financecomponents.error.model.TextVO.TextResVO) r6).valueRes) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0033, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r1 = r1 + 5;
            br.com.xpinc.finance.financecomponents.error.model.TextVO.TextResVO.IsEnabledMessage = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            if ((r1 % 2) == 0) goto L11;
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
                int r1 = br.com.xpinc.finance.financecomponents.error.model.TextVO.TextResVO.FlutterError
                int r2 = r1 + 43
                int r3 = r2 % 128
                br.com.xpinc.finance.financecomponents.error.model.TextVO.TextResVO.IsEnabledMessage = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L16
                r2 = 13
                int r2 = r2 / r4
                if (r5 != r6) goto L25
                goto L18
            L16:
                if (r5 != r6) goto L25
            L18:
                int r1 = r1 + 5
                int r6 = r1 % 128
                br.com.xpinc.finance.financecomponents.error.model.TextVO.TextResVO.IsEnabledMessage = r6
                int r1 = r1 % r0
                if (r1 == 0) goto L22
                r4 = r3
            L22:
                r6 = r4 ^ 1
                return r6
            L25:
                boolean r0 = r6 instanceof br.com.xpinc.finance.financecomponents.error.model.TextVO.TextResVO
                if (r0 != 0) goto L2a
                return r4
            L2a:
                br.com.xpinc.finance.financecomponents.error.model.TextVO$TextResVO r6 = (br.com.xpinc.finance.financecomponents.error.model.TextVO.TextResVO) r6
                int r0 = r5.valueRes
                int r6 = r6.valueRes
                if (r0 == r6) goto L33
                return r4
            L33:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.error.model.TextVO.TextResVO.equals(java.lang.Object):boolean");
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 93;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 87;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        public final TextResVO copy(int valueRes) {
            int i = 2 % 2;
            TextResVO textResVO = new TextResVO(valueRes);
            int i2 = IsEnabledMessage + 37;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 70 / 0;
            }
            return textResVO;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 59;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this.valueRes;
            int i6 = i3 + 111;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public static /* synthetic */ TextResVO copy$default(TextResVO textResVO, int i, int i2, Object obj) {
            int i3 = 2 % 2;
            if ((i2 & 1) != 0) {
                int i4 = FlutterError;
                int i5 = i4 + 21;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                int i7 = textResVO.valueRes;
                int i8 = i4 + 55;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                i = i7;
            }
            return textResVO.copy(i);
        }

        static {
            int i = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0007J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/error/model/TextVO$TextStringVO;", "Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "", "value", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/financecomponents/error/model/TextVO$TextStringVO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TextStringVO extends TextVO {
        public static final Parcelable.Creator<TextStringVO> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextStringVO(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.value = str;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeString(this.value);
            int i4 = FlutterError + 13;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.value;
            StringBuilder sb = new StringBuilder("TextStringVO(value=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 3;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                iHashCode = this.value.hashCode();
                int i3 = 23 / 0;
            } else {
                iHashCode = this.value.hashCode();
            }
            int i4 = IsEnabledMessage + 39;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 41;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.value;
            if (i3 != 0) {
                int i4 = 84 / 0;
            }
            return str;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<TextStringVO> {
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ TextStringVO[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TextStringVO[] textStringVOArrColorUtils = ColorUtils(i);
                int i5 = IsEnabledMessageCompanion + 85;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return textStringVOArrColorUtils;
            }

            private static TextStringVO[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                int i4 = i3 % 128;
                IsEnabledMessage = i4;
                int i5 = i3 % 2;
                TextStringVO[] textStringVOArr = new TextStringVO[i];
                int i6 = i4 + 43;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return textStringVOArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ TextStringVO createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                TextStringVO textStringVOColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return textStringVOColorUtilsCompanion;
            }

            private static TextStringVO ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                TextStringVO textStringVO = new TextStringVO(parcel.readString());
                int i2 = IsEnabledMessageCompanion + 125;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return textStringVO;
            }
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 101;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                return true;
            }
            if (other instanceof TextStringVO) {
                if (Intrinsics.areEqual(this.value, ((TextStringVO) other).value)) {
                    return true;
                }
                int i5 = IsEnabledMessage + 103;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            int i7 = i2 + 33;
            IsEnabledMessage = i7 % 128;
            boolean z = i7 % 2 == 0;
            int i8 = i2 + 11;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 32 / 0;
            }
            return z;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }

        public final TextStringVO copy(String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(value, "");
            TextStringVO textStringVO = new TextStringVO(value);
            int i2 = FlutterError + 19;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 99 / 0;
            }
            return textStringVO;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 63;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 119;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 95 / 0;
            }
            return str;
        }

        public static /* synthetic */ TextStringVO copy$default(TextStringVO textStringVO, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 73;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0 && (i & 1) != 0) {
                str = textStringVO.value;
                int i5 = i3 + 25;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
            return textStringVO.copy(str);
        }

        static {
            int i = ColorUtils + 77;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ TextVO(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
