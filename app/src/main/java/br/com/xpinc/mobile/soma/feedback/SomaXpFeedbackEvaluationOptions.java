package br.com.xpinc.mobile.soma.feedback;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOptions;", "", "Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOption;", "p0", "p1", "<init>", "(Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOption;Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOption;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOption;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOption;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpFeedbackEvaluationOptions {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaXpFeedbackEvaluationOption IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaXpFeedbackEvaluationOption FlutterError;

    public SomaXpFeedbackEvaluationOptions(SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption, SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption2) {
        Intrinsics.checkNotNullParameter(somaXpFeedbackEvaluationOption, "");
        Intrinsics.checkNotNullParameter(somaXpFeedbackEvaluationOption2, "");
        this.IsEnabledMessageCompanion = somaXpFeedbackEvaluationOption;
        this.FlutterError = somaXpFeedbackEvaluationOption2;
    }

    public final String toString() {
        int i = 2 % 2;
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption = this.IsEnabledMessageCompanion;
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption2 = this.FlutterError;
        StringBuilder sb = new StringBuilder("SomaXpFeedbackEvaluationOptions(IsEnabledMessageCompanion=");
        sb.append(somaXpFeedbackEvaluationOption);
        sb.append(", FlutterError=");
        sb.append(somaXpFeedbackEvaluationOption2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 42 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.IsEnabledMessageCompanion.hashCode() * 31) + this.FlutterError.hashCode();
        int i4 = IsEnabledMessage + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final SomaXpFeedbackEvaluationOption IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption = this.IsEnabledMessageCompanion;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return somaXpFeedbackEvaluationOption;
    }

    public final SomaXpFeedbackEvaluationOption ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption = this.FlutterError;
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 81 / 0;
        }
        return somaXpFeedbackEvaluationOption;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtils + 3;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            boolean z = i2 % 2 == 0;
            int i4 = i3 + 107;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }
        if (!(p0 instanceof SomaXpFeedbackEvaluationOptions)) {
            int i6 = ColorUtils + 101;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        SomaXpFeedbackEvaluationOptions somaXpFeedbackEvaluationOptions = (SomaXpFeedbackEvaluationOptions) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaXpFeedbackEvaluationOptions.IsEnabledMessageCompanion)) {
            int i8 = IsEnabledMessage + 3;
            ColorUtils = i8 % 128;
            return i8 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.FlutterError, somaXpFeedbackEvaluationOptions.FlutterError)) {
            return true;
        }
        int i9 = ColorUtils + 1;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }
}
