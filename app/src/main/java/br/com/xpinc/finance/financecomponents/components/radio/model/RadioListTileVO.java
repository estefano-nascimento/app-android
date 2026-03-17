package br.com.xpinc.finance.financecomponents.components.radio.model;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000b\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0002\u0011\u0012"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO;", "", "", "iconRes", "<init>", "(I)V", "Lkotlin/Function1;", "", "action", "getHeading", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "getDescription", "I", "getIconRes", "()I", "Text", "Res", "Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO$Res;", "Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO$Text;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RadioListTileVO {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final int iconRes;

    private RadioListTileVO(int i) {
        this.iconRes = i;
    }

    public final String getHeading(Function1<? super Integer, String> action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(action, "");
        if (!(this instanceof Res)) {
            if (!(this instanceof Text)) {
                throw new NoWhenBranchMatchedException();
            }
            int i2 = IsEnabledMessage + 83;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return ((Text) this).getHeading();
        }
        int i4 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        String strInvoke = action.invoke(Integer.valueOf(((Res) this).getHeadingRes()));
        int i6 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return strInvoke;
    }

    public final String getDescription(Function1<? super Integer, String> action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(action, "");
        if (!(!(this instanceof Res))) {
            String strInvoke = action.invoke(Integer.valueOf(((Res) this).getDescriptionRes()));
            int i2 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return strInvoke;
        }
        if (!(this instanceof Text)) {
            throw new NoWhenBranchMatchedException();
        }
        int i4 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return ((Text) this).getDescription();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO$Text;", "Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO;", "", "heading", "description", "", "iconRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO$Text;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getHeading", "getDescription", "I", "getIconRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Text extends RadioListTileVO {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final String description;
        private final String heading;
        private final int iconRes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(String str, String str2, int i) {
            super(i, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.heading = str;
            this.description = str2;
            this.iconRes = i;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.heading;
            String str2 = this.description;
            int i2 = this.iconRes;
            StringBuilder sb = new StringBuilder("Text(heading=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", iconRes=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = FlutterError + 53;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 37 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 103;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.heading.hashCode();
            return i3 != 0 ? (((iHashCode / 79) / this.description.hashCode()) >>> 67) % this.iconRes : (((iHashCode * 31) + this.description.hashCode()) * 31) + this.iconRes;
        }

        @Override // br.com.xpinc.finance.financecomponents.components.radio.model.RadioListTileVO
        public final int getIconRes() {
            int i = 2 % 2;
            int i2 = FlutterError + 41;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = this.iconRes;
            int i5 = i3 + 5;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return i4;
            }
            obj.hashCode();
            throw null;
        }

        public final String getHeading() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 125;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.heading;
            int i5 = i2 + 63;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = FlutterError + 103;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.description;
            int i4 = i3 + 95;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 101;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                int i5 = i3 + 63;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            Text text = (Text) other;
            if (!Intrinsics.areEqual(this.heading, text.heading)) {
                int i7 = ColorUtilsCompanion + 7;
                FlutterError = i7 % 128;
                return i7 % 2 == 0;
            }
            if (!Intrinsics.areEqual(this.description, text.description)) {
                return false;
            }
            if (this.iconRes == text.iconRes) {
                return true;
            }
            int i8 = FlutterError + 33;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        public final Text copy(String heading, String description, int iconRes) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(heading, "");
            Intrinsics.checkNotNullParameter(description, "");
            Text text = new Text(heading, description, iconRes);
            int i2 = FlutterError + 101;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 10 / 0;
            }
            return text;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 37;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = this.iconRes;
            int i5 = i2 + 111;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 99 / 0;
            }
            return i4;
        }

        public final String component2() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                str = this.description;
                int i4 = 78 / 0;
            } else {
                str = this.description;
            }
            int i5 = i3 + 57;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 13;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.heading;
            }
            throw null;
        }

        public static /* synthetic */ Text copy$default(Text text, String str, String str2, int i, int i2, Object obj) {
            int i3 = 2 % 2;
            if ((i2 & 1) != 0) {
                str = text.heading;
            }
            if ((i2 & 2) != 0) {
                int i4 = FlutterError + 123;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                str2 = text.description;
            }
            if ((i2 & 4) != 0) {
                int i6 = FlutterError + 51;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = text.iconRes;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                i = text.iconRes;
            }
            return text.copy(str, str2, i);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO$Res;", "Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO;", "", "headingRes", "descriptionRes", "iconRes", "<init>", "(III)V", "component1", "()I", "component2", "component3", "copy", "(III)Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO$Res;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getHeadingRes", "getDescriptionRes", "getIconRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Res extends RadioListTileVO {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final int descriptionRes;
        private final int headingRes;
        private final int iconRes;

        public Res(int i, int i2, int i3) {
            super(i3, null);
            this.headingRes = i;
            this.descriptionRes = i2;
            this.iconRes = i3;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.headingRes;
            int i3 = this.descriptionRes;
            int i4 = this.iconRes;
            StringBuilder sb = new StringBuilder("Res(headingRes=");
            sb.append(i2);
            sb.append(", descriptionRes=");
            sb.append(i3);
            sb.append(", iconRes=");
            sb.append(i4);
            sb.append(")");
            String string = sb.toString();
            int i5 = ColorUtilsCompanion + 51;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 17;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = (((this.headingRes * 31) + this.descriptionRes) * 31) + this.iconRes;
            int i6 = i2 + 51;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        @Override // br.com.xpinc.finance.financecomponents.components.radio.model.RadioListTileVO
        public final int getIconRes() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 93;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.iconRes;
            int i6 = i2 + 91;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 24 / 0;
            }
            return i5;
        }

        public final int getHeadingRes() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.headingRes;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int getDescriptionRes() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 55;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i4 = this.descriptionRes;
            int i5 = i3 + 69;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 93 / 0;
            }
            return i4;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 17;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (this == other) {
                int i6 = i2 + 109;
                ColorUtilsCompanion = i6 % 128;
                return i6 % 2 != 0;
            }
            if (!(other instanceof Res)) {
                return false;
            }
            Res res = (Res) other;
            if (this.headingRes != res.headingRes) {
                return false;
            }
            if (this.descriptionRes != res.descriptionRes) {
                int i7 = i2 + 7;
                ColorUtilsCompanion = i7 % 128;
                return i7 % 2 == 0;
            }
            if (this.iconRes != res.iconRes) {
                return false;
            }
            int i8 = i4 + 1;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 51 / 0;
            }
            return true;
        }

        public final Res copy(int headingRes, int descriptionRes, int iconRes) {
            int i = 2 % 2;
            Res res = new Res(headingRes, descriptionRes, iconRes);
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return res;
        }

        public final int component3() {
            int i;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 89;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                i = this.iconRes;
                int i5 = 10 / 0;
            } else {
                i = this.iconRes;
            }
            int i6 = i3 + 115;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 55;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = this.descriptionRes;
            int i6 = i3 + 65;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 49;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this.headingRes;
            int i6 = i3 + 125;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            throw null;
        }

        public static /* synthetic */ Res copy$default(Res res, int i, int i2, int i3, int i4, Object obj) {
            int i5 = 2 % 2;
            int i6 = ColorUtilsCompanion;
            int i7 = i6 + 41;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            if ((i4 & 1) != 0) {
                int i9 = i6 + 25;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                i = res.headingRes;
                if (i10 != 0) {
                    int i11 = 80 / 0;
                }
            }
            if ((i4 & 2) != 0) {
                i2 = res.descriptionRes;
            }
            if ((i4 & 4) != 0) {
                i3 = res.iconRes;
            }
            Res resCopy = res.copy(i, i2, i3);
            int i12 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            return resCopy;
        }
    }

    public int getIconRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.iconRes;
        int i6 = i2 + 93;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public /* synthetic */ RadioListTileVO(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }
}
