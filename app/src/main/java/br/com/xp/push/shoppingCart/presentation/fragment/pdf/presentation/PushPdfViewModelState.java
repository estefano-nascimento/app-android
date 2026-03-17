package br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation;

import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState;", "", "<init>", "()V", "Share", "Fullscreen", "OpenFragment", "PdfError", "PdfShowLoading", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState$Fullscreen;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState$OpenFragment;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState$PdfError;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState$PdfShowLoading;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState$Share;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PushPdfViewModelState {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState$Share;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState;", "pdfUrl", "", "<init>", "(Ljava/lang/String;)V", "getPdfUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Share extends PushPdfViewModelState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final String ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Share(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtilsCompanion = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Share(pdfUrl=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 69;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 21;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                this.ColorUtilsCompanion.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i3 = ColorUtils + 73;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 28 / 0;
            }
            return iHashCode;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 53;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.ColorUtilsCompanion;
            int i4 = i2 + 27;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 29;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(!(other instanceof Share))) {
                if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((Share) other).ColorUtilsCompanion)) {
                    return true;
                }
                int i5 = FlutterError + 87;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            int i7 = i3 + 43;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static Share ColorUtilsCompanion(String str) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Share share = new Share(str);
            int i2 = FlutterError + 121;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 11 / 0;
            }
            return share;
        }

        public static /* synthetic */ Share copy$default(Share share, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtils + 91;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    String str2 = share.ColorUtilsCompanion;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str = share.ColorUtilsCompanion;
            }
            Share shareColorUtilsCompanion = ColorUtilsCompanion(str);
            int i4 = ColorUtils + 15;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return shareColorUtilsCompanion;
        }
    }

    private PushPdfViewModelState() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState$Fullscreen;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState;", "pdfUrl", "", "pdfTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPdfUrl", "()Ljava/lang/String;", "getPdfTitle", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Fullscreen extends PushPdfViewModelState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final String FlutterError;
        private final String IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Fullscreen(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.FlutterError = str;
            this.IsEnabledMessageCompanion = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            String str2 = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("Fullscreen(pdfUrl=");
            sb.append(str);
            sb.append(", pdfTitle=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 43;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.FlutterError.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode();
            int i4 = ColorUtilsCompanion + 25;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 79;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.FlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String IsEnabledMessage() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 121;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.IsEnabledMessageCompanion;
                int i4 = 24 / 0;
            } else {
                str = this.IsEnabledMessageCompanion;
            }
            int i5 = i2 + 49;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fullscreen)) {
                return false;
            }
            Fullscreen fullscreen = (Fullscreen) other;
            if (!Intrinsics.areEqual(this.FlutterError, fullscreen.FlutterError)) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, fullscreen.IsEnabledMessageCompanion)) {
                int i2 = ColorUtils + 33;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return true;
                }
                throw null;
            }
            int i3 = ColorUtilsCompanion + 29;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 9;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        private static Fullscreen IsEnabledMessage(String str, String str2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Fullscreen fullscreen = new Fullscreen(str, str2);
            int i2 = ColorUtils + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return fullscreen;
        }

        public static /* synthetic */ Fullscreen copy$default(Fullscreen fullscreen, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 39;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 7;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                str = fullscreen.FlutterError;
            }
            if ((i & 2) != 0) {
                str2 = fullscreen.IsEnabledMessageCompanion;
            }
            Fullscreen fullscreenIsEnabledMessage = IsEnabledMessage(str, str2);
            int i8 = ColorUtilsCompanion + 121;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 24 / 0;
            }
            return fullscreenIsEnabledMessage;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState$OpenFragment;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState;", "inputStream", "Ljava/io/InputStream;", "<init>", "(Ljava/io/InputStream;)V", "getInputStream", "()Ljava/io/InputStream;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OpenFragment extends PushPdfViewModelState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final InputStream IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenFragment(InputStream inputStream) {
            super(null);
            Intrinsics.checkNotNullParameter(inputStream, "");
            this.IsEnabledMessage = inputStream;
        }

        public final String toString() {
            int i = 2 % 2;
            InputStream inputStream = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("OpenFragment(inputStream=");
            sb.append(inputStream);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 51;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 55 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = ColorUtilsCompanion + 85;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 18 / 0;
            }
            return iHashCode;
        }

        public final InputStream FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 3;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            InputStream inputStream = this.IsEnabledMessage;
            int i5 = i3 + 69;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return inputStream;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenFragment)) {
                int i2 = ColorUtilsCompanion + 91;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((OpenFragment) other).IsEnabledMessage)) {
                return true;
            }
            int i4 = ColorUtils + 85;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        private static OpenFragment ColorUtilsCompanion(InputStream inputStream) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(inputStream, "");
            OpenFragment openFragment = new OpenFragment(inputStream);
            int i2 = ColorUtils + 5;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return openFragment;
        }

        public static /* synthetic */ OpenFragment copy$default(OpenFragment openFragment, InputStream inputStream, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 65;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 15;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                inputStream = openFragment.IsEnabledMessage;
                if (i7 == 0) {
                    int i8 = 37 / 0;
                }
            }
            OpenFragment openFragmentColorUtilsCompanion = ColorUtilsCompanion(inputStream);
            int i9 = ColorUtils + 113;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                return openFragmentColorUtilsCompanion;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState$PdfError;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PdfError extends PushPdfViewModelState {
        private static int ColorUtils = 0;
        public static final PdfError INSTANCE = new PdfError();
        private static int IsEnabledMessageCompanion = 1;

        private PdfError() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 1;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState$PdfShowLoading;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PdfShowLoading extends PushPdfViewModelState {
        private static int FlutterError = 0;
        public static final PdfShowLoading INSTANCE = new PdfShowLoading();
        private static int IsEnabledMessage = 1;

        private PdfShowLoading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 83;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 44 / 0;
            }
        }
    }

    public /* synthetic */ PushPdfViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
