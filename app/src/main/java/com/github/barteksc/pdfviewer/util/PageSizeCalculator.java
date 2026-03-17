package com.github.barteksc.pdfviewer.util;

import com.shockwave.pdfium.util.Size;
import com.shockwave.pdfium.util.SizeF;

/* JADX INFO: loaded from: classes4.dex */
public class PageSizeCalculator {
    public float ColorUtils;
    public boolean ColorUtilsCompanion;
    public SizeF FlutterError;
    public SizeF IsEnabledMessage;
    public FitPolicy IsEnabledMessageCompanion;
    public float Messages_gKt;
    private final Size ToggleMessageCompanion;
    private final Size WakelockPlusApi;
    public final Size WakelockPlusApiCompanion;

    public PageSizeCalculator(FitPolicy fitPolicy, Size size, Size size2, Size size3, boolean z) {
        this.IsEnabledMessageCompanion = fitPolicy;
        this.WakelockPlusApi = size;
        this.ToggleMessageCompanion = size2;
        this.WakelockPlusApiCompanion = size3;
        this.ColorUtilsCompanion = z;
        int i = AnonymousClass1.IsEnabledMessage[this.IsEnabledMessageCompanion.ordinal()];
        if (i == 1) {
            SizeF sizeFIsEnabledMessageCompanion = IsEnabledMessageCompanion(size2, size3.IsEnabledMessageCompanion);
            this.IsEnabledMessage = sizeFIsEnabledMessageCompanion;
            this.ColorUtils = sizeFIsEnabledMessageCompanion.FlutterError / size2.IsEnabledMessageCompanion;
            this.FlutterError = IsEnabledMessageCompanion(size, size.IsEnabledMessageCompanion * this.ColorUtils);
            return;
        }
        if (i != 2) {
            SizeF sizeF = new SizeF(size3.IsEnabledMessage, (float) Math.floor(r2 / (size.IsEnabledMessage / size.IsEnabledMessageCompanion)));
            this.FlutterError = sizeF;
            this.Messages_gKt = sizeF.ColorUtils / size.IsEnabledMessage;
            this.IsEnabledMessage = new SizeF(size2.IsEnabledMessage * this.Messages_gKt, (float) Math.floor(r2 / (size2.IsEnabledMessage / size2.IsEnabledMessageCompanion)));
            return;
        }
        SizeF sizeFIsEnabledMessage = IsEnabledMessage(size2, size2.IsEnabledMessage * (IsEnabledMessage(size, size3.IsEnabledMessage, size3.IsEnabledMessageCompanion).ColorUtils / size.IsEnabledMessage), size3.IsEnabledMessageCompanion);
        this.IsEnabledMessage = sizeFIsEnabledMessage;
        this.ColorUtils = sizeFIsEnabledMessage.FlutterError / size2.IsEnabledMessageCompanion;
        SizeF sizeFIsEnabledMessage2 = IsEnabledMessage(size, size3.IsEnabledMessage, size.IsEnabledMessageCompanion * this.ColorUtils);
        this.FlutterError = sizeFIsEnabledMessage2;
        this.Messages_gKt = sizeFIsEnabledMessage2.ColorUtils / size.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: com.github.barteksc.pdfviewer.util.PageSizeCalculator$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[FitPolicy.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[FitPolicy.HEIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[FitPolicy.BOTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static SizeF IsEnabledMessage(Size size, float f, float f2) {
        float f3 = size.IsEnabledMessage / size.IsEnabledMessageCompanion;
        float fFloor = (float) Math.floor(f / f3);
        if (fFloor > f2) {
            f = (float) Math.floor(f3 * f2);
        } else {
            f2 = fFloor;
        }
        return new SizeF(f, f2);
    }

    public static SizeF IsEnabledMessageCompanion(Size size, float f) {
        return new SizeF((float) Math.floor(f / (size.IsEnabledMessageCompanion / size.IsEnabledMessage)), f);
    }

    public static SizeF FlutterError(Size size, float f) {
        return new SizeF(f, (float) Math.floor(f / (size.IsEnabledMessage / size.IsEnabledMessageCompanion)));
    }
}
