package br.com.xpinc.pdfviewer.presentation.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult;", "", "<init>", "()V", "Success", "Loading", "Error", "Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult$Error;", "Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult$Loading;", "Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OperationResult {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult$Success;", "Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult;", "Ljava/io/File;", Constants.FILE, "<init>", "(Ljava/io/File;)V", "component1", "()Ljava/io/File;", "copy", "(Ljava/io/File;)Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/io/File;", "getFile"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends OperationResult {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final File file;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(File file) {
            super(null);
            Intrinsics.checkNotNullParameter(file, "");
            this.file = file;
        }

        public final String toString() {
            int i = 2 % 2;
            File file = this.file;
            StringBuilder sb = new StringBuilder("Success(file=");
            sb.append(file);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.file.hashCode();
            int i4 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final File getFile() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            File file = this.file;
            int i4 = i3 + 27;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return file;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            if (Intrinsics.areEqual(this.file, ((Success) other).file)) {
                return true;
            }
            int i3 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public final Success copy(File file) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(file, "");
            Success success = new Success(file);
            int i2 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 57 / 0;
            }
            return success;
        }

        public final File component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 29;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            File file = this.file;
            int i5 = i3 + 13;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return file;
            }
            throw null;
        }

        public static /* synthetic */ Success copy$default(Success success, File file, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 103;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0 && (i & 1) != 0) {
                int i5 = i3 + 7;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                file = success.file;
            }
            return success.copy(file);
        }
    }

    private OperationResult() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult$Loading;", "Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends OperationResult {
        private static int ColorUtils = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 21;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult$Error;", "Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/Throwable;)Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult$Error;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Throwable;", "getThrowable"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends OperationResult {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(th, "");
            this.throwable = th;
        }

        public final String toString() {
            int i = 2 % 2;
            Throwable th = this.throwable;
            StringBuilder sb = new StringBuilder("Error(throwable=");
            sb.append(th);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 59;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 21;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                iHashCode = this.throwable.hashCode();
                int i3 = 24 / 0;
            } else {
                iHashCode = this.throwable.hashCode();
            }
            int i4 = ColorUtils + 79;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final Throwable getThrowable() {
            int i = 2 % 2;
            int i2 = ColorUtils + 101;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Throwable th = this.throwable;
            int i5 = i3 + 93;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return th;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                int i2 = ColorUtilsCompanion + 25;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.throwable, ((Error) other).throwable)) {
                return true;
            }
            int i4 = ColorUtils + 13;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Error copy(Throwable throwable) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(throwable, "");
            Error error = new Error(throwable);
            int i2 = ColorUtilsCompanion + 39;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return error;
            }
            throw null;
        }

        public final Throwable component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            Throwable th = this.throwable;
            int i5 = i3 + 75;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return th;
        }

        public static /* synthetic */ Error copy$default(Error error, Throwable th, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 49;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0 && (i & 1) != 0) {
                th = error.throwable;
                int i5 = i3 + 119;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
            return error.copy(th);
        }
    }

    public /* synthetic */ OperationResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
