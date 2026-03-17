package br.com.xpinc.acquisition.components.model.vo;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO;", "", "<init>", "()V", "Html", "Pdf", "Text", "Empty", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO$Empty;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO$Html;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO$Pdf;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO$Text;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AcquisitionTermsVO {
    private AcquisitionTermsVO() {
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO$Html;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO;", "", "path", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO$Html;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPath"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Html extends AcquisitionTermsVO {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final String path;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Html(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.path = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.path;
            StringBuilder sb = new StringBuilder("Html(path=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 81;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.path.hashCode();
            int i4 = FlutterError + 125;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getPath() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 55;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.path;
            int i5 = i2 + 31;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (other instanceof Html) {
                if (!Intrinsics.areEqual(this.path, ((Html) other).path)) {
                    return false;
                }
                int i2 = FlutterError + 115;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            int i4 = ColorUtilsCompanion + 33;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Html copy(String path) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(path, "");
            Html html = new Html(path);
            int i2 = ColorUtilsCompanion + 103;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return html;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 103;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.path;
            }
            throw null;
        }

        public static /* synthetic */ Html copy$default(Html html, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 83;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 49;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                str = html.path;
            }
            Html htmlCopy = html.copy(str);
            int i8 = ColorUtilsCompanion + 49;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return htmlCopy;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO$Pdf;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO;", "", "path", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO$Pdf;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPath"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Pdf extends AcquisitionTermsVO {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String path;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Pdf(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.path = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.path;
            StringBuilder sb = new StringBuilder("Pdf(path=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 99;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = FlutterError + 7;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                iHashCode = this.path.hashCode();
                int i3 = 27 / 0;
            } else {
                iHashCode = this.path.hashCode();
            }
            int i4 = FlutterError + 93;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getPath() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 125;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.path;
            int i5 = i2 + 35;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 25;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pdf)) {
                int i5 = i3 + 37;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.path, ((Pdf) other).path)) {
                int i7 = IsEnabledMessageCompanion + 67;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            int i9 = IsEnabledMessageCompanion + 11;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                return true;
            }
            throw null;
        }

        public final Pdf copy(String path) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(path, "");
            Pdf pdf = new Pdf(path);
            int i2 = IsEnabledMessageCompanion + 21;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return pdf;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 17;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.path;
            int i5 = i2 + 119;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 92 / 0;
            }
            return str;
        }

        public static /* synthetic */ Pdf copy$default(Pdf pdf, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 7;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
                str = pdf.path;
                int i6 = i3 + 49;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return pdf.copy(str);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO$Text;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO;", "", "content", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO$Text;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getContent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Text extends AcquisitionTermsVO {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final String content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.content = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.content;
            StringBuilder sb = new StringBuilder("Text(content=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 33;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 113;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.content.hashCode();
            int i4 = FlutterError + 21;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getContent() {
            int i = 2 % 2;
            int i2 = FlutterError + 109;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.content;
            if (i3 == 0) {
                int i4 = 81 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 105;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (this != other) {
                return (other instanceof Text) && Intrinsics.areEqual(this.content, ((Text) other).content);
            }
            int i5 = i2 + 35;
            FlutterError = i5 % 128;
            return i5 % 2 == 0;
        }

        public final Text copy(String content) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(content, "");
            Text text = new Text(content);
            int i2 = FlutterError + 123;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 63 / 0;
            }
            return text;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 11;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.content;
            int i5 = i2 + 95;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Text copy$default(Text text, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtils + 73;
                int i4 = i3 % 128;
                FlutterError = i4;
                int i5 = i3 % 2;
                str = text.content;
                int i6 = i4 + 1;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            return text.copy(str);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO$Empty;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends AcquisitionTermsVO {
        public static final Empty INSTANCE = new Empty();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Empty() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ AcquisitionTermsVO(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
