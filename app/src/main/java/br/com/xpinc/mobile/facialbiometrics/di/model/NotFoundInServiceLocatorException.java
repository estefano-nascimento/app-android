package br.com.xpinc.mobile.facialbiometrics.di.model;

import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocatorIdentifier;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/di/model/NotFoundInServiceLocatorException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocatorIdentifier;", Constants.IDENTIFIER, "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocatorIdentifier;)V", "component1", "()Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocatorIdentifier;", "copy", "(Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocatorIdentifier;)Lbr/com/xpinc/mobile/facialbiometrics/di/model/NotFoundInServiceLocatorException;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocatorIdentifier;", "getIdentifier"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NotFoundInServiceLocatorException extends Exception {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final FacialServiceLocatorIdentifier identifier;

    public NotFoundInServiceLocatorException(FacialServiceLocatorIdentifier facialServiceLocatorIdentifier) {
        String string = "";
        Intrinsics.checkNotNullParameter(facialServiceLocatorIdentifier, "");
        KClass<?> kClassIsEnabledMessage = facialServiceLocatorIdentifier.IsEnabledMessage();
        if (facialServiceLocatorIdentifier.ColorUtils().length() <= 0) {
            int i = ColorUtils + 39;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 4 % 4;
            } else {
                int i3 = 2 % 2;
            }
        } else {
            StringBuilder sb = new StringBuilder("named as: ");
            sb.append(facialServiceLocatorIdentifier);
            sb.append(".named");
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("No instance found based on the class ");
        sb2.append(kClassIsEnabledMessage);
        sb2.append(" ");
        sb2.append(string);
        super(sb2.toString());
        this.identifier = facialServiceLocatorIdentifier;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        FacialServiceLocatorIdentifier facialServiceLocatorIdentifier = this.identifier;
        StringBuilder sb = new StringBuilder("NotFoundInServiceLocatorException(identifier=");
        sb.append(facialServiceLocatorIdentifier);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.identifier.hashCode();
        int i4 = IsEnabledMessageCompanion + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
        return iHashCode;
    }

    public final FacialServiceLocatorIdentifier getIdentifier() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        FacialServiceLocatorIdentifier facialServiceLocatorIdentifier = this.identifier;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return facialServiceLocatorIdentifier;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 67 / 0;
            }
            return true;
        }
        if (!(other instanceof NotFoundInServiceLocatorException)) {
            int i4 = ColorUtils + 5;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.identifier, ((NotFoundInServiceLocatorException) other).identifier)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 19;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final NotFoundInServiceLocatorException copy(FacialServiceLocatorIdentifier identifier) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(identifier, "");
        NotFoundInServiceLocatorException notFoundInServiceLocatorException = new NotFoundInServiceLocatorException(identifier);
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return notFoundInServiceLocatorException;
    }

    public final FacialServiceLocatorIdentifier component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.identifier;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ NotFoundInServiceLocatorException copy$default(NotFoundInServiceLocatorException notFoundInServiceLocatorException, FacialServiceLocatorIdentifier facialServiceLocatorIdentifier, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 111;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            facialServiceLocatorIdentifier = notFoundInServiceLocatorException.identifier;
        }
        NotFoundInServiceLocatorException notFoundInServiceLocatorExceptionCopy = notFoundInServiceLocatorException.copy(facialServiceLocatorIdentifier);
        int i5 = ColorUtils + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return notFoundInServiceLocatorExceptionCopy;
    }
}
