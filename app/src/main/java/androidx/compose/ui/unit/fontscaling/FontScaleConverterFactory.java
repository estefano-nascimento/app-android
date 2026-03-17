package androidx.compose.ui.unit.fontscaling;

import androidx.collection.SparseArrayCompat;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000eR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016"}, d2 = {"Landroidx/compose/ui/unit/fontscaling/FontScaleConverterFactory;", "", "<init>", "()V", "", "p0", "Landroidx/compose/ui/unit/fontscaling/FontScaleConverter;", "IsEnabledMessage", "(F)Landroidx/compose/ui/unit/fontscaling/FontScaleConverter;", "", "FlutterError", "(F)Z", "p1", "", "(FLandroidx/compose/ui/unit/fontscaling/FontScaleConverter;)V", "", "[Ljava/lang/Object;", "ColorUtilsCompanion", "Landroidx/collection/SparseArrayCompat;", "ColorUtils", "Landroidx/collection/SparseArrayCompat;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FontScaleConverterFactory {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static float IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final Object[] ColorUtilsCompanion;
    public static final int IsEnabledMessageCompanion;
    public static final FontScaleConverterFactory INSTANCE = new FontScaleConverterFactory();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public static volatile SparseArrayCompat<FontScaleConverter> IsEnabledMessageCompanion = new SparseArrayCompat<>();

    private FontScaleConverterFactory() {
    }

    static {
        Object[] objArr = new Object[0];
        ColorUtilsCompanion = objArr;
        IsEnabledMessage = 1.05f;
        synchronized (objArr) {
            IsEnabledMessageCompanion.ColorUtilsCompanion(115, new FontScaleConverterTable(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            IsEnabledMessageCompanion.ColorUtilsCompanion(TsExtractor.TS_STREAM_TYPE_HDMV_DTS, new FontScaleConverterTable(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            IsEnabledMessageCompanion.ColorUtilsCompanion(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS, new FontScaleConverterTable(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            IsEnabledMessageCompanion.ColorUtilsCompanion(180, new FontScaleConverterTable(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            IsEnabledMessageCompanion.ColorUtilsCompanion(200, new FontScaleConverterTable(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
            Unit unit = Unit.INSTANCE;
        }
        float fColorUtilsCompanion = (IsEnabledMessageCompanion.ColorUtilsCompanion(0) / 100.0f) - 0.02f;
        IsEnabledMessage = fColorUtilsCompanion;
        if (fColorUtilsCompanion <= 1.0f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1".toString());
        }
        IsEnabledMessageCompanion = 8;
    }

    private static void FlutterError(float p0, FontScaleConverter p1) {
        synchronized (ColorUtilsCompanion) {
            SparseArrayCompat<FontScaleConverter> sparseArrayCompatClone = IsEnabledMessageCompanion.clone();
            sparseArrayCompatClone.ColorUtilsCompanion((int) (p0 * 100.0f), p1);
            IsEnabledMessageCompanion = sparseArrayCompatClone;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static FontScaleConverter IsEnabledMessage(float p0) {
        if (p0 < IsEnabledMessage) {
            return null;
        }
        int i = (int) (p0 * 100.0f);
        FontScaleConverter fontScaleConverterIsEnabledMessageCompanion = IsEnabledMessageCompanion.IsEnabledMessageCompanion(i);
        if (fontScaleConverterIsEnabledMessageCompanion != null) {
            return fontScaleConverterIsEnabledMessageCompanion;
        }
        int iIsEnabledMessage = IsEnabledMessageCompanion.IsEnabledMessage(i);
        if (iIsEnabledMessage >= 0) {
            return IsEnabledMessageCompanion.WakelockPlusApiCompanion(iIsEnabledMessage);
        }
        int i2 = -(iIsEnabledMessage + 1);
        int i3 = i2 - 1;
        if (i3 < 0 || i2 >= IsEnabledMessageCompanion.IsEnabledMessage()) {
            FontScaleConverterTable fontScaleConverterTable = new FontScaleConverterTable(new float[]{1.0f}, new float[]{p0});
            FlutterError(p0, fontScaleConverterTable);
            return fontScaleConverterTable;
        }
        MathUtils mathUtils = MathUtils.INSTANCE;
        float fIsEnabledMessageCompanion = MathUtils.IsEnabledMessageCompanion(0.0f, 1.0f, Math.max(0.0f, Math.min(1.0f, MathUtils.FlutterError(IsEnabledMessageCompanion.ColorUtilsCompanion(i3) / 100.0f, IsEnabledMessageCompanion.ColorUtilsCompanion(i2) / 100.0f, p0))));
        FontScaleConverter fontScaleConverterWakelockPlusApiCompanion = IsEnabledMessageCompanion.WakelockPlusApiCompanion(i3);
        FontScaleConverter fontScaleConverterWakelockPlusApiCompanion2 = IsEnabledMessageCompanion.WakelockPlusApiCompanion(i2);
        float[] fArr = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f = fArr[i4];
            float fIsEnabledMessage = fontScaleConverterWakelockPlusApiCompanion.IsEnabledMessage(f);
            float fIsEnabledMessage2 = fontScaleConverterWakelockPlusApiCompanion2.IsEnabledMessage(f);
            MathUtils mathUtils2 = MathUtils.INSTANCE;
            fArr2[i4] = MathUtils.IsEnabledMessageCompanion(fIsEnabledMessage, fIsEnabledMessage2, fIsEnabledMessageCompanion);
        }
        FontScaleConverterTable fontScaleConverterTable2 = new FontScaleConverterTable(fArr, fArr2);
        FlutterError(p0, fontScaleConverterTable2);
        return fontScaleConverterTable2;
    }

    public static boolean FlutterError(float p0) {
        return p0 >= IsEnabledMessage;
    }
}
